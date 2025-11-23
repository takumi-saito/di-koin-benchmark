package t.saito.koinsample.di

/**
 * 広さベンチマーク: 10個の並列依存関係
 *
 * TestThick は TestThick1 ~ TestThick10 の10個のクラスに依存
 */

// 依存クラス（並列）
class TestThick1 {
    val message: String = "TestThick1"
    fun execute(): String = "TestThick1 executed"
}

class TestThick2 {
    val message: String = "TestThick2"
    fun execute(): String = "TestThick2 executed"
}

class TestThick3 {
    val message: String = "TestThick3"
    fun execute(): String = "TestThick3 executed"
}

class TestThick4 {
    val message: String = "TestThick4"
    fun execute(): String = "TestThick4 executed"
}

class TestThick5 {
    val message: String = "TestThick5"
    fun execute(): String = "TestThick5 executed"
}

class TestThick6 {
    val message: String = "TestThick6"
    fun execute(): String = "TestThick6 executed"
}

class TestThick7 {
    val message: String = "TestThick7"
    fun execute(): String = "TestThick7 executed"
}

class TestThick8 {
    val message: String = "TestThick8"
    fun execute(): String = "TestThick8 executed"
}

class TestThick9 {
    val message: String = "TestThick9"
    fun execute(): String = "TestThick9 executed"
}

class TestThick10 {
    val message: String = "TestThick10"
    fun execute(): String = "TestThick10 executed"
}

// メインクラス（10個のクラスに並列依存）
class TestThick(
    private val testThick1: TestThick1,
    private val testThick2: TestThick2,
    private val testThick3: TestThick3,
    private val testThick4: TestThick4,
    private val testThick5: TestThick5,
    private val testThick6: TestThick6,
    private val testThick7: TestThick7,
    private val testThick8: TestThick8,
    private val testThick9: TestThick9,
    private val testThick10: TestThick10
) {
    val message: String = buildString {
        append("TestThick: [")
        append("${testThick1.message}, ")
        append("${testThick2.message}, ")
        append("${testThick3.message}, ")
        append("${testThick4.message}, ")
        append("${testThick5.message}, ")
        append("${testThick6.message}, ")
        append("${testThick7.message}, ")
        append("${testThick8.message}, ")
        append("${testThick9.message}, ")
        append("${testThick10.message}")
        append("]")
    }

    fun execute(): String {
        return "TestThick: ${testThick1.execute()}, ${testThick2.execute()}, " +
                "${testThick3.execute()}, ${testThick4.execute()}, ${testThick5.execute()}, " +
                "${testThick6.execute()}, ${testThick7.execute()}, ${testThick8.execute()}, " +
                "${testThick9.execute()}, ${testThick10.execute()}"
    }
}
