package com.doomsdayclient.mc.render;

import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSyB;
import org.joml.Matrix3x2f;

public final class ExampleItemTargetState {
  private static final int INDEX = 128;
  private static MC_CLASSTA mcTA;
  private static final MC_CLASSwB MCW_B = new MC_CLASSwB();
  private static final MC_CLASSxB MCX_B =
      new MC_CLASSxB(StringTable.STR_EXAMPLE_ITEM_TARGET.readString(), -1000.0F, 1000.0F, true);

  private ExampleItemTargetState() {}

  public static MC_CLASSTA getMcTA() {
    if (mcTA == null) {
      mcTA = new MC_CLASSyB(StringTable.STR_EXAMPLE_ITEM_TARGET.readString(), 128, 128, true);
    }

    return mcTA;
  }

  public static void setObject(Object itemStack2) {
    net.minecraft.obf.MC_CLASSCB itemStack = (net.minecraft.obf.MC_CLASSCB) itemStack2;
    MC_CLASScA.MC_METHODRC();
    MC_CLASSNA instance = MC_CLASSNA.MC_METHODEA();
    MC_CLASSTA mcTA2 = getMcTA();
    MC_CLASScA.MC_METHODiA()
        .MC_METHODjA()
        .MC_METHODDC(mcTA2.MC_METHODZC(), 0, mcTA2.MC_METHODbC(), 1.0);
    instance
        .MC_METHOD3C()
        .MC_METHOD4C(
            MCW_B, itemStack, MC_CLASS1B.MC_FIELDMB, instance.MC_FIELDPA, instance.MC_FIELDSA, 0);
    MC_CLASSdA projectionMatrixBuffer = MC_CLASScA.MC_METHOD5C();
    MC_CLASSiB projectionType = MC_CLASScA.MC_METHOD6C();
    MC_CLASScA.MC_FIELDNB = mcTA2.MC_METHODkA();
    MC_CLASScA.MC_FIELDOB = mcTA2.MC_METHODlA();
    MC_CLASScA.MC_METHOD$B(MCX_B.MC_METHOD7C(128.0F, 128.0F), MC_CLASSiB.MC_FIELDIB);

    try {
      MC_CLASSEA poseStack;
      (poseStack = new MC_CLASSEA()).MC_METHODzB(64.0F, 64.0F, 0.0F);
      poseStack.MC_METHOD8C(128.0F, -128.0F, -128.0F);
      MC_CLASS8A submitNodeStorage = instance.MC_FIELDRA.MC_METHOD9C();
      MCW_B.MC_METHOD0C(poseStack, submitNodeStorage, 15728880, MC_CLASS3B.MC_FIELDPB, 0);
      instance.MC_FIELDRA.MC_METHODLB().MC_METHODOB();
      instance.MC_METHODPB().MC_METHODQB().MC_METHODRB();
    } finally {
      MC_CLASScA.MC_FIELDNB = null;
      MC_CLASScA.MC_FIELDOB = null;
      MC_CLASScA.MC_METHOD$B(projectionMatrixBuffer, projectionType);
    }
  }

  public static void initialize() {
    MC_CLASSTA mainRenderTarget = MC_CLASSNA.MC_METHODEA().MC_METHODRA();
    getMcTA().MC_METHOD$C(mainRenderTarget.MC_METHODkA());
  }

  public static void resetState() {
    MC_CLASSsB window = MC_CLASSNA.MC_METHODEA().MC_METHODiC();
    MC_CLASSTA mcTA2;
    if ((mcTA2 = getMcTA()).MC_FIELD8A != window.MC_METHODjC()
        || mcTA2.MC_FIELD9A != window.MC_METHODkC()) {
      mcTA2.MC_METHODSC(window.MC_METHODjC(), window.MC_METHODkC());
    }
  }

  public static void applyMcLA(
      MC_CLASSLA guiRenderState, int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASSTA mcTA2 = getMcTA();
    guiRenderState.MC_METHODAD(
        new MC_CLASS4B(
            MC_CLASS5B.MC_FIELDQB,
            MC_CLASS6B.MC_METHOD_C(
                mcTA2.MC_METHODkA(), MC_CLASScA.MC_METHODfB().MC_METHODgB(MC_CLASSWB.MC_FIELDoA)),
            new Matrix3x2f(),
            intValue,
            intValue2,
            intValue + intValue3,
            intValue2 + intValue4,
            0.0F,
            1.0F,
            0.0F,
            1.0F,
            -1,
            null,
            null));
  }

  public static void cleanup() {
    if (mcTA != null) {
      mcTA.MC_METHODUC();
      mcTA = null;
    }
  }
}
