"""
语音服务模块
提供语音识别和语音合成功能
"""

import asyncio
import logging
import io
import base64
from typing import Dict, Any, Optional, BinaryIO
import speech_recognition as sr
import pyttsx3
import pydub
from pydub import AudioSegment
import numpy as np
import librosa
import soundfile as sf
from transformers import pipeline
import torch

logger = logging.getLogger(__name__)

class VoiceService:
    """语音服务类"""
    
    def __init__(self):
        self.recognizer = sr.Recognizer()
        self.microphone = sr.Microphone()
        self.tts_engine = None
        self.whisper_pipeline = None
        self._initialize_services()
    
    def _initialize_services(self):
        """初始化语音服务"""
        try:
            # 初始化语音识别
            self.recognizer.energy_threshold = 300
            self.recognizer.dynamic_energy_threshold = True
            self.recognizer.pause_threshold = 0.8
            
            # 初始化语音合成
            self.tts_engine = pyttsx3.init()
            self._configure_tts_engine()
            
            # 初始化Whisper模型（如果可用）
            try:
                self.whisper_pipeline = pipeline(
                    "automatic-speech-recognition",
                    model="openai/whisper-base",
                    device=0 if torch.cuda.is_available() else -1
                )
            except Exception as e:
                logger.warning(f"Whisper模型初始化失败，将使用备用方案: {e}")
                self.whisper_pipeline = None
            
            logger.info("语音服务初始化完成")
            
        except Exception as e:
            logger.error(f"语音服务初始化失败: {e}")
            raise
    
    def _configure_tts_engine(self):
        """配置语音合成引擎"""
        try:
            # 设置语音参数
            voices = self.tts_engine.getProperty('voices')
            if voices:
                # 选择中文语音（如果可用）
                for voice in voices:
                    if 'chinese' in voice.name.lower() or 'zh' in voice.id.lower():
                        self.tts_engine.setProperty('voice', voice.id)
                        break
            
            # 设置语速和音量
            self.tts_engine.setProperty('rate', 150)  # 语速
            self.tts_engine.setProperty('volume', 0.8)  # 音量
            
        except Exception as e:
            logger.warning(f"TTS引擎配置失败: {e}")
    
    async def speech_to_text(self, audio_data: bytes, language: str = "zh-CN") -> Dict[str, Any]:
        """
        语音转文字
        
        Args:
            audio_data: 音频数据
            language: 语言代码
            
        Returns:
            识别结果字典
        """
        try:
            # 预处理音频数据
            processed_audio = await self._preprocess_audio(audio_data)
            
            # 使用Whisper模型（如果可用）
            if self.whisper_pipeline:
                text = await self._recognize_with_whisper(processed_audio, language)
                confidence = 0.9  # Whisper通常有较高的准确率
            else:
                # 使用Google语音识别
                text, confidence = await self._recognize_with_google(processed_audio, language)
            
            return {
                "text": text,
                "confidence": confidence,
                "language": language,
                "success": True
            }
            
        except Exception as e:
            logger.error(f"语音识别失败: {e}")
            return {
                "text": "",
                "confidence": 0.0,
                "language": language,
                "success": False,
                "error": str(e)
            }
    
    async def text_to_speech(self, text: str, voice: str = "default") -> bytes:
        """
        文字转语音
        
        Args:
            text: 要转换的文字
            voice: 语音类型
            
        Returns:
            音频数据
        """
        try:
            # 使用pyttsx3进行语音合成
            audio_data = await self._synthesize_with_pyttsx3(text, voice)
            
            return audio_data
            
        except Exception as e:
            logger.error(f"语音合成失败: {e}")
            raise
    
    async def _preprocess_audio(self, audio_data: bytes) -> bytes:
        """预处理音频数据"""
        try:
            # 将字节数据转换为AudioSegment
            audio = AudioSegment.from_file(io.BytesIO(audio_data))
            
            # 转换为单声道
            if audio.channels > 1:
                audio = audio.set_channels(1)
            
            # 设置采样率为16kHz（语音识别推荐）
            audio = audio.set_frame_rate(16000)
            
            # 转换为WAV格式
            wav_data = io.BytesIO()
            audio.export(wav_data, format="wav")
            
            return wav_data.getvalue()
            
        except Exception as e:
            logger.error(f"音频预处理失败: {e}")
            return audio_data
    
    async def _recognize_with_whisper(self, audio_data: bytes, language: str) -> str:
        """使用Whisper进行语音识别"""
        try:
            # 将音频数据转换为numpy数组
            audio_array, sample_rate = librosa.load(io.BytesIO(audio_data), sr=16000)
            
            # 使用Whisper进行识别
            result = self.whisper_pipeline(audio_array)
            
            return result["text"]
            
        except Exception as e:
            logger.error(f"Whisper识别失败: {e}")
            raise
    
    async def _recognize_with_google(self, audio_data: bytes, language: str) -> tuple:
        """使用Google语音识别"""
        try:
            # 创建AudioData对象
            audio = sr.AudioData(audio_data, 16000, 2)
            
            # 使用Google语音识别
            text = self.recognizer.recognize_google(audio, language=language)
            
            # 估算置信度（Google API不直接提供置信度）
            confidence = 0.8
            
            return text, confidence
            
        except sr.UnknownValueError:
            logger.warning("无法识别语音")
            return "", 0.0
        except sr.RequestError as e:
            logger.error(f"Google语音识别服务错误: {e}")
            raise
        except Exception as e:
            logger.error(f"Google语音识别失败: {e}")
            raise
    
    async def _synthesize_with_pyttsx3(self, text: str, voice: str) -> bytes:
        """使用pyttsx3进行语音合成"""
        try:
            # 创建临时文件
            import tempfile
            import os
            
            with tempfile.NamedTemporaryFile(suffix=".wav", delete=False) as temp_file:
                temp_path = temp_file.name
            
            # 设置语音参数
            if voice != "default":
                self._set_voice_parameters(voice)
            
            # 保存语音到临时文件
            self.tts_engine.save_to_file(text, temp_path)
            self.tts_engine.runAndWait()
            
            # 读取音频数据
            with open(temp_path, "rb") as f:
                audio_data = f.read()
            
            # 清理临时文件
            os.unlink(temp_path)
            
            return audio_data
            
        except Exception as e:
            logger.error(f"pyttsx3语音合成失败: {e}")
            raise
    
    def _set_voice_parameters(self, voice: str):
        """设置语音参数"""
        try:
            voices = self.tts_engine.getProperty('voices')
            if voices:
                # 根据语音类型选择不同的声音
                voice_map = {
                    "male": 0,  # 男性声音
                    "female": 1,  # 女性声音
                    "child": 2   # 儿童声音
                }
                
                if voice in voice_map and voice_map[voice] < len(voices):
                    self.tts_engine.setProperty('voice', voices[voice_map[voice]].id)
                
                # 调整语速和音调
                if voice == "child":
                    self.tts_engine.setProperty('rate', 120)  # 较慢的语速
                elif voice == "male":
                    self.tts_engine.setProperty('rate', 140)  # 中等语速
                else:
                    self.tts_engine.setProperty('rate', 160)  # 较快的语速
                    
        except Exception as e:
            logger.warning(f"设置语音参数失败: {e}")
    
    async def get_supported_languages(self) -> Dict[str, str]:
        """获取支持的语言列表"""
        return {
            "zh-CN": "中文（简体）",
            "zh-TW": "中文（繁体）",
            "en-US": "英语（美国）",
            "ja-JP": "日语",
            "ko-KR": "韩语"
        }
    
    async def get_supported_voices(self) -> Dict[str, str]:
        """获取支持的语音类型"""
        return {
            "default": "默认语音",
            "male": "男性语音",
            "female": "女性语音",
            "child": "儿童语音"
        }
    
    async def analyze_audio_quality(self, audio_data: bytes) -> Dict[str, Any]:
        """分析音频质量"""
        try:
            # 加载音频
            audio_array, sample_rate = librosa.load(io.BytesIO(audio_data), sr=None)
            
            # 计算音频特征
            duration = len(audio_array) / sample_rate
            rms_energy = np.sqrt(np.mean(audio_array**2))
            zero_crossing_rate = np.mean(librosa.feature.zero_crossing_rate(audio_array))
            
            # 计算信噪比（简化版）
            signal_power = np.mean(audio_array**2)
            noise_power = np.var(audio_array - np.mean(audio_array))
            snr = 10 * np.log10(signal_power / (noise_power + 1e-10))
            
            # 评估音频质量
            quality_score = min(100, max(0, 
                (rms_energy * 50) +  # 音量因子
                (min(snr, 20) * 2) +  # 信噪比因子
                (min(duration, 10) * 2)  # 时长因子
            ))
            
            return {
                "duration": duration,
                "sample_rate": sample_rate,
                "rms_energy": float(rms_energy),
                "zero_crossing_rate": float(zero_crossing_rate),
                "snr": float(snr),
                "quality_score": quality_score,
                "quality_level": self._get_quality_level(quality_score)
            }
            
        except Exception as e:
            logger.error(f"音频质量分析失败: {e}")
            return {
                "duration": 0,
                "sample_rate": 0,
                "rms_energy": 0,
                "zero_crossing_rate": 0,
                "snr": 0,
                "quality_score": 0,
                "quality_level": "poor"
            }
    
    def _get_quality_level(self, score: float) -> str:
        """获取音频质量等级"""
        if score >= 80:
            return "excellent"
        elif score >= 60:
            return "good"
        elif score >= 40:
            return "fair"
        else:
            return "poor"
    
    async def convert_audio_format(self, audio_data: bytes, target_format: str = "wav") -> bytes:
        """转换音频格式"""
        try:
            # 加载音频
            audio = AudioSegment.from_file(io.BytesIO(audio_data))
            
            # 转换为目标格式
            output = io.BytesIO()
            audio.export(output, format=target_format)
            
            return output.getvalue()
            
        except Exception as e:
            logger.error(f"音频格式转换失败: {e}")
            raise
    
    async def enhance_audio(self, audio_data: bytes) -> bytes:
        """音频增强"""
        try:
            # 加载音频
            audio = AudioSegment.from_file(io.BytesIO(audio_data))
            
            # 降噪
            audio = audio.filter_silence(min_silence_len=100, silence_thresh=-40)
            
            # 标准化音量
            audio = audio.normalize()
            
            # 去除静音段
            audio = audio.strip_silence()
            
            # 导出增强后的音频
            output = io.BytesIO()
            audio.export(output, format="wav")
            
            return output.getvalue()
            
        except Exception as e:
            logger.error(f"音频增强失败: {e}")
            return audio_data
