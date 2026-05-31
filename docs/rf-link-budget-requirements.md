# RF Link Budget Calculator App - Requirements Document

> **文档版本**: 1.0
> **创建日期**: 2026-05-31
> **文档状态**: 初稿

---

## 1. 项目概述

### 1.1 项目背景

射频链路预算（RF Link Budget）是无线通信系统设计中的核心环节，用于计算发射端到接收端之间的信号功率预算，确保链路的可靠性和性能。传统的链路预算采用电子表格或专业仿真软件，存在以下痛点：

- **学习成本高**：专业工具操作复杂，需要专业知识
- **灵活性差**：难以快速对比不同配置方案
- **可视化弱**：缺乏直观的图表展示
- **便携性差**：无法在移动场景下随时使用

### 1.2 项目目标

开发一款专业的射频链路预算计算 Android 应用，具备以下核心目标：

1. **专业性**：支持主流无线通信频段和标准的链路预算计算
2. **易用性**：提供直观的可视化界面，降低学习门槛
3. **灵活性**：支持多种链路配置和参数自定义
4. **可扩展性**：采用模块化架构，便于功能扩展

### 1.3 目标用户

- 无线通信工程师
- 射频硬件工程师
- 通信系统设计人员
- 电信运营商网络规划人员
- 高校通信专业师生

---

## 2. 功能需求

### 2.1 核心计算功能

#### 2.1.1 发射机参数配置

| 参数 | 说明 | 单位 | 取值范围 |
|------|------|------|----------|
| 发射功率 | Tx Power | dBm | -40 ~ 50 |
| 天线增益 | Tx Antenna Gain | dBi | 0 ~ 60 |
| 发射线缆损耗 | Tx Cable Loss | dB | 0 ~ 10 |
| 发射接头损耗 | Tx Connector Loss | dB | 0 ~ 2 |
| 波导损耗 | Waveguide Loss | dB/m | 0 ~ 5 |
| 极化方式 | Polarization | - | Linear/Circular |
| 发射频率 | Frequency | GHz/MHz | 0.4 ~ 86 |

#### 2.1.2 接收机参数配置

| 参数 | 说明 | 单位 | 取值范围 |
|------|------|------|----------|
| 接收灵敏度 | Rx Sensitivity | dBm | -120 ~ -30 |
| 天线增益 | Rx Antenna Gain | dBi | 0 ~ 60 |
| 接收线缆损耗 | Rx Cable Loss | dB | 0 ~ 10 |
| 接收接头损耗 | Rx Connector Loss | dB | 0 ~ 2 |
| 系统噪声温度 | System Noise Temperature | K | 20 ~ 1000 |
| 接收频率 | Frequency | GHz/MHz | 0.4 ~ 86 |

#### 2.1.3 路径损耗计算

| 损耗类型 | 说明 | 计算模型 |
|----------|------|----------|
| 自由空间损耗 | Free Space Path Loss (FSPL) | 20log₁₀(d) + 20log₁₀(f) + 32.44 |
| 大气吸收损耗 | Atmospheric Absorption | 基于频率和湿度模型 |
| 雨衰损耗 | Rain Attenuation | ITU-R P.530/838 模型 |
| 雾损耗 | Fog Attenuation | ITU-R P.840 模型 |
| 面障碍损耗 | Fresnel Zone Clearance | 基于障碍物高度和距离 |
| 多径损耗 | Multipath Fading | 基于地形模型 |

#### 2.1.4 链路预算计算公式

```
接收功率 (dBm) = 发射功率 (dBm)
                + 发射天线增益 (dBi)
                - 发射线缆损耗 (dB)
                - 发射接头损耗 (dB)
                - 自由空间损耗 (dB)
                - 大气吸收损耗 (dB)
                - 雨衰损耗 (dB)
                - 其他损耗 (dB)
                + 接收天线增益 (dBi)
                - 接收线缆损耗 (dB)
                - 接收接头损耗 (dB)
```

```
链路余量 (dB) = 接收功率 (dBm) - 接收灵敏度 (dBm)
```

```
系统噪声功率 (dBm) = -174 + 10log₁₀(BW) + NF
```

```
信噪比 (dB) = 接收功率 (dBm) - 系统噪声功率 (dBm)
```

### 2.2 应用功能模块

#### 2.2.1 项目管理模块

- 创建、编辑、删除链路预算项目
- 项目列表展示（支持搜索和筛选）
- 项目收藏和置顶
- 项目数据导入/导出（JSON 格式）
- 项目版本历史管理

#### 2.2.2 链路计算模块

- 双向链路计算（上行/下行）
- 多跳链路计算（接力传输）
- 链路对比分析（支持多方案对比）
- 链路预算模板管理
- 参数批量编辑

#### 2.2.3 设备库模块

- 内置常用设备库（天线、放大器、滤波器等）
- 自定义设备添加
- 设备分类管理
- 设备参数快速引用
- 设备库云端同步（可选）

#### 2.2.4 可视化模块

- 链路预算瀑布图（Budget Breakdown Chart）
- 频率响应曲线图
- 链路余量分布图
- 路径损耗剖面图
- 天线方向图展示

#### 2.2.5 报告生成模块

- PDF 格式报告导出
- Excel 数据表格导出
- 自定义报告模板
- 报告预览和分享
- 多语言报告支持

#### 2.2.6 辅助工具模块

- 单位换算器（dBm/W/V, dBi/dBd）
- 频率/波长换算器
- EIRP 计算器
- 信噪比/误码率换算
- Fresnel 区计算器

### 2.3 支持的通信标准

| 标准类型 | 频段范围 | 典型应用 |
|----------|----------|----------|
| WiFi | 2.4GHz / 5GHz / 6GHz | 室内/室外覆盖 |
| 5G NR | Sub-6GHz / mmWave | 移动通信 |
| 卫星通信 | L/S/C/Ku/Ka/Q/V | 卫星链路 |
| 微波回传 | 6~86 GHz | 运营商回传 |
| 物联网 | LoRa / NB-IoT | 低功耗广域网 |
| 专网通信 | 350MHz~6GHz | 应急/专用网络 |

---

## 3. 非功能需求

### 3.1 性能需求

- 应用启动时间 < 2 秒
- 链路计算响应时间 < 500ms
- 图表渲染时间 < 1 秒
- 支持最大 100 个项目的并发管理

### 3.2 兼容性需求

- 最低支持 Android API 29 (Android 10)
- 推荐 Android API 34 (Android 14)
- 适配手机和平板设备
- 支持深色/浅色主题

### 3.3 数据安全需求

- 本地数据加密存储
- 项目数据支持备份
- 隐私数据脱敏处理

### 3.4 可用性需求

- 支持中文/英文双语
- 支持触摸和手势操作
- 支持深色模式
- 关键操作提供操作引导

---

## 4. 技术架构

### 4.1 整体架构

```
┌─────────────────────────────────────────────────────────┐
│                     Presentation Layer                    │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────────┐  │
│  │   Project    │ │  Link Calc  │ │  Visualization  │  │
│  │   Screen     │ │    Screen   │ │     Screen      │  │
│  └─────────────┘ └─────────────┘ └─────────────────┘  │
├─────────────────────────────────────────────────────────┤
│                      Domain Layer                        │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────────┐  │
│  │  Calculator  │ │   Device    │ │   Validator     │  │
│  │   Engine     │ │   Manager    │ │                 │  │
│  └─────────────┘ └─────────────┘ └─────────────────┘  │
├─────────────────────────────────────────────────────────┤
│                       Data Layer                         │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────────┐  │
│  │  Project     │ │   Device    │ │   Settings      │  │
│  │  Repository  │ │  Repository │ │   Repository    │  │
│  └─────────────┘ └─────────────┘ └─────────────────┘  │
├─────────────────────────────────────────────────────────┤
│                    Infrastructure                        │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────────┐  │
│  │    Room     │ │   DataStore │ │     Charts      │  │
│  │  Database   │ │  Preferences │ │     Library     │  │
│  └─────────────┘ └─────────────┘ └─────────────────┘  │
└─────────────────────────────────────────────────────────┘
```

### 4.2 技术栈选型

| 层级 | 技术选型 | 说明 |
|------|----------|------|
| **语言** | Kotlin 2.0 | Android 官方推荐语言 |
| **UI 框架** | Jetpack Compose | 现代声明式 UI |
| **架构模式** | MVVM + Clean Architecture | 清晰的分层架构 |
| **依赖注入** | Koin / Hilt | 轻量级 DI 框架 |
| **本地存储** | Room Database | 结构化数据持久化 |
| **偏好设置** | DataStore | 键值对配置存储 |
| **异步编程** | Kotlin Coroutines + Flow | 响应式编程 |
| **图表库** | MPAndroidChart / Vico | 数据可视化 |
| **PDF 生成** | iText / Apache PDFBox | 报告导出 |
| **数学计算** | Kotlin Math / Commons Math | 科学计算 |
| **序列化** | Kotlinx Serialization | JSON 编解码 |
| **导航** | Navigation Compose | 页面导航 |

### 4.3 模块划分

```
app/
├── domain/                    # 领域层
│   ├── model/                 # 领域模型
│   │   ├── Project.kt         # 项目模型
│   │   ├── LinkBudget.kt      # 链路预算模型
│   │   ├── Device.kt          # 设备模型
│   │   └── CalculationResult.kt
│   ├── usecase/               # 用例
│   │   ├── CalculateLinkBudgetUseCase.kt
│   │   ├── ManageProjectUseCase.kt
│   │   └── ExportReportUseCase.kt
│   └── repository/            # 仓库接口
│       ├── ProjectRepository.kt
│       └── DeviceRepository.kt
│
├── data/                      # 数据层
│   ├── local/                 # 本地数据源
│   │   ├── database/          # Room 数据库
│   │   │   ├── AppDatabase.kt
│   │   │   ├── ProjectDao.kt
│   │   │   └── DeviceDao.kt
│   │   └── datastore/        # DataStore
│   └── repository/            # 仓库实现
│       ├── ProjectRepositoryImpl.kt
│       └── DeviceRepositoryImpl.kt
│
├── presentation/              # 表现层
│   ├── theme/                 # 主题配置
│   ├── components/            # 通用组件
│   ├── navigation/             # 导航配置
│   ├── project/               # 项目模块
│   │   ├── ProjectListScreen.kt
│   │   └── ProjectListViewModel.kt
│   ├── calculator/            # 计算器模块
│   │   ├── CalculatorScreen.kt
│   │   └── CalculatorViewModel.kt
│   ├── visualization/         # 可视化模块
│   │   └── ChartScreen.kt
│   └── settings/              # 设置模块
│       └── SettingsScreen.kt
│
└── di/                        # 依赖注入模块
    └── AppModule.kt
```

---

## 5. 界面设计

### 5.1 整体布局

应用采用底部导航栏布局，包含以下主要模块：

```
┌─────────────────────────────────────────┐
│              App Title Bar               │
├─────────────────────────────────────────┤
│                                         │
│                                         │
│              Content Area                │
│                                         │
│                                         │
├─────────┬─────────┬─────────┬───────────┤
│  项目   │  计算   │  图表   │   设置   │
│  项目   │  器    │        │          │
└─────────┴─────────┴─────────┴───────────┘
```

### 5.2 主要界面

#### 5.2.1 项目列表页

- 顶部搜索栏
- 项目卡片列表（显示项目名、频段、创建时间）
- 悬浮添加按钮
- 右滑快捷操作（编辑、删除、收藏）

#### 5.2.2 链路计算页

- 发射机参数输入区
- 接收机参数输入区
- 路径参数配置区
- 链路预算结果显示区
- 一键计算按钮
- 结果保存按钮

#### 5.2.3 可视化页

- 瀑布图展示区
- 图表类型切换
- 图表缩放和平移
- 数据导出按钮

#### 5.2.4 设置页

- 主题切换
- 单位制式选择
- 数据备份/恢复
- 关于信息

### 5.3 设计风格

- **设计语言**：Material Design 3
- **配色方案**：专业科技风格，以蓝色为主色调
- **字体**：系统默认字体，支持数字特殊显示
- **图标**：Material Icons
- **动效**：简洁流畅的过渡动画

---

## 6. 数据模型

### 6.1 项目数据模型

```kotlin
data class Project(
    val id: String,
    val name: String,
    val description: String?,
    val frequency: Frequency,
    val uplink: LinkConfig,
    val downlink: LinkConfig,
    val createdAt: Long,
    val updatedAt: Long,
    val isFavorite: Boolean,
    val tags: List<String>
)
```

### 6.2 链路配置模型

```kotlin
data class LinkConfig(
    val transmitter: TransmitterParams,
    val receiver: ReceiverParams,
    val pathLoss: PathLossConfig,
    val results: CalculationResult?
)
```

### 6.3 计算结果模型

```kotlin
data class CalculationResult(
    val receivedPower: Double,      // dBm
    val linkMargin: Double,         // dB
    val snr: Double,               // dB
    val isLinkViable: Boolean,
    val budgetBreakdown: List<BudgetItem>
)
```

---

## 7. 验收标准

### 7.1 功能验收

| 功能模块 | 验收标准 |
|----------|----------|
| 项目管理 | 能够创建、编辑、删除、搜索项目 |
| 链路计算 | 计算结果与理论值误差 < 0.01dB |
| 可视化 | 瀑布图正确展示各损耗分量 |
| 报告导出 | PDF 报告包含完整链路信息 |
| 设备库 | 支持添加和管理自定义设备 |
| 数据导入导出 | JSON 格式数据正确解析 |

### 7.2 性能验收

| 指标 | 标准 |
|------|------|
| 冷启动时间 | < 3 秒 |
| 计算响应时间 | < 500ms |
| 内存占用 | < 150MB |
| 安装包大小 | < 30MB |

### 7.3 兼容性验收

| 测试项 | 标准 |
|--------|------|
| Android 10 | 运行正常 |
| Android 14 | 运行正常 |
| 平板设备 | 布局适配 |
| 深色模式 | 界面正常 |

---

## 8. 风险评估

| 风险项 | 影响程度 | 缓解措施 |
|--------|----------|----------|
| 计算精度误差 | 高 | 使用 Double 类型，参考 ITU 标准模型 |
| 多设备适配 | 中 | 采用响应式布局，主流设备测试覆盖 |
| 数据迁移 | 中 | 提供数据导出备份功能 |
| 性能优化 | 中 | 优化计算逻辑，合理使用缓存 |

---

## 9. 附录

### 9.1 参考标准

- ITU-R P.530-17: Propagation data and prediction methods required for the design of terrestrial line-of-sight systems
- ITU-R P.838-3: Specific attenuation model for rain for use in prediction methods
- ITU-R P.840-7: Attenuation due to clouds and fog
- ITU-R F.1105: Fixed service applications above 3 GHz
- 3GPP TS 38.901: Channel model for frequencies from 0.5 to 100 GHz

### 9.2 术语表

| 术语 | 说明 |
|------|------|
| dBm | 分贝毫瓦，功率单位 |
| dBi | 分贝全向增益，天线增益单位 |
| EIRP | 等效全向辐射功率 |
| FSPL | 自由空间路径损耗 |
| SNR | 信噪比 |
| Link Margin | 链路余量 |
| Noise Figure | 噪声系数 |

---

**文档编写完成**
