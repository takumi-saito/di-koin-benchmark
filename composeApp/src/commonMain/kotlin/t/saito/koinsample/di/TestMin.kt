package t.saito.koinsample.di

/**
 * 最小構成のテストクラス（依存関係なし）
 *
 * Koin DI のベースラインベンチマークとして使用
 */
class TestMin {
    val message: String = "TestMin: 依存関係なし"

    fun execute(): String {
        return "TestMin executed successfully"
    }
}
