package com.zzys.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Excel导出工具类
 */
public class ExcelExportUtil {

    /**
     * 导出数据到Excel
     * @param dataList 数据列表
     * @param fieldNames 字段名称映射（字段名 -> 显示名称）
     * @param selectedFields 选中的字段列表（为空则导出所有字段）
     * @param sheetName 工作表名称
     * @return Excel文件的字节数组
     */
    public static byte[] exportToExcel(List<Map<String, Object>> dataList,
                                      Map<String, String> fieldNames,
                                      List<String> selectedFields,
                                      String sheetName) throws IOException {
        if (dataList == null || dataList.isEmpty()) {
            throw new IllegalArgumentException("数据列表不能为空");
        }

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet(sheetName != null ? sheetName : "数据导出");

        // 创建样式
        CellStyle headerStyle = createHeaderStyle(workbook);
        CellStyle dataStyle = createDataStyle(workbook);

        // 确定要导出的字段
        List<String> fieldsToExport;
        if (selectedFields != null && !selectedFields.isEmpty()) {
            fieldsToExport = selectedFields;
        } else {
            // 如果没有指定字段，导出第一条记录的所有字段
            fieldsToExport = dataList.get(0).keySet().stream()
                    .sorted()
                    .collect(java.util.stream.Collectors.toList());
        }

        // 创建表头
        int rowNum = 0;
        Row headerRow = sheet.createRow(rowNum++);
        int colNum = 0;
        for (String field : fieldsToExport) {
            Cell cell = headerRow.createCell(colNum++);
            String headerName = fieldNames != null && fieldNames.containsKey(field) 
                    ? fieldNames.get(field) 
                    : field;
            cell.setCellValue(headerName);
            cell.setCellStyle(headerStyle);
        }

        // 填充数据
        for (Map<String, Object> data : dataList) {
            Row row = sheet.createRow(rowNum++);
            colNum = 0;
            for (String field : fieldsToExport) {
                Cell cell = row.createCell(colNum++);
                Object value = data.get(field);
                setCellValue(cell, value, dataStyle);
            }
        }

        // 自动调整列宽
        for (int i = 0; i < fieldsToExport.size(); i++) {
            sheet.autoSizeColumn(i);
            // 设置最小列宽
            int columnWidth = sheet.getColumnWidth(i);
            if (columnWidth < 3000) {
                sheet.setColumnWidth(i, 3000);
            } else if (columnWidth > 15000) {
                sheet.setColumnWidth(i, 15000);
            }
        }

        // 写入字节数组
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();

        return outputStream.toByteArray();
    }

    /**
     * 创建表头样式
     */
    private static CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 12);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }

    /**
     * 创建数据样式
     */
    private static CellStyle createDataStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        return style;
    }

    /**
     * 设置单元格值
     */
    private static void setCellValue(Cell cell, Object value, CellStyle style) {
        if (value == null) {
            cell.setCellValue("");
        } else if (value instanceof Number) {
            cell.setCellValue(((Number) value).doubleValue());
            CellStyle numberStyle = cell.getSheet().getWorkbook().createCellStyle();
            numberStyle.cloneStyleFrom(style);
            DataFormat format = cell.getSheet().getWorkbook().createDataFormat();
            numberStyle.setDataFormat(format.getFormat("#,##0.00"));
            cell.setCellStyle(numberStyle);
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else if (value instanceof java.util.Date) {
            cell.setCellValue((java.util.Date) value);
            CellStyle dateStyle = cell.getSheet().getWorkbook().createCellStyle();
            dateStyle.cloneStyleFrom(style);
            CreationHelper createHelper = cell.getSheet().getWorkbook().getCreationHelper();
            dateStyle.setDataFormat(createHelper.createDataFormat().getFormat("yyyy-MM-dd HH:mm:ss"));
            cell.setCellStyle(dateStyle);
        } else {
            cell.setCellValue(value.toString());
        }
        cell.setCellStyle(style);
    }

    /**
     * 获取字段名称映射（默认映射）
     */
    public static Map<String, String> getDefaultFieldNames() {
        Map<String, String> fieldNames = new java.util.HashMap<>();
        
        // 主表字段
        fieldNames.put("id", "ID");
        fieldNames.put("id_card", "身份证号");
        fieldNames.put("name", "姓名");
        fieldNames.put("gender", "性别");
        fieldNames.put("birth_date", "出生日期");
        fieldNames.put("age", "年龄");
        fieldNames.put("nationality", "民族");
        fieldNames.put("education", "学历");
        fieldNames.put("marital_status", "婚姻状况");
        fieldNames.put("political_status", "政治面貌");
        fieldNames.put("phone", "联系电话");
        fieldNames.put("address", "现居住地址");
        fieldNames.put("household_address", "户籍地址");
        fieldNames.put("household_type", "户籍性质");
        fieldNames.put("health_status", "健康状况");
        fieldNames.put("occupation", "职业");
        fieldNames.put("work_unit", "工作单位");
        fieldNames.put("income_level", "收入水平");
        fieldNames.put("is_resident", "是否常住人口");
        fieldNames.put("is_migrant", "是否流动人口");
        
        // 农民字段
        fieldNames.put("farmer_name", "农民姓名");
        fieldNames.put("farmer_status", "农民状态");
        fieldNames.put("job_role", "职业角色");
        fieldNames.put("professional_title", "农业技术职称");
        fieldNames.put("special_skill", "特殊技能");
        fieldNames.put("farmer_education", "农民学历");
        
        // 党员字段
        fieldNames.put("party_member_name", "党员姓名");
        fieldNames.put("party_branch", "所属党支部");
        fieldNames.put("party_position", "党内职务");
        fieldNames.put("party_age", "党龄");
        fieldNames.put("join_type", "入党类型");
        fieldNames.put("work_status", "工作状态");
        fieldNames.put("party_group", "党小组");
        
        // 退役军人字段
        fieldNames.put("veteran_name", "退役军人姓名");
        fieldNames.put("service_type", "服役类型");
        fieldNames.put("settlement_type", "安置方式");
        fieldNames.put("has_merit", "是否立功");
        fieldNames.put("military_branch", "军种");
        fieldNames.put("military_type", "兵种");
        fieldNames.put("service_years", "服役年限");
        fieldNames.put("employment_status", "就业状态");
        
        // 残疾人士字段
        fieldNames.put("disabled_name", "残疾人士姓名");
        fieldNames.put("disability_type", "残疾类别");
        fieldNames.put("disability_level", "残疾等级");
        fieldNames.put("disabled_attention_level", "关注等级");
        fieldNames.put("disabled_self_care", "自理能力");
        fieldNames.put("disabled_employment_status", "就业状况");
        fieldNames.put("disabled_subsidy_type", "补贴类型");
        
        // 孤寡老人字段
        fieldNames.put("elderly_name", "孤寡老人姓名");
        fieldNames.put("elderly_self_care", "自理能力");
        fieldNames.put("elderly_attention_level", "关注等级");
        fieldNames.put("elderly_health_status", "健康状况");
        fieldNames.put("medical_insurance", "医疗保险");
        fieldNames.put("chronic_diseases", "慢性病");
        
        // 留守儿童字段
        fieldNames.put("child_name", "留守儿童姓名");
        fieldNames.put("school_name", "学校名称");
        fieldNames.put("grade", "年级");
        fieldNames.put("child_attention_level", "关注等级");
        fieldNames.put("guardian_relation", "监护人关系");
        fieldNames.put("father_name", "父亲姓名");
        fieldNames.put("mother_name", "母亲姓名");
        
        // 家庭字段
        fieldNames.put("family_name", "家庭户主姓名");
        fieldNames.put("family_household_type", "户籍性质");
        fieldNames.put("poverty_status", "贫困状况");
        fieldNames.put("income_source", "收入来源");
        fieldNames.put("family_population", "家庭人口");
        fieldNames.put("annual_income", "年收入");
        fieldNames.put("land_total_area", "土地面积");
        
        return fieldNames;
    }
}

