package t.saito.koinsample.di

/**
 * 広さ×深さベンチマーク: 10ブランチ × 各10階層
 *
 * TestMixed は 10個のブランチに依存し、各ブランチが10階層の深さを持つ
 * 総インスタンス数: 1 + 10 + (10×10) = 111個
 */

// ========== Branch 1: 深さ10階層 ==========
class Branch1Layer10 {
    val message = "B1-L10"
    fun execute() = "B1-L10"
}
class Branch1Layer9(private val layer10: Branch1Layer10) {
    val message = "B1-L9 -> ${layer10.message}"
    fun execute() = "B1-L9 -> ${layer10.execute()}"
}
class Branch1Layer8(private val layer9: Branch1Layer9) {
    val message = "B1-L8 -> ${layer9.message}"
    fun execute() = "B1-L8 -> ${layer9.execute()}"
}
class Branch1Layer7(private val layer8: Branch1Layer8) {
    val message = "B1-L7 -> ${layer8.message}"
    fun execute() = "B1-L7 -> ${layer8.execute()}"
}
class Branch1Layer6(private val layer7: Branch1Layer7) {
    val message = "B1-L6 -> ${layer7.message}"
    fun execute() = "B1-L6 -> ${layer7.execute()}"
}
class Branch1Layer5(private val layer6: Branch1Layer6) {
    val message = "B1-L5 -> ${layer6.message}"
    fun execute() = "B1-L5 -> ${layer6.execute()}"
}
class Branch1Layer4(private val layer5: Branch1Layer5) {
    val message = "B1-L4 -> ${layer5.message}"
    fun execute() = "B1-L4 -> ${layer5.execute()}"
}
class Branch1Layer3(private val layer4: Branch1Layer4) {
    val message = "B1-L3 -> ${layer4.message}"
    fun execute() = "B1-L3 -> ${layer4.execute()}"
}
class Branch1Layer2(private val layer3: Branch1Layer3) {
    val message = "B1-L2 -> ${layer3.message}"
    fun execute() = "B1-L2 -> ${layer3.execute()}"
}
class Branch1Layer1(private val layer2: Branch1Layer2) {
    val message = "B1-L1 -> ${layer2.message}"
    fun execute() = "B1-L1 -> ${layer2.execute()}"
}
class MixedBranch1(private val layer1: Branch1Layer1) {
    val message = "Branch1 -> ${layer1.message}"
    fun execute() = "Branch1 -> ${layer1.execute()}"
}

// ========== Branch 2: 深さ10階層 ==========
class Branch2Layer10 {
    val message = "B2-L10"
    fun execute() = "B2-L10"
}
class Branch2Layer9(private val layer10: Branch2Layer10) {
    val message = "B2-L9 -> ${layer10.message}"
    fun execute() = "B2-L9 -> ${layer10.execute()}"
}
class Branch2Layer8(private val layer9: Branch2Layer9) {
    val message = "B2-L8 -> ${layer9.message}"
    fun execute() = "B2-L8 -> ${layer9.execute()}"
}
class Branch2Layer7(private val layer8: Branch2Layer8) {
    val message = "B2-L7 -> ${layer8.message}"
    fun execute() = "B2-L7 -> ${layer8.execute()}"
}
class Branch2Layer6(private val layer7: Branch2Layer7) {
    val message = "B2-L6 -> ${layer7.message}"
    fun execute() = "B2-L6 -> ${layer7.execute()}"
}
class Branch2Layer5(private val layer6: Branch2Layer6) {
    val message = "B2-L5 -> ${layer6.message}"
    fun execute() = "B2-L5 -> ${layer6.execute()}"
}
class Branch2Layer4(private val layer5: Branch2Layer5) {
    val message = "B2-L4 -> ${layer5.message}"
    fun execute() = "B2-L4 -> ${layer5.execute()}"
}
class Branch2Layer3(private val layer4: Branch2Layer4) {
    val message = "B2-L3 -> ${layer4.message}"
    fun execute() = "B2-L3 -> ${layer4.execute()}"
}
class Branch2Layer2(private val layer3: Branch2Layer3) {
    val message = "B2-L2 -> ${layer3.message}"
    fun execute() = "B2-L2 -> ${layer3.execute()}"
}
class Branch2Layer1(private val layer2: Branch2Layer2) {
    val message = "B2-L1 -> ${layer2.message}"
    fun execute() = "B2-L1 -> ${layer2.execute()}"
}
class MixedBranch2(private val layer1: Branch2Layer1) {
    val message = "Branch2 -> ${layer1.message}"
    fun execute() = "Branch2 -> ${layer1.execute()}"
}

// ========== Branch 3-10: 同様の構造（簡略化のため Branch3 のみ詳細記載） ==========

// Branch 3
class Branch3Layer10 { val message = "B3-L10"; fun execute() = "B3-L10" }
class Branch3Layer9(private val l10: Branch3Layer10) { val message = "B3-L9"; fun execute() = "B3-L9" }
class Branch3Layer8(private val l9: Branch3Layer9) { val message = "B3-L8"; fun execute() = "B3-L8" }
class Branch3Layer7(private val l8: Branch3Layer8) { val message = "B3-L7"; fun execute() = "B3-L7" }
class Branch3Layer6(private val l7: Branch3Layer7) { val message = "B3-L6"; fun execute() = "B3-L6" }
class Branch3Layer5(private val l6: Branch3Layer6) { val message = "B3-L5"; fun execute() = "B3-L5" }
class Branch3Layer4(private val l5: Branch3Layer5) { val message = "B3-L4"; fun execute() = "B3-L4" }
class Branch3Layer3(private val l4: Branch3Layer4) { val message = "B3-L3"; fun execute() = "B3-L3" }
class Branch3Layer2(private val l3: Branch3Layer3) { val message = "B3-L2"; fun execute() = "B3-L2" }
class Branch3Layer1(private val l2: Branch3Layer2) { val message = "B3-L1"; fun execute() = "B3-L1" }
class MixedBranch3(private val l1: Branch3Layer1) { val message = "Branch3"; fun execute() = "Branch3" }

// Branch 4
class Branch4Layer10 { val message = "B4-L10"; fun execute() = "B4-L10" }
class Branch4Layer9(private val l10: Branch4Layer10) { val message = "B4-L9"; fun execute() = "B4-L9" }
class Branch4Layer8(private val l9: Branch4Layer9) { val message = "B4-L8"; fun execute() = "B4-L8" }
class Branch4Layer7(private val l8: Branch4Layer8) { val message = "B4-L7"; fun execute() = "B4-L7" }
class Branch4Layer6(private val l7: Branch4Layer7) { val message = "B4-L6"; fun execute() = "B4-L6" }
class Branch4Layer5(private val l6: Branch4Layer6) { val message = "B4-L5"; fun execute() = "B4-L5" }
class Branch4Layer4(private val l5: Branch4Layer5) { val message = "B4-L4"; fun execute() = "B4-L4" }
class Branch4Layer3(private val l4: Branch4Layer4) { val message = "B4-L3"; fun execute() = "B4-L3" }
class Branch4Layer2(private val l3: Branch4Layer3) { val message = "B4-L2"; fun execute() = "B4-L2" }
class Branch4Layer1(private val l2: Branch4Layer2) { val message = "B4-L1"; fun execute() = "B4-L1" }
class MixedBranch4(private val l1: Branch4Layer1) { val message = "Branch4"; fun execute() = "Branch4" }

// Branch 5
class Branch5Layer10 { val message = "B5-L10"; fun execute() = "B5-L10" }
class Branch5Layer9(private val l10: Branch5Layer10) { val message = "B5-L9"; fun execute() = "B5-L9" }
class Branch5Layer8(private val l9: Branch5Layer9) { val message = "B5-L8"; fun execute() = "B5-L8" }
class Branch5Layer7(private val l8: Branch5Layer8) { val message = "B5-L7"; fun execute() = "B5-L7" }
class Branch5Layer6(private val l7: Branch5Layer7) { val message = "B5-L6"; fun execute() = "B5-L6" }
class Branch5Layer5(private val l6: Branch5Layer6) { val message = "B5-L5"; fun execute() = "B5-L5" }
class Branch5Layer4(private val l5: Branch5Layer5) { val message = "B5-L4"; fun execute() = "B5-L4" }
class Branch5Layer3(private val l4: Branch5Layer4) { val message = "B5-L3"; fun execute() = "B5-L3" }
class Branch5Layer2(private val l3: Branch5Layer3) { val message = "B5-L2"; fun execute() = "B5-L2" }
class Branch5Layer1(private val l2: Branch5Layer2) { val message = "B5-L1"; fun execute() = "B5-L1" }
class MixedBranch5(private val l1: Branch5Layer1) { val message = "Branch5"; fun execute() = "Branch5" }

// Branch 6
class Branch6Layer10 { val message = "B6-L10"; fun execute() = "B6-L10" }
class Branch6Layer9(private val l10: Branch6Layer10) { val message = "B6-L9"; fun execute() = "B6-L9" }
class Branch6Layer8(private val l9: Branch6Layer9) { val message = "B6-L8"; fun execute() = "B6-L8" }
class Branch6Layer7(private val l8: Branch6Layer8) { val message = "B6-L7"; fun execute() = "B6-L7" }
class Branch6Layer6(private val l7: Branch6Layer7) { val message = "B6-L6"; fun execute() = "B6-L6" }
class Branch6Layer5(private val l6: Branch6Layer6) { val message = "B6-L5"; fun execute() = "B6-L5" }
class Branch6Layer4(private val l5: Branch6Layer5) { val message = "B6-L4"; fun execute() = "B6-L4" }
class Branch6Layer3(private val l4: Branch6Layer4) { val message = "B6-L3"; fun execute() = "B6-L3" }
class Branch6Layer2(private val l3: Branch6Layer3) { val message = "B6-L2"; fun execute() = "B6-L2" }
class Branch6Layer1(private val l2: Branch6Layer2) { val message = "B6-L1"; fun execute() = "B6-L1" }
class MixedBranch6(private val l1: Branch6Layer1) { val message = "Branch6"; fun execute() = "Branch6" }

// Branch 7
class Branch7Layer10 { val message = "B7-L10"; fun execute() = "B7-L10" }
class Branch7Layer9(private val l10: Branch7Layer10) { val message = "B7-L9"; fun execute() = "B7-L9" }
class Branch7Layer8(private val l9: Branch7Layer9) { val message = "B7-L8"; fun execute() = "B7-L8" }
class Branch7Layer7(private val l8: Branch7Layer8) { val message = "B7-L7"; fun execute() = "B7-L7" }
class Branch7Layer6(private val l7: Branch7Layer7) { val message = "B7-L6"; fun execute() = "B7-L6" }
class Branch7Layer5(private val l6: Branch7Layer6) { val message = "B7-L5"; fun execute() = "B7-L5" }
class Branch7Layer4(private val l5: Branch7Layer5) { val message = "B7-L4"; fun execute() = "B7-L4" }
class Branch7Layer3(private val l4: Branch7Layer4) { val message = "B7-L3"; fun execute() = "B7-L3" }
class Branch7Layer2(private val l3: Branch7Layer3) { val message = "B7-L2"; fun execute() = "B7-L2" }
class Branch7Layer1(private val l2: Branch7Layer2) { val message = "B7-L1"; fun execute() = "B7-L1" }
class MixedBranch7(private val l1: Branch7Layer1) { val message = "Branch7"; fun execute() = "Branch7" }

// Branch 8
class Branch8Layer10 { val message = "B8-L10"; fun execute() = "B8-L10" }
class Branch8Layer9(private val l10: Branch8Layer10) { val message = "B8-L9"; fun execute() = "B8-L9" }
class Branch8Layer8(private val l9: Branch8Layer9) { val message = "B8-L8"; fun execute() = "B8-L8" }
class Branch8Layer7(private val l8: Branch8Layer8) { val message = "B8-L7"; fun execute() = "B8-L7" }
class Branch8Layer6(private val l7: Branch8Layer7) { val message = "B8-L6"; fun execute() = "B8-L6" }
class Branch8Layer5(private val l6: Branch8Layer6) { val message = "B8-L5"; fun execute() = "B8-L5" }
class Branch8Layer4(private val l5: Branch8Layer5) { val message = "B8-L4"; fun execute() = "B8-L4" }
class Branch8Layer3(private val l4: Branch8Layer4) { val message = "B8-L3"; fun execute() = "B8-L3" }
class Branch8Layer2(private val l3: Branch8Layer3) { val message = "B8-L2"; fun execute() = "B8-L2" }
class Branch8Layer1(private val l2: Branch8Layer2) { val message = "B8-L1"; fun execute() = "B8-L1" }
class MixedBranch8(private val l1: Branch8Layer1) { val message = "Branch8"; fun execute() = "Branch8" }

// Branch 9
class Branch9Layer10 { val message = "B9-L10"; fun execute() = "B9-L10" }
class Branch9Layer9(private val l10: Branch9Layer10) { val message = "B9-L9"; fun execute() = "B9-L9" }
class Branch9Layer8(private val l9: Branch9Layer9) { val message = "B9-L8"; fun execute() = "B9-L8" }
class Branch9Layer7(private val l8: Branch9Layer8) { val message = "B9-L7"; fun execute() = "B9-L7" }
class Branch9Layer6(private val l7: Branch9Layer7) { val message = "B9-L6"; fun execute() = "B9-L6" }
class Branch9Layer5(private val l6: Branch9Layer6) { val message = "B9-L5"; fun execute() = "B9-L5" }
class Branch9Layer4(private val l5: Branch9Layer5) { val message = "B9-L4"; fun execute() = "B9-L4" }
class Branch9Layer3(private val l4: Branch9Layer4) { val message = "B9-L3"; fun execute() = "B9-L3" }
class Branch9Layer2(private val l3: Branch9Layer3) { val message = "B9-L2"; fun execute() = "B9-L2" }
class Branch9Layer1(private val l2: Branch9Layer2) { val message = "B9-L1"; fun execute() = "B9-L1" }
class MixedBranch9(private val l1: Branch9Layer1) { val message = "Branch9"; fun execute() = "Branch9" }

// Branch 10
class Branch10Layer10 { val message = "B10-L10"; fun execute() = "B10-L10" }
class Branch10Layer9(private val l10: Branch10Layer10) { val message = "B10-L9"; fun execute() = "B10-L9" }
class Branch10Layer8(private val l9: Branch10Layer9) { val message = "B10-L8"; fun execute() = "B10-L8" }
class Branch10Layer7(private val l8: Branch10Layer8) { val message = "B10-L7"; fun execute() = "B10-L7" }
class Branch10Layer6(private val l7: Branch10Layer7) { val message = "B10-L6"; fun execute() = "B10-L6" }
class Branch10Layer5(private val l6: Branch10Layer6) { val message = "B10-L5"; fun execute() = "B10-L5" }
class Branch10Layer4(private val l5: Branch10Layer5) { val message = "B10-L4"; fun execute() = "B10-L4" }
class Branch10Layer3(private val l4: Branch10Layer4) { val message = "B10-L3"; fun execute() = "B10-L3" }
class Branch10Layer2(private val l3: Branch10Layer3) { val message = "B10-L2"; fun execute() = "B10-L2" }
class Branch10Layer1(private val l2: Branch10Layer2) { val message = "B10-L1"; fun execute() = "B10-L1" }
class MixedBranch10(private val l1: Branch10Layer1) { val message = "Branch10"; fun execute() = "Branch10" }

// ========== TestMixed: 10ブランチに依存 ==========
class TestMixed(
    private val branch1: MixedBranch1,
    private val branch2: MixedBranch2,
    private val branch3: MixedBranch3,
    private val branch4: MixedBranch4,
    private val branch5: MixedBranch5,
    private val branch6: MixedBranch6,
    private val branch7: MixedBranch7,
    private val branch8: MixedBranch8,
    private val branch9: MixedBranch9,
    private val branch10: MixedBranch10
) {
    val message = "TestMixed: [${branch1.message}, ${branch2.message}, ${branch3.message}, " +
            "${branch4.message}, ${branch5.message}, ${branch6.message}, ${branch7.message}, " +
            "${branch8.message}, ${branch9.message}, ${branch10.message}]"

    fun execute(): String {
        return "TestMixed: [${branch1.execute()}, ${branch2.execute()}, ${branch3.execute()}, " +
                "${branch4.execute()}, ${branch5.execute()}, ${branch6.execute()}, " +
                "${branch7.execute()}, ${branch8.execute()}, ${branch9.execute()}, ${branch10.execute()}]"
    }
}
