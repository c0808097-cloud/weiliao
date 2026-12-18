# 微聊（Android）

这是一个可安装的 Android 聊天界面原型，采用原生 Java + Android SDK。

## 当前功能
- 微信风格的消息列表、通讯录、发现、我四个主页面
- 可进入单聊界面并本地输入、显示消息
- 无需注册即可体验界面

## 重要说明
当前版本是本地演示原型，消息只保存在当前运行界面内，尚未接入服务器，因此不能与其他手机真实互发消息。要实现跨设备聊天，需要继续部署账号、好友关系、消息存储和推送服务。

## 构建
GitHub Actions 会在推送代码后自动构建 Debug APK。完成后到 Actions → Android APK Build → Artifacts 下载 weiliao-debug-apk。
