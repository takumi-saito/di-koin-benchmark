package t.saito.koinsample.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.getKoin
import t.saito.koinsample.benchmark.BenchmarkResult
import t.saito.koinsample.benchmark.BenchmarkUtil
import t.saito.koinsample.di.TestMin
import t.saito.koinsample.di.TestDeep
import t.saito.koinsample.di.TestThick
import t.saito.koinsample.di.TestMixed

/**
 * Koin DI ベンチマーク画面
 *
 * 依存関係の深さと広さによるパフォーマンス影響を測定
 */
@Composable
fun BenchmarkScreen() {
    val koin = getKoin()
    var testMinResult by remember { mutableStateOf<BenchmarkResult?>(null) }
    var testDeepResult by remember { mutableStateOf<BenchmarkResult?>(null) }
    var testThickResult by remember { mutableStateOf<BenchmarkResult?>(null) }
    var testMixedResult by remember { mutableStateOf<BenchmarkResult?>(null) }
    var runningTest by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Koin DI ベンチマーク",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "依存関係の解決とインスタンス生成のパフォーマンスを計測（factory: 毎回新規生成）",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        HorizontalDivider()

        // TestMin ベンチマーク
        BenchmarkCard(
            title = "TestMin（依存関係なし）",
            description = "ベースライン測定 - 依存なしの単純なインスタンス生成コスト",
            result = testMinResult,
            isRunning = runningTest == "TestMin",
            onRunClick = {
                runningTest = "TestMin"
                testMinResult = runTestMinBenchmark(koin)
                runningTest = null
            }
        )

        // TestDeep ベンチマーク
        BenchmarkCard(
            title = "TestDeep（深さ10階層）",
            description = "10階層の依存チェーンを毎回解決するコストを測定",
            result = testDeepResult,
            isRunning = runningTest == "TestDeep",
            onRunClick = {
                runningTest = "TestDeep"
                testDeepResult = runTestDeepBenchmark(koin)
                runningTest = null
            }
        )

        // TestThick ベンチマーク
        BenchmarkCard(
            title = "TestThick（広さ10並列）",
            description = "10個の並列依存を毎回解決するコストを測定",
            result = testThickResult,
            isRunning = runningTest == "TestThick",
            onRunClick = {
                runningTest = "TestThick"
                testThickResult = runTestThickBenchmark(koin)
                runningTest = null
            }
        )

        // TestMixed ベンチマーク
        BenchmarkCard(
            title = "TestMixed（広さ10 × 深さ10）",
            description = "ツリー構造: 10ブランチ × 各10階層 = 111インスタンス生成",
            result = testMixedResult,
            isRunning = runningTest == "TestMixed",
            onRunClick = {
                runningTest = "TestMixed"
                testMixedResult = runTestMixedBenchmark(koin)
                runningTest = null
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ビルド時間測定の説明
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "📊 ビルド時間測定",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "ターミナルで以下を実行してビルド時間を計測してください：",
                    style = MaterialTheme.typography.bodySmall
                )
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "./gradlew clean\n./gradlew :composeApp:assembleDebug",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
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
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Button(
                onClick = onRunClick,
                enabled = !isRunning,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (isRunning) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("測定中...")
                } else {
                    Text("ベンチマーク実行")
                }
            }

            result?.let {
                HorizontalDivider()
                Text(
                    text = "測定結果",
                    style = MaterialTheme.typography.titleSmall
                )
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = it.formatSummary(),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun BenchmarkPlaceholder(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * TestMin ベンチマーク実行
 */
private fun runTestMinBenchmark(koin: org.koin.core.Koin): BenchmarkResult {
    return BenchmarkUtil.measure(iterations = 1000) {
        val instance: TestMin = koin.get()
        instance.execute()
    }
}

/**
 * TestDeep ベンチマーク実行
 */
private fun runTestDeepBenchmark(koin: org.koin.core.Koin): BenchmarkResult {
    return BenchmarkUtil.measure(iterations = 1000) {
        val instance: TestDeep = koin.get()
        instance.execute()
    }
}

/**
 * TestThick ベンチマーク実行
 */
private fun runTestThickBenchmark(koin: org.koin.core.Koin): BenchmarkResult {
    return BenchmarkUtil.measure(iterations = 1000) {
        val instance: TestThick = koin.get()
        instance.execute()
    }
}

/**
 * TestMixed ベンチマーク実行
 */
private fun runTestMixedBenchmark(koin: org.koin.core.Koin): BenchmarkResult {
    return BenchmarkUtil.measure(iterations = 1000) {
        val instance: TestMixed = koin.get()
        instance.execute()
    }
}
