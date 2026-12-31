# AI 作业批改（Android）

中文 Android 应用，支持选择多张图片或 PDF，使用设备端中文 OCR 提取文字，再调用智谱 `glm-4-flash` 生成逐题判分或整卷点评。API Key 由用户在应用中临时输入，不写入源码或持久化存储；作业识别文本会通过 HTTPS 发送给智谱 API。

## 构建 APK

需要 JDK 17、Android SDK（API 35）及 Gradle 8.9 或兼容版本：

```bash
gradle assembleDebug
```

APK 输出路径：`app/build/outputs/apk/debug/app-debug.apk`。首次构建需要联网下载 Android Gradle Plugin 和中文 OCR 依赖。

## 使用

安装 APK，选择图片或 PDF，填写自己的智谱 API Key，选批改模式并开始。标准答案和科目说明均可选填。中文 OCR 模型首次运行时可能需要联网下载。
