# PackageReplacedBroadcastDemo

这是一个用于验证 Android 系统中 `android.intent.action.MY_PACKAGE_REPLACED` 广播是否被正确触发的演示应用。该广播在应用更新时由系统发送，本应用通过静态方式注册广播接收器，并提供完整的测试流程。

## 广播介绍
- MY_PACKAGE_REPLACED是一个系统广播（Intent Action），当​​应用程序的自身包（APK）被替换（即更新）时​​，由操作系统发送给这个应用程序本身。
- 定义常量： android.intent.action.MY_PACKAGE_REPLACED
- 主要用途：​​让应用程序在自身升级后，执行一些必要的初始化或清理工作。​
- 特点：
  - 仅对自身有效​​： 这是这个广播最核心的特点。一个应用​​只能接收到自己包名对应的 MY_PACKAGE_REPLACED广播​​，无法接收到其他应用更新的广播。这保证了广播的私密性和安全性。
  - ​​在应用更新后立即发送​​： 当用户从应用商店（如 Google Play）或通过 ADB 安装新版本 APK 完成替换后，系统会立即发送此广播。
  - 无需应用在运行​​： 即使应用在更新时处于完全关闭的状态，系统也会发送此广播，并唤醒应用的广播接收器。这确保了升级后的初始化逻辑总能被执行。

## 主要代码文件
app/src/main/AndroidManifest.xml
app/build.gradle.kts
app/src/main/java/com/example/my_package_replaced_demo/MainActivity.kt
app/src/main/java/com/example/my_package_replaced_demo/MyPackageReplacedReceiver.kt

## 测试方式
安装后打开这个apk，会提示没有收到广播，覆盖安装后再次打开，就会提示收到广播。
