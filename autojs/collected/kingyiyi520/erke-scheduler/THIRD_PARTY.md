# 第三方依赖与来源

本包未重新分发模型、推理二进制或 Android SDK 二进制，安装和下载的组件保留其上游许可证。

- Playwright / playwright-core 1.58.2：Apache-2.0，https://github.com/microsoft/playwright
- pngjs 7.0.0：MIT，https://github.com/pngjs/pngjs
- llama.cpp b12038 Windows CUDA 12.4：https://github.com/ggml-org/llama.cpp
- Qwen3-VL-4B：https://github.com/QwenLM/Qwen3-VL
- 官方 GGUF 权重：https://huggingface.co/Qwen/Qwen3-VL-4B-Instruct-GGUF
- Android Platform-Tools：https://developer.android.com/tools/releases/platform-tools

模型与运行库的固定下载地址、大小及 SHA256 保留在 scripts/deploy-local.mjs。

相关验证码方案调研过 cycyup/crack_geetest、xiaoheimaoo/GeetestCrack 和 xilib/OmniCaptcha-AI；本包没有将这些仓库的商业接口或成功率宣传当作已经验证的效果。
