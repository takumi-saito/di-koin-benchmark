# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## プロジェクト概要

KoinSample は Kotlin Multiplatform + Compose Multiplatform を使用したクロスプラットフォームアプリケーションです。Android と iOS の両方をターゲットにし、**Koin 4.0.0** を使用した依存性注入（DI）のパフォーマンスベンチマークを実装しています。

### プロジェクトの目的

依存関係の**深さ**（10階層チェーン）と**広さ**（10個並列依存）が Koin DI のパフォーマンスに与える影響を測定します。

**測定対象**:
- **TestMin**: 依存関係なし（ベースライン）
- **TestDeep**: 10階層の依存チェーン
- **TestThick**: 10個の並列依存
- **TestMixed**: 10ブランチ × 各10階層（ツリー構造、111インスタンス）

**測定指標**:
- インスタンス生成時間（平均・最小・最大・標準偏差）
- ビルド時間（手動測定）

## アーキテクチャ

### マルチプラットフォーム構成

```
composeApp/src/
├── commonMain/       - 共通コード（Android & iOS）
│   └── kotlin/
│       ├── App.kt           - メイン UI コンポーネント
│       ├── Greeting.kt      - ビジネスロジック例
│       └── Platform.kt      - expect 宣言（プラットフォーム抽象化）
├── androidMain/      - Android 専用コード
│   └── kotlin/
│       ├── MainActivity.kt       - Android エントリーポイント
│       └── Platform.android.kt   - actual 実装（Android）
└── iosMain/          - iOS 専用コード
    └── kotlin/
        ├── MainViewController.kt - iOS エントリーポイント
        └── Platform.ios.kt       - actual 実装（iOS）
```

### expect/actual パターン

プラットフォーム固有の実装には Kotlin の `expect`/`actual` パターンを使用しています：

- `commonMain/Platform.kt` で `expect fun getPlatform()` を宣言
- `androidMain/Platform.android.kt` で `actual fun getPlatform()` を実装（Android SDK 情報を返す）
- `iosMain/Platform.ios.kt` で `actual fun getPlatform()` を実装（iOS デバイス情報を返す）

新しいプラットフォーム依存機能を追加する際は、このパターンに従ってください。

## ビルドとテスト

### Android

```bash
# Debug ビルド
./gradlew :composeApp:assembleDebug

# Release ビルド
./gradlew :composeApp:assembleRelease

# Android エミュレータで実行（Android Studio から）
# Run configuration を使用するか、直接 IDE の Run ボタンから実行
```

### iOS

```bash
# Xcode で iosApp ディレクトリを開いて実行
open iosApp/iosApp.xcodeproj

# または iOS Simulator で実行（IDE の Run configuration から）
```

### テスト

```bash
# 共通テスト実行
./gradlew :composeApp:test

# Android 専用テスト
./gradlew :composeApp:testDebugUnitTest
```

### クリーンビルド

```bash
# ビルドキャッシュをクリア
./gradlew clean

# Gradle キャッシュも含めて完全クリア
./gradlew clean --no-build-cache
```

## 依存関係管理

このプロジェクトは Version Catalog（`gradle/libs.versions.toml`）を使用しています。

### 新しい依存関係の追加方法

1. `gradle/libs.versions.toml` にバージョンとライブラリを追加：

```toml
[versions]
koin = "4.0.0"

[libraries]
koin-core = { module = "io.insert-koin:koin-core", version.ref = "koin" }
koin-compose = { module = "io.insert-koin:koin-compose", version.ref = "koin" }
```

2. `composeApp/build.gradle.kts` の `sourceSets` で依存関係を追加：

```kotlin
commonMain.dependencies {
    implementation(libs.koin.core)
    implementation(libs.koin.compose)
}
```

### 現在の主要な依存関係

- **Compose Multiplatform**: 1.9.1
- **Kotlin**: 2.2.20
- **AGP (Android Gradle Plugin)**: 8.11.2
- **Lifecycle ViewModel Compose**: 2.9.5
- **Target SDK**: Android 36 (Android 16)
- **Min SDK**: Android 24 (Android 7.0)

## Compose Multiplatform 開発

### リソース管理

Compose Multiplatform のリソースは `composeApp/src/commonMain/composeResources/` に配置します：

```kotlin
// リソース使用例
import koinsample.composeapp.generated.resources.Res
import koinsample.composeapp.generated.resources.compose_multiplatform

Image(painterResource(Res.drawable.compose_multiplatform), null)
```

### プレビュー

```kotlin
@Preview
@Composable
fun AppPreview() {
    App()
}
```

Android Studio では `@Preview` アノテーションでプレビューが表示されます。

## モバイル最適化ガイドライン

### Android 固有

- **Edge-to-Edge 対応**: `MainActivity` で `enableEdgeToEdge()` を使用
- **Safe Content Padding**: UI コンポーネントで `.safeContentPadding()` Modifier を適用してシステム UI を考慮
- **Material 3**: `MaterialTheme` と Material 3 コンポーネントを使用

### iOS 固有

- iOS のフレームワークは `composeApp/build.gradle.kts` で `iosArm64()` と `iosSimulatorArm64()` をターゲットに設定
- Framework 名は `ComposeApp`（静的リンク）

### クロスプラットフォーム UI

- 共通 UI は `commonMain` に実装
- プラットフォーム固有の調整が必要な場合は `expect`/`actual` を使用
- `fillMaxSize()`, `fillMaxWidth()` などの Modifier で柔軟なレイアウトを実現

## コーディング規約

### パッケージ構造

ベースパッケージ: `t.saito.koinsample`

```
t.saito.koinsample/
├── di/                    - 依存性注入
│   ├── AppModule.kt       - Koin モジュール定義
│   ├── TestMin.kt         - ベースラインクラス（依存なし）
│   ├── TestDeep.kt        - 深さベンチマーク（10階層チェーン）
│   ├── TestThick.kt       - 広さベンチマーク（10並列依存）
│   └── TestMixed.kt       - ツリー構造ベンチマーク（10ブランチ × 10階層）
├── benchmark/             - ベンチマーク測定
│   ├── BenchmarkUtil.kt   - 時間計測ユーティリティ
│   └── BenchmarkResult.kt - 測定結果データクラス
├── ui/                    - UI コンポーネント
│   └── BenchmarkScreen.kt - ベンチマーク画面
├── App.kt                 - メインアプリケーション
├── Greeting.kt            - サンプルビジネスロジック
└── Platform.kt            - プラットフォーム抽象化
```

### Compose コーディングスタイル

- `remember` を使用して状態を管理
- `mutableStateOf` で状態を宣言
- `Modifier` チェーンは意図が明確になるよう順序を整理（background → padding → size の順など）

## ベンチマーク実行方法

### アプリ内ベンチマーク

1. アプリを起動
2. "📊 ベンチマーク画面へ" をタップ
3. 各ベンチマーク（TestMin、TestDeep、TestThick、TestMixed）の "ベンチマーク実行" ボタンをタップ
4. 結果が表示される（平均時間、標準偏差など）

### ビルド時間測定

```bash
# クリーンビルド
./gradlew clean
./gradlew :composeApp:assembleDebug
```

ビルド時間は Gradle の `BUILD SUCCESSFUL in Xs` から確認できます。

### ベンチマーク設計

**BenchmarkUtil**:
- 1000回の反復実行
- 100回のウォームアップ（JIT コンパイラ最適化）
- ナノ秒精度の計測
- 平均・最小・最大・標準偏差を算出

**重要: factory による毎回の依存解決**:
- `factory` を使用してキャッシュを無効化
- 毎回新しいインスタンスを生成
- **真の依存関係解決コスト**を測定
- `single` を使うとキャッシュされたインスタンスが再利用されてしまう

**依存関係パターン**:

```
TestMin: 依存なし
→ 毎回1個のインスタンスを生成

TestDeep: 深さ10階層
TestDeep → TestDeep1 → TestDeep2 → ... → TestDeep10
→ 毎回11個のインスタンスを順次生成（依存チェーン）

TestThick: 広さ10並列
TestThick → [TestThick1, TestThick2, ..., TestThick10]
→ 毎回11個のインスタンスを並列生成（10個の依存 + 本体）

TestMixed: ツリー構造（広さ10 × 深さ10）
TestMixed → [MixedBranch1, MixedBranch2, ..., MixedBranch10]
  各 MixedBranch → Layer1 → Layer2 → ... → Layer10
→ 毎回111個のインスタンスを生成（1ルート + 10ブランチ + 100階層ノード）
→ 深さと広さを組み合わせた複雑な依存グラフを測定
```

**測定対象**:
- TestMin: ベースライン（依存解決なし）
- TestDeep: 深さによるオーバーヘッド（チェーンの長さ）
- TestThick: 広さによるオーバーヘッド（並列依存の数）
- TestMixed: 複雑な依存グラフのオーバーヘッド（ツリー構造、深さ×広さ）

## TestMixed 実装の詳細

### クラス構成

TestMixed は 111 個のクラスから構成されています：

```kotlin
// ルート
class TestMixed(branch1: MixedBranch1, ..., branch10: MixedBranch10)

// ブランチ（10個）
class MixedBranch1(layer1: Branch1Layer1)
class MixedBranch2(layer2: Branch2Layer1)
// ... 10個のブランチ

// 各ブランチの階層（10ブランチ × 10階層 = 100クラス）
class Branch1Layer1(layer2: Branch1Layer2)
class Branch1Layer2(layer3: Branch1Layer3)
// ... Branch1Layer10 まで
// これが10ブランチ分繰り返される
```

### AppModule での定義

111 個の `factory` 定義が必要です：

```kotlin
val appModule = module {
    // 各ブランチの最下層（依存なし）
    factory { Branch1Layer10() }
    factory { Branch1Layer9(get()) }
    // ... Branch1Layer1 まで
    factory { MixedBranch1(get()) }

    // これを10ブランチ分繰り返す

    // ルート
    factory { TestMixed(get(), get(), ...) } // 10個の get()
}
```

### インスタンス生成フロー

`koin.get<TestMixed>()` を呼び出すと：

1. TestMixed のコンストラクタが 10 個の MixedBranch を要求
2. 各 MixedBranch が対応する Layer1 を要求
3. 各 Layer1 が Layer2 を要求...
4. 最終的に Layer10 が生成される（依存なし）
5. 逆順にインスタンスが返される

合計 111 個のインスタンスが生成されます。

## マルチプラットフォーム対応の注意点

### JVM 専用 API の回避

以下の API は Kotlin/Native で使用できないため、代替実装が必要です：

#### String.format()

❌ **使用不可**:
```kotlin
String.format("%.3f", value)
```

✅ **代替実装**:
```kotlin
private fun Double.toFixed(decimals: Int): String {
    val multiplier = 10.0.pow(decimals)
    val rounded = round(this * multiplier) / multiplier
    return rounded.toString()
}
```

#### measureNanoTime()

❌ **非推奨**:
```kotlin
val time = measureNanoTime { block() }
```

✅ **推奨**:
```kotlin
val duration = measureTime { block() }
val nanos = duration.inWholeNanoseconds
```

### プラットフォーム固有実装

必要に応じて `expect`/`actual` パターンを使用：

```kotlin
// commonMain/Platform.kt
expect fun getPlatform(): Platform

// androidMain/Platform.android.kt
actual fun getPlatform(): Platform = AndroidPlatform()

// iosMain/Platform.ios.kt
actual fun getPlatform(): Platform = IOSPlatform()
```

## トラブルシューティング

### ビルドエラー: Unresolved reference

**症状**: Koin の依存関係が解決できない

**解決策**:
1. `gradle/libs.versions.toml` でバージョンを確認
2. Gradle Sync を実行
3. キャッシュをクリア: `./gradlew clean --no-build-cache`

### iOS ビルドエラー: String.format

**症状**: `Unresolved reference 'format'`

**解決策**: JVM 専用 API を使用している箇所を代替実装に置き換える

### ベンチマーク結果が不安定

**原因**:
- デバイスの負荷状態
- バックグラウンドプロセス
- JIT コンパイラの最適化タイミング

**対策**:
1. 複数回測定して平均を取る
2. デバイスを再起動してクリーンな状態で測定
3. Release ビルドで測定（Debug ビルドはオーバーヘッドが大きい）

## パフォーマンス最適化のヒント

### factory vs single の使い分け

**factory**: 毎回新しいインスタンス
- 状態を持つクラス
- スレッドセーフが不要なクラス
- ベンチマーク測定

**single**: シングルトン
- 状態を持たないユーティリティクラス
- リポジトリ、API クライアント
- 本番アプリケーション

### 依存グラフの設計

**推奨**:
- 依存の深さは 5 階層以下に抑える
- 並列依存は必要最小限に
- ツリー構造より DAG（有向非巡回グラフ）を意識

**避けるべき**:
- 循環依存
- 過度に深い依存チェーン
- 不必要な依存の注入

### メモリ最適化

```kotlin
// ❌ 避けるべき: 大量の不要なインスタンス
factory { HeavyObject(get(), get(), get()) }

// ✅ 推奨: 必要な場合のみ single で共有
single { HeavyObject(get(), get(), get()) }
```

## ベンチマーク拡張のガイド

### 新しいベンチマークパターンの追加

1. **テストクラスの作成**

```kotlin
// di/TestCustom.kt
class TestCustom(/* 依存関係 */) {
    val message: String = "TestCustom"
    fun execute(): String = "TestCustom executed"
}
```

2. **AppModule に追加**

```kotlin
val appModule = module {
    factory { TestCustom(/* get() */) }
}
```

3. **BenchmarkScreen に UI 追加**

```kotlin
var testCustomResult by remember { mutableStateOf<BenchmarkResult?>(null) }

BenchmarkCard(
    title = "TestCustom（説明）",
    description = "詳細な説明",
    result = testCustomResult,
    isRunning = runningTest == "TestCustom",
    onRunClick = {
        runningTest = "TestCustom"
        testCustomResult = runTestCustomBenchmark(koin)
        runningTest = null
    }
)
```

4. **ベンチマーク関数の実装**

```kotlin
private fun runTestCustomBenchmark(koin: org.koin.core.Koin): BenchmarkResult {
    return BenchmarkUtil.measure(iterations = 1000) {
        val instance: TestCustom = koin.get()
        instance.execute()
    }
}
```

## 既知の制約事項

- JVM ターゲットは現在未設定（将来的にデスクトップアプリ対応可能）
- ProGuard/R8 による難読化は無効（`isMinifyEnabled = false`）
- ベンチマーク測定は UI スレッドで実行（1000回で数秒程度）
- iOS では Bundle ID の警告が表示される（動作には影響なし）

## 参考リソース

### Koin 公式ドキュメント

- [Koin Documentation](https://insert-koin.io/)
- [Koin for Kotlin Multiplatform](https://insert-koin.io/docs/reference/koin-mp/kmp)
- [Koin Performance](https://insert-koin.io/docs/reference/koin-core/performance)

### Kotlin Multiplatform

- [KMP Get Started](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)
- [expect and actual](https://kotlinlang.org/docs/multiplatform-expect-actual.html)

### Compose Multiplatform

- [Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/)
- [Resources in Compose Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-images-resources.html)
