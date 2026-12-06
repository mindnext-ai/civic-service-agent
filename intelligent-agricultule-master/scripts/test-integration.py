#!/usr/bin/env python3
"""
系统集成测试脚本
测试架构调整后的系统功能完整性
"""

import requests
import time
import json
import sys
from typing import Dict, List, Any
import logging

# 配置日志
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
logger = logging.getLogger(__name__)

class IntegrationTester:
    """系统集成测试器"""
    
    def __init__(self):
        self.base_urls = {
            'backend': 'http://localhost:8080/api',
            'agent': 'http://localhost:8000',
            'frontend': 'http://localhost:3000'
        }
        self.test_results = {}
        self.session = requests.Session()
    
    def test_service_health(self) -> Dict[str, bool]:
        """测试服务健康状态"""
        logger.info("测试服务健康状态...")
        results = {}
        
        # 测试后端健康状态
        try:
            response = self.session.get(f"{self.base_urls['backend']}/health", timeout=5)
            results['backend'] = response.status_code == 200
            logger.info(f"后端健康检查: {'✓' if results['backend'] else '✗'}")
        except Exception as e:
            results['backend'] = False
            logger.error(f"后端健康检查失败: {e}")
        
        # 测试智能Agent健康状态
        try:
            response = self.session.get(f"{self.base_urls['agent']}/health", timeout=5)
            results['agent'] = response.status_code == 200
            logger.info(f"智能Agent健康检查: {'✓' if results['agent'] else '✗'}")
        except Exception as e:
            results['agent'] = False
            logger.error(f"智能Agent健康检查失败: {e}")
        
        # 测试前端服务
        try:
            response = self.session.get(f"{self.base_urls['frontend']}", timeout=5)
            results['frontend'] = response.status_code == 200
            logger.info(f"前端服务检查: {'✓' if results['frontend'] else '✗'}")
        except Exception as e:
            results['frontend'] = False
            logger.error(f"前端服务检查失败: {e}")
        
        return results
    
    def test_backend_apis(self) -> Dict[str, bool]:
        """测试后端API功能"""
        logger.info("测试后端API功能...")
        results = {}
        
        # 测试认证API
        try:
            login_data = {
                "username": "admin",
                "password": "123456"
            }
            response = self.session.post(f"{self.base_urls['backend']}/auth/login", 
                                       json=login_data, timeout=10)
            results['auth_login'] = response.status_code in [200, 401]  # 401表示用户不存在，但API正常
            logger.info(f"认证API测试: {'✓' if results['auth_login'] else '✗'}")
        except Exception as e:
            results['auth_login'] = False
            logger.error(f"认证API测试失败: {e}")
        
        # 测试部门管理API
        try:
            response = self.session.get(f"{self.base_urls['backend']}/departments", timeout=10)
            results['departments'] = response.status_code in [200, 401]  # 401表示需要认证
            logger.info(f"部门管理API测试: {'✓' if results['departments'] else '✗'}")
        except Exception as e:
            results['departments'] = False
            logger.error(f"部门管理API测试失败: {e}")
        
        # 测试人员管理API
        try:
            response = self.session.get(f"{self.base_urls['backend']}/personnel", timeout=10)
            results['personnel'] = response.status_code in [200, 401]
            logger.info(f"人员管理API测试: {'✓' if results['personnel'] else '✗'}")
        except Exception as e:
            results['personnel'] = False
            logger.error(f"人员管理API测试失败: {e}")
        
        # 测试智能查询API
        try:
            query_data = {
                "query": "查询所有居民",
                "category": "resident"
            }
            response = self.session.post(f"{self.base_urls['backend']}/smart-query", 
                                       json=query_data, timeout=10)
            results['smart_query'] = response.status_code in [200, 401]
            logger.info(f"智能查询API测试: {'✓' if results['smart_query'] else '✗'}")
        except Exception as e:
            results['smart_query'] = False
            logger.error(f"智能查询API测试失败: {e}")
        
        return results
    
    def test_agent_apis(self) -> Dict[str, bool]:
        """测试智能Agent API功能"""
        logger.info("测试智能Agent API功能...")
        results = {}
        
        # 测试聊天API
        try:
            chat_data = {
                "query": "你好，请介绍一下智政云枢平台",
                "user_id": "test_user"
            }
            response = self.session.post(f"{self.base_urls['agent']}/chat", 
                                       json=chat_data, timeout=30)
            results['chat'] = response.status_code == 200
            logger.info(f"聊天API测试: {'✓' if results['chat'] else '✗'}")
        except Exception as e:
            results['chat'] = False
            logger.error(f"聊天API测试失败: {e}")
        
        # 测试文档生成API
        try:
            doc_data = {
                "content": "测试文档内容",
                "title": "测试文档",
                "format": "pdf"
            }
            response = self.session.post(f"{self.base_urls['agent']}/document/generate", 
                                       json=doc_data, timeout=30)
            results['document_generation'] = response.status_code == 200
            logger.info(f"文档生成API测试: {'✓' if results['document_generation'] else '✗'}")
        except Exception as e:
            results['document_generation'] = False
            logger.error(f"文档生成API测试失败: {e}")
        
        # 测试健康检查API
        try:
            response = self.session.get(f"{self.base_urls['agent']}/health", timeout=5)
            results['health'] = response.status_code == 200
            logger.info(f"Agent健康检查API测试: {'✓' if results['health'] else '✗'}")
        except Exception as e:
            results['health'] = False
            logger.error(f"Agent健康检查API测试失败: {e}")
        
        return results
    
    def test_database_connection(self) -> bool:
        """测试数据库连接"""
        logger.info("测试数据库连接...")
        try:
            # 通过后端API测试数据库连接
            response = self.session.get(f"{self.base_urls['backend']}/health", timeout=10)
            if response.status_code == 200:
                health_data = response.json()
                db_status = health_data.get('database', {}).get('status', 'DOWN')
                result = db_status == 'UP'
                logger.info(f"数据库连接测试: {'✓' if result else '✗'}")
                return result
            else:
                logger.error("无法获取健康检查信息")
                return False
        except Exception as e:
            logger.error(f"数据库连接测试失败: {e}")
            return False
    
    def test_redis_connection(self) -> bool:
        """测试Redis连接"""
        logger.info("测试Redis连接...")
        try:
            # 通过后端API测试Redis连接
            response = self.session.get(f"{self.base_urls['backend']}/health", timeout=10)
            if response.status_code == 200:
                health_data = response.json()
                redis_status = health_data.get('redis', {}).get('status', 'DOWN')
                result = redis_status == 'UP'
                logger.info(f"Redis连接测试: {'✓' if result else '✗'}")
                return result
            else:
                logger.error("无法获取健康检查信息")
                return False
        except Exception as e:
            logger.error(f"Redis连接测试失败: {e}")
            return False
    
    def test_frontend_components(self) -> Dict[str, bool]:
        """测试前端组件加载"""
        logger.info("测试前端组件加载...")
        results = {}
        
        try:
            response = self.session.get(f"{self.base_urls['frontend']}", timeout=10)
            if response.status_code == 200:
                content = response.text
                
                # 检查关键组件是否存在
                results['vue_app'] = 'vue' in content.lower() or 'app' in content.lower()
                results['html_structure'] = '<html' in content.lower() and '</html>' in content.lower()
                results['css_loaded'] = 'style' in content.lower() or 'css' in content.lower()
                results['js_loaded'] = 'script' in content.lower() or 'javascript' in content.lower()
                
                logger.info(f"Vue应用加载: {'✓' if results['vue_app'] else '✗'}")
                logger.info(f"HTML结构: {'✓' if results['html_structure'] else '✗'}")
                logger.info(f"CSS加载: {'✓' if results['css_loaded'] else '✗'}")
                logger.info(f"JS加载: {'✓' if results['js_loaded'] else '✗'}")
            else:
                results = {key: False for key in ['vue_app', 'html_structure', 'css_loaded', 'js_loaded']}
                logger.error(f"前端服务响应异常: {response.status_code}")
        except Exception as e:
            results = {key: False for key in ['vue_app', 'html_structure', 'css_loaded', 'js_loaded']}
            logger.error(f"前端组件测试失败: {e}")
        
        return results
    
    def run_all_tests(self) -> Dict[str, Any]:
        """运行所有测试"""
        logger.info("开始系统集成测试...")
        logger.info("=" * 50)
        
        all_results = {}
        
        # 等待服务启动
        logger.info("等待服务启动...")
        time.sleep(10)
        
        # 测试服务健康状态
        all_results['service_health'] = self.test_service_health()
        
        # 测试数据库连接
        all_results['database'] = self.test_database_connection()
        
        # 测试Redis连接
        all_results['redis'] = self.test_redis_connection()
        
        # 测试后端API
        all_results['backend_apis'] = self.test_backend_apis()
        
        # 测试智能Agent API
        all_results['agent_apis'] = self.test_agent_apis()
        
        # 测试前端组件
        all_results['frontend_components'] = self.test_frontend_components()
        
        return all_results
    
    def generate_report(self, results: Dict[str, Any]) -> str:
        """生成测试报告"""
        report = []
        report.append("=" * 60)
        report.append("智政云枢平台 - 系统集成测试报告")
        report.append("=" * 60)
        report.append(f"测试时间: {time.strftime('%Y-%m-%d %H:%M:%S')}")
        report.append("")
        
        # 服务健康状态
        report.append("1. 服务健康状态:")
        service_health = results.get('service_health', {})
        for service, status in service_health.items():
            report.append(f"   {service}: {'✓ 正常' if status else '✗ 异常'}")
        report.append("")
        
        # 数据库和Redis
        report.append("2. 数据存储:")
        report.append(f"   数据库: {'✓ 正常' if results.get('database', False) else '✗ 异常'}")
        report.append(f"   Redis: {'✓ 正常' if results.get('redis', False) else '✗ 异常'}")
        report.append("")
        
        # 后端API
        report.append("3. 后端API功能:")
        backend_apis = results.get('backend_apis', {})
        for api, status in backend_apis.items():
            report.append(f"   {api}: {'✓ 正常' if status else '✗ 异常'}")
        report.append("")
        
        # 智能Agent API
        report.append("4. 智能Agent功能:")
        agent_apis = results.get('agent_apis', {})
        for api, status in agent_apis.items():
            report.append(f"   {api}: {'✓ 正常' if status else '✗ 异常'}")
        report.append("")
        
        # 前端组件
        report.append("5. 前端组件:")
        frontend_components = results.get('frontend_components', {})
        for component, status in frontend_components.items():
            report.append(f"   {component}: {'✓ 正常' if status else '✗ 异常'}")
        report.append("")
        
        # 总体评估
        all_tests = []
        all_tests.extend(service_health.values())
        all_tests.extend([results.get('database', False), results.get('redis', False)])
        all_tests.extend(backend_apis.values())
        all_tests.extend(agent_apis.values())
        all_tests.extend(frontend_components.values())
        
        success_rate = sum(all_tests) / len(all_tests) * 100 if all_tests else 0
        
        report.append("6. 总体评估:")
        report.append(f"   测试通过率: {success_rate:.1f}%")
        report.append(f"   系统状态: {'✓ 正常' if success_rate >= 80 else '✗ 需要检查'}")
        report.append("")
        
        if success_rate < 80:
            report.append("7. 建议:")
            report.append("   - 检查服务是否正常启动")
            report.append("   - 检查数据库和Redis连接")
            report.append("   - 查看服务日志排查问题")
            report.append("   - 确认端口是否被占用")
        
        report.append("=" * 60)
        
        return "\n".join(report)

def main():
    """主函数"""
    tester = IntegrationTester()
    
    try:
        # 运行所有测试
        results = tester.run_all_tests()
        
        # 生成报告
        report = tester.generate_report(results)
        
        # 输出报告
        print(report)
        
        # 保存报告到文件
        with open('integration_test_report.txt', 'w', encoding='utf-8') as f:
            f.write(report)
        
        logger.info("测试报告已保存到 integration_test_report.txt")
        
        # 根据测试结果设置退出码
        all_tests = []
        all_tests.extend(results.get('service_health', {}).values())
        all_tests.extend([results.get('database', False), results.get('redis', False)])
        all_tests.extend(results.get('backend_apis', {}).values())
        all_tests.extend(results.get('agent_apis', {}).values())
        all_tests.extend(results.get('frontend_components', {}).values())
        
        success_rate = sum(all_tests) / len(all_tests) * 100 if all_tests else 0
        
        if success_rate >= 80:
            logger.info("系统集成测试通过！")
            sys.exit(0)
        else:
            logger.error("系统集成测试失败！")
            sys.exit(1)
            
    except KeyboardInterrupt:
        logger.info("测试被用户中断")
        sys.exit(1)
    except Exception as e:
        logger.error(f"测试过程中发生错误: {e}")
        sys.exit(1)

if __name__ == "__main__":
    main()










