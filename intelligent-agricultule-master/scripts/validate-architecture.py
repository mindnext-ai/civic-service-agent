#!/usr/bin/env python3
"""
系统架构验证脚本
验证架构调整后的代码结构和配置完整性
"""

import os
import json
import yaml
from pathlib import Path
from typing import Dict, List, Any
import logging

# 配置日志
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
logger = logging.getLogger(__name__)

class ArchitectureValidator:
    """系统架构验证器"""
    
    def __init__(self, project_root: str = "."):
        self.project_root = Path(project_root)
        self.validation_results = {}
    
    def validate_project_structure(self) -> Dict[str, bool]:
        """验证项目结构"""
        logger.info("验证项目结构...")
        results = {}
        
        # 检查主要目录
        required_dirs = [
            "zzys_frontend",
            "zzys_backend", 
            "zzys_agent",
            "deploy",
            "scripts"
        ]
        
        for dir_name in required_dirs:
            dir_path = self.project_root / dir_name
            results[f"dir_{dir_name}"] = dir_path.exists() and dir_path.is_dir()
            logger.info(f"目录 {dir_name}: {'✓' if results[f'dir_{dir_name}'] else '✗'}")
        
        return results
    
    def validate_backend_structure(self) -> Dict[str, bool]:
        """验证后端项目结构"""
        logger.info("验证后端项目结构...")
        results = {}
        
        backend_root = self.project_root / "zzys_backend"
        if not backend_root.exists():
            return {"error": "后端项目目录不存在"}
        
        # 检查Java包结构
        java_packages = [
            "src/main/java/com/zzys/common",
            "src/main/java/com/zzys/controller",
            "src/main/java/com/zzys/service",
            "src/main/java/com/zzys/entity",
            "src/main/java/com/zzys/mapper",
            "src/main/java/com/zzys/dto",
            "src/main/java/com/zzys/config",
            "src/main/java/com/zzys/utils",
            "src/main/java/com/zzys/exception"
        ]
        
        for package in java_packages:
            package_path = backend_root / package
            results[f"java_{package.split('/')[-1]}"] = package_path.exists()
            logger.info(f"Java包 {package.split('/')[-1]}: {'✓' if results[f'java_{package.split('/')[-1]}'] else '✗'}")
        
        # 检查关键文件
        key_files = [
            "src/main/resources/application.yml",
            "src/main/resources/application-docker.yml",
            "src/main/resources/application-prod.yml",
            "pom.xml",
            "Dockerfile"
        ]
        
        for file_name in key_files:
            file_path = backend_root / file_name
            results[f"file_{file_name.split('/')[-1]}"] = file_path.exists()
            logger.info(f"文件 {file_name.split('/')[-1]}: {'✓' if results[f'file_{file_name.split('/')[-1]}'] else '✗'}")
        
        return results
    
    def validate_frontend_structure(self) -> Dict[str, bool]:
        """验证前端项目结构"""
        logger.info("验证前端项目结构...")
        results = {}
        
        frontend_root = self.project_root / "zzys_frontend"
        if not frontend_root.exists():
            return {"error": "前端项目目录不存在"}
        
        # 检查目录结构
        required_dirs = [
            "src/components/common",
            "src/components/management_town",
            "src/components/management_village",
            "src/components/navigation",
            "src/components/views",
            "src/config",
            "src/services",
            "src/utils",
            "src/router",
            "src/store"
        ]
        
        for dir_name in required_dirs:
            dir_path = frontend_root / dir_name
            results[f"dir_{dir_name.split('/')[-1]}"] = dir_path.exists()
            logger.info(f"目录 {dir_name.split('/')[-1]}: {'✓' if results[f'dir_{dir_name.split('/')[-1]}'] else '✗'}")
        
        # 检查关键文件
        key_files = [
            "package.json",
            "vue.config.js",
            "Dockerfile",
            "nginx.conf",
            "env.development",
            "env.production"
        ]
        
        for file_name in key_files:
            file_path = frontend_root / file_name
            results[f"file_{file_name}"] = file_path.exists()
            logger.info(f"文件 {file_name}: {'✓' if results[f'file_{file_name}'] else '✗'}")
        
        return results
    
    def validate_agent_structure(self) -> Dict[str, bool]:
        """验证智能Agent项目结构"""
        logger.info("验证智能Agent项目结构...")
        results = {}
        
        agent_root = self.project_root / "zzys_agent"
        if not agent_root.exists():
            return {"error": "智能Agent项目目录不存在"}
        
        # 检查目录结构
        required_dirs = [
            "app/api",
            "app/core",
            "app/utils",
            "app/templates",
            "config",
            "models",
            "scripts"
        ]
        
        for dir_name in required_dirs:
            dir_path = agent_root / dir_name
            results[f"dir_{dir_name}"] = dir_path.exists()
            logger.info(f"目录 {dir_name}: {'✓' if results[f'dir_{dir_name}'] else '✗'}")
        
        # 检查关键文件
        key_files = [
            "requirements.txt",
            "Dockerfile",
            "docker-compose.yml",
            "env.example"
        ]
        
        for file_name in key_files:
            file_path = agent_root / file_name
            results[f"file_{file_name}"] = file_path.exists()
            logger.info(f"文件 {file_name}: {'✓' if results[f'file_{file_name}'] else '✗'}")
        
        return results
    
    def validate_configuration_files(self) -> Dict[str, bool]:
        """验证配置文件"""
        logger.info("验证配置文件...")
        results = {}
        
        # 检查Docker Compose配置
        docker_compose_files = [
            "docker-compose.yml",
            "deploy/docker-compose.prod.yml"
        ]
        
        for file_name in docker_compose_files:
            file_path = self.project_root / file_name
            if file_path.exists():
                try:
                    with open(file_path, 'r', encoding='utf-8') as f:
                        yaml.safe_load(f)
                    results[f"docker_compose_{file_name}"] = True
                    logger.info(f"Docker Compose {file_name}: ✓")
                except Exception as e:
                    results[f"docker_compose_{file_name}"] = False
                    logger.error(f"Docker Compose {file_name}: ✗ - {e}")
            else:
                results[f"docker_compose_{file_name}"] = False
                logger.error(f"Docker Compose {file_name}: ✗ - 文件不存在")
        
        # 检查Nginx配置
        nginx_config = self.project_root / "deploy/nginx/nginx.conf"
        if nginx_config.exists():
            results["nginx_config"] = True
            logger.info("Nginx配置: ✓")
        else:
            results["nginx_config"] = False
            logger.error("Nginx配置: ✗")
        
        # 检查Makefile
        makefile = self.project_root / "Makefile"
        if makefile.exists():
            results["makefile"] = True
            logger.info("Makefile: ✓")
        else:
            results["makefile"] = False
            logger.error("Makefile: ✗")
        
        return results
    
    def validate_startup_scripts(self) -> Dict[str, bool]:
        """验证启动脚本"""
        logger.info("验证启动脚本...")
        results = {}
        
        # 检查启动脚本
        startup_scripts = [
            "start-all.bat",
            "start-all.sh"
        ]
        
        for script_name in startup_scripts:
            script_path = self.project_root / script_name
            results[f"script_{script_name}"] = script_path.exists()
            logger.info(f"启动脚本 {script_name}: {'✓' if results[f'script_{script_name}'] else '✗'}")
        
        return results
    
    def validate_common_components(self) -> Dict[str, bool]:
        """验证通用组件"""
        logger.info("验证通用组件...")
        results = {}
        
        # 检查后端通用组件
        backend_common_files = [
            "zzys_backend/src/main/java/com/zzys/common/BaseEntity.java",
            "zzys_backend/src/main/java/com/zzys/common/BaseController.java",
            "zzys_backend/src/main/java/com/zzys/common/BaseService.java",
            "zzys_backend/src/main/java/com/zzys/common/Result.java",
            "zzys_backend/src/main/java/com/zzys/common/ErrorCode.java",
            "zzys_backend/src/main/java/com/zzys/common/GlobalExceptionHandler.java"
        ]
        
        for file_path in backend_common_files:
            full_path = self.project_root / file_path
            file_name = file_path.split('/')[-1]
            results[f"backend_common_{file_name}"] = full_path.exists()
            logger.info(f"后端通用组件 {file_name}: {'✓' if results[f'backend_common_{file_name}'] else '✗'}")
        
        # 检查前端通用组件
        frontend_common_files = [
            "zzys_frontend/src/config/api.js",
            "zzys_frontend/src/config/constants.js",
            "zzys_frontend/src/utils/validation.js",
            "zzys_frontend/src/utils/date.js",
            "zzys_frontend/src/services/api.js",
            "zzys_frontend/src/components/common/BaseComponent.vue"
        ]
        
        for file_path in frontend_common_files:
            full_path = self.project_root / file_path
            file_name = file_path.split('/')[-1]
            results[f"frontend_common_{file_name}"] = full_path.exists()
            logger.info(f"前端通用组件 {file_name}: {'✓' if results[f'frontend_common_{file_name}'] else '✗'}")
        
        # 检查Agent通用组件
        agent_common_files = [
            "zzys_agent/config/settings.py",
            "zzys_agent/config/model_config.py",
            "zzys_agent/app/utils/text_utils.py",
            "zzys_agent/app/utils/model_utils.py"
        ]
        
        for file_path in agent_common_files:
            full_path = self.project_root / file_path
            file_name = file_path.split('/')[-1]
            results[f"agent_common_{file_name}"] = full_path.exists()
            logger.info(f"Agent通用组件 {file_name}: {'✓' if results[f'agent_common_{file_name}'] else '✗'}")
        
        return results
    
    def run_all_validations(self) -> Dict[str, Any]:
        """运行所有验证"""
        logger.info("开始系统架构验证...")
        logger.info("=" * 50)
        
        all_results = {}
        
        # 验证项目结构
        all_results['project_structure'] = self.validate_project_structure()
        
        # 验证后端结构
        all_results['backend_structure'] = self.validate_backend_structure()
        
        # 验证前端结构
        all_results['frontend_structure'] = self.validate_frontend_structure()
        
        # 验证Agent结构
        all_results['agent_structure'] = self.validate_agent_structure()
        
        # 验证配置文件
        all_results['configuration_files'] = self.validate_configuration_files()
        
        # 验证启动脚本
        all_results['startup_scripts'] = self.validate_startup_scripts()
        
        # 验证通用组件
        all_results['common_components'] = self.validate_common_components()
        
        return all_results
    
    def generate_report(self, results: Dict[str, Any]) -> str:
        """生成验证报告"""
        report = []
        report.append("=" * 60)
        report.append("智政云枢平台 - 系统架构验证报告")
        report.append("=" * 60)
        report.append(f"验证时间: {os.popen('date').read().strip()}")
        report.append("")
        
        # 项目结构验证
        report.append("1. 项目结构验证:")
        project_structure = results.get('project_structure', {})
        for key, status in project_structure.items():
            if key.startswith('dir_'):
                dir_name = key.replace('dir_', '')
                report.append(f"   {dir_name}: {'✓ 正常' if status else '✗ 缺失'}")
        report.append("")
        
        # 后端结构验证
        report.append("2. 后端项目结构验证:")
        backend_structure = results.get('backend_structure', {})
        for key, status in backend_structure.items():
            if key.startswith('java_') or key.startswith('file_'):
                item_name = key.replace('java_', '').replace('file_', '')
                report.append(f"   {item_name}: {'✓ 正常' if status else '✗ 缺失'}")
        report.append("")
        
        # 前端结构验证
        report.append("3. 前端项目结构验证:")
        frontend_structure = results.get('frontend_structure', {})
        for key, status in frontend_structure.items():
            if key.startswith('dir_') or key.startswith('file_'):
                item_name = key.replace('dir_', '').replace('file_', '')
                report.append(f"   {item_name}: {'✓ 正常' if status else '✗ 缺失'}")
        report.append("")
        
        # Agent结构验证
        report.append("4. 智能Agent项目结构验证:")
        agent_structure = results.get('agent_structure', {})
        for key, status in agent_structure.items():
            if key.startswith('dir_') or key.startswith('file_'):
                item_name = key.replace('dir_', '').replace('file_', '')
                report.append(f"   {item_name}: {'✓ 正常' if status else '✗ 缺失'}")
        report.append("")
        
        # 配置文件验证
        report.append("5. 配置文件验证:")
        config_files = results.get('configuration_files', {})
        for key, status in config_files.items():
            report.append(f"   {key}: {'✓ 正常' if status else '✗ 异常'}")
        report.append("")
        
        # 启动脚本验证
        report.append("6. 启动脚本验证:")
        startup_scripts = results.get('startup_scripts', {})
        for key, status in startup_scripts.items():
            script_name = key.replace('script_', '')
            report.append(f"   {script_name}: {'✓ 正常' if status else '✗ 缺失'}")
        report.append("")
        
        # 通用组件验证
        report.append("7. 通用组件验证:")
        common_components = results.get('common_components', {})
        for key, status in common_components.items():
            if key.startswith('backend_common_') or key.startswith('frontend_common_') or key.startswith('agent_common_'):
                component_name = key.replace('backend_common_', '').replace('frontend_common_', '').replace('agent_common_', '')
                report.append(f"   {component_name}: {'✓ 正常' if status else '✗ 缺失'}")
        report.append("")
        
        # 总体评估
        all_tests = []
        for category_results in results.values():
            if isinstance(category_results, dict):
                all_tests.extend(category_results.values())
        
        success_rate = sum(all_tests) / len(all_tests) * 100 if all_tests else 0
        
        report.append("8. 总体评估:")
        report.append(f"   验证通过率: {success_rate:.1f}%")
        report.append(f"   架构状态: {'✓ 完整' if success_rate >= 90 else '✗ 需要完善'}")
        report.append("")
        
        if success_rate < 90:
            report.append("9. 建议:")
            report.append("   - 检查缺失的文件和目录")
            report.append("   - 完善配置文件")
            report.append("   - 补充通用组件")
            report.append("   - 验证启动脚本")
        
        report.append("=" * 60)
        
        return "\n".join(report)

def main():
    """主函数"""
    validator = ArchitectureValidator()
    
    try:
        # 运行所有验证
        results = validator.run_all_validations()
        
        # 生成报告
        report = validator.generate_report(results)
        
        # 输出报告
        print(report)
        
        # 保存报告到文件
        with open('architecture_validation_report.txt', 'w', encoding='utf-8') as f:
            f.write(report)
        
        logger.info("验证报告已保存到 architecture_validation_report.txt")
        
        # 根据验证结果设置退出码
        all_tests = []
        for category_results in results.values():
            if isinstance(category_results, dict):
                all_tests.extend(category_results.values())
        
        success_rate = sum(all_tests) / len(all_tests) * 100 if all_tests else 0
        
        if success_rate >= 90:
            logger.info("系统架构验证通过！")
            return 0
        else:
            logger.error("系统架构验证失败！")
            return 1
            
    except Exception as e:
        logger.error(f"验证过程中发生错误: {e}")
        return 1

if __name__ == "__main__":
    exit(main())













