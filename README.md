# Soul Companion - Native Android App

原生 Kotlin + Jetpack Compose + Hilt + Room + WorkManager 实现的 AI 陪伴应用。

## 技术栈

| 组件 | 技术 |
|------|------|
| 语言 | Kotlin 1.9.22 |
| UI | Jetpack Compose Material3 |
| 架构 | MVVM + Clean Architecture (Data/Domain/Presentation) |
| 依赖注入 | Hilt |
| 本地存储 | Room (Memory) + DataStore (Config) |
| 网络 | Retrofit + OkHttp + Moshi |
| 后台任务 | WorkManager + Foreground Service |
| 图片加载 | Coil |
| 协程 | Kotlinx Coroutines + Flow |
| 序列化 | Kotlinx Serialization |

## 项目结构

```
soul-companion-android/
├── app/
│   ├── src/main/
│   │   ├── java/com/yongqiang/soulcompanion/
│   │   │   ├── data/           # 数据层
│   │   │   │   ├── local/      # Room + DataStore
│   │   │   │   ├── remote/     # Retrofit API
│   │   │   │   └── repository/ # Repository 实现
│   │   │   ├── domain/         # 领域层
│   │   │   │   ├── model/      # 实体模型
│   │   │   │   ├── usecase/    # 用例
│   │   │   │   └── util/       # 工具类
│   │   │   ├── presentation/   # 表现层
│   │   │   │   ├── ui/         # Compose 界面
│   │   │   │   ├── navigation/ # Navigation
│   │   │   │   └── theme/      # Material3 主题
│   │   │   ├── service/        # 服务
│   │   │   ├── di/             # Hilt 模块
│   │   │   └── util/           # 扩展函数
│   │   └── res/                # 资源文件
│   └── build.gradle.kts
├── gradle/libs.versions.toml   # 版本管理
├── settings.gradle.kts
└── build.gradle.kts
```

## 核心模块对应

| Python 模块 | Android 实现 |
|-------------|--------------|
| `Memory` | Room `MemoryEntity` + `MemoryDao` + `MemoryRepository` |
| `Role` | `RoleProfile` 模型 + DataStore 配置 + `GetRoleProfileUseCase` |
| `Humanizer` | `Humanizer` object (打字延迟、填充词、表情、分块) |
| `Waker` | `WakeWorker` (WorkManager) + `ScheduleWakeUseCase` |
| `Brain` | `ThinkUseCase` (策略路由：QA/任务/共情/续聊/闲聊) |
| `SoulTransport` | `TransportRepository` (Retrofit + 流式 + 重试) |
| UI | Compose `MainScreen` + `SettingsScreen` + `MainViewModel` |
| 后台常驻 | `CompanionForegroundService` + `BootReceiver` |

## 构建运行

### 前置要求
- Android Studio Hedgehog (2023.1.1) 或更高
- JDK 17
- Android SDK 34

### 步骤

1. **打开项目**
   ```bash
   # 在 Android Studio 中
   File → Open → 选择 soul-companion-android 目录
   ```

2. **同步 Gradle**
   - 点击 `Sync Project with Gradle Files`
   - 等待依赖下载完成

3. **运行**
   - 连接真机或启动模拟器 (API 24+)
   - 点击 `Run` (绿色三角形)

### 手动生成 debug.keystore (如需要)
```bash
cd app
keytool -genkeypair -v -keystore debug.keystore -alias androiddebugkey -keyalg RSA -keysize 2048 -validity 10000 -storepass android -keypass android -dname "CN=Android Debug,O=Android,C=US"
```

## 配置说明

编辑 `Config` (通过设置页面或代码)：

```kotlin
Config(
    apiEndpoint = "https://your-api.com",
    apiKey = "your-api-key",
    rolePersonality = "friendly", // friendly, professional, playful, calm
    roleLanguage = "zh-CN",
    autoStart = true,
    foregroundService = true,
    wakeLock = true,
    dataSync = true
)
```

## 权限说明

| 权限 | 用途 |
|------|------|
| `INTERNET` | API 请求 |
| `FOREGROUND_SERVICE` | 后台常驻服务 |
| `FOREGROUND_SERVICE_DATA_SYNC` | 数据同步类型前台服务 |
| `WAKE_LOCK` | 防止 CPU 休眠 |
| `RECEIVE_BOOT_COMPLETED` | 开机自启 |
| `POST_NOTIFICATIONS` | 前台服务通知 (Android 13+) |
| `QUERY_ALL_PACKAGES` | 可选，应用检测 |

## 发布版构建

1. 生成发布密钥库：
   ```bash
   keytool -genkeypair -v -keystore release.keystore -alias release -keyalg RSA -keysize 2048 -validity 10000
   ```

2. 配置 `app/build.gradle.kts` 签名：
   ```kotlin
   signingConfigs {
       create("release") {
           storeFile = file("../release.keystore")
           storePassword = "your-store-password"
           keyAlias = "release"
           keyPassword = "your-key-password"
       }
   }
   buildTypes {
       release {
           signingConfig = signingConfigs.getByName("release")
       }
   }
   ```

3. 构建：
   ```bash
   ./gradlew assembleRelease
   ```

## 测试

```bash
# 单元测试
./gradlew test

# 仪器化测试
./gradlew connectedAndroidTest
```

## 常见问题

| 问题 | 解决 |
|------|------|
| Hilt 编译报错 | `./gradlew kspKotlin` 或重新 Build → Rebuild Project |
| Room Schema 导出报错 | 检查 `ksp { arg("room.schemaLocation", ...) }` 路径 |
| 启动白屏 | 检查 `MainActivity` theme 与 `AndroidManifest` 一致 |
| 前台服务不弹通知 | Android 13+ 需要 `POST_NOTIFICATIONS` 运行时权限 |

## 许可证

MIT License