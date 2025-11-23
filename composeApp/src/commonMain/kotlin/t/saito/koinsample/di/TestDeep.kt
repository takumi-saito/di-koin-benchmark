package t.saito.koinsample.di

/**
 * 深さベンチマーク: 10階層の依存関係チェーン
 *
 * TestDeep -> TestDeep1 -> TestDeep2 -> ... -> TestDeep10
 */

// 最下層（依存なし）
class TestDeep10 {
    val message: String = "TestDeep10: 最下層"
    fun execute(): String = "TestDeep10 executed"
}

// 第9層（TestDeep10 に依存）
class TestDeep9(private val testDeep10: TestDeep10) {
    val message: String = "TestDeep9 -> ${testDeep10.message}"
    fun execute(): String = "TestDeep9 -> ${testDeep10.execute()}"
}

// 第8層
class TestDeep8(private val testDeep9: TestDeep9) {
    val message: String = "TestDeep8 -> ${testDeep9.message}"
    fun execute(): String = "TestDeep8 -> ${testDeep9.execute()}"
}

// 第7層
class TestDeep7(private val testDeep8: TestDeep8) {
    val message: String = "TestDeep7 -> ${testDeep8.message}"
    fun execute(): String = "TestDeep7 -> ${testDeep8.execute()}"
}

// 第6層
class TestDeep6(private val testDeep7: TestDeep7) {
    val message: String = "TestDeep6 -> ${testDeep7.message}"
    fun execute(): String = "TestDeep6 -> ${testDeep7.execute()}"
}

// 第5層
class TestDeep5(private val testDeep6: TestDeep6) {
    val message: String = "TestDeep5 -> ${testDeep6.message}"
    fun execute(): String = "TestDeep5 -> ${testDeep6.execute()}"
}

// 第4層
class TestDeep4(private val testDeep5: TestDeep5) {
    val message: String = "TestDeep4 -> ${testDeep5.message}"
    fun execute(): String = "TestDeep4 -> ${testDeep5.execute()}"
}

// 第3層
class TestDeep3(private val testDeep4: TestDeep4) {
    val message: String = "TestDeep3 -> ${testDeep4.message}"
    fun execute(): String = "TestDeep3 -> ${testDeep4.execute()}"
}

// 第2層
class TestDeep2(private val testDeep3: TestDeep3) {
    val message: String = "TestDeep2 -> ${testDeep3.message}"
    fun execute(): String = "TestDeep2 -> ${testDeep3.execute()}"
}

// 第1層
class TestDeep1(private val testDeep2: TestDeep2) {
    val message: String = "TestDeep1 -> ${testDeep2.message}"
    fun execute(): String = "TestDeep1 -> ${testDeep2.execute()}"
}

// トップ層（エントリーポイント）
class TestDeep(private val testDeep1: TestDeep1) {
    val message: String = "TestDeep -> ${testDeep1.message}"
    fun execute(): String = "TestDeep -> ${testDeep1.execute()}"
}
