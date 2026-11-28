package com.doomsdayclient.mc.render;

import java.nio.Buffer;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDD;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSiC;
import net.minecraft.obf.MC_CLASSkA;

public class WorldProjectionHelper1_15 extends WorldProjectionHelper {
  public MC_CLASSiC mciC = new MC_CLASSiC();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void tick() {
    this.mciC.MC_METHODgO();
    MC_CLASS1B activeRenderInfo = this.mcAA.MC_FIELDgE.MC_METHODDH();
    this.mciC.MC_METHODhO(MC_CLASSDD.MC_FIELDyF.MC_METHODoH(activeRenderInfo.MC_METHODaD()));
    this.mciC.MC_METHODhO(
        MC_CLASSDD.MC_FIELDxF.MC_METHODoH(activeRenderInfo.MC_METHODcD() + 180.0F));
    ((Buffer) super.floatBuffer).clear();
    ((Buffer) super.floatBuffer2).clear();
    MC_CLASSZC.MC_METHODiO(2983, super.floatBuffer2);
    this.mciC.MC_METHOD4E(super.floatBuffer);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  @Override
  public void execute() {
    MC_CLASSMA projectedView = this.mcAA.MC_METHODxE().MC_FIELDBD.MC_METHODMD();
    this.applyDouble(projectedView.MC_FIELDSA, projectedView.MC_FIELDTA, projectedView.MC_FIELDUA);
  }

  public boolean matchesMcaB(MC_CLASSaB axisAlignedBB) {
    return this.matchesDouble(
        axisAlignedBB.MC_FIELDcB,
        axisAlignedBB.MC_FIELDgB,
        axisAlignedBB.MC_FIELDeB,
        axisAlignedBB.MC_FIELDbB,
        axisAlignedBB.MC_FIELDfB,
        axisAlignedBB.MC_FIELDdB);
  }

  @Override
  public boolean matchesObject(Object axisAlignedBB) {
    return this.matchesMcaB((MC_CLASSaB) axisAlignedBB);
  }

  public boolean matchesMckA(MC_CLASSkA blockPos) {
    return this.matchesDouble(
        blockPos.MC_METHOD1A(),
        blockPos.MC_METHOD2A(),
        blockPos.MC_METHOD3A(),
        blockPos.MC_METHOD1A() + 1,
        blockPos.MC_METHOD2A() + 1,
        blockPos.MC_METHOD3A() + 1);
  }

  @Override
  public boolean supportsObject(Object blockPos) {
    return this.matchesMckA((MC_CLASSkA) blockPos);
  }
}
