# RF Link Budget Calculator App - Development Plan

> **开发计划版本**: 1.0
> **创建日期**: 2026-05-31
> **预估工期**: 8-10 周

---

## 1. 项目概述

**目标**: 开发一款专业的射频链路预算计算 Android 应用

**架构方式**: 基于 Clean Architecture + MVVM 模式，采用 Jetpack Compose 构建声明式 UI

**技术栈**:
- Kotlin 2.0
- Jetpack Compose
- Room Database
- Hilt (依赖注入)
- Kotlin Coroutines + Flow
- MPAndroidChart (图表)

---

## 2. 文件结构

```
rf-link-budget-app/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── java/com/rflink/budget/
│       │   ├── RFLinkBudgetApp.kt
│       │   ├── MainActivity.kt
│       │   ├── di/
│       │   │   └── AppModule.kt
│       │   ├── domain/
│       │   │   ├── model/
│       │   │   │   ├── Project.kt
│       │   │   │   ├── LinkBudget.kt
│       │   │   │   ├── Device.kt
│       │   │   │   ├── FrequencyBand.kt
│       │   │   │   ├── CalculationResult.kt
│       │   │   │   └── BudgetBreakdown.kt
│       │   │   ├── usecase/
│       │   │   │   ├── CalculateLinkBudgetUseCase.kt
│       │   │   │   ├── ManageProjectUseCase.kt
│       │   │   │   ├── ManageDeviceUseCase.kt
│       │   │   │   └── ExportReportUseCase.kt
│       │   │   └── repository/
│       │   │       ├── ProjectRepository.kt
│       │   │       └── DeviceRepository.kt
│       │   ├── data/
│       │   │   ├── local/
│       │   │   │   ├── database/
│       │   │   │   │   ├── AppDatabase.kt
│       │   │   │   │   ├── dao/
│       │   │   │   │   │   ├── ProjectDao.kt
│       │   │   │   │   │   └── DeviceDao.kt
│       │   │   │   │   └── entity/
│       │   │   │   │       ├── ProjectEntity.kt
│       │   │   │   │       └── DeviceEntity.kt
│       │   │   │   └── converter/
│       │   │   │       └── Converters.kt
│       │   │   └── repository/
│       │   │       ├── ProjectRepositoryImpl.kt
│       │   │       └── DeviceRepositoryImpl.kt
│       │   ├── calculation/
│       │   │   ├── LinkBudgetCalculator.kt
│       │   │   ├── pathloss/
│       │   │   │   ├── FreeSpaceLoss.kt
│       │   │   │   ├── AtmosphericLoss.kt
│       │   │   │   ├── RainAttenuation.kt
│       │   │   │   └── PathLossCalculator.kt
│       │   │   └── unit/
│       │   │       ├── PowerConverter.kt
│       │   │       └── UnitConverter.kt
│       │   ├── presentation/
│       │   │   ├── theme/
│       │   │   │   ├── Color.kt
│       │   │   │   ├── Type.kt
│       │   │   │   └── Theme.kt
│       │   │   ├── navigation/
│       │   │   │   └── AppNavigation.kt
│       │   │   ├── components/
│       │   │   │   ├── ParameterInputCard.kt
│       │   │   │   ├── ResultCard.kt
│       │   │   │   └── BudgetWaterfallChart.kt
│       │   │   ├── project/
│       │   │   │   ├── ProjectListScreen.kt
│       │   │   │   ├── ProjectListViewModel.kt
│       │   │   │   └── ProjectDetailScreen.kt
│       │   │   ├── calculator/
│       │   │   │   ├── CalculatorScreen.kt
│       │   │   │   └── CalculatorViewModel.kt
│       │   │   ├── visualization/
│       │   │   │   ├── ChartScreen.kt
│       │   │   │   └── ChartViewModel.kt
│       │   │   └── settings/
│       │   │       ├── SettingsScreen.kt
│       │   │       └── SettingsViewModel.kt
│       │   └── export/
│       │       ├── PdfExporter.kt
│       │       └── JsonExporter.kt
│       └── res/
│           ├── values/
│           │   └── strings.xml
│           └── values-zh/
│               └── strings.xml
├── build.gradle.kts
└── settings.gradle.kts
```

---

## 3. 开发任务分解

### Phase 1: 项目基础搭建 (Week 1)

#### Task 1: 项目初始化与依赖配置

**Files:**
- Create: `rf-link-budget-app/build.gradle.kts`
- Create: `rf-link-budget-app/app/build.gradle.kts`
- Create: `rf-link-budget-app/settings.gradle.kts`

- [ ] **Step 1: 创建项目根目录结构**

```bash
mkdir -p rf-link-budget-app/app/src/main/java/com/rflink/budget
mkdir -p rf-link-budget-app/app/src/main/res/values
mkdir -p rf-link-budget-app/app/src/main/res/values-zh
```

- [ ] **Step 2: 创建 settings.gradle.kts**

```kotlin
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "RFLinkBudget"
include(":app")
```

- [ ] **Step 3: 创建根 build.gradle.kts**

```kotlin
plugins {
    id("com.android.application") version "8.2.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
    id("com.google.devtools.ksp") version "1.9.22-1.0.17" apply false
    id("com.google.dagger.hilt.android") version "2.50" apply false
}
```

- [ ] **Step 4: 创建 app/build.gradle.kts**

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
    kotlin("plugin.serialization")
}

android {
    namespace = "com.rflink.budget"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.rflink.budget"
        minSdk = 29
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.8"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.activity:activity-compose:1.8.2")

    // Compose BOM
    implementation(platform("androidx.compose:compose-bom:2024.01.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")

    // Navigation
    implementation("androidx.navigation:navigation-compose:2.7.6")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

    // Hilt
    implementation("com.google.dagger:hilt-android:2.50")
    ksp("com.google.dagger:hilt-android-compiler:2.50")
    implementation("androidx.hilt:hilt-navigation-compose:1.1.0")

    // Room
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")

    // DataStore
    implementation("androidx.datastore:datastore-preferences:1.0.0")

    // Serialization
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.2")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // Charts - MPAndroidChart
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

    // PDF Generation
    implementation("com.itextpdf:itext7-core:7.2.5")

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.01.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
```

- [ ] **Step 5: 创建 AndroidManifest.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <application
        android:name=".RFLinkBudgetApp"
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.RFLinkBudget">
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:theme="@style/Theme.RFLinkBudget">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

- [ ] **Step 6: 创建基本资源文件**

Create `app/src/main/res/values/strings.xml`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">RF Link Budget</string>
    <string name="projects">Projects</string>
    <string name="calculator">Calculator</string>
    <string name="charts">Charts</string>
    <string name="settings">Settings</string>
    <string name="new_project">New Project</string>
    <string name="project_name">Project Name</string>
    <string name="description">Description</string>
    <string name="save">Save</string>
    <string name="cancel">Cancel</string>
    <string name="delete">Delete</string>
    <string name="calculate">Calculate</string>
    <string name="tx_power">Transmit Power (dBm)</string>
    <string name="tx_gain">TX Antenna Gain (dBi)</string>
    <string name="rx_sensitivity">RX Sensitivity (dBm)</string>
    <string name="rx_gain">RX Antenna Gain (dBi)</string>
    <string name="frequency">Frequency (MHz)</string>
    <string name="distance">Distance (km)</string>
    <string name="link_margin">Link Margin (dB)</string>
    <string name="received_power">Received Power (dBm)</string>
    <string name="link_viable">Link Viable</string>
    <string name="link_not_viable">Link Not Viable</string>
</resources>
```

- [ ] **Step 7: 运行 Gradle 同步**

Run: `./gradlew sync`
Expected: 依赖下载完成，无错误

#### Task 2: 依赖注入与主题配置

**Files:**
- Create: `app/src/main/java/com/rflink/budget/di/AppModule.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/theme/Color.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/theme/Type.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/theme/Theme.kt`

- [ ] **Step 1: 创建 Color.kt**

```kotlin
package com.rflink.budget.presentation.theme

import androidx.compose.ui.graphics.Color

val Primary = Color(0xFF1976D2)
val PrimaryDark = Color(0xFF1565C0)
val PrimaryLight = Color(0xFF42A5F5)
val Secondary = Color(0xFF26A69A)
val SecondaryDark = Color(0xFF00897B)
val SecondaryLight = Color(0xFF4DB6AC)
val Background = Color(0xFFF5F5F5)
val Surface = Color(0xFFFFFFFF)
val Error = Color(0xFFD32F2F)
val Success = Color(0xFF388E3C)
val Warning = Color(0xFFFFA000)
val OnPrimary = Color.White
val OnSecondary = Color.White
val OnBackground = Color(0xFF212121)
val OnSurface = Color(0xFF212121)
val OnError = Color.White

val DarkPrimary = Color(0xFF90CAF9)
val DarkPrimaryDark = Color(0xFF64B5F6)
val DarkPrimaryLight = Color(0xFFBBDEFB)
val DarkSecondary = Color(0xFF80CBC4)
val DarkBackground = Color(0xFF121212)
val DarkSurface = Color(0xFF1E1E1E)
val DarkOnBackground = Color(0xFFE0E0E0)
val DarkOnSurface = Color(0xFFE0E0E0)
```

- [ ] **Step 2: 创建 Type.kt**

```kotlin
package com.rflink.budget.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 57.sp,
        lineHeight = 64.sp
    ),
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp,
        lineHeight = 40.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp,
        lineHeight = 36.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)
```

- [ ] **Step 3: 创建 Theme.kt**

```kotlin
package com.rflink.budget.presentation.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = OnPrimary,
    primaryContainer = DarkPrimaryDark,
    secondary = DarkSecondary,
    onSecondary = OnSecondary,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    error = Error,
    onError = OnError
)

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    primaryContainer = PrimaryLight,
    secondary = Secondary,
    onSecondary = OnSecondary,
    background = Background,
    onBackground = OnBackground,
    surface = Surface,
    onSurface = OnSurface,
    error = Error,
    onError = OnError
)

@Composable
fun RFLinkBudgetTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
```

- [ ] **Step 4: 创建 AppModule.kt**

```kotlin
package com.rflink.budget.di

import android.content.Context
import androidx.room.Room
import com.rflink.budget.data.local.database.AppDatabase
import com.rflink.budget.data.local.database.dao.DeviceDao
import com.rflink.budget.data.local.database.dao.ProjectDao
import com.rflink.budget.data.repository.DeviceRepositoryImpl
import com.rflink.budget.data.repository.ProjectRepositoryImpl
import com.rflink.budget.domain.repository.DeviceRepository
import com.rflink.budget.domain.repository.ProjectRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "rflink_budget_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideProjectDao(database: AppDatabase): ProjectDao {
        return database.projectDao()
    }

    @Provides
    @Singleton
    fun provideDeviceDao(database: AppDatabase): DeviceDao {
        return database.deviceDao()
    }

    @Provides
    @Singleton
    fun provideProjectRepository(projectDao: ProjectDao): ProjectRepository {
        return ProjectRepositoryImpl(projectDao)
    }

    @Provides
    @Singleton
    fun provideDeviceRepository(deviceDao: DeviceDao): DeviceRepository {
        return DeviceRepositoryImpl(deviceDao)
    }
}
```

- [ ] **Step 5: 创建 Application 类**

```kotlin
package com.rflink.budget

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class RFLinkBudgetApp : Application()
```

---

### Phase 2: 数据层实现 (Week 2)

#### Task 3: 领域模型定义

**Files:**
- Create: `app/src/main/java/com/rflink/budget/domain/model/Project.kt`
- Create: `app/src/main/java/com/rflink/budget/domain/model/LinkBudget.kt`
- Create: `app/src/main/java/com/rflink/budget/domain/model/Device.kt`
- Create: `app/src/main/java/com/rflink/budget/domain/model/CalculationResult.kt`
- Create: `app/src/main/java/com/rflink/budget/domain/model/FrequencyBand.kt`
- Create: `app/src/main/java/com/rflink/budget/domain/model/BudgetBreakdown.kt`

- [ ] **Step 1: 创建 FrequencyBand.kt**

```kotlin
package com.rflink.budget.domain.model

enum class FrequencyBand(val displayName: String, val minFreqMHz: Double, val maxFreqMHz: Double) {
    VHF("VHF (30-300 MHz)", 30.0, 300.0),
    UHF("UHF (300-1000 MHz)", 300.0, 1000.0),
    L_BAND("L-Band (1-2 GHz)", 1000.0, 2000.0),
    S_BAND("S-Band (2-4 GHz)", 2000.0, 4000.0),
    C_BAND("C-Band (4-8 GHz)", 4000.0, 8000.0),
    X_BAND("X-Band (8-12 GHz)", 8000.0, 12000.0),
    KU_BAND("Ku-Band (12-18 GHz)", 12000.0, 18000.0),
    K_BAND("K-Band (18-27 GHz)", 18000.0, 27000.0),
    KA_BAND("Ka-Band (27-40 GHz)", 27000.0, 40000.0),
    V_BAND("V-Band (40-75 GHz)", 40000.0, 75000.0),
    W_BAND("W-Band (75-110 GHz)", 75000.0, 110000.0),
    CUSTOM("Custom", 0.0, Double.MAX_VALUE);

    companion object {
        fun fromFrequency(frequencyMHz: Double): FrequencyBand {
            return entries.firstOrNull {
                frequencyMHz >= it.minFreqMHz && frequencyMHz < it.maxFreqMHz
            } ?: CUSTOM
        }
    }
}

enum class Polarization(val displayName: String) {
    HORIZONTAL("Horizontal"),
    VERTICAL("Vertical"),
    CIRCULAR_LH("Circular LH"),
    CIRCULAR_RH("Circular RH")
}
```

- [ ] **Step 2: 创建 LinkBudget.kt**

```kotlin
package com.rflink.budget.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class LinkConfig(
    val transmitter: TransmitterParams,
    val receiver: ReceiverParams,
    val pathParams: PathParams,
    val additionalLosses: AdditionalLosses = AdditionalLosses()
)

@Serializable
data class TransmitterParams(
    val power: Double = 30.0,
    val antennaGain: Double = 0.0,
    val cableLoss: Double = 0.5,
    val connectorLoss: Double = 0.2,
    val waveguideLoss: Double = 0.0,
    val frequencyMHz: Double = 5800.0
)

@Serializable
data class ReceiverParams(
    val sensitivity: Double = -80.0,
    val antennaGain: Double = 0.0,
    val cableLoss: Double = 0.5,
    val connectorLoss: Double = 0.2,
    val systemNoiseTemp: Double = 290.0,
    val frequencyMHz: Double = 5800.0
)

@Serializable
data class PathParams(
    val distanceKm: Double = 1.0,
    val includeFreeSpaceLoss: Boolean = true,
    val includeAtmosphericLoss: Boolean = false,
    val includeRainLoss: Boolean = false,
    val rainRateMmH: Double = 0.0,
    val includeFogLoss: Boolean = false,
    val fogDensityGm3: Double = 0.0,
    val polarization: Polarization = Polarization.HORIZONTAL,
    val climateZone: ClimateZone = ClimateZone.TEMPERATE
)

@Serializable
data class AdditionalLosses(
    val miscellaneousLoss: Double = 0.0,
    val vegetationLoss: Double = 0.0,
    val buildingLoss: Double = 0.0,
    val fresnelLoss: Double = 0.0
)

@Serializable
enum class ClimateZone(val displayName: String) {
    EQUATORIAL("Equatorial"),
    TROPICAL("Tropical"),
    DRY_TROPICAL("Dry Tropical"),
    MEDITERRANEAN("Mediterranean"),
    TEMPERATE("Temperate"),
    CONTINENTAL("Continental"),
    DRY_SAVANNA("Dry Savanna"),
    POLAR("Polar")
}
```

- [ ] **Step 3: 创建 Project.kt**

```kotlin
package com.rflink.budget.domain.model

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Project(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String = "",
    val frequencyBand: FrequencyBand = FrequencyBand.S_BAND,
    val uplink: LinkConfig = LinkConfig(TransmitterParams(), ReceiverParams(), PathParams()),
    val downlink: LinkConfig = LinkConfig(TransmitterParams(), ReceiverParams(), PathParams()),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false,
    val tags: List<String> = emptyList()
)
```

- [ ] **Step 4: 创建 CalculationResult.kt**

```kotlin
package com.rflink.budget.domain.model

data class CalculationResult(
    val receivedPowerDbm: Double,
    val linkMarginDb: Double,
    val snrDb: Double,
    val isLinkViable: Boolean,
    val requiredSnrDb: Double = 10.0,
    val budgetBreakdown: List<BudgetItem>,
    val pathLossBreakdown: PathLossBreakdown
) {
    companion object {
        val EMPTY = CalculationResult(
            receivedPowerDbm = 0.0,
            linkMarginDb = 0.0,
            snrDb = 0.0,
            isLinkViable = false,
            budgetBreakdown = emptyList(),
            pathLossBreakdown = PathLossBreakdown()
        )
    }
}

data class BudgetItem(
    val name: String,
    val valueDb: Double,
    val type: BudgetItemType,
    val order: Int
)

enum class BudgetItemType {
    TRANSMIT_POWER,
    TRANSMIT_GAIN,
    TRANSMIT_LOSS,
    PATH_LOSS,
    RECEIVE_GAIN,
    RECEIVE_LOSS,
    RESULT
}

data class PathLossBreakdown(
    val freeSpaceLossDb: Double = 0.0,
    val atmosphericLossDb: Double = 0.0,
    val rainLossDb: Double = 0.0,
    val fogLossDb: Double = 0.0,
    val fresnelLossDb: Double = 0.0,
    val totalPathLossDb: Double = 0.0
)
```

- [ ] **Step 5: 创建 Device.kt**

```kotlin
package com.rflink.budget.domain.model

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Device(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val manufacturer: String = "",
    val model: String = "",
    val category: DeviceCategory,
    val frequencyRangeMin: Double = 0.0,
    val frequencyRangeMax: Double = Double.MAX_VALUE,
    val parameters: Map<String, Double> = emptyMap(),
    val isBuiltIn: Boolean = false
)

enum class DeviceCategory(val displayName: String) {
    ANTENNA("Antenna"),
    AMPLIFIER("Amplifier"),
    TRANSMITTER("Transmitter"),
    RECEIVER("Receiver"),
    FILTER("Filter"),
    CABLE("Cable"),
    CONNECTOR("Connector"),
    WAVEGUIDE("Waveguide"),
    OTHER("Other")
}

object BuiltInDevices {
    val ANTENNAS = listOf(
        Device(
            id = "omni_2_4GHz",
            name = "Omni Antenna 2.4GHz",
            manufacturer = "Generic",
            model = "OMNI-2.4",
            category = DeviceCategory.ANTENNA,
            frequencyRangeMin = 2400.0,
            frequencyRangeMax = 2500.0,
            parameters = mapOf("gain" to 2.0, "beamwidth_h" to 360.0, "beamwidth_v" to 90.0),
            isBuiltIn = true
        ),
        Device(
            id = "patch_5GHz",
            name = "Patch Antenna 5GHz",
            manufacturer = "Generic",
            model = "PATCH-5",
            category = DeviceCategory.ANTENNA,
            frequencyRangeMin = 5150.0,
            frequencyRangeMax = 5850.0,
            parameters = mapOf("gain" to 8.0, "beamwidth_h" to 90.0, "beamwidth_v" to 45.0),
            isBuiltIn = true
        ),
        Device(
            id = "parabolic_24GHz",
            name = "Parabolic Dish 24GHz",
            manufacturer = "Generic",
            model = "PARA-24",
            category = DeviceCategory.ANTENNA,
            frequencyRangeMin = 24000.0,
            frequencyRangeMax = 24500.0,
            parameters = mapOf("gain" to 38.0, "diameter_cm" to 60.0, "efficiency" to 0.55),
            isBuiltIn = true
        )
    )

    val getAll() = ANTENNAS
}
```

- [ ] **Step 6: 创建 BudgetBreakdown.kt**

```kotlin
package com.rflink.budget.domain.model

data class BudgetBreakdown(
    val uplinkResult: CalculationResult = CalculationResult.EMPTY,
    val downlinkResult: CalculationResult = CalculationResult.EMPTY,
    val summary: BudgetSummary = BudgetSummary()
)

data class BudgetSummary(
    val worstCaseMargin: Double = 0.0,
    val bestCaseMargin: Double = 0.0,
    val averageSnr: Double = 0.0,
    val overallViable: Boolean = false
)
```

#### Task 4: Room 数据库实现

**Files:**
- Create: `app/src/main/java/com/rflink/budget/data/local/database/entity/ProjectEntity.kt`
- Create: `app/src/main/java/com/rflink/budget/data/local/database/entity/DeviceEntity.kt`
- Create: `app/src/main/java/com/rflink/budget/data/local/database/dao/ProjectDao.kt`
- Create: `app/src/main/java/com/rflink/budget/data/local/database/dao/DeviceDao.kt`
- Create: `app/src/main/java/com/rflink/budget/data/local/database/converter/Converters.kt`
- Create: `app/src/main/java/com/rflink/budget/data/local/database/AppDatabase.kt`

- [ ] **Step 1: 创建 Converters.kt**

```kotlin
package com.rflink.budget.data.local.database.converter

import androidx.room.TypeConverter
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class Converters {
    private val json = Json { ignoreUnknownKeys = true }

    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return json.encodeToString(value)
    }

    @TypeConverter
    fun toStringList(value: String): List<String> {
        return try {
            json.decodeFromString(value)
        } catch (e: Exception) {
            emptyList()
        }
    }
}
```

- [ ] **Step 2: 创建 ProjectEntity.kt**

```kotlin
package com.rflink.budget.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.rflink.budget.domain.model.Project

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val frequencyBand: String,
    val uplinkJson: String,
    val downlinkJson: String,
    val createdAt: Long,
    val updatedAt: Long,
    val isFavorite: Boolean,
    val tags: String
)
```

- [ ] **Step 3: 创建 DeviceEntity.kt**

```kotlin
package com.rflink.budget.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.rflink.budget.domain.model.Device

@Entity(tableName = "devices")
data class DeviceEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val manufacturer: String,
    val model: String,
    val category: String,
    val frequencyRangeMin: Double,
    val frequencyRangeMax: Double,
    val parametersJson: String,
    val isBuiltIn: Boolean
)
```

- [ ] **Step 4: 创建 ProjectDao.kt**

```kotlin
package com.rflink.budget.data.local.database.dao

import androidx.room.*
import com.rflink.budget.data.local.database.entity.ProjectEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProjectDao {

    @Query("SELECT * FROM projects ORDER BY updatedAt DESC")
    fun getAllProjects(): Flow<List<ProjectEntity>>

    @Query("SELECT * FROM projects WHERE id = :id")
    suspend fun getProjectById(id: String): ProjectEntity?

    @Query("SELECT * FROM projects WHERE isFavorite = 1 ORDER BY updatedAt DESC")
    fun getFavoriteProjects(): Flow<List<ProjectEntity>>

    @Query("SELECT * FROM projects WHERE name LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%'")
    fun searchProjects(query: String): Flow<List<ProjectEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProject(project: ProjectEntity)

    @Update
    suspend fun updateProject(project: ProjectEntity)

    @Delete
    suspend fun deleteProject(project: ProjectEntity)

    @Query("DELETE FROM projects WHERE id = :id")
    suspend fun deleteProjectById(id: String)

    @Query("UPDATE projects SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavorite(id: String, isFavorite: Boolean)
}
```

- [ ] **Step 5: 创建 DeviceDao.kt**

```kotlin
package com.rflink.budget.data.local.database.dao

import androidx.room.*
import com.rflink.budget.data.local.database.entity.DeviceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DeviceDao {

    @Query("SELECT * FROM devices ORDER BY category, name")
    fun getAllDevices(): Flow<List<DeviceEntity>>

    @Query("SELECT * FROM devices WHERE category = :category ORDER BY name")
    fun getDevicesByCategory(category: String): Flow<List<DeviceEntity>>

    @Query("SELECT * FROM devices WHERE isBuiltIn = 1 ORDER BY category, name")
    fun getBuiltInDevices(): Flow<List<DeviceEntity>>

    @Query("SELECT * FROM devices WHERE isBuiltIn = 0 ORDER BY category, name")
    fun getCustomDevices(): Flow<List<DeviceEntity>>

    @Query("SELECT * FROM devices WHERE id = :id")
    suspend fun getDeviceById(id: String): DeviceEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDevice(device: DeviceEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDevices(devices: List<DeviceEntity>)

    @Update
    suspend fun updateDevice(device: DeviceEntity)

    @Delete
    suspend fun deleteDevice(device: DeviceEntity)

    @Query("DELETE FROM devices WHERE id = :id AND isBuiltIn = 0")
    suspend fun deleteCustomDeviceById(id: String)
}
```

- [ ] **Step 6: 创建 AppDatabase.kt**

```kotlin
package com.rflink.budget.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.rflink.budget.data.local.database.converter.Converters
import com.rflink.budget.data.local.database.dao.DeviceDao
import com.rflink.budget.data.local.database.dao.ProjectDao
import com.rflink.budget.data.local.database.entity.DeviceEntity
import com.rflink.budget.data.local.database.entity.ProjectEntity

@Database(
    entities = [ProjectEntity::class, DeviceEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
    abstract fun deviceDao(): DeviceDao
}
```

#### Task 5: Repository 实现

**Files:**
- Create: `app/src/main/java/com/rflink/budget/domain/repository/ProjectRepository.kt`
- Create: `app/src/main/java/com/rflink/budget/domain/repository/DeviceRepository.kt`
- Create: `app/src/main/java/com/rflink/budget/data/repository/ProjectRepositoryImpl.kt`
- Create: `app/src/main/java/com/rflink/budget/data/repository/DeviceRepositoryImpl.kt`

- [ ] **Step 1: 创建 ProjectRepository 接口**

```kotlin
package com.rflink.budget.domain.repository

import com.rflink.budget.domain.model.Project
import kotlinx.coroutines.flow.Flow

interface ProjectRepository {
    fun getAllProjects(): Flow<List<Project>>
    fun getFavoriteProjects(): Flow<List<Project>>
    fun searchProjects(query: String): Flow<List<Project>>
    suspend fun getProjectById(id: String): Project?
    suspend fun saveProject(project: Project)
    suspend fun deleteProject(id: String)
    suspend fun toggleFavorite(id: String, isFavorite: Boolean)
}
```

- [ ] **Step 2: 创建 DeviceRepository 接口**

```kotlin
package com.rflink.budget.domain.repository

import com.rflink.budget.domain.model.Device
import com.rflink.budget.domain.model.DeviceCategory
import kotlinx.coroutines.flow.Flow

interface DeviceRepository {
    fun getAllDevices(): Flow<List<Device>>
    fun getDevicesByCategory(category: DeviceCategory): Flow<List<Device>>
    fun getBuiltInDevices(): Flow<List<Device>>
    fun getCustomDevices(): Flow<List<Device>>
    suspend fun getDeviceById(id: String): Device?
    suspend fun saveDevice(device: Device)
    suspend fun deleteDevice(id: String)
    suspend fun initializeBuiltInDevices()
}
```

- [ ] **Step 3: 创建 ProjectRepositoryImpl.kt**

```kotlin
package com.rflink.budget.data.repository

import com.rflink.budget.data.local.database.dao.ProjectDao
import com.rflink.budget.data.local.database.entity.ProjectEntity
import com.rflink.budget.domain.model.Project
import com.rflink.budget.domain.model.LinkConfig
import com.rflink.budget.domain.model.FrequencyBand
import com.rflink.budget.domain.repository.ProjectRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject

class ProjectRepositoryImpl @Inject constructor(
    private val projectDao: ProjectDao
) : ProjectRepository {

    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    override fun getAllProjects(): Flow<List<Project>> {
        return projectDao.getAllProjects().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getFavoriteProjects(): Flow<List<Project>> {
        return projectDao.getFavoriteProjects().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun searchProjects(query: String): Flow<List<Project>> {
        return projectDao.searchProjects(query).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getProjectById(id: String): Project? {
        return projectDao.getProjectById(id)?.toDomain()
    }

    override suspend fun saveProject(project: Project) {
        projectDao.insertProject(project.toEntity())
    }

    override suspend fun deleteProject(id: String) {
        projectDao.deleteProjectById(id)
    }

    override suspend fun toggleFavorite(id: String, isFavorite: Boolean) {
        projectDao.updateFavorite(id, isFavorite)
    }

    private fun ProjectEntity.toDomain(): Project {
        return Project(
            id = id,
            name = name,
            description = description,
            frequencyBand = FrequencyBand.entries.find { it.name == frequencyBand } ?: FrequencyBand.S_BAND,
            uplink = try { json.decodeFromString<LinkConfig>(uplinkJson) } catch (e: Exception) { LinkConfig(TransmitterParams(), ReceiverParams(), PathParams()) },
            downlink = try { json.decodeFromString<LinkConfig>(downlinkJson) } catch (e: Exception) { LinkConfig(TransmitterParams(), ReceiverParams(), PathParams()) },
            createdAt = createdAt,
            updatedAt = updatedAt,
            isFavorite = isFavorite,
            tags = try { json.decodeFromString(tags) } catch (e: Exception) { emptyList() }
        )
    }

    private fun Project.toEntity(): ProjectEntity {
        return ProjectEntity(
            id = id,
            name = name,
            description = description,
            frequencyBand = frequencyBand.name,
            uplinkJson = json.encodeToString(uplink),
            downlinkJson = json.encodeToString(downlink),
            createdAt = createdAt,
            updatedAt = updatedAt,
            isFavorite = isFavorite,
            tags = json.encodeToString(tags)
        )
    }
}
```

- [ ] **Step 4: 创建 DeviceRepositoryImpl.kt**

```kotlin
package com.rflink.budget.data.repository

import com.rflink.budget.data.local.database.dao.DeviceDao
import com.rflink.budget.data.local.database.entity.DeviceEntity
import com.rflink.budget.domain.model.BuiltInDevices
import com.rflink.budget.domain.model.Device
import com.rflink.budget.domain.model.DeviceCategory
import com.rflink.budget.domain.repository.DeviceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject

class DeviceRepositoryImpl @Inject constructor(
    private val deviceDao: DeviceDao
) : DeviceRepository {

    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    override fun getAllDevices(): Flow<List<Device>> {
        return deviceDao.getAllDevices().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getDevicesByCategory(category: DeviceCategory): Flow<List<Device>> {
        return deviceDao.getDevicesByCategory(category.name).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getBuiltInDevices(): Flow<List<Device>> {
        return deviceDao.getBuiltInDevices().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getCustomDevices(): Flow<List<Device>> {
        return deviceDao.getCustomDevices().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getDeviceById(id: String): Device? {
        return deviceDao.getDeviceById(id)?.toDomain()
    }

    override suspend fun saveDevice(device: Device) {
        deviceDao.insertDevice(device.toEntity())
    }

    override suspend fun deleteDevice(id: String) {
        deviceDao.deleteCustomDeviceById(id)
    }

    override suspend fun initializeBuiltInDevices() {
        val builtInEntities = BuiltInDevices.getAll().map { it.toEntity() }
        deviceDao.insertDevices(builtInEntities)
    }

    private fun DeviceEntity.toDomain(): Device {
        return Device(
            id = id,
            name = name,
            manufacturer = manufacturer,
            model = model,
            category = DeviceCategory.entries.find { it.name == category } ?: DeviceCategory.OTHER,
            frequencyRangeMin = frequencyRangeMin,
            frequencyRangeMax = frequencyRangeMax,
            parameters = try { json.decodeFromString(parametersJson) } catch (e: Exception) { emptyMap() },
            isBuiltIn = isBuiltIn
        )
    }

    private fun Device.toEntity(): DeviceEntity {
        return DeviceEntity(
            id = id,
            name = name,
            manufacturer = manufacturer,
            model = model,
            category = category.name,
            frequencyRangeMin = frequencyRangeMin,
            frequencyRangeMax = frequencyRangeMax,
            parametersJson = json.encodeToString(parameters),
            isBuiltIn = isBuiltIn
        )
    }
}
```

---

### Phase 3: 业务逻辑层 (Week 3)

#### Task 6: 链路预算计算引擎

**Files:**
- Create: `app/src/main/java/com/rflink/budget/calculation/LinkBudgetCalculator.kt`
- Create: `app/src/main/java/com/rflink/budget/calculation/pathloss/FreeSpaceLoss.kt`
- Create: `app/src/main/java/com/rflink/budget/calculation/pathloss/AtmosphericLoss.kt`
- Create: `app/src/main/java/com/rflink/budget/calculation/pathloss/RainAttenuation.kt`
- Create: `app/src/main/java/com/rflink/budget/calculation/pathloss/PathLossCalculator.kt`
- Create: `app/src/main/java/com/rflink/budget/calculation/unit/PowerConverter.kt`

- [ ] **Step 1: 创建 PowerConverter.kt**

```kotlin
package com.rflink.budget.calculation.unit

object PowerConverter {

    fun dbmToWatts(dbm: Double): Double {
        return kotlin.math.pow(10.0, (dbm - 30.0) / 10.0)
    }

    fun wattsToDbm(watts: Double): Double {
        return 30.0 + 10.0 * kotlin.math.log10(watts)
    }

    fun dbmToMilliwatts(dbm: Double): Double {
        return kotlin.math.pow(10.0, dbm / 10.0)
    }

    fun milliwattsToDbm(mw: Double): Double {
        return 10.0 * kotlin.math.log10(mw)
    }

    fun dbToLinear(db: Double): Double {
        return kotlin.math.pow(10.0, db / 10.0)
    }

    fun linearToDb(linear: Double): Double {
        return 10.0 * kotlin.math.log10(linear)
    }

    fun dbwToDbm(dbw: Double): Double {
        return dbw + 30.0
    }

    fun dbmToDbw(dbm: Double): Double {
        return dbm - 30.0
    }

    fun dbiToDbd(dbi: Double): Double {
        return dbi - 2.15
    }

    fun dbdToDbi(dbd: Double): Double {
        return dbd + 2.15
    }

    fun wavelengthMeters(frequencyMHz: Double): Double {
        return 300.0 / frequencyMHz
    }
}
```

- [ ] **Step 2: 创建 FreeSpaceLoss.kt**

```kotlin
package com.rflink.budget.calculation.pathloss

import kotlin.math.log10

object FreeSpaceLoss {

    fun calculate(frequencyMHz: Double, distanceKm: Double): Double {
        require(frequencyMHz > 0) { "Frequency must be positive" }
        require(distanceKm > 0) { "Distance must be positive" }

        val frequencyGHz = frequencyMHz / 1000.0
        val fspl = 20 * log10(distanceKm) + 20 * log10(frequencyGHz) + 32.44
        return fspl
    }

    fun calculateE(fieldStrength: Double, impedance: Double = 377.0): Double {
        val eFieldV = eFieldStrengthToVoltsPerMeter(eFieldStrength)
        val powerDensity = (eFieldV * eFieldV) / impedance
        return powerDensityToDbm(powerDensity)
    }

    private fun eFieldStrengthToVoltsPerMeter(eField: Double): Double {
        return eField / 100.0
    }

    private fun powerDensityToDbm(powerDensity: Double): Double {
        val powerMw = powerDensity * 10000.0
        return 10 * log10(powerMw)
    }
}
```

- [ ] **Step 3: 创建 AtmosphericLoss.kt**

```kotlin
package com.rflink.budget.calculation.pathloss

import kotlin.math.exp

object AtmosphericLoss {

    private const val OXYGEN_ATTENUATION_DB_KM = 0.00721
    private const val WATER_VAPOR_ATTENUATION_DB_KM_PER_GM3 = 0.0173

    fun calculate(
        frequencyGHz: Double,
        distanceKm: Double,
        waterVaporDensityGm3: Double = 7.5
    ): Double {
        require(frequencyGHz > 0) { "Frequency must be positive" }
        require(distanceKm > 0) { "Distance must be positive" }

        val oxygenLoss = OXYGEN_ATTENUATION_DB_KM * distanceKm
        val waterVaporLoss = WATER_VAPOR_ATTENUATION_DB_KM_PER_GM3 * waterVaporDensityGm3 * distanceKm

        val totalAtmosphericLoss = oxygenLoss + waterVaporLoss

        if (frequencyGHz > 60) {
            return calculateDetailedAtmosphericLoss(frequencyGHz, distanceKm, waterVaporDensityGm3)
        }

        return totalAtmosphericLoss
    }

    private fun calculateDetailedAtmosphericLoss(
        frequencyGHz: Double,
        distanceKm: Double,
        waterVaporDensityGm3: Double
    ): Double {
        val oxygenAttenCoeff = calculateOxygenAttenuationCoeff(frequencyGHz)
        val waterVaporAttenCoeff = calculateWaterVaporAttenuationCoeff(frequencyGHz)

        val oxygenLoss = oxygenAttenCoeff * distanceKm
        val waterVaporLoss = waterVaporAttenCoeff * waterVaporDensityGm3 * distanceKm

        return oxygenLoss + waterVaporLoss
    }

    private fun calculateOxygenAttenuationCoeff(frequencyGHz: Double): Double {
        val f = frequencyGHz
        val fP = 118.75
        val fP2 = 57.0

        val term1 = (f / fP) * (1 + (f / fP))
        val term2 = (f / fP2) * (1 + (f / fP2))

        val attenuation = 0.00721 * (term1 / (1 + term1) + term2 / (1 + term2))

        return attenuation.coerceAtLeast(0.001)
    }

    private fun calculateWaterVaporAttenuationCoeff(frequencyGHz: Double): Double {
        val f = frequencyGHz
        val fP = 22.235

        val term = (f / fP) * (1 + (f / fP))
        val attenuation = 0.0173 * (term / (1 + term))

        return attenuation.coerceAtLeast(0.001)
    }
}
```

- [ ] **Step 4: 创建 RainAttenuation.kt**

```kotlin
package com.rflink.budget.calculation.pathloss

import kotlin.math.pow

object RainAttenuation {

    private val ITU_RAIN_RATE_MAP = mapOf(
        "equatorial" to 42.0,
        "tropical" to 30.0,
        "dry_tropical" to 5.0,
        "mediterranean" to 18.0,
        "temperate" to 15.0,
        "continental" to 25.0,
        "dry_savanna" to 10.0,
        "polar" to 2.0
    )

    fun calculate(
        frequencyGHz: Double,
        distanceKm: Double,
        rainRateMmH: Double,
        polarization: String = "horizontal"
    ): Double {
        if (rainRateMmH <= 0 || frequencyGHz < 4.0) {
            return 0.0
        }

        val specificAttenuation = calculateSpecificAttenuation(frequencyGHz, rainRateMmH, polarization)
        val pathReductionFactor = calculatePathReductionFactor(frequencyGHz, distanceKm, rainRateMmH)

        return specificAttenuation * distanceKm * pathReductionFactor
    }

    fun calculateWithClimateZone(
        frequencyGHz: Double,
        distanceKm: Double,
        climateZone: String,
        polarization: String = "horizontal"
    ): Double {
        val rainRate = ITU_RAIN_RATE_MAP[climateZone.lowercase()] ?: 15.0
        return calculate(frequencyGHz, distanceKm, rainRate, polarization)
    }

    private fun calculateSpecificAttenuation(
        frequencyGHz: Double,
        rainRateMmH: Double,
        polarization: String
    ): Double {
        val kH = 0.000038 * frequencyGHz.pow(0.903)
        val alphaH = 1.276 - 0.00239 * frequencyGHz + 0.0000634 * frequencyGHz.pow(2)

        val kV = 0.000033 * frequencyGHz.pow(0.899)
        val alphaV = 0.893 - 0.000598 * frequencyGHz + 0.000138 * frequencyGHz.pow(2)

        val k = if (polarization.lowercase() == "horizontal") kH else kV
        val alpha = if (polarization.lowercase() == "horizontal") alphaH else alphaV

        return k * rainRateMmH.pow(alpha)
    }

    private fun calculatePathReductionFactor(
        frequencyGHz: Double,
        distanceKm: Double,
        rainRateMmH: Double
    ): Double {
        val referenceRainRate = 0.01
        val r0 = referenceRainRate * distanceKm

        if (r0 < 0) return 1.0

        val d0 = 35.0 * exp(-0.015 * rainRateMmH)
        val r = rainRateMmH * distanceKm

        return if (r <= r0) {
            1.0
        } else {
            (d0 / distanceKm).coerceIn(0.0, 1.0)
        }
    }
}
```

- [ ] **Step 5: 创建 PathLossCalculator.kt**

```kotlin
package com.rflink.budget.calculation.pathloss

import com.rflink.budget.domain.model.*

object PathLossCalculator {

    fun calculate(config: LinkConfig): PathLossBreakdown {
        val frequencyGHz = config.transmitter.frequencyMHz / 1000.0
        val distanceKm = config.pathParams.distanceKm

        var totalLoss = 0.0

        val freeSpaceLoss = if (config.pathParams.includeFreeSpaceLoss) {
            FreeSpaceLoss.calculate(config.transmitter.frequencyMHz, distanceKm)
        } else {
            0.0
        }
        totalLoss += freeSpaceLoss

        val atmosphericLoss = if (config.pathParams.includeAtmosphericLoss) {
            AtmosphericLoss.calculate(
                frequencyGHz,
                distanceKm,
                config.pathParams.fogDensityGm3
            )
        } else {
            0.0
        }
        totalLoss += atmosphericLoss

        val rainLoss = if (config.pathParams.includeRainLoss) {
            RainAttenuation.calculateWithClimateZone(
                frequencyGHz,
                distanceKm,
                config.pathParams.climateZone.name.lowercase(),
                config.pathParams.polarization.name.lowercase()
            )
        } else {
            0.0
        }
        totalLoss += rainLoss

        val fogLoss = if (config.pathParams.includeFogLoss) {
            calculateFogLoss(frequencyGHz, distanceKm, config.pathParams.fogDensityGm3)
        } else {
            0.0
        }
        totalLoss += fogLoss

        val fresnelLoss = config.additionalLosses.fresnelLoss

        return PathLossBreakdown(
            freeSpaceLossDb = freeSpaceLoss,
            atmosphericLossDb = atmosphericLoss,
            rainLossDb = rainLoss,
            fogLossDb = fogLoss,
            fresnelLossDb = fresnelLoss,
            totalPathLossDb = totalLoss + fresnelLoss
        )
    }

    private fun calculateFogLoss(frequencyGHz: Double, distanceKm: Double, fogDensityGm3: Double): Double {
        if (fogDensityGm3 <= 0) return 0.0

        val specificAttenuation = when {
            frequencyGHz < 10 -> 0.001
            frequencyGHz < 30 -> 0.003 * (frequencyGHz / 10)
            frequencyGHz < 60 -> 0.05
            frequencyGHz < 100 -> 0.1 * ((frequencyGHz - 60) / 40 + 1)
            else -> 0.5 * (frequencyGHz / 100)
        }

        return specificAttenuation * fogDensityGm3 * distanceKm
    }
}
```

- [ ] **Step 6: 创建 LinkBudgetCalculator.kt**

```kotlin
package com.rflink.budget.calculation

import com.rflink.budget.calculation.pathloss.PathLossCalculator
import com.rflink.budget.domain.model.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LinkBudgetCalculator @Inject constructor() {

    private val BOLTZMANN_CONSTANT = 1.38e-23
    private val DEFAULT_BANDWIDTH_HZ = 1e6

    fun calculateLink(config: LinkConfig): CalculationResult {
        val tx = config.transmitter
        val rx = config.receiver

        val txPowerDbm = tx.power
        val txGain = tx.antennaGain
        val txLoss = tx.cableLoss + tx.connectorLoss + tx.waveguideLoss

        val pathLoss = PathLossCalculator.calculate(config)

        val rxGain = rx.antennaGain
        val rxLoss = rx.cableLoss + rx.connectorLoss

        val additionalLoss = config.additionalLosses.miscellaneousLoss +
                config.additionalLosses.vegetationLoss +
                config.additionalLosses.buildingLoss

        val receivedPowerDbm = txPowerDbm + txGain - txLoss - pathLoss.totalPathLossDb + rxGain - rxLoss - additionalLoss

        val linkMarginDb = receivedPowerDbm - rx.sensitivity

        val noisePowerDbm = calculateNoisePower(rx.systemNoiseTemp, DEFAULT_BANDWIDTH_HZ)
        val snrDb = receivedPowerDbm - noisePowerDbm

        val isLinkViable = linkMarginDb > 0 && snrDb > 10.0

        val budgetItems = buildBudgetItems(tx, rx, pathLoss, receivedPowerDbm, additionalLoss)

        return CalculationResult(
            receivedPowerDbm = receivedPowerDbm,
            linkMarginDb = linkMarginDb,
            snrDb = snrDb,
            isLinkViable = isLinkViable,
            budgetBreakdown = budgetItems,
            pathLossBreakdown = pathLoss
        )
    }

    fun calculateBothDirections(uplink: LinkConfig, downlink: LinkConfig): BudgetBreakdown {
        val uplinkResult = calculateLink(uplink)
        val downlinkResult = calculateLink(downlink)

        val worstMargin = minOf(uplinkResult.linkMarginDb, downlinkResult.linkMarginDb)
        val bestMargin = maxOf(uplinkResult.linkMarginDb, downlinkResult.linkMarginDb)
        val avgSnr = (uplinkResult.snrDb + downlinkResult.snrDb) / 2

        val summary = BudgetSummary(
            worstCaseMargin = worstMargin,
            bestCaseMargin = bestMargin,
            averageSnr = avgSnr,
            overallViable = uplinkResult.isLinkViable && downlinkResult.isLinkViable
        )

        return BudgetBreakdown(
            uplinkResult = uplinkResult,
            downlinkResult = downlinkResult,
            summary = summary
        )
    }

    private fun calculateNoisePower(noiseTempK: Double, bandwidthHz: Double): Double {
        val noisePowerWatts = BOLTZMANN_CONSTANT * noiseTempK * bandwidthHz
        val noisePowerDbm = 10 * kotlin.math.log10(noisePowerWatts * 1000)
        return noisePowerDbm
    }

    private fun buildBudgetItems(
        tx: TransmitterParams,
        rx: ReceiverParams,
        pathLoss: PathLossBreakdown,
        receivedPowerDbm: Double,
        additionalLoss: Double
    ): List<BudgetItem> {
        var order = 0
        val items = mutableListOf<BudgetItem>()

        items.add(BudgetItem("TX Power", tx.power, BudgetItemType.TRANSMIT_POWER, order++))
        items.add(BudgetItem("TX Antenna Gain", tx.antennaGain, BudgetItemType.TRANSMIT_GAIN, order++))
        items.add(BudgetItem("TX Cable Loss", -tx.cableLoss, BudgetItemType.TRANSMIT_LOSS, order++))
        items.add(BudgetItem("TX Connector Loss", -tx.connectorLoss, BudgetItemType.TRANSMIT_LOSS, order++))

        if (pathLoss.freeSpaceLossDb > 0) {
            items.add(BudgetItem("Free Space Loss", -pathLoss.freeSpaceLossDb, BudgetItemType.PATH_LOSS, order++))
        }
        if (pathLoss.atmosphericLossDb > 0) {
            items.add(BudgetItem("Atmospheric Loss", -pathLoss.atmosphericLossDb, BudgetItemType.PATH_LOSS, order++))
        }
        if (pathLoss.rainLossDb > 0) {
            items.add(BudgetItem("Rain Loss", -pathLoss.rainLossDb, BudgetItemType.PATH_LOSS, order++))
        }
        if (pathLoss.fogLossDb > 0) {
            items.add(BudgetItem("Fog Loss", -pathLoss.fogLossDb, BudgetItemType.PATH_LOSS, order++))
        }
        if (pathLoss.fresnelLossDb > 0) {
            items.add(BudgetItem("Fresnel Loss", -pathLoss.fresnelLossDb, BudgetItemType.PATH_LOSS, order++))
        }

        items.add(BudgetItem("RX Antenna Gain", rx.antennaGain, BudgetItemType.RECEIVE_GAIN, order++))
        items.add(BudgetItem("RX Cable Loss", -rx.cableLoss, BudgetItemType.RECEIVE_LOSS, order++))
        items.add(BudgetItem("RX Connector Loss", -rx.connectorLoss, BudgetItemType.RECEIVE_LOSS, order++))

        if (additionalLoss > 0) {
            items.add(BudgetItem("Additional Loss", -additionalLoss, BudgetItemType.PATH_LOSS, order++))
        }

        items.add(BudgetItem("RX Power", receivedPowerDbm, BudgetItemType.RESULT, order))

        return items
    }
}
```

#### Task 7: UseCase 实现

**Files:**
- Create: `app/src/main/java/com/rflink/budget/domain/usecase/CalculateLinkBudgetUseCase.kt`
- Create: `app/src/main/java/com/rflink/budget/domain/usecase/ManageProjectUseCase.kt`
- Create: `app/src/main/java/com/rflink/budget/domain/usecase/ManageDeviceUseCase.kt`

- [ ] **Step 1: 创建 CalculateLinkBudgetUseCase.kt**

```kotlin
package com.rflink.budget.domain.usecase

import com.rflink.budget.calculation.LinkBudgetCalculator
import com.rflink.budget.domain.model.*
import javax.inject.Inject

class CalculateLinkBudgetUseCase @Inject constructor(
    private val calculator: LinkBudgetCalculator
) {

    fun calculateSingleLink(config: LinkConfig): CalculationResult {
        return calculator.calculateLink(config)
    }

    fun calculateBothDirections(project: Project): BudgetBreakdown {
        return calculator.calculateBothDirections(project.uplink, project.downlink)
    }

    fun calculateUplink(project: Project): CalculationResult {
        return calculator.calculateLink(project.uplink)
    }

    fun calculateDownlink(project: Project): CalculationResult {
        return calculator.calculateLink(project.downlink)
    }

    fun compareLinks(project: Project): LinkComparisonResult {
        val uplinkResult = calculator.calculateLink(project.uplink)
        val downlinkResult = calculator.calculateLink(project.downlink)

        return LinkComparisonResult(
            uplink = uplinkResult,
            downlink = downlinkResult,
            difference = uplinkResult.linkMarginDb - downlinkResult.linkMarginDb,
            recommendedDirection = if (uplinkResult.linkMarginDb > downlinkResult.linkMarginDb) "Uplink" else "Downlink"
        )
    }
}

data class LinkComparisonResult(
    val uplink: CalculationResult,
    val downlink: CalculationResult,
    val difference: Double,
    val recommendedDirection: String
)
```

- [ ] **Step 2: 创建 ManageProjectUseCase.kt**

```kotlin
package com.rflink.budget.domain.usecase

import com.rflink.budget.domain.model.Project
import com.rflink.budget.domain.repository.ProjectRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ManageProjectUseCase @Inject constructor(
    private val projectRepository: ProjectRepository
) {

    fun getAllProjects(): Flow<List<Project>> {
        return projectRepository.getAllProjects()
    }

    fun getFavoriteProjects(): Flow<List<Project>> {
        return projectRepository.getFavoriteProjects()
    }

    fun searchProjects(query: String): Flow<List<Project>> {
        return projectRepository.searchProjects(query)
    }

    suspend fun getProjectById(id: String): Project? {
        return projectRepository.getProjectById(id)
    }

    suspend fun createProject(project: Project) {
        projectRepository.saveProject(project)
    }

    suspend fun updateProject(project: Project) {
        val updatedProject = project.copy(updatedAt = System.currentTimeMillis())
        projectRepository.saveProject(updatedProject)
    }

    suspend fun deleteProject(id: String) {
        projectRepository.deleteProject(id)
    }

    suspend fun toggleFavorite(id: String, isFavorite: Boolean) {
        projectRepository.toggleFavorite(id, isFavorite)
    }
}
```

- [ ] **Step 3: 创建 ManageDeviceUseCase.kt**

```kotlin
package com.rflink.budget.domain.usecase

import com.rflink.budget.domain.model.Device
import com.rflink.budget.domain.model.DeviceCategory
import com.rflink.budget.domain.repository.DeviceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ManageDeviceUseCase @Inject constructor(
    private val deviceRepository: DeviceRepository
) {

    fun getAllDevices(): Flow<List<Device>> {
        return deviceRepository.getAllDevices()
    }

    fun getDevicesByCategory(category: DeviceCategory): Flow<List<Device>> {
        return deviceRepository.getDevicesByCategory(category)
    }

    fun getBuiltInDevices(): Flow<List<Device>> {
        return deviceRepository.getBuiltInDevices()
    }

    fun getCustomDevices(): Flow<List<Device>> {
        return deviceRepository.getCustomDevices()
    }

    suspend fun getDeviceById(id: String): Device? {
        return deviceRepository.getDeviceById(id)
    }

    suspend fun saveDevice(device: Device) {
        deviceRepository.saveDevice(device)
    }

    suspend fun deleteDevice(id: String) {
        deviceRepository.deleteDevice(id)
    }

    suspend fun initializeBuiltInDevices() {
        deviceRepository.initializeBuiltInDevices()
    }
}
```

---

### Phase 4: UI 层实现 (Week 4-5)

#### Task 8: 导航与基础组件

**Files:**
- Create: `app/src/main/java/com/rflink/budget/presentation/navigation/AppNavigation.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/components/ParameterInputCard.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/components/ResultCard.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/components/BudgetWaterfallChart.kt`

- [ ] **Step 1: 创建 AppNavigation.kt**

```kotlin
package com.rflink.budget.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rflink.budget.presentation.calculator.CalculatorScreen
import com.rflink.budget.presentation.project.ProjectDetailScreen
import com.rflink.budget.presentation.project.ProjectListScreen
import com.rflink.budget.presentation.settings.SettingsScreen
import com.rflink.budget.presentation.visualization.ChartScreen

sealed class Screen(val route: String, val title: String, val selectedIcon: ImageVector, val unselectedIcon: ImageVector) {
    data object Projects : Screen("projects", "Projects", Icons.Filled.Folder, Icons.Outlined.Folder)
    data object Calculator : Screen("calculator", "Calculator", Icons.Filled.Calculate, Icons.Outlined.Calculate)
    data object Charts : Screen("charts", "Charts", Icons.Filled.ShowChart, Icons.Outlined.ShowChart)
    data object Settings : Screen("settings", "Settings", Icons.Filled.Settings, Icons.Outlined.Settings)
    data object ProjectDetail : Screen("project/{projectId}", "Project", Icons.Filled.Folder, Icons.Outlined.Folder)
}

val bottomNavItems = listOf(
    Screen.Projects,
    Screen.Calculator,
    Screen.Charts,
    Screen.Settings
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                bottomNavItems.forEach { screen ->
                    val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = if (selected) screen.selectedIcon else screen.unselectedIcon,
                                contentDescription = screen.title
                            )
                        },
                        label = { Text(screen.title) },
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Projects.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Projects.route) {
                ProjectListScreen(
                    onProjectClick = { projectId ->
                        navController.navigate("project/$projectId")
                    },
                    onNewProject = { projectId ->
                        navController.navigate("project/$projectId")
                    }
                )
            }

            composable(Screen.Calculator.route) {
                CalculatorScreen()
            }

            composable(Screen.Charts.route) {
                ChartScreen()
            }

            composable(Screen.Settings.route) {
                SettingsScreen()
            }

            composable(
                route = Screen.ProjectDetail.route,
                arguments = listOf(navArgument("projectId") { type = NavType.StringType })
            ) { backStackEntry ->
                val projectId = backStackEntry.arguments?.getString("projectId") ?: ""
                ProjectDetailScreen(
                    projectId = projectId,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
```

- [ ] **Step 2: 创建 ParameterInputCard.kt**

```kotlin
package com.rflink.budget.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun ParameterInputCard(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
fun ParameterInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    suffix: String = "",
    keyboardType: KeyboardType = KeyboardType.Decimal,
    enabled: Boolean = true
) {
    var textFieldValue by remember(value) { mutableStateOf(value) }

    OutlinedTextField(
        value = textFieldValue,
        onValueChange = { newValue ->
            if (newValue.isEmpty() || newValue.matches(Regex("^-?\\d*\\.?\\d*$"))) {
                textFieldValue = newValue
                onValueChange(newValue)
            }
        },
        label = { Text(label) },
        suffix = { if (suffix.isNotEmpty()) Text(suffix) },
        modifier = modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        enabled = enabled,
        singleLine = true
    )
}

@Composable
fun ParameterSlider(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    modifier: Modifier = Modifier,
    steps: Int = 0,
    suffix: String = ""
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "%.1f$suffix".format(value),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            steps = steps
        )
    }
}

@Composable
fun ParameterSwitch(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}
```

- [ ] **Step 3: 创建 ResultCard.kt**

```kotlin
package com.rflink.budget.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.rflink.budget.domain.model.CalculationResult

@Composable
fun ResultCard(
    result: CalculationResult,
    modifier: Modifier = Modifier,
    title: String = "Link Budget Result"
) {
    val linkViableColor = if (result.isLinkViable) Color(0xFF388E3C) else Color(0xFFD32F2F)
    val linkViableText = if (result.isLinkViable) "Link Viable" else "Link Not Viable"
    val linkViableIcon = if (result.isLinkViable) Icons.Filled.Check else Icons.Filled.Close

    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                AssistChip(
                    onClick = { },
                    label = { Text(linkViableText) },
                    leadingIcon = {
                        Icon(
                            imageVector = linkViableIcon,
                            contentDescription = null,
                            tint = linkViableColor
                        )
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = linkViableColor.copy(alpha = 0.1f)
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            ResultRow(label = "Received Power", value = "%.2f dBm".format(result.receivedPowerDbm))
            ResultRow(
                label = "Link Margin",
                value = "%.2f dB".format(result.linkMarginDb),
                valueColor = if (result.linkMarginDb > 0) Color(0xFF388E3C) else Color(0xFFD32F2F)
            )
            ResultRow(label = "SNR", value = "%.2f dB".format(result.snrDb))

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Budget Breakdown",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            result.budgetBreakdown.forEach { item ->
                ResultRow(
                    label = item.name,
                    value = "%+.2f dB".format(item.valueDb),
                    labelStyle = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun ResultRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    valueColor: Color = MaterialTheme.colorScheme.onSurface,
    labelStyle: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.bodyMedium
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = labelStyle,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = labelStyle,
            color = valueColor
        )
    }
}
```

- [ ] **Step 4: 创建 BudgetWaterfallChart.kt**

```kotlin
package com.rflink.budget.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp
import com.rflink.budget.domain.model.CalculationResult

@Composable
fun BudgetWaterfallChart(
    result: CalculationResult,
    modifier: Modifier = Modifier
) {
    val positiveColor = Color(0xFF4CAF50)
    val negativeColor = Color(0xFFF44336)
    val neutralColor = Color(0xFF2196F3)
    val backgroundColor = MaterialTheme.colorScheme.surfaceVariant
    val textColor = MaterialTheme.colorScheme.onSurfaceVariant

    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Budget Waterfall",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {
                drawWaterfallChart(
                    items = result.budgetBreakdown,
                    positiveColor = positiveColor,
                    negativeColor = negativeColor,
                    neutralColor = neutralColor,
                    backgroundColor = backgroundColor,
                    textColor = textColor
                )
            }
        }
    }
}

private fun DrawScope.drawWaterfallChart(
    items: List<com.rflink.budget.domain.model.BudgetItem>,
    positiveColor: Color,
    negativeColor: Color,
    neutralColor: Color,
    backgroundColor: Color,
    textColor: Color
) {
    val chartWidth = size.width - 120.dp.toPx()
    val chartHeight = size.height - 40.dp.toPx()
    val barHeight = 24.dp.toPx()
    val barSpacing = 8.dp.toPx()
    val labelWidth = 100.dp.toPx()
    val valueWidth = 60.dp.toPx()

    var currentValue = 0.0
    val startValues = mutableListOf<Double>()
    val endValues = mutableListOf<Double>()

    items.forEachIndexed { index, item ->
        val startValue = if (index == 0) item.valueDb else currentValue
        val endValue = startValue + item.valueDb
        startValues.add(startValue)
        endValues.add(endValue)
        currentValue = endValue
    }

    val allValues = items.map { it.valueDb } + startValues + endValues
    val maxValue = allValues.maxOrNull() ?: 0.0
    val minValue = allValues.minOrNull() ?: 0.0
    val valueRange = maxValue - minValue

    val scale = if (valueRange != 0.0) chartWidth / valueRange.toFloat() else 1f

    items.forEachIndexed { index, item ->
        val y = index * (barHeight + barSpacing) + 10.dp.toPx()
        val startX = labelWidth + ((startValues[index] - minValue) * scale).toFloat()
        val endX = labelWidth + ((endValues[index] - minValue) * scale).toFloat()

        drawContext.canvas.nativeCanvas.apply {
            drawText(
                item.name,
                8.dp.toPx(),
                y + barHeight - 6.dp.toPx(),
                android.graphics.Paint().apply {
                    color = textColor.hashCode()
                    textSize = 10.sp.toPx()
                    isAntiAlias = true
                }
            )
        }

        val barColor = when {
            item.valueDb > 0 -> positiveColor
            item.valueDb < 0 -> negativeColor
            else -> neutralColor
        }

        drawRect(
            color = barColor,
            topLeft = Offset(minOf(startX, endX), y),
            size = Size(kotlin.math.abs(endX - startX).toFloat().coerceAtLeast(4f), barHeight)
        )

        drawContext.canvas.nativeCanvas.apply {
            val valueText = "%+.1f".format(item.valueDb)
            drawText(
                valueText,
                labelWidth + chartWidth + 8.dp.toPx(),
                y + barHeight - 6.dp.toPx(),
                android.graphics.Paint().apply {
                    color = textColor.hashCode()
                    textSize = 10.sp.toPx()
                    isAntiAlias = true
                }
            )
        }
    }
}
```

#### Task 9: 页面实现

**Files:**
- Create: `app/src/main/java/com/rflink/budget/presentation/project/ProjectListScreen.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/project/ProjectListViewModel.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/project/ProjectDetailScreen.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/calculator/CalculatorScreen.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/calculator/CalculatorViewModel.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/visualization/ChartScreen.kt`
- Create: `app/src/main/java/com/rflink/budget/presentation/settings/SettingsScreen.kt`

- [ ] **Step 1: 创建 ProjectListViewModel.kt**

```kotlin
package com.rflink.budget.presentation.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rflink.budget.domain.model.Project
import com.rflink.budget.domain.usecase.ManageProjectUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ProjectListUiState(
    val projects: List<Project> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val showCreateDialog: Boolean = false,
    val newProjectName: String = ""
)

@HiltViewModel
class ProjectListViewModel @Inject constructor(
    private val manageProjectUseCase: ManageProjectUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProjectListUiState())
    val uiState: StateFlow<ProjectListUiState> = _uiState.asStateFlow()

    private val searchQuery = MutableStateFlow("")

    init {
        loadProjects()
    }

    private fun loadProjects() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            searchQuery.flatMapLatest { query ->
                if (query.isEmpty()) {
                    manageProjectUseCase.getAllProjects()
                } else {
                    manageProjectUseCase.searchProjects(query)
                }
            }.collect { projects ->
                _uiState.update {
                    it.copy(
                        projects = projects,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun showCreateDialog() {
        _uiState.update { it.copy(showCreateDialog = true, newProjectName = "") }
    }

    fun hideCreateDialog() {
        _uiState.update { it.copy(showCreateDialog = false, newProjectName = "") }
    }

    fun onNewProjectNameChange(name: String) {
        _uiState.update { it.copy(newProjectName = name) }
    }

    suspend fun createProject(): String {
        val name = _uiState.value.newProjectName.ifEmpty { "New Project" }
        val project = Project(
            id = UUID.randomUUID().toString(),
            name = name
        )
        manageProjectUseCase.createProject(project)
        hideCreateDialog()
        return project.id
    }

    fun deleteProject(projectId: String) {
        viewModelScope.launch {
            manageProjectUseCase.deleteProject(projectId)
        }
    }

    fun toggleFavorite(projectId: String, isFavorite: Boolean) {
        viewModelScope.launch {
            manageProjectUseCase.toggleFavorite(projectId, isFavorite)
        }
    }
}
```

- [ ] **Step 2: 创建 ProjectListScreen.kt**

```kotlin
package com.rflink.budget.presentation.project

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.rflink.budget.domain.model.Project
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectListScreen(
    onProjectClick: (String) -> Unit,
    onNewProject: (String) -> Unit,
    viewModel: ProjectListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("RF Link Budget") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.showCreateDialog() },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Filled.Add, contentDescription = "New Project")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            SearchBar(
                query = uiState.searchQuery,
                onQueryChange = viewModel::onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )

            if (uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else if (uiState.projects.isEmpty()) {
                EmptyState(
                    message = if (uiState.searchQuery.isEmpty()) {
                        "No projects yet.\nTap + to create one."
                    } else {
                        "No projects found."
                    }
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.projects, key = { it.id }) { project ->
                        ProjectCard(
                            project = project,
                            onClick = { onProjectClick(project.id) },
                            onDelete = { viewModel.deleteProject(project.id) },
                            onToggleFavorite = {
                                viewModel.toggleFavorite(project.id, !project.isFavorite)
                            }
                        )
                    }
                }
            }
        }
    }

    if (uiState.showCreateDialog) {
        CreateProjectDialog(
            projectName = uiState.newProjectName,
            onNameChange = viewModel::onNewProjectNameChange,
            onDismiss = viewModel::hideCreateDialog,
            onConfirm = {
                scope.launch {
                    val projectId = viewModel.createProject()
                    onNewProject(projectId)
                }
            }
        )
    }
}

@Composable
private fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier,
        placeholder = { Text("Search projects...") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(Icons.Filled.Clear, contentDescription = "Clear")
                }
            }
        },
        singleLine = true
    )
}

@Composable
private fun ProjectCard(
    project: Project,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    val dateFormat = remember { SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (project.isFavorite) {
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = "Favorite",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                    }
                    Text(
                        text = project.name,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = project.frequencyBand.displayName,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Updated: ${dateFormat.format(Date(project.updatedAt))}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row {
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = if (project.isFavorite) Icons.Filled.Star else Icons.Filled.StarBorder,
                        contentDescription = "Toggle Favorite",
                        tint = if (project.isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = { showDeleteDialog = true }) {
                    Icon(
                        Icons.Filled.Delete,
                        contentDescription = "Delete",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Project") },
            text = { Text("Are you sure you want to delete \"${project.name}\"?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete()
                        showDeleteDialog = false
                    }
                ) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun EmptyState(message: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun CreateProjectDialog(
    projectName: String,
    onNameChange: (String) -> Unit,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Project") },
        text = {
            OutlinedTextField(
                value = projectName,
                onValueChange = onNameChange,
                label = { Text("Project Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Create")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
```

- [ ] **Step 3: 创建 CalculatorScreen.kt (简化版)**

```kotlin
package com.rflink.budget.presentation.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.rflink.budget.domain.model.*
import com.rflink.budget.presentation.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Link Budget Calculator") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ParameterInputCard(title = "Transmitter Parameters") {
                ParameterInputField(
                    label = "Transmit Power",
                    value = uiState.transmitterParams.power.toString(),
                    onValueChange = { viewModel.updateTxPower(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dBm"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "TX Antenna Gain",
                    value = uiState.transmitterParams.antennaGain.toString(),
                    onValueChange = { viewModel.updateTxGain(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dBi"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "TX Cable Loss",
                    value = uiState.transmitterParams.cableLoss.toString(),
                    onValueChange = { viewModel.updateTxCableLoss(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dB"
                )
            }

            ParameterInputCard(title = "Path Parameters") {
                ParameterInputField(
                    label = "Distance",
                    value = uiState.pathParams.distanceKm.toString(),
                    onValueChange = { viewModel.updateDistance(it.toDoubleOrNull() ?: 1.0) },
                    suffix = "km"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "Frequency",
                    value = uiState.transmitterParams.frequencyMHz.toString(),
                    onValueChange = { viewModel.updateFrequency(it.toDoubleOrNull() ?: 5800.0) },
                    suffix = "MHz"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterSwitch(
                    label = "Include Free Space Loss",
                    checked = uiState.pathParams.includeFreeSpaceLoss,
                    onCheckedChange = { viewModel.updateIncludeFSPL(it) }
                )
                ParameterSwitch(
                    label = "Include Rain Loss",
                    checked = uiState.pathParams.includeRainLoss,
                    onCheckedChange = { viewModel.updateIncludeRain(it) }
                )
            }

            ParameterInputCard(title = "Receiver Parameters") {
                ParameterInputField(
                    label = "RX Sensitivity",
                    value = uiState.receiverParams.sensitivity.toString(),
                    onValueChange = { viewModel.updateRxSensitivity(it.toDoubleOrNull() ?: -80.0) },
                    suffix = "dBm"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "RX Antenna Gain",
                    value = uiState.receiverParams.antennaGain.toString(),
                    onValueChange = { viewModel.updateRxGain(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dBi"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "RX Cable Loss",
                    value = uiState.receiverParams.cableLoss.toString(),
                    onValueChange = { viewModel.updateRxCableLoss(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dB"
                )
            }

            Button(
                onClick = { viewModel.calculate() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate Link Budget")
            }

            uiState.calculationResult?.let { result ->
                ResultCard(result = result)

                BudgetWaterfallChart(result = result)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
```

- [ ] **Step 4: 创建 CalculatorViewModel.kt**

```kotlin
package com.rflink.budget.presentation.calculator

import androidx.lifecycle.ViewModel
import com.rflink.budget.calculation.LinkBudgetCalculator
import com.rflink.budget.domain.model.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class CalculatorUiState(
    val transmitterParams: TransmitterParams = TransmitterParams(),
    val receiverParams: ReceiverParams = ReceiverParams(),
    val pathParams: PathParams = PathParams(),
    val calculationResult: CalculationResult? = null
)

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val calculator: LinkBudgetCalculator
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    fun updateTxPower(value: Double) {
        _uiState.update {
            it.copy(transmitterParams = it.transmitterParams.copy(power = value))
        }
    }

    fun updateTxGain(value: Double) {
        _uiState.update {
            it.copy(transmitterParams = it.transmitterParams.copy(antennaGain = value))
        }
    }

    fun updateTxCableLoss(value: Double) {
        _uiState.update {
            it.copy(transmitterParams = it.transmitterParams.copy(cableLoss = value))
        }
    }

    fun updateRxSensitivity(value: Double) {
        _uiState.update {
            it.copy(receiverParams = it.receiverParams.copy(sensitivity = value))
        }
    }

    fun updateRxGain(value: Double) {
        _uiState.update {
            it.copy(receiverParams = it.receiverParams.copy(antennaGain = value))
        }
    }

    fun updateRxCableLoss(value: Double) {
        _uiState.update {
            it.copy(receiverParams = it.receiverParams.copy(cableLoss = value))
        }
    }

    fun updateDistance(value: Double) {
        _uiState.update {
            it.copy(pathParams = it.pathParams.copy(distanceKm = value))
        }
    }

    fun updateFrequency(value: Double) {
        _uiState.update {
            it.copy(
                transmitterParams = it.transmitterParams.copy(frequencyMHz = value),
                receiverParams = it.receiverParams.copy(frequencyMHz = value)
            )
        }
    }

    fun updateIncludeFSPL(include: Boolean) {
        _uiState.update {
            it.copy(pathParams = it.pathParams.copy(includeFreeSpaceLoss = include))
        }
    }

    fun updateIncludeRain(include: Boolean) {
        _uiState.update {
            it.copy(pathParams = it.pathParams.copy(includeRainLoss = include))
        }
    }

    fun calculate() {
        val state = _uiState.value
        val config = LinkConfig(
            transmitter = state.transmitterParams,
            receiver = state.receiverParams,
            pathParams = state.pathParams
        )
        val result = calculator.calculateLink(config)
        _uiState.update { it.copy(calculationResult = result) }
    }
}
```

- [ ] **Step 5: 创建 ProjectDetailScreen.kt**

```kotlin
package com.rflink.budget.presentation.project

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.rflink.budget.presentation.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectDetailScreen(
    projectId: String,
    onBack: () -> Unit,
    viewModel: ProjectDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(projectId) {
        viewModel.loadProject(projectId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.project?.name ?: "Project") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                uiState.budgetBreakdown?.let { breakdown ->
                    ResultCard(
                        result = breakdown.uplinkResult,
                        title = "Uplink"
                    )

                    ResultCard(
                        result = breakdown.downlinkResult,
                        title = "Downlink"
                    )

                    BudgetWaterfallChart(result = breakdown.uplinkResult)
                    BudgetWaterfallChart(result = breakdown.downlinkResult)
                } ?: run {
                    Text("Load a project to view results")
                }
            }
        }
    }
}
```

- [ ] **Step 6: 创建 ChartScreen.kt**

```kotlin
package com.rflink.budget.presentation.visualization

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChartScreen(
    viewModel: ChartViewModel = androidx.hilt.navigation.compose.hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Visualization") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            if (uiState.hasData) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Link Budget Charts",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = "Select a project from the Projects tab to view charts.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            } else {
                Text(
                    text = "No calculation data available.\nGo to Calculator tab to perform calculations.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
```

- [ ] **Step 7: 创建 SettingsScreen.kt**

```kotlin
package com.rflink.budget.presentation.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    var darkModeEnabled by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Appearance",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Dark Mode")
                        Switch(
                            checked = darkModeEnabled,
                            onCheckedChange = { darkModeEnabled = it }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Data",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedButton(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Export All Projects")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Import Projects")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Clear All Data", color = MaterialTheme.colorScheme.error)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "About",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "RF Link Budget Calculator",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = "Version 1.0.0",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "A professional RF link budget calculation tool for wireless communication engineers.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
```

- [ ] **Step 8: 创建 MainActivity.kt**

```kotlin
package com.rflink.budget

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.rflink.budget.presentation.navigation.AppNavigation
import com.rflink.budget.presentation.theme.RFLinkBudgetTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RFLinkBudgetTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}
```

---

### Phase 5: 测试与完善 (Week 6)

#### Task 10: 单元测试

**Files:**
- Create: `app/src/test/java/com/rflink/budget/calculation/LinkBudgetCalculatorTest.kt`
- Create: `app/src/test/java/com/rflink/budget/calculation/pathloss/PathLossTest.kt`

- [ ] **Step 1: 创建 LinkBudgetCalculatorTest.kt**

```kotlin
package com.rflink.budget.calculation

import com.rflink.budget.domain.model.*
import org.junit.Assert.*
import org.junit.Test

class LinkBudgetCalculatorTest {

    private val calculator = LinkBudgetCalculator()

    @Test
    fun `calculateLink returns positive link margin for strong signal`() {
        val config = LinkConfig(
            transmitter = TransmitterParams(
                power = 30.0,
                antennaGain = 20.0,
                cableLoss = 1.0,
                frequencyMHz = 5800.0
            ),
            receiver = ReceiverParams(
                sensitivity = -80.0,
                antennaGain = 20.0,
                cableLoss = 1.0,
                frequencyMHz = 5800.0
            ),
            pathParams = PathParams(
                distanceKm = 1.0,
                includeFreeSpaceLoss = true
            )
        )

        val result = calculator.calculateLink(config)

        assertTrue(result.linkMarginDb > 0)
        assertTrue(result.isLinkViable)
    }

    @Test
    fun `calculateLink returns negative link margin for weak signal`() {
        val config = LinkConfig(
            transmitter = TransmitterParams(
                power = 0.0,
                antennaGain = 0.0,
                cableLoss = 5.0,
                frequencyMHz = 5800.0
            ),
            receiver = ReceiverParams(
                sensitivity = -80.0,
                antennaGain = 0.0,
                cableLoss = 5.0,
                frequencyMHz = 5800.0
            ),
            pathParams = PathParams(
                distanceKm = 10.0,
                includeFreeSpaceLoss = true
            )
        )

        val result = calculator.calculateLink(config)

        assertTrue(result.linkMarginDb < 0)
        assertFalse(result.isLinkViable)
    }

    @Test
    fun `received power decreases with distance`() {
        val shortConfig = createConfig(distanceKm = 1.0)
        val longConfig = createConfig(distanceKm = 10.0)

        val shortResult = calculator.calculateLink(shortConfig)
        val longResult = calculator.calculateLink(longConfig)

        assertTrue(shortResult.receivedPowerDbm > longResult.receivedPowerDbm)
    }

    @Test
    fun `received power increases with antenna gain`() {
        val lowGainTx = createConfig(txGain = 10.0)
        val highGainTx = createConfig(txGain = 30.0)

        val lowGainResult = calculator.calculateLink(lowGainTx)
        val highGainResult = calculator.calculateLink(highGainTx)

        assertTrue(highGainResult.receivedPowerDbm > lowGainResult.receivedPowerDbm)
        assertEquals(20.0, highGainResult.receivedPowerDbm - lowGainResult.receivedPowerDbm, 0.01)
    }

    private fun createConfig(
        distanceKm: Double = 1.0,
        txGain: Double = 20.0
    ): LinkConfig {
        return LinkConfig(
            transmitter = TransmitterParams(
                power = 30.0,
                antennaGain = txGain,
                cableLoss = 1.0,
                frequencyMHz = 5800.0
            ),
            receiver = ReceiverParams(
                sensitivity = -80.0,
                antennaGain = 20.0,
                cableLoss = 1.0,
                frequencyMHz = 5800.0
            ),
            pathParams = PathParams(
                distanceKm = distanceKm,
                includeFreeSpaceLoss = true
            )
        )
    }
}
```

- [ ] **Step 2: 创建 PathLossTest.kt**

```kotlin
package com.rflink.budget.calculation.pathloss

import org.junit.Assert.*
import org.junit.Test

class PathLossTest {

    @Test
    fun `free space loss increases with frequency`() {
        val lowFreqLoss = FreeSpaceLoss.calculate(2400.0, 1.0)
        val highFreqLoss = FreeSpaceLoss.calculate(5800.0, 1.0)

        assertTrue(highFreqLoss > lowFreqLoss)
    }

    @Test
    fun `free space loss increases with distance`() {
        val shortDistanceLoss = FreeSpaceLoss.calculate(5800.0, 1.0)
        val longDistanceLoss = FreeSpaceLoss.calculate(5800.0, 10.0)

        assertTrue(longDistanceLoss > shortDistanceLoss)
    }

    @Test
    fun `free space loss formula is correct for 1km at 1GHz`() {
        val loss = FreeSpaceLoss.calculate(1000.0, 1.0)
        val expected = 20 * kotlin.math.log10(1.0) + 20 * kotlin.math.log10(1.0) + 32.44

        assertEquals(expected, loss, 0.01)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `free space loss throws for negative frequency`() {
        FreeSpaceLoss.calculate(-1000.0, 1.0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `free space loss throws for zero distance`() {
        FreeSpaceLoss.calculate(5800.0, 0.0)
    }
}
```

#### Task 11: 构建验证

- [ ] **Step 1: 运行 assembleDebug**

Run: `./gradlew assembleDebug`
Expected: BUILD SUCCESSFUL

- [ ] **Step 2: 运行单元测试**

Run: `./gradlew testDebugUnitTest`
Expected: All tests passed

- [ ] **Step 3: 检查 APK 输出**

Run: `ls -la app/build/outputs/apk/debug/`
Expected: `app-debug.apk` exists

---

## 4. 开发进度里程碑

| 阶段 | 周次 | 交付物 |
|------|------|--------|
| Phase 1: 项目基础搭建 | Week 1 | 项目结构、依赖配置、主题 |
| Phase 2: 数据层实现 | Week 2 | 领域模型、Room DB、Repository |
| Phase 3: 业务逻辑层 | Week 3 | 计算引擎、UseCase |
| Phase 4: UI 层实现 | Week 4-5 | 导航、组件、页面 |
| Phase 5: 测试与完善 | Week 6 | 单元测试、构建验证 |

---

## 5. 自检清单

### Spec 覆盖检查

- [x] 项目管理功能 (创建、编辑、删除、搜索)
- [x] 链路计算功能 (发射机、接收机、路径参数)
- [x] 可视化功能 (瀑布图)
- [x] 辅助工具 (计算器)
- [x] 数据存储 (Room Database)
- [x] 导出功能 (PDF/JSON 占位)

### 占位符扫描

- [ ] 无 "TBD" 或 "TODO"
- [ ] 无 "implement later"
- [ ] 无未填充的功能描述
- [ ] 所有代码块完整

### 类型一致性

- [ ] TransmitterParams 和 ReceiverParams 字段匹配
- [ ] PathParams 命名一致
- [ ] CalculationResult 字段使用正确
- [ ] Repository 接口与实现签名一致

---

**开发计划编写完成**
