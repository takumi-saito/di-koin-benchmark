# KoinSample

Koin 依存性注入フレームワークのパフォーマンスベンチマークアプリケーション

## 概要

KoinSample は、Kotlin Multiplatform + Compose Multiplatform を使用したクロスプラットフォームアプリケーションです。Android と iOS の両方で動作し、**Koin 4.0.0** を使用した依存性注入（DI）のパフォーマンス特性を測定します。

### プロジェクトの目的

依存関係の**深さ**と**広さ**が Koin DI のパフォーマンスに与える影響を定量的に測定し、実践的な DI 設計の指針を提供します。

## 主要機能

### ベンチマークパターン

| パターン | 説明 | インスタンス数 | 目的 |
|---------|------|--------------|------|
| **TestMin** | 依存関係なし | 1 | ベースライン測定 |
| **TestDeep** | 10階層の依存チェーン | 11 | 深さによるオーバーヘッド測定 |
| **TestThick** | 10個の並列依存 | 11 | 広さによるオーバーヘッド測定 |
| **TestMixed** | 10ブランチ × 各10階層 | 111 | 複雑な依存グラフの測定 |

### 測定指標

各ベンチマークは 1000 回のインスタンス生成を実行し、以下の統計情報を提供します：

- **平均時間** (μs): インスタンス生成の平均所要時間
- **最小時間** (μs): 最速の実行時間
- **最大時間** (μs): 最遅の実行時間
- **標準偏差** (μs): 実行時間のばらつき

### 測定方式

- **ウォームアップ**: 100 回の事前実行で JIT コンパイラを最適化
- **本測定**: 1000 回の実行でナノ秒精度の計測
- **factory 使用**: 毎回新しいインスタンスを生成し、真の依存解決コストを測定

## 技術スタック

- **Kotlin Multiplatform**: 2.2.20
- **Compose Multiplatform**: 1.9.1
- **Koin**: 4.0.0 (DI フレームワーク)
- **Android**: minSdk 24, targetSdk 36
- **iOS**: iosArm64, iosSimulatorArm64

## セットアップ

### 必要な環境

- JDK 17 以上
- Android Studio (Android 開発の場合)
- Xcode (iOS 開発の場合)

### クローン

```bash
git clone <repository-url>
cd KoinSample
```

## ビルドと実行

### Android

```bash
# Debug ビルド
./gradlew :composeApp:assembleDebug

# Android Studio から実行
# Run configuration を使用するか、Run ボタンをクリック
```

### iOS

```bash
# Xcode でプロジェクトを開く
open iosApp/iosApp.xcodeproj

# または Xcode から直接実行
```

### ビルド時間測定

```bash
# クリーンビルド
./gradlew clean
./gradlew :composeApp:assembleDebug
```

ビルド時間は Gradle の出力 `BUILD SUCCESSFUL in Xs` から確認できます。

## 使い方

1. アプリを起動
2. ホーム画面で「📊 ベンチマーク画面へ」をタップ
3. 測定したいベンチマーク（TestMin、TestDeep、TestThick、TestMixed）の「ベンチマーク実行」ボタンをタップ
4. 結果が表示されるまで待機（数秒）
5. 統計情報を確認

## プロジェクト構成

```
KoinSample/
├── composeApp/src/
│   ├── commonMain/kotlin/t/saito/koinsample/
│   │   ├── di/                    # 依存性注入
│   │   │   ├── AppModule.kt       # Koin モジュール定義
│   │   │   ├── TestMin.kt         # ベースラインクラス
│   │   │   ├── TestDeep.kt        # 深さベンチマーク
│   │   │   ├── TestThick.kt       # 広さベンチマーク
│   │   │   └── TestMixed.kt       # ツリー構造ベンチマーク
│   │   ├── benchmark/             # ベンチマーク測定
│   │   │   ├── BenchmarkUtil.kt   # 計測ユーティリティ
│   │   │   └── BenchmarkResult.kt # 結果データクラス
│   │   ├── ui/                    # UI コンポーネント
│   │   │   └── BenchmarkScreen.kt # ベンチマーク画面
│   │   └── App.kt                 # メインアプリケーション
│   ├── androidMain/               # Android 専用コード
│   └── iosMain/                   # iOS 専用コード
├── iosApp/                        # iOS アプリケーション
├── gradle/libs.versions.toml      # 依存関係管理
├── CLAUDE.md                      # 開発者向け詳細ドキュメント
└── README.md                      # このファイル
```

## 依存関係パターンの詳細

### TestMin: ベースライン

```
TestMin
→ 1インスタンス
```

依存関係なしの単純なクラス。Koin のオーバーヘッドのみを測定します。

### TestDeep: 深さ10階層

```
TestDeep → TestDeep1 → TestDeep2 → ... → TestDeep10
→ 11インスタンス（順次生成）
```

依存チェーンの長さがパフォーマンスに与える影響を測定します。

### TestThick: 広さ10並列

```
TestThick → [TestThick1, TestThick2, ..., TestThick10]
→ 11インスタンス（並列依存）
```

並列依存の数がパフォーマンスに与える影響を測定します。

### TestMixed: ツリー構造（広さ10 × 深さ10）

```
TestMixed
├─ MixedBranch1 → Branch1Layer1 → ... → Branch1Layer10
├─ MixedBranch2 → Branch2Layer1 → ... → Branch2Layer10
├─ ...
└─ MixedBranch10 → Branch10Layer1 → ... → Branch10Layer10

→ 111インスタンス（1ルート + 10ブランチ + 100階層ノード）
```

深さと広さを組み合わせた複雑な依存グラフを測定します。実践的な大規模アプリケーションの DI 構造に近い形です。

## ベンチマーク結果の解釈

### 想定される結果

- **TestMin**: 最も高速（ベースライン）
- **TestDeep vs TestThick**: 深さと広さの影響を比較
  - 深さ: 依存解決の順次処理コスト
  - 広さ: 並列依存の解決コスト
- **TestMixed**: 最も複雑で時間がかかる

### パフォーマンス要因

1. **依存グラフのトラバース**: 深さが深いほど順次処理のコストが増加
2. **インスタンス生成数**: 総インスタンス数が多いほど時間がかかる
3. **メモリアロケーション**: 多数のオブジェクト生成によるヒープ圧迫

### factory vs single

このベンチマークでは **factory** を使用しています：

- `factory`: 毎回新しいインスタンスを生成（真の依存解決コストを測定）
- `single`: 初回のみ生成、以降はキャッシュを返す（本ベンチマークでは使用しない）

## 開発者向け情報

詳細な開発ガイドラインは [CLAUDE.md](./CLAUDE.md) を参照してください。

## 参考資料

- [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)
- [Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/)
- [Koin Documentation](https://insert-koin.io/)
