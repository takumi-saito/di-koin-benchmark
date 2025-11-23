package t.saito.koinsample.benchmark

import kotlin.time.measureTime

/**
 * ベンチマーク測定ユーティリティ
 *
 * インスタンス生成時間を高精度で計測
 */
object BenchmarkUtil {
    /**
     * 指定回数実行して平均時間とバリエーションを計測
     *
     * @param iterations 実行回数（デフォルト: 1000回）
     * @param block 測定対象の処理
     * @return 測定結果
     */
    fun measure(iterations: Int = 1000, block: () -> Unit): BenchmarkResult {
        val times = mutableListOf<Long>()

        // ウォームアップ（JIT コンパイラ最適化のため）
        repeat(100) {
            block()
        }

        // 実測定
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
