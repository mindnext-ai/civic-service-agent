#!/usr/bin/env python3
"""
新系统功能测试脚本
测试基于新数据库结构的系统功能
"""

import asyncio
import httpx
import json
import sys
from typing import Dict, Any, List
import logging

# 配置日志
logging.basicConfig(level=logging.INFO)
logger = logging.getLogger(__name__)

class SystemTester:
    """系统测试类"""
    
    def __init__(self, backend_url: str = "http://localhost:8080", agent_url: str = "http://localhost:8000"):
        self.backend_url = backend_url
        self.agent_url = agent_url
        self.test_results = []
    
    async def test_backend_apis(self):
        """测试后端API"""
        logger.info("开始测试后端API...")
        
        async with httpx.AsyncClient() as client:
            # 测试系统用户API
            await self._test_sys_user_api(client)
            
            # 测试系统部门API
            await self._test_sys_department_api(client)
            
            # 测试村庄信息API
            await self._test_village_info_api(client)
            
            # 测试农户信息API
            await self._test_farmer_info_api(client)
            
            # 测试居民信息API
            await self._test_resident_info_api(client)
            
            # 测试文件信息API
            await self._test_file_info_api(client)
            
            # 测试统计数据API
            await self._test_statistics_data_api(client)
    
    async def test_agent_apis(self):
        """测试智能Agent API"""
        logger.info("开始测试智能Agent API...")
        
        async with httpx.AsyncClient() as client:
            # 测试文本对话
            await self._test_text_chat(client)
            
            # 测试语音对话
            await self._test_voice_chat(client)
            
            # 测试建议问题
            await self._test_suggestions(client)
            
            # 测试系统状态
            await self._test_system_status(client)
    
    async def _test_sys_user_api(self, client: httpx.AsyncClient):
        """测试系统用户API"""
        try:
            # 测试获取用户列表
            response = await client.get(f"{self.backend_url}/users")
            if response.status_code == 200:
                self._log_success("系统用户API - 获取用户列表")
            else:
                self._log_error("系统用户API - 获取用户列表", response.status_code)
            
            # 测试获取用户统计概览
            response = await client.get(f"{self.backend_url}/users/statistics/overview")
            if response.status_code == 200:
                self._log_success("系统用户API - 获取统计概览")
            else:
                self._log_error("系统用户API - 获取统计概览", response.status_code)
                
        except Exception as e:
            self._log_error("系统用户API", str(e))
    
    async def _test_sys_department_api(self, client: httpx.AsyncClient):
        """测试系统部门API"""
        try:
            # 测试获取部门列表
            response = await client.get(f"{self.backend_url}/departments")
            if response.status_code == 200:
                self._log_success("系统部门API - 获取部门列表")
            else:
                self._log_error("系统部门API - 获取部门列表", response.status_code)
            
            # 测试获取部门统计概览
            response = await client.get(f"{self.backend_url}/departments/statistics/overview")
            if response.status_code == 200:
                self._log_success("系统部门API - 获取统计概览")
            else:
                self._log_error("系统部门API - 获取统计概览", response.status_code)
                
        except Exception as e:
            self._log_error("系统部门API", str(e))
    
    async def _test_village_info_api(self, client: httpx.AsyncClient):
        """测试村庄信息API"""
        try:
            # 测试获取村庄列表
            response = await client.get(f"{self.backend_url}/villages")
            if response.status_code == 200:
                self._log_success("村庄信息API - 获取村庄列表")
            else:
                self._log_error("村庄信息API - 获取村庄列表", response.status_code)
            
            # 测试获取村庄统计概览
            response = await client.get(f"{self.backend_url}/villages/statistics/overview")
            if response.status_code == 200:
                self._log_success("村庄信息API - 获取统计概览")
            else:
                self._log_error("村庄信息API - 获取统计概览", response.status_code)
                
        except Exception as e:
            self._log_error("村庄信息API", str(e))
    
    async def _test_farmer_info_api(self, client: httpx.AsyncClient):
        """测试农户信息API"""
        try:
            # 测试获取农户列表
            response = await client.get(f"{self.backend_url}/farmers")
            if response.status_code == 200:
                self._log_success("农户信息API - 获取农户列表")
            else:
                self._log_error("农户信息API - 获取农户列表", response.status_code)
            
            # 测试获取农户统计概览
            response = await client.get(f"{self.backend_url}/farmers/statistics/overview")
            if response.status_code == 200:
                self._log_success("农户信息API - 获取统计概览")
            else:
                self._log_error("农户信息API - 获取统计概览", response.status_code)
                
        except Exception as e:
            self._log_error("农户信息API", str(e))
    
    async def _test_resident_info_api(self, client: httpx.AsyncClient):
        """测试居民信息API"""
        try:
            # 测试获取居民列表
            response = await client.get(f"{self.backend_url}/residents")
            if response.status_code == 200:
                self._log_success("居民信息API - 获取居民列表")
            else:
                self._log_error("居民信息API - 获取居民列表", response.status_code)
            
            # 测试获取居民统计概览
            response = await client.get(f"{self.backend_url}/residents/statistics/overview")
            if response.status_code == 200:
                self._log_success("居民信息API - 获取统计概览")
            else:
                self._log_error("居民信息API - 获取统计概览", response.status_code)
                
        except Exception as e:
            self._log_error("居民信息API", str(e))
    
    async def _test_file_info_api(self, client: httpx.AsyncClient):
        """测试文件信息API"""
        try:
            # 测试获取文件列表
            response = await client.get(f"{self.backend_url}/files")
            if response.status_code == 200:
                self._log_success("文件信息API - 获取文件列表")
            else:
                self._log_error("文件信息API - 获取文件列表", response.status_code)
            
            # 测试获取文件统计概览
            response = await client.get(f"{self.backend_url}/files/statistics/overview")
            if response.status_code == 200:
                self._log_success("文件信息API - 获取统计概览")
            else:
                self._log_error("文件信息API - 获取统计概览", response.status_code)
                
        except Exception as e:
            self._log_error("文件信息API", str(e))
    
    async def _test_statistics_data_api(self, client: httpx.AsyncClient):
        """测试统计数据API"""
        try:
            # 测试获取统计数据列表
            response = await client.get(f"{self.backend_url}/statistics")
            if response.status_code == 200:
                self._log_success("统计数据API - 获取统计数据列表")
            else:
                self._log_error("统计数据API - 获取统计数据列表", response.status_code)
            
            # 测试获取统计数据概览
            response = await client.get(f"{self.backend_url}/statistics/statistics/overview")
            if response.status_code == 200:
                self._log_success("统计数据API - 获取统计概览")
            else:
                self._log_error("统计数据API - 获取统计概览", response.status_code)
                
        except Exception as e:
            self._log_error("统计数据API", str(e))
    
    async def _test_text_chat(self, client: httpx.AsyncClient):
        """测试文本对话"""
        try:
            test_queries = [
                "查询一村的基本信息",
                "统计各村庄的人口数据",
                "查询张三的农户信息",
                "查看便民服务中心的部门信息",
                "生成本月党建工作报告"
            ]
            
            for query in test_queries:
                response = await client.post(
                    f"{self.agent_url}/chat/",
                    json={
                        "query": query,
                        "user_id": "test_user",
                        "context": {}
                    }
                )
                if response.status_code == 200:
                    self._log_success(f"智能Agent - 文本对话: {query}")
                else:
                    self._log_error(f"智能Agent - 文本对话: {query}", response.status_code)
                    
        except Exception as e:
            self._log_error("智能Agent - 文本对话", str(e))
    
    async def _test_voice_chat(self, client: httpx.AsyncClient):
        """测试语音对话"""
        try:
            # 这里应该使用真实的音频数据，暂时跳过
            self._log_skip("智能Agent - 语音对话", "需要真实音频数据")
            
        except Exception as e:
            self._log_error("智能Agent - 语音对话", str(e))
    
    async def _test_suggestions(self, client: httpx.AsyncClient):
        """测试建议问题"""
        try:
            response = await client.get(f"{self.agent_url}/chat/suggestions")
            if response.status_code == 200:
                self._log_success("智能Agent - 获取建议问题")
            else:
                self._log_error("智能Agent - 获取建议问题", response.status_code)
                
        except Exception as e:
            self._log_error("智能Agent - 获取建议问题", str(e))
    
    async def _test_system_status(self, client: httpx.AsyncClient):
        """测试系统状态"""
        try:
            response = await client.get(f"{self.agent_url}/chat/status")
            if response.status_code == 200:
                self._log_success("智能Agent - 获取系统状态")
            else:
                self._log_error("智能Agent - 获取系统状态", response.status_code)
                
        except Exception as e:
            self._log_error("智能Agent - 获取系统状态", str(e))
    
    def _log_success(self, test_name: str):
        """记录成功测试"""
        result = {"test": test_name, "status": "SUCCESS", "message": "测试通过"}
        self.test_results.append(result)
        logger.info(f"✅ {test_name}")
    
    def _log_error(self, test_name: str, error: str):
        """记录失败测试"""
        result = {"test": test_name, "status": "ERROR", "message": str(error)}
        self.test_results.append(result)
        logger.error(f"❌ {test_name}: {error}")
    
    def _log_skip(self, test_name: str, reason: str):
        """记录跳过测试"""
        result = {"test": test_name, "status": "SKIP", "message": reason}
        self.test_results.append(result)
        logger.warning(f"⏭️ {test_name}: {reason}")
    
    def print_summary(self):
        """打印测试总结"""
        total_tests = len(self.test_results)
        success_tests = len([r for r in self.test_results if r["status"] == "SUCCESS"])
        error_tests = len([r for r in self.test_results if r["status"] == "ERROR"])
        skip_tests = len([r for r in self.test_results if r["status"] == "SKIP"])
        
        print("\n" + "="*60)
        print("测试总结")
        print("="*60)
        print(f"总测试数: {total_tests}")
        print(f"成功: {success_tests}")
        print(f"失败: {error_tests}")
        print(f"跳过: {skip_tests}")
        print(f"成功率: {success_tests/total_tests*100:.1f}%")
        
        if error_tests > 0:
            print("\n失败的测试:")
            for result in self.test_results:
                if result["status"] == "ERROR":
                    print(f"  - {result['test']}: {result['message']}")
        
        print("="*60)
        
        # 保存测试结果到文件
        with open("test_results.json", "w", encoding="utf-8") as f:
            json.dump(self.test_results, f, ensure_ascii=False, indent=2)
        print("测试结果已保存到 test_results.json")

async def main():
    """主函数"""
    print("智政云枢系统功能测试")
    print("="*60)
    
    tester = SystemTester()
    
    try:
        # 测试后端API
        await tester.test_backend_apis()
        
        # 测试智能Agent API
        await tester.test_agent_apis()
        
    except Exception as e:
        logger.error(f"测试过程中发生错误: {e}")
    
    # 打印测试总结
    tester.print_summary()

if __name__ == "__main__":
    asyncio.run(main())


