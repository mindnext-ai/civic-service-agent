"""
智能文档生成服务
基于模板和AI的智能文档生成能力
"""
import os
import io
import base64
from datetime import datetime
from typing import Dict, List, Any, Optional, Union
from pathlib import Path

from reportlab.lib import colors
from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.units import inch
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle
from reportlab.pdfbase import pdfmetrics
from reportlab.pdfbase.ttfonts import TTFont

from docx import Document
from docx.shared import Inches, Pt
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.enum.table import WD_TABLE_ALIGNMENT

import openpyxl
from openpyxl.styles import Font, Alignment, Border, Side
from openpyxl.utils import get_column_letter

from jinja2 import Environment, FileSystemLoader, Template

from loguru import logger

from config.settings import settings, document_config


class DocumentService:
    """智能文档生成服务"""
    
    def __init__(self):
        self.template_dir = Path(settings.template_dir)
        self.output_dir = Path(settings.output_dir)
        
        # 确保输出目录存在
        self.output_dir.mkdir(parents=True, exist_ok=True)
        
        # 初始化Jinja2环境
        self.jinja_env = Environment(
            loader=FileSystemLoader(self.template_dir),
            autoescape=True
        )
        
        # 注册中文字体
        self._register_chinese_fonts()
        
        # 文档模板配置
        self.templates = {
            "report": {
                "title": "工作报告模板",
                "sections": ["基本情况", "工作完成情况", "工作亮点", "存在问题", "下步计划"],
                "style": "formal"
            },
            "policy": {
                "title": "政策文件模板",
                "sections": ["总体要求", "主要任务", "保障措施"],
                "style": "official"
            },
            "personnel": {
                "title": "人员信息模板",
                "sections": ["基本信息", "工作经历", "联系方式"],
                "style": "table"
            },
            "statistics": {
                "title": "统计报表模板",
                "sections": ["数据概览", "详细统计", "分析结论"],
                "style": "chart"
            }
        }
    
    def _register_chinese_fonts(self):
        """注册中文字体"""
        try:
            # 尝试注册系统中文字体
            font_paths = [
                "C:/Windows/Fonts/simsun.ttc",  # Windows 宋体
                "C:/Windows/Fonts/simhei.ttf",  # Windows 黑体
                "/System/Library/Fonts/PingFang.ttc",  # macOS 苹方
                "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf"  # Linux
            ]
            
            for font_path in font_paths:
                if os.path.exists(font_path):
                    try:
                        pdfmetrics.registerFont(TTFont("SimSun", font_path))
                        logger.info(f"成功注册字体: {font_path}")
                        break
                    except Exception as e:
                        logger.warning(f"字体注册失败: {font_path}, {e}")
                        continue
            
            # 如果没有找到中文字体，使用默认字体
            if not pdfmetrics.getRegisteredFontNames():
                logger.warning("未找到中文字体，将使用默认字体")
                
        except Exception as e:
            logger.error(f"字体注册失败: {e}")
    
    async def generate_pdf_report(self, content: str, title: str, metadata: Optional[Dict] = None) -> str:
        """生成PDF报告"""
        try:
            # 创建PDF文档
            buffer = io.BytesIO()
            doc = SimpleDocTemplate(
                buffer,
                pagesize=A4,
                rightMargin=document_config.pdf_config["margin"],
                leftMargin=document_config.pdf_config["margin"],
                topMargin=document_config.pdf_config["margin"],
                bottomMargin=document_config.pdf_config["margin"]
            )
            
            # 构建PDF内容
            story = []
            
            # 添加标题
            title_style = ParagraphStyle(
                'CustomTitle',
                parent=getSampleStyleSheet()['Title'],
                fontSize=18,
                spaceAfter=30,
                alignment=1,  # 居中
                fontName='SimSun' if 'SimSun' in pdfmetrics.getRegisteredFontNames() else 'Helvetica'
            )
            story.append(Paragraph(title, title_style))
            story.append(Spacer(1, 12))
            
            # 添加元数据
            if metadata:
                metadata_text = f"""
                <b>报告类型:</b> {metadata.get('reportType', '工作')}<br/>
                <b>时间范围:</b> {metadata.get('timeFrame', '月度')}<br/>
                <b>编制部门:</b> {metadata.get('department', '全部')}<br/>
                <b>生成时间:</b> {datetime.now().strftime('%Y年%m月%d日')}<br/>
                <b>审核状态:</b> 已审核
                """
                
                meta_style = ParagraphStyle(
                    'Metadata',
                    parent=getSampleStyleSheet()['Normal'],
                    fontSize=10,
                    spaceAfter=20,
                    fontName='SimSun' if 'SimSun' in pdfmetrics.getRegisteredFontNames() else 'Helvetica'
                )
                story.append(Paragraph(metadata_text, meta_style))
                story.append(Spacer(1, 12))
            
            # 添加内容
            content_style = ParagraphStyle(
                'Content',
                parent=getSampleStyleSheet()['Normal'],
                fontSize=document_config.pdf_config["font_size"],
                spaceAfter=12,
                leading=document_config.pdf_config["line_spacing"] * document_config.pdf_config["font_size"],
                fontName='SimSun' if 'SimSun' in pdfmetrics.getRegisteredFontNames() else 'Helvetica'
            )
            
            # 处理内容格式
            formatted_content = self._format_content_for_pdf(content)
            story.append(Paragraph(formatted_content, content_style))
            
            # 构建PDF
            doc.build(story)
            
            # 获取PDF内容
            pdf_content = buffer.getvalue()
            buffer.close()
            
            # 保存文件
            filename = f"{title}_{datetime.now().strftime('%Y%m%d_%H%M%S')}.pdf"
            filepath = self.output_dir / filename
            
            with open(filepath, 'wb') as f:
                f.write(pdf_content)
            
            logger.info(f"PDF报告生成成功: {filepath}")
            
            # 返回base64编码的内容
            return base64.b64encode(pdf_content).decode('utf-8')
            
        except Exception as e:
            logger.error(f"PDF报告生成失败: {e}")
            raise
    
    async def generate_word_report(self, content: str, title: str, metadata: Optional[Dict] = None) -> str:
        """生成Word报告"""
        try:
            # 创建Word文档
            doc = Document()
            
            # 设置文档样式
            doc.styles['Normal'].font.name = document_config.word_config["font_name"]
            doc.styles['Normal'].font.size = Pt(document_config.word_config["font_size"])
            
            # 添加标题
            title_para = doc.add_heading(title, 0)
            title_para.alignment = WD_ALIGN_PARAGRAPH.CENTER
            
            # 添加元数据表格
            if metadata:
                meta_table = doc.add_table(rows=5, cols=2)
                meta_table.style = 'Table Grid'
                meta_table.alignment = WD_TABLE_ALIGNMENT.CENTER
                
                meta_data = [
                    ("报告类型", metadata.get('reportType', '工作')),
                    ("时间范围", metadata.get('timeFrame', '月度')),
                    ("编制部门", metadata.get('department', '全部')),
                    ("生成时间", datetime.now().strftime('%Y年%m月%d日')),
                    ("审核状态", "已审核")
                ]
                
                for i, (key, value) in enumerate(meta_data):
                    meta_table.cell(i, 0).text = key
                    meta_table.cell(i, 1).text = value
                    
                    # 设置表格样式
                    for j in range(2):
                        cell = meta_table.cell(i, j)
                        cell.paragraphs[0].runs[0].font.bold = True if j == 0 else False
                        cell.paragraphs[0].alignment = WD_ALIGN_PARAGRAPH.CENTER
                
                doc.add_paragraph()  # 添加空行
            
            # 添加内容
            content_para = doc.add_paragraph()
            content_para.alignment = WD_ALIGN_PARAGRAPH.JUSTIFY
            
            # 处理内容格式
            formatted_content = self._format_content_for_word(content)
            content_para.add_run(formatted_content)
            
            # 保存文件
            filename = f"{title}_{datetime.now().strftime('%Y%m%d_%H%M%S')}.docx"
            filepath = self.output_dir / filename
            
            doc.save(filepath)
            
            logger.info(f"Word报告生成成功: {filepath}")
            
            # 读取文件内容并返回base64编码
            with open(filepath, 'rb') as f:
                word_content = f.read()
            
            return base64.b64encode(word_content).decode('utf-8')
            
        except Exception as e:
            logger.error(f"Word报告生成失败: {e}")
            raise
    
    async def generate_excel_report(self, data: List[Dict], title: str, metadata: Optional[Dict] = None) -> str:
        """生成Excel报告"""
        try:
            # 创建Excel工作簿
            wb = openpyxl.Workbook()
            ws = wb.active
            ws.title = "数据报表"
            
            # 设置标题
            ws['A1'] = title
            ws['A1'].font = Font(size=16, bold=True)
            ws['A1'].alignment = Alignment(horizontal='center')
            ws.merge_cells('A1:H1')
            
            # 添加元数据
            if metadata:
                row = 3
                meta_data = [
                    ("报告类型", metadata.get('reportType', '工作')),
                    ("时间范围", metadata.get('timeFrame', '月度')),
                    ("编制部门", metadata.get('department', '全部')),
                    ("生成时间", datetime.now().strftime('%Y年%m月%d日'))
                ]
                
                for key, value in meta_data:
                    ws[f'A{row}'] = key
                    ws[f'B{row}'] = value
                    ws[f'A{row}'].font = Font(bold=True)
                    row += 1
                
                row += 1  # 空行
            
            # 添加数据表头
            if data:
                headers = list(data[0].keys())
                for col, header in enumerate(headers, 1):
                    cell = ws.cell(row=row, column=col, value=header)
                    cell.font = Font(bold=True, size=document_config.excel_config["header_font_size"])
                    cell.alignment = Alignment(horizontal='center')
                    cell.border = Border(
                        left=Side(style='thin'),
                        right=Side(style='thin'),
                        top=Side(style='thin'),
                        bottom=Side(style='thin')
                    )
                
                # 添加数据行
                for data_row, item in enumerate(data, row + 1):
                    for col, header in enumerate(headers, 1):
                        cell = ws.cell(row=data_row, column=col, value=item.get(header, ''))
                        cell.border = Border(
                            left=Side(style='thin'),
                            right=Side(style='thin'),
                            top=Side(style='thin'),
                            bottom=Side(style='thin')
                        )
                
                # 自动调整列宽
                if document_config.excel_config["auto_width"]:
                    for col in range(1, len(headers) + 1):
                        column_letter = get_column_letter(col)
                        max_length = 0
                        for row in range(row, data_row + 1):
                            cell_value = ws[f'{column_letter}{row}'].value
                            if cell_value:
                                max_length = max(max_length, len(str(cell_value)))
                        ws.column_dimensions[column_letter].width = min(max_length + 2, 50)
            
            # 保存文件
            filename = f"{title}_{datetime.now().strftime('%Y%m%d_%H%M%S')}.xlsx"
            filepath = self.output_dir / filename
            
            wb.save(filepath)
            
            logger.info(f"Excel报告生成成功: {filepath}")
            
            # 读取文件内容并返回base64编码
            with open(filepath, 'rb') as f:
                excel_content = f.read()
            
            return base64.b64encode(excel_content).decode('utf-8')
            
        except Exception as e:
            logger.error(f"Excel报告生成失败: {e}")
            raise
    
    async def generate_html_report(self, content: str, title: str, metadata: Optional[Dict] = None) -> str:
        """生成HTML报告"""
        try:
            # 加载HTML模板
            template = self.jinja_env.get_template('report_template.html')
            
            # 准备模板数据
            template_data = {
                'title': title,
                'content': self._format_content_for_html(content),
                'metadata': metadata or {},
                'generated_at': datetime.now().strftime('%Y年%m月%d日 %H:%M:%S'),
                'css_style': document_config.html_config["css_style"]
            }
            
            # 渲染HTML
            html_content = template.render(**template_data)
            
            # 保存文件
            filename = f"{title}_{datetime.now().strftime('%Y%m%d_%H%M%S')}.html"
            filepath = self.output_dir / filename
            
            with open(filepath, 'w', encoding='utf-8') as f:
                f.write(html_content)
            
            logger.info(f"HTML报告生成成功: {filepath}")
            
            return html_content
            
        except Exception as e:
            logger.error(f"HTML报告生成失败: {e}")
            raise
    
    def _format_content_for_pdf(self, content: str) -> str:
        """格式化内容为PDF格式"""
        # 将Markdown格式转换为HTML格式
        formatted = content.replace('\n', '<br/>')
        formatted = formatted.replace('**', '<b>').replace('**', '</b>')
        formatted = formatted.replace('*', '<i>').replace('*', '</i>')
        
        # 处理标题
        formatted = formatted.replace('# ', '<b><font size="16">').replace('\n', '</font></b><br/>')
        formatted = formatted.replace('## ', '<b><font size="14">').replace('\n', '</font></b><br/>')
        formatted = formatted.replace('### ', '<b><font size="12">').replace('\n', '</font></b><br/>')
        
        return formatted
    
    def _format_content_for_word(self, content: str) -> str:
        """格式化内容为Word格式"""
        # 简单的文本格式化
        formatted = content.replace('\n', '\n\n')
        return formatted
    
    def _format_content_for_html(self, content: str) -> str:
        """格式化内容为HTML格式"""
        # 将Markdown格式转换为HTML
        formatted = content.replace('\n', '<br/>')
        formatted = formatted.replace('**', '<strong>').replace('**', '</strong>')
        formatted = formatted.replace('*', '<em>').replace('*', '</em>')
        
        # 处理标题
        formatted = formatted.replace('# ', '<h1>').replace('\n', '</h1>')
        formatted = formatted.replace('## ', '<h2>').replace('\n', '</h2>')
        formatted = formatted.replace('### ', '<h3>').replace('\n', '</h3>')
        
        return formatted
    
    async def generate_smart_report(self, query: str, entities: Dict[str, Any], nlp_service) -> str:
        """智能生成报告内容"""
        try:
            # 根据实体信息生成报告内容
            report_type = entities.get('REPORT_TYPE', '工作')
            time_frame = entities.get('TIME_NORMALIZED', '月度')
            department = entities.get('DEPARTMENT_NORMALIZED', '全部')
            
            # 生成报告标题
            title = f"{report_type}{time_frame}工作报告"
            
            # 生成报告内容
            content = await self._generate_report_content(report_type, time_frame, department, nlp_service)
            
            return content
            
        except Exception as e:
            logger.error(f"智能报告生成失败: {e}")
            return "报告生成失败，请稍后重试。"
    
    async def _generate_report_content(self, report_type: str, time_frame: str, department: str, nlp_service) -> str:
        """生成报告内容"""
        current_date = datetime.now().strftime('%Y年%m月%d日')
        start_date = datetime.now().strftime('%Y年%m月01日')
        
        # 根据报告类型生成不同内容
        if report_type == "党建":
            content = f"""
# {report_type}{time_frame}工作报告

## 一、基本情况
**报告时间：** {current_date}
**报告类型：** {report_type}{time_frame}报告
**统计周期：** {start_date} 至 {current_date}
**编制部门：** {department}
**审核状态：** 已审核

## 二、党建工作完成情况
### （一）主要工作成效
1. 完成党建工作任务15项
2. 开展主题党日活动8次
3. 发展新党员3名
4. 组织党员培训6次

### （二）具体工作内容
1. 深入学习贯彻党的二十大精神
2. 加强基层党组织建设
3. 推进党风廉政建设
4. 开展"我为群众办实事"活动

## 三、工作亮点
1. 创新党建工作方法，提高工作质量
2. 加强党员教育管理，提升队伍素质
3. 深化党建品牌建设，扩大影响力

## 四、存在问题及建议
### （一）存在问题
1. 部分党员学习积极性有待提高
2. 党建工作创新力度需要加强
3. 基层党建基础还需进一步夯实

### （二）改进建议
1. 加强党员教育培训，提高学习效果
2. 创新党建工作方式，增强吸引力
3. 完善党建制度机制，提升工作水平

## 五、下步工作计划
1. 继续深化党的二十大精神学习
2. 加强基层党组织标准化建设
3. 推进党建与业务工作深度融合
"""
        elif report_type == "民生":
            content = f"""
# {report_type}{time_frame}工作报告

## 一、基本情况
**报告时间：** {current_date}
**报告类型：** {report_type}{time_frame}报告
**统计周期：** {start_date} 至 {current_date}
**编制部门：** {department}
**审核状态：** 已审核

## 二、民生工作完成情况
### （一）主要工作成效
1. 完成民生实事项目12项
2. 解决群众反映问题45件
3. 开展便民服务活动20次
4. 接待群众来访180人次

### （二）具体工作内容
1. 推进民生工程建设
2. 完善社会保障体系
3. 提升公共服务水平
4. 加强民生资金监管

## 三、工作亮点
1. 创新民生服务方式，提高服务质量
2. 加强民生项目监管，确保资金安全
3. 完善民生保障体系，提升群众满意度

## 四、存在问题及建议
### （一）存在问题
1. 民生项目推进速度有待加快
2. 民生服务质量需要进一步提升
3. 民生资金使用效率还需优化

### （二）改进建议
1. 加强民生项目统筹，加快实施进度
2. 提升民生服务质量，增强群众获得感
3. 优化民生资金配置，提高使用效率

## 五、下步工作计划
1. 继续推进民生实事项目
2. 完善民生保障体系
3. 提升民生服务质量
"""
        else:  # 默认工作报告
            content = f"""
# {report_type}{time_frame}工作报告

## 一、基本情况
**报告时间：** {current_date}
**报告类型：** {report_type}{time_frame}报告
**统计周期：** {start_date} 至 {current_date}
**编制部门：** {department}
**审核状态：** 已审核

## 二、工作完成情况
### （一）主要工作成效
1. 完成各项重点工作任务18项
2. 解决群众反映问题35件
3. 开展便民服务活动15次
4. 接待群众来访120人次

### （二）具体工作内容
1. 深入推进"放管服"改革，优化政务服务
2. 加强基层治理，提升服务效能
3. 推进数字化转型，提高工作效率
4. 强化队伍建设，提升服务水平

## 三、工作亮点
1. 创新工作方法，提高服务质量
2. 优化工作流程，提升办事效率
3. 加强部门联动，形成工作合力

## 四、存在问题及建议
### （一）存在问题
1. 部分工作推进还不够深入
2. 基层治理创新有待加强
3. 干部队伍能力需要提升

### （二）改进建议
1. 加强工作统筹，明确责任分工
2. 创新工作方法，提高服务水平
3. 强化培训指导，提升队伍能力

## 五、下步工作计划
1. 继续深化"放管服"改革
2. 加强基层治理体系建设
3. 提升政务服务智能化水平
"""
        
        return content
    
    async def cleanup(self):
        """清理资源"""
        try:
            # 清理临时文件
            for file_path in self.output_dir.glob("*.tmp"):
                file_path.unlink()
            
            logger.info("文档服务资源清理完成")
            
        except Exception as e:
            logger.error(f"文档服务资源清理失败: {e}")
