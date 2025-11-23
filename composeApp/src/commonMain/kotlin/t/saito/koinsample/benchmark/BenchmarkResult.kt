package t.saito.koinsample.benchmark

import kotlin.math.pow
import kotlin.math.round

/**
 * Double を指定された小数点以下の桁数にフォーマット
 */
private fun Double.toFixed(decimals: Int): String {
    val multiplier = 10.0.pow(decimals)
    val rounded = round(this * multiplier) / multiplier
    return rounded.toString()
}

/**
 * ベンチマーク測定結果
 *
 * @property iterations 実行回数
 * @property avgTimeNanos 平均時間（ナノ秒）
 * @property minTimeNanos 最小時間（ナノ秒）
 * @property maxTimeNanos 最大時間（ナノ秒）
 * @property stdDevNanos 標準偏差（ナノ秒）
 */
data class BenchmarkResult(
    val iterations: Int,
    val avgTimeNanos: Double,
    val minTimeNanos: Long,
    val maxTimeNanos: Long,
    val stdDevNanos: Double
) {
    /**
     * 平均時間をミリ秒で取得
     */
    val avgTimeMillis: Double
        get() = avgTimeNanos / 1_000_000.0

    /**
     * 平均時間をマイクロ秒で取得
     */
    val avgTimeMicros: Double
        get() = avgTimeNanos / 1_000.0

    /**
     * 標準偏差をミリ秒で取得
     */
    val stdDevMillis: Double
        get() = stdDevNanos / 1_000_000.0

    /**
     * 結果を人間が読みやすい形式でフォーマット
     */
    fun formatSummary(): String {
        return buildString {
            appendLine("実行回数: $iterations 回")
            appendLine("平均: ${avgTimeMicros.toFixed(3)} μs (${avgTimeMillis.toFixed(6)} ms)")
            appendLine("最小: ${(minTimeNanos / 1_000.0).toFixed(3)} μs")
            appendLine("最大: ${(maxTimeNanos / 1_000.0).toFixed(3)} μs")
            appendLine("標準偏差: ${(stdDevNanos / 1_000.0).toFixed(3)} μs")
        }
    }

    /**
     * 簡易表示用（1行）
     */
    fun formatCompact(): String {
        return "平均: ${avgTimeMicros.toFixed(3)} μs ± ${(stdDevNanos / 1_000.0).toFixed(3)} μs"
    }
}
