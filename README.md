# CustomComposeWidget

一个用于沉淀 Compose Multiplatform Widget、动效和通用 UI 组件的 KMP 工程。当前示例复刻了 iOS App Store 故事卡片的容器变形效果：

- 列表卡片点击后从原始位置、尺寸和圆角展开到全屏
- 封面、标题和开发者信息在展开过程中保持视觉连续
- 详情内容延迟淡入，背景列表同步缩小和变暗
- 点击右上角关闭时按原路径回到原卡片
- Android、iOS、Desktop 共用同一份 `commonMain` UI 与动画代码

## 工程结构

```text
composeApp/src/commonMain/
├── App.kt
├── components/
│   ├── ExpandingCardHost.kt   # 可复用的容器变形宿主
│   └── StoryArtwork.kt        # 跨平台 Canvas 封面
├── demo/
│   └── AppStoreTransitionDemo.kt
└── theme/
    └── WidgetLabTheme.kt
```

## 运行

```bash
# Android
./gradlew :composeApp:installDebug

# Desktop（适合快速调动画）
./gradlew :composeApp:run

# 已签名 Android Release（启用 R8 与资源压缩）
./gradlew :composeApp:assembleRelease
```

Release 签名配置保存在被 Git 忽略的 `keystore.properties`，密钥保存在被 Git 忽略的
`keystore/` 目录。发布前请单独安全备份二者；丢失密钥后将无法为同一应用签署覆盖升级包。

Release APK 位于 `composeApp/build/outputs/apk/release/composeApp-release.apk`，R8 mapping
位于 `composeApp/build/outputs/mapping/release/mapping.txt`。

iOS 使用 `iosApp` 壳工程。首次运行前在 Xcode 中选择开发团队；Kotlin framework 由 Gradle 构建并嵌入。

## 复用容器动画

`ExpandingCardHost` 是通用 organism，调用方分别提供折叠态和展开态内容。折叠内容必须把 `boundsModifier` 挂到要展开的卡片根节点，宿主会记录精确坐标，并提供 `open`/`close` 回调。
