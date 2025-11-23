package t.saito.koinsample.di

import org.koin.dsl.module

/**
 * Koin DI モジュール定義
 *
 * アプリケーション全体で使用する依存関係を定義
 *
 * 重要: factory を使用して毎回新しいインスタンスを生成
 * これにより依存関係解決の真のコストを測定できる
 * （single を使うとキャッシュされたインスタンスが再利用される）
 */
val appModule = module {
    // TestMin - 依存関係なしのベースラインクラス
    factory { TestMin() }

    // TestDeep - 深さ10階層の依存関係チェーン
    factory { TestDeep10() }
    factory { TestDeep9(get()) }
    factory { TestDeep8(get()) }
    factory { TestDeep7(get()) }
    factory { TestDeep6(get()) }
    factory { TestDeep5(get()) }
    factory { TestDeep4(get()) }
    factory { TestDeep3(get()) }
    factory { TestDeep2(get()) }
    factory { TestDeep1(get()) }
    factory { TestDeep(get()) }

    // TestThick - 広さ10個の並列依存関係
    factory { TestThick1() }
    factory { TestThick2() }
    factory { TestThick3() }
    factory { TestThick4() }
    factory { TestThick5() }
    factory { TestThick6() }
    factory { TestThick7() }
    factory { TestThick8() }
    factory { TestThick9() }
    factory { TestThick10() }
    factory { TestThick(get(), get(), get(), get(), get(), get(), get(), get(), get(), get()) }

    // TestMixed - 広さ10 × 深さ10（ツリー構造）
    // Branch 1
    factory { Branch1Layer10() }
    factory { Branch1Layer9(get()) }
    factory { Branch1Layer8(get()) }
    factory { Branch1Layer7(get()) }
    factory { Branch1Layer6(get()) }
    factory { Branch1Layer5(get()) }
    factory { Branch1Layer4(get()) }
    factory { Branch1Layer3(get()) }
    factory { Branch1Layer2(get()) }
    factory { Branch1Layer1(get()) }
    factory { MixedBranch1(get()) }

    // Branch 2
    factory { Branch2Layer10() }
    factory { Branch2Layer9(get()) }
    factory { Branch2Layer8(get()) }
    factory { Branch2Layer7(get()) }
    factory { Branch2Layer6(get()) }
    factory { Branch2Layer5(get()) }
    factory { Branch2Layer4(get()) }
    factory { Branch2Layer3(get()) }
    factory { Branch2Layer2(get()) }
    factory { Branch2Layer1(get()) }
    factory { MixedBranch2(get()) }

    // Branch 3
    factory { Branch3Layer10() }
    factory { Branch3Layer9(get()) }
    factory { Branch3Layer8(get()) }
    factory { Branch3Layer7(get()) }
    factory { Branch3Layer6(get()) }
    factory { Branch3Layer5(get()) }
    factory { Branch3Layer4(get()) }
    factory { Branch3Layer3(get()) }
    factory { Branch3Layer2(get()) }
    factory { Branch3Layer1(get()) }
    factory { MixedBranch3(get()) }

    // Branch 4
    factory { Branch4Layer10() }
    factory { Branch4Layer9(get()) }
    factory { Branch4Layer8(get()) }
    factory { Branch4Layer7(get()) }
    factory { Branch4Layer6(get()) }
    factory { Branch4Layer5(get()) }
    factory { Branch4Layer4(get()) }
    factory { Branch4Layer3(get()) }
    factory { Branch4Layer2(get()) }
    factory { Branch4Layer1(get()) }
    factory { MixedBranch4(get()) }

    // Branch 5
    factory { Branch5Layer10() }
    factory { Branch5Layer9(get()) }
    factory { Branch5Layer8(get()) }
    factory { Branch5Layer7(get()) }
    factory { Branch5Layer6(get()) }
    factory { Branch5Layer5(get()) }
    factory { Branch5Layer4(get()) }
    factory { Branch5Layer3(get()) }
    factory { Branch5Layer2(get()) }
    factory { Branch5Layer1(get()) }
    factory { MixedBranch5(get()) }

    // Branch 6
    factory { Branch6Layer10() }
    factory { Branch6Layer9(get()) }
    factory { Branch6Layer8(get()) }
    factory { Branch6Layer7(get()) }
    factory { Branch6Layer6(get()) }
    factory { Branch6Layer5(get()) }
    factory { Branch6Layer4(get()) }
    factory { Branch6Layer3(get()) }
    factory { Branch6Layer2(get()) }
    factory { Branch6Layer1(get()) }
    factory { MixedBranch6(get()) }

    // Branch 7
    factory { Branch7Layer10() }
    factory { Branch7Layer9(get()) }
    factory { Branch7Layer8(get()) }
    factory { Branch7Layer7(get()) }
    factory { Branch7Layer6(get()) }
    factory { Branch7Layer5(get()) }
    factory { Branch7Layer4(get()) }
    factory { Branch7Layer3(get()) }
    factory { Branch7Layer2(get()) }
    factory { Branch7Layer1(get()) }
    factory { MixedBranch7(get()) }

    // Branch 8
    factory { Branch8Layer10() }
    factory { Branch8Layer9(get()) }
    factory { Branch8Layer8(get()) }
    factory { Branch8Layer7(get()) }
    factory { Branch8Layer6(get()) }
    factory { Branch8Layer5(get()) }
    factory { Branch8Layer4(get()) }
    factory { Branch8Layer3(get()) }
    factory { Branch8Layer2(get()) }
    factory { Branch8Layer1(get()) }
    factory { MixedBranch8(get()) }

    // Branch 9
    factory { Branch9Layer10() }
    factory { Branch9Layer9(get()) }
    factory { Branch9Layer8(get()) }
    factory { Branch9Layer7(get()) }
    factory { Branch9Layer6(get()) }
    factory { Branch9Layer5(get()) }
    factory { Branch9Layer4(get()) }
    factory { Branch9Layer3(get()) }
    factory { Branch9Layer2(get()) }
    factory { Branch9Layer1(get()) }
    factory { MixedBranch9(get()) }

    // Branch 10
    factory { Branch10Layer10() }
    factory { Branch10Layer9(get()) }
    factory { Branch10Layer8(get()) }
    factory { Branch10Layer7(get()) }
    factory { Branch10Layer6(get()) }
    factory { Branch10Layer5(get()) }
    factory { Branch10Layer4(get()) }
    factory { Branch10Layer3(get()) }
    factory { Branch10Layer2(get()) }
    factory { Branch10Layer1(get()) }
    factory { MixedBranch10(get()) }

    // TestMixed トップレベル
    factory { TestMixed(get(), get(), get(), get(), get(), get(), get(), get(), get(), get()) }
}
