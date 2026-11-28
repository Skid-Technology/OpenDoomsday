package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSLA;

public abstract class AbstractGlRenderTarget extends FramebufferAdapter {
  public MC_CLASS8A mc8A;
  public static MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();

  @Override
  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, boolean flag3) {
    if (this.mc8A != null) {
      this.mc8A.MC_METHODtA();
      this.mc8A = null;
    }

    try {
      this.mc8A = new MC_CLASS8A(intValue, intValue2, flag, flag2);
    } catch (Exception exception) {
      this.mc8A = new MC_CLASS8A(intValue, intValue2, false, flag2);
    }

    super.size = this.mc8A.MC_FIELDlA;
    super.length = this.mc8A.MC_FIELDmA;
    super.index = this.mc8A.MC_FIELDnA;
    super.count = this.mc8A.MC_FIELDoA;
  }

  @Override
  public Object getObject() {
    return this.mc8A;
  }

  @Override
  public boolean isReady() {
    return false;
  }

  @Override
  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, int intValue3) {
    this.applyInt(intValue, intValue2, flag, flag2, false);
  }

  @Override
  public void applyInt(int intValue) {
    this.mc8A.MC_METHODuA(intValue);
  }

  @Override
  public void applyBoolean(boolean flag) {
    this.mc8A.MC_METHODvA(flag);
  }

  @Override
  public void dispatch() {
    this.mc8A.MC_METHODwA();
  }

  @Override
  public void execute2() {
    this.mc8A.MC_METHODxA();
  }

  @Override
  public void update() {
    if (this.mc8A != null) {
      this.mc8A.MC_METHODtA();
      this.mc8A = null;
    }
  }

  @Override
  public void tick() {
    this.mc8A.MC_METHODyA(false);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mc8A.MC_METHODzA(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void execute() {
    this.mc8A.MC_METHODyA(false);
    this.mc8A.MC_METHODvA(false);
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float size2 = super.size;
      float length2 = super.length;
      float floatValue = 1.0F;
      float floatValue2 = 1.0F;
      float floatValue3 = 0.0F;
      float floatValue4 = 0.0F;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      renderHelper.applyFloat(
          floatValue6,
          floatValue5,
          size2,
          length2,
          floatValue4,
          floatValue3,
          floatValue2,
          floatValue,
          -1);
    }
  }

  @Override
  public void applyRenderHelper(RenderHelper renderHelper, int intValue) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float size2 = super.size;
      float length2 = super.length;
      float floatValue = 1.0F;
      float floatValue2 = 1.0F;
      float floatValue3 = 0.0F;
      float floatValue4 = 0.0F;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      renderHelper.applyFloat(
          floatValue6,
          floatValue5,
          size2,
          length2,
          floatValue4,
          floatValue3,
          floatValue2,
          floatValue,
          intValue);
    }
  }

  @Override
  public int getCapacity() {
    return this.mc8A == null ? -1 : this.mc8A.MC_METHOD1A();
  }

  @Override
  public void execute3() {
    if (this.getCapacity() >= 0) {
      PoseStackOps poseStackOps =
          PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDkA);
      MC_CLASS2A.MC_METHODsA(0, this.getCapacity());
      float size2 = super.size;
      float length2 = super.length;
      poseStackOps
          .createPoseStackOps(0.0F, length2, 0.0F)
          .createPoseStackOps(0.0F, 0.0F)
          .createPoseStackOps(255, 255, 255, 255)
          .execute();
      poseStackOps
          .createPoseStackOps(size2, length2, 0.0F)
          .createPoseStackOps(1.0F, 0.0F)
          .createPoseStackOps(255, 255, 255, 255)
          .execute();
      poseStackOps
          .createPoseStackOps(size2, 0.0F, 0.0F)
          .createPoseStackOps(1.0F, 1.0F)
          .createPoseStackOps(255, 255, 255, 255)
          .execute();
      poseStackOps
          .createPoseStackOps(0.0F, 0.0F, 0.0F)
          .createPoseStackOps(0.0F, 1.0F)
          .createPoseStackOps(255, 255, 255, 255)
          .execute();
      PoseStackProvider.resetState();
    }
  }

  @Override
  public void onUpdate() {
    resetState();
  }

  public static void resetState() {
    MC_CLASSLA.MC_METHODBA().MC_METHOD2A().MC_METHOD3A(true);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    writeBoolean(booleanValue);
  }

  public static void writeBoolean(boolean flag) {
    MC_CLASSLA.MC_METHODBA().MC_METHOD2A().MC_METHOD3A(flag);
  }

  @Override
  public int readInt() {
    return 0;
  }

  @Override
  public int getInt() {
    return this.mc8A.MC_FIELD8A;
  }

  @Override
  public int buildInt() {
    return mcLA.MC_METHOD2A().MC_FIELDHB;
  }

  @Override
  public void setInt(int frameBufferId) {
    mcLA.MC_METHOD2A().MC_FIELDHB = frameBufferId;
  }

  @Override
  public boolean isValid() {
    return this.mc8A.MC_FIELDPC;
  }
}
