# 実装指示書（Claude Code向け）

**テーマ：最小構成KoinのDIパフォーマンスを検証するサンプル**
**パッケージ名：`t.saito.koinsample`**

---

## 🎯 目的

**Koin** を同一ドメインで比較できる最小サンプルを作成する。
* koinの特徴：処理が到達した時点で依存関係を解決しインスタンスを生成する

## 比較観点：
* 依存するクラスが多さと深さによる影響
  * ビルド時間：プロジェクトのビルドにかかる時間
  * ランタイムパフォーマンス：インスタンス生成時間

## 構成
深さと広さを変えた以下のクラスを用意し、ビルドにかかる時間とインスタンス生成にかかる時間を計測する。
- TestMin.kt（依存なし）
### 深さ
- TestDeep.kt
  - TestDeep1.kt
    - TestDeep2.kt
      - TestDeep3.kt
        - TestDeep4.kt
          - TestDeep5.kt
            - TestDeep6.kt
              - TestDeep7.kt
                - TestDeep8.kt
                  - TestDeep9.kt
                    - TestDeep10.kt
### 広さ
- TestThick.kt
  - TestThick1.kt
  - TestThick2.kt
  - TestThick3.kt
  - TestThick4.kt
  - TestThick5.kt
  - TestThick6.kt
  - TestThick7.kt
  - TestThick8.kt
  - TestThick9.kt
  - TestThick10.kt

### ツリー構造（深さ × 広さ）
- TestMixed.kt（10ブランチ × 各10階層 = 111クラス）
  - MixedBranch1.kt → Branch1Layer1 → ... → Branch1Layer10
  - MixedBranch2.kt → Branch2Layer1 → ... → Branch2Layer10
  - ...（10ブランチ分繰り返し）
  - MixedBranch10.kt → Branch10Layer1 → ... → Branch10Layer10

---

## 📋 実装計画（Phase 1〜4）

### Phase 1: プロジェクトセットアップと基本構造

#### 1.1 プロジェクト初期化
- Kotlin Multiplatform Wizard または Compose Multiplatform テンプレートからプロジェクト作成
- プロジェクト名: `KoinSample`
- パッケージ名: `t.saito.koinsample`
- ターゲット: `androidTarget()`, `iosArm64()`, `iosSimulatorArm64()`

#### 1.2 依存関係設定（gradle/libs.versions.toml）
```toml
[versions]
kotlin = "2.2.20"
compose = "1.9.1"
koin = "4.0.0"
agp = "8.11.2"
lifecycleViewmodelCompose = "2.9.5"

[libraries]
koin-core = { module = "io.insert-koin:koin-core", version.ref = "koin" }
koin-compose = { module = "io.insert-koin:koin-compose", version.ref = "koin" }
lifecycle-viewmodel-compose = { group = "org.jetbrains.androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycleViewmodelCompose" }

[plugins]
androidApplication = { id = "com.android.application", version.ref = "agp" }
kotlinMultiplatform = { id = "org.jetbrains.kotlin.multiplatform", version.ref = "kotlin" }
composeMultiplatform = { id = "org.jetbrains.compose", version.ref = "compose" }
composeCompiler = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
```

#### 1.3 composeApp/build.gradle.kts 設定
```kotlin
commonMain.dependencies {
    implementation(compose.runtime)
    implementation(compose.foundation)
    implementation(compose.material3)
    implementation(compose.components.resources)
    implementation(compose.components.uiToolingPreview)
    implementation(libs.lifecycle.viewmodel.compose)

    // Koin
    implementation(libs.koin.core)
    implementation(libs.koin.compose)
}

androidMain.dependencies {
    implementation(compose.uiTooling)
    implementation(libs.androidx.activity.compose)
}
```

#### 1.4 基本ファイル作成
- `composeApp/src/commonMain/kotlin/t/saito/koinsample/App.kt` - メイン UI
- `composeApp/src/commonMain/kotlin/t/saito/koinsample/Platform.kt` - expect 宣言
- `composeApp/src/androidMain/kotlin/t/saito/koinsample/MainActivity.kt` - Android エントリーポイント
- `composeApp/src/androidMain/kotlin/t/saito/koinsample/Platform.android.kt` - actual 実装
- `composeApp/src/iosMain/kotlin/t/saito/koinsample/MainViewController.kt` - iOS エントリーポイント
- `composeApp/src/iosMain/kotlin/t/saito/koinsample/Platform.ios.kt` - actual 実装

#### 1.5 Koin 初期化
**MainActivity.kt（Android）**:
```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KoinApplication(application = { modules(appModule) }) {
                App()
            }
        }
    }
}
```

**MainViewController.kt（iOS）**:
```kotlin
fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin {
            modules(appModule)
        }
    }
) {
    App()
}
```

---

### Phase 2: ベンチマーククラスの実装

#### 2.1 TestMin - 依存関係なしのベースライン
**ファイル**: `composeApp/src/commonMain/kotlin/t/saito/koinsample/di/TestMin.kt`

```kotlin
package t.saito.koinsample.di

/**
 * 依存関係なしのベースラインクラス
 * ベンチマークの基準値を測定するために使用
 */
class TestMin {
    val message: String = "TestMin"

    fun execute(): String {
        return "TestMin executed"
    }
}
```

**AppModule 登録**:
```kotlin
val appModule = module {
    factory { TestMin() }
}
```

#### 2.2 TestDeep - 深さ10階層の依存チェーン
**ファイル**: `composeApp/src/commonMain/kotlin/t/saito/koinsample/di/TestDeep.kt`

11個のクラスを定義：
```kotlin
package t.saito.koinsample.di

// 最下層（依存なし）
class TestDeep10 {
    val message = "TestDeep10"
}

// 9階層目
class TestDeep9(val deep10: TestDeep10) {
    val message = "TestDeep9"
}

// ... 同様に TestDeep8 〜 TestDeep1 を定義

// トップレベル
class TestDeep(val deep1: TestDeep1) {
    val message = "TestDeep"
    fun execute(): String = "TestDeep executed with $deep1"
}
```

**AppModule 登録**（逆順で登録）:
```kotlin
val appModule = module {
    factory { TestDeep10() }
    factory { TestDeep9(get()) }
    factory { TestDeep8(get()) }
    // ... 続けて TestDeep1 まで
    factory { TestDeep(get()) }
}
```

#### 2.3 TestThick - 広さ10個の並列依存
**ファイル**: `composeApp/src/commonMain/kotlin/t/saito/koinsample/di/TestThick.kt`

11個のクラスを定義：
```kotlin
package t.saito.koinsample.di

// 10個の独立したクラス（依存なし）
class TestThick1 { val message = "TestThick1" }
class TestThick2 { val message = "TestThick2" }
// ... TestThick3 〜 TestThick10

// トップレベル（10個の依存）
class TestThick(
    val thick1: TestThick1,
    val thick2: TestThick2,
    val thick3: TestThick3,
    val thick4: TestThick4,
    val thick5: TestThick5,
    val thick6: TestThick6,
    val thick7: TestThick7,
    val thick8: TestThick8,
    val thick9: TestThick9,
    val thick10: TestThick10
) {
    val message = "TestThick"
    fun execute(): String = "TestThick executed with 10 dependencies"
}
```

**AppModule 登録**:
```kotlin
val appModule = module {
    factory { TestThick1() }
    factory { TestThick2() }
    // ... TestThick3 〜 TestThick10
    factory { TestThick(get(), get(), get(), get(), get(), get(), get(), get(), get(), get()) }
}
```

---

### Phase 3: TestMixed（ツリー構造）の実装

#### 3.1 クラス設計
TestMixed は以下の111個のクラスで構成：
- 1個のルートクラス（`TestMixed`）
- 10個のブランチクラス（`MixedBranch1` 〜 `MixedBranch10`）
- 100個の階層ノード（各ブランチに10階層 × 10ブランチ）

#### 3.2 ファイル構成
**ファイル**: `composeApp/src/commonMain/kotlin/t/saito/koinsample/di/TestMixed.kt`

各ブランチを以下のパターンで実装：
```kotlin
package t.saito.koinsample.di

// Branch 1 - 10階層のチェーン
class Branch1Layer10 { val message = "Branch1Layer10" }
class Branch1Layer9(val layer10: Branch1Layer10) { val message = "Branch1Layer9" }
class Branch1Layer8(val layer9: Branch1Layer9) { val message = "Branch1Layer8" }
// ... Branch1Layer7 〜 Branch1Layer2
class Branch1Layer1(val layer2: Branch1Layer2) { val message = "Branch1Layer1" }

// ブランチのトップレベル
class MixedBranch1(val layer1: Branch1Layer1) {
    val message = "MixedBranch1"
}

// 同様に Branch2 〜 Branch10 を実装（100個のクラス）

// TestMixed トップレベル
class TestMixed(
    val branch1: MixedBranch1,
    val branch2: MixedBranch2,
    val branch3: MixedBranch3,
    val branch4: MixedBranch4,
    val branch5: MixedBranch5,
    val branch6: MixedBranch6,
    val branch7: MixedBranch7,
    val branch8: MixedBranch8,
    val branch9: MixedBranch9,
    val branch10: MixedBranch10
) {
    val message = "TestMixed"
    fun execute(): String = "TestMixed executed with 10 branches × 10 layers"
}
```

#### 3.3 AppModule 登録（111個の factory）
**パターン**: 各ブランチは最下層（Layer10）から順に登録

```kotlin
val appModule = module {
    // Branch 1
    factory { Branch1Layer10() }
    factory { Branch1Layer9(get()) }
    factory { Branch1Layer8(get()) }
    // ... Branch1Layer7 〜 Branch1Layer2
    factory { Branch1Layer1(get()) }
    factory { MixedBranch1(get()) }

    // Branch 2
    factory { Branch2Layer10() }
    factory { Branch2Layer9(get()) }
    // ... Branch2Layer1 まで
    factory { MixedBranch2(get()) }

    // Branch 3 〜 Branch 10 も同様に

    // TestMixed トップレベル
    factory { TestMixed(get(), get(), get(), get(), get(), get(), get(), get(), get(), get()) }
}
```

---

### Phase 4: ベンチマーク測定とUI実装

#### 4.1 BenchmarkResult データクラス
**ファイル**: `composeApp/src/commonMain/kotlin/t/saito/koinsample/benchmark/BenchmarkResult.kt`

```kotlin
package t.saito.koinsample.benchmark

import kotlin.math.pow
import kotlin.math.round

/**
 * Double を指定された小数点以下の桁数にフォーマット
 * （Kotlin/Native 対応のため String.format() は使用しない）
 */
private fun Double.toFixed(decimals: Int): String {
    val multiplier = 10.0.pow(decimals)
    val rounded = round(this * multiplier) / multiplier
    return rounded.toString()
}

data class BenchmarkResult(
    val iterations: Int,
    val avgTimeNanos: Double,
    val minTimeNanos: Long,
    val maxTimeNanos: Long,
    val stdDevNanos: Double
) {
    val avgTimeMillis: Double get() = avgTimeNanos / 1_000_000.0
    val avgTimeMicros: Double get() = avgTimeNanos / 1_000.0
    val stdDevMillis: Double get() = stdDevNanos / 1_000_000.0

    fun formatSummary(): String {
        return buildString {
            appendLine("実行回数: $iterations 回")
            appendLine("平均: ${avgTimeMicros.toFixed(3)} μs (${avgTimeMillis.toFixed(6)} ms)")
            appendLine("最小: ${(minTimeNanos / 1_000.0).toFixed(3)} μs")
            appendLine("最大: ${(maxTimeNanos / 1_000.0).toFixed(3)} μs")
            appendLine("標準偏差: ${(stdDevNanos / 1_000.0).toFixed(3)} μs")
        }
    }

    fun formatCompact(): String {
        return "平均: ${avgTimeMicros.toFixed(3)} μs ± ${(stdDevNanos / 1_000.0).toFixed(3)} μs"
    }
}
```

#### 4.2 BenchmarkUtil 測定ユーティリティ
**ファイル**: `composeApp/src/commonMain/kotlin/t/saito/koinsample/benchmark/BenchmarkUtil.kt`

```kotlin
package t.saito.koinsample.benchmark

import kotlin.time.measureTime

object BenchmarkUtil {
    /**
     * 指定回数実行して平均時間とバリエーションを計測
     *
     * @param iterations 実行回数（デフォルト: 1000回）
     * @param block 測定対象の処理
     */
    fun measure(iterations: Int = 1000, block: () -> Unit): BenchmarkResult {
        val times = mutableListOf<Long>()

        // ウォームアップ（JIT コンパイラ最適化のため）
        repeat(100) {
            block()
        }

        // 実測定（measureTime で Duration を取得）
        repeat(iterations) {
            val duration = measureTime {
                block()
            }
            times.add(duration.inWholeNanoseconds)
        }

        // 統計計算
        val avgNanos = times.average()
        val minNanos = times.minOrNull() ?: 0L
        val maxNanos = times.maxOrNull() ?: 0L
        val stdDevNanos = calculateStdDev(times, avgNanos)

        return BenchmarkResult(
            iterations = iterations,
            avgTimeNanos = avgNanos,
            minTimeNanos = minNanos,
            maxTimeNanos = maxNanos,
            stdDevNanos = stdDevNanos
        )
    }

    /**
     * 標準偏差を計算
     */
    private fun calculateStdDev(times: List<Long>, avg: Double): Double {
        if (times.isEmpty()) return 0.0
        val variance = times.map { (it - avg) * (it - avg) }.average()
        return kotlin.math.sqrt(variance)
    }
}
```

#### 4.3 BenchmarkScreen UI 実装
**ファイル**: `composeApp/src/commonMain/kotlin/t/saito/koinsample/ui/BenchmarkScreen.kt`

```kotlin
package t.saito.koinsample.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.KoinContext
import t.saito.koinsample.benchmark.BenchmarkResult
import t.saito.koinsample.benchmark.BenchmarkUtil
import t.saito.koinsample.di.*

@Composable
fun BenchmarkScreen() {
    var runningTest by remember { mutableStateOf<String?>(null) }
    var testMinResult by remember { mutableStateOf<BenchmarkResult?>(null) }
    var testDeepResult by remember { mutableStateOf<BenchmarkResult?>(null) }
    var testThickResult by remember { mutableStateOf<BenchmarkResult?>(null) }
    var testMixedResult by remember { mutableStateOf<BenchmarkResult?>(null) }

    KoinContext {
        val koin = org.koin.compose.getKoin()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Koin DI パフォーマンスベンチマーク",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // TestMin
            BenchmarkCard(
                title = "TestMin（ベースライン）",
                description = "依存関係なし - 1インスタンス生成",
                result = testMinResult,
                isRunning = runningTest == "TestMin",
                onRunClick = {
                    runningTest = "TestMin"
                    testMinResult = runTestMinBenchmark(koin)
                    runningTest = null
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // TestDeep
            BenchmarkCard(
                title = "TestDeep（深さ10階層）",
                description = "依存チェーン - 11インスタンス生成",
                result = testDeepResult,
                isRunning = runningTest == "TestDeep",
                onRunClick = {
                    runningTest = "TestDeep"
                    testDeepResult = runTestDeepBenchmark(koin)
                    runningTest = null
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // TestThick
            BenchmarkCard(
                title = "TestThick（広さ10並列）",
                description = "並列依存 - 11インスタンス生成",
                result = testThickResult,
                isRunning = runningTest == "TestThick",
                onRunClick = {
                    runningTest = "TestThick"
                    testThickResult = runTestThickBenchmark(koin)
                    runningTest = null
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // TestMixed
            BenchmarkCard(
                title = "TestMixed（ツリー構造）",
                description = "10ブランチ × 各10階層 - 111インスタンス生成",
                result = testMixedResult,
                isRunning = runningTest == "TestMixed",
                onRunClick = {
                    runningTest = "TestMixed"
                    testMixedResult = runTestMixedBenchmark(koin)
                    runningTest = null
                }
            )
        }
    }
}

@Composable
private fun BenchmarkCard(
    title: String,
    description: String,
    result: BenchmarkResult?,
    isRunning: Boolean,
    onRunClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onRunClick,
                enabled = !isRunning,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isRunning) "測定中..." else "ベンチマーク実行")
            }

            result?.let {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = it.formatSummary(),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}

// ベンチマーク実行関数
private fun runTestMinBenchmark(koin: org.koin.core.Koin): BenchmarkResult {
    return BenchmarkUtil.measure(iterations = 1000) {
        val instance: TestMin = koin.get()
        instance.execute()
    }
}

private fun runTestDeepBenchmark(koin: org.koin.core.Koin): BenchmarkResult {
    return BenchmarkUtil.measure(iterations = 1000) {
        val instance: TestDeep = koin.get()
        instance.execute()
    }
}

private fun runTestThickBenchmark(koin: org.koin.core.Koin): BenchmarkResult {
    return BenchmarkUtil.measure(iterations = 1000) {
        val instance: TestThick = koin.get()
        instance.execute()
    }
}

private fun runTestMixedBenchmark(koin: org.koin.core.Koin): BenchmarkResult {
    return BenchmarkUtil.measure(iterations = 1000) {
        val instance: TestMixed = koin.get()
        instance.execute()
    }
}
```

#### 4.4 App.kt にナビゲーション追加
メイン画面からベンチマーク画面への遷移を実装：

```kotlin
@Composable
fun App() {
    var showBenchmark by remember { mutableStateOf(false) }

    MaterialTheme {
        if (showBenchmark) {
            BenchmarkScreen()
        } else {
            // メイン画面
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Koin Sample App")
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { showBenchmark = true }) {
                    Text("📊 ベンチマーク画面へ")
                }
            }
        }
    }
}
```

---

## 🧪 テスト実行方法

### ベンチマーク測定
1. アプリを起動（Android または iOS）
2. "📊 ベンチマーク画面へ" をタップ
3. 各ベンチマークの "ベンチマーク実行" ボタンをタップ
4. 結果が表示される（平均時間、標準偏差など）

### ビルド時間測定
```bash
# クリーンビルド
./gradlew clean
time ./gradlew :composeApp:assembleDebug
```

---

## 📊 期待される測定結果の例

**TestMin（ベースライン）**:
- 平均: 約 0.5 μs（依存解決なし）

**TestDeep（深さ10階層）**:
- 平均: 約 5-10 μs（11インスタンス、チェーン依存）

**TestThick（広さ10並列）**:
- 平均: 約 5-10 μs（11インスタンス、並列依存）

**TestMixed（ツリー構造）**:
- 平均: 約 50-100 μs（111インスタンス、複雑な依存グラフ）

※ 実際の値はデバイス性能に依存します

---

## ⚠️ 重要な実装上の注意点

### factory vs single の使い分け
- **factory**: 毎回新しいインスタンスを生成（ベンチマークに必須）
- **single**: シングルトン（キャッシュされるため測定に不適切）

### Kotlin/Native 対応（iOS）
- `String.format()` は使用不可 → `Double.toFixed()` で代替
- `measureNanoTime()` より `measureTime()` を使用
- JVM 専用 API を避ける

### ベンチマーク測定の精度
- ウォームアップ 100 回で JIT 最適化
- 1000 回反復で統計的信頼性を確保
- Release ビルドで測定（Debug はオーバーヘッドが大きい）

---

## 🔧 トラブルシューティング

### ビルドエラー: Unresolved reference
→ Gradle Sync を実行、キャッシュをクリア（`./gradlew clean --no-build-cache`）

### iOS ビルドエラー: String.format
→ JVM 専用 API を使用している箇所を代替実装に置き換える

### ベンチマーク結果が不安定
→ デバイスを再起動してクリーンな状態で測定、Release ビルドで測定