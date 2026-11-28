package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.PositionTexColorVertexFormat;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSIA;
import org.joml.Matrix4f;

public class FramebufferAdapter1_21_4 extends FramebufferAdapter {
  public MC_CLASSBB mcBB;
  public static MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();

  @Override
  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, boolean flag3) {
    if (this.mcBB != null) {
      this.mcBB.MC_METHOD0B();
      this.mcBB = null;
    }

    try {
      this.mcBB = new MC_CLASSBB(intValue, intValue2, flag);
    } catch (Exception exception) {
      this.mcBB = new MC_CLASSBB(intValue, intValue2, false);
    }

    super.size = this.mcBB.MC_FIELDpA;
    super.length = this.mcBB.MC_FIELDqA;
    super.index = this.mcBB.MC_FIELDrA;
    super.count = this.mcBB.MC_FIELDsA;
  }

  @Override
  public Object getObject() {
    return this.mcBB;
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
    this.mcBB.MC_METHOD$B(intValue);
  }

  @Override
  public void applyBoolean(boolean flag) {
    this.mcBB.MC_METHOD_B(flag);
  }

  @Override
  public void dispatch() {
    this.mcBB.MC_METHODAC();
  }

  @Override
  public void execute2() {
    this.mcBB.MC_METHODBC();
  }

  @Override
  public void update() {
    if (this.mcBB != null) {
      this.mcBB.MC_METHOD0B();
      this.mcBB = null;
    }
  }

  @Override
  public void tick() {
    this.mcBB.MC_METHODCC();
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcBB.MC_METHODDC(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void execute() {
    this.mcBB.MC_METHODCC();
    this.mcBB.MC_METHOD_B(false);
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
    return this.mcBB == null ? -1 : this.mcBB.MC_METHODEC();
  }

  @Override
  public void execute3() {
    if (this.getCapacity() >= 0) {
      PoseStackOps poseStackOps =
          PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDoA);
      MC_CLASS4A.MC_METHODFC(0, this.getCapacity());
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

  @Override
  public void setBoolean(boolean booleanValue) {
    writeBoolean(booleanValue);
  }

  public static void resetState() {
    MC_CLASSIA.MC_METHODDA().MC_METHOD$A().MC_METHOD9B(true);
  }

  public static void writeBoolean(boolean flag) {
    MC_CLASSIA.MC_METHODDA().MC_METHOD$A().MC_METHOD9B(flag);
  }

  @Override
  public int readInt() {
    return 0;
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    float size2 = super.size;
    float length2 = super.length;
    float doubleValue = size2;
    float doubleValue2 = length2;

    try {
      Matrix4f matrix4f = (Matrix4f) MC_CLASS4A.MC_METHOD6B().clone();
      Matrix4f matrix4f2 = (Matrix4f) MC_CLASS4A.MC_METHOD7B().clone();
      Matrix4f matrix4f3;
      (matrix4f3 = new Matrix4f()).translation(0.0F, 0.0F, -2000.0F);
      MC_CLASS4A.MC_METHOD6B().set(matrix4f3);
      (matrix4f3 = new Matrix4f()).setOrtho(0.0F, size2, length2, 0.0F, 1000.0F, 3000.0F);
      MC_CLASS4A.MC_METHOD7B().set(matrix4f3);
      MC_CLASS4A.MC_METHODGC(this.getCapacity());
      MC_CLASS4A.MC_METHODFC(0, this.getCapacity());
      DrawContextHelper.setObject4(PositionTexColorVertexFormat.buildObject());
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDoA))
          .createPoseStackOps(0.0, (double) doubleValue2, 0.0)
          .createPoseStackOps(0.0F, 0.0F)
          .createPoseStackOps(intValue, intValue2, intValue3, intValue4)
          .execute();
      poseStackOps
          .createPoseStackOps((double) doubleValue, (double) doubleValue2, 0.0)
          .createPoseStackOps(1.0F, 0.0F)
          .createPoseStackOps(intValue, intValue2, intValue3, intValue4)
          .execute();
      poseStackOps
          .createPoseStackOps((double) doubleValue, 0.0, 0.0)
          .createPoseStackOps(1.0F, 1.0F)
          .createPoseStackOps(intValue, intValue2, intValue3, intValue4)
          .execute();
      poseStackOps
          .createPoseStackOps(0.0, 0.0, 0.0)
          .createPoseStackOps(0.0F, 1.0F)
          .createPoseStackOps(intValue, intValue2, intValue3, intValue4)
          .execute();
      PoseStackProvider.resetState();
      MC_CLASS4A.MC_METHOD6B().set(matrix4f);
      MC_CLASS4A.MC_METHOD7B().set(matrix4f2);
    } catch (Exception exception) {
      exception.printStackTrace();
    }
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    float size2 = super.size;
    float length2 = super.length;
    float doubleValue = size2;
    float doubleValue2 = length2;

    try {
      Matrix4f matrix4f = (Matrix4f) MC_CLASS4A.MC_METHOD6B().clone();
      Matrix4f matrix4f2 = (Matrix4f) MC_CLASS4A.MC_METHOD7B().clone();
      Matrix4f matrix4f3;
      (matrix4f3 = new Matrix4f()).translation(0.0F, 0.0F, -2000.0F);
      MC_CLASS4A.MC_METHOD6B().set(matrix4f3);
      (matrix4f3 = new Matrix4f()).setOrtho(0.0F, size2, length2, 0.0F, 1000.0F, 3000.0F);
      MC_CLASS4A.MC_METHOD7B().set(matrix4f3);
      MC_CLASS4A.MC_METHODGC(this.getCapacity());
      MC_CLASS4A.MC_METHODFC(0, this.getCapacity());
      DrawContextHelper.setObject4(PositionTexColorVertexFormat.buildObject());
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDoA))
          .createPoseStackOps(0.0, 0.0, 0.0)
          .createPoseStackOps(0.0F, 0.0F)
          .createPoseStackOps(intValue, intValue2, intValue3, intValue4)
          .execute();
      poseStackOps
          .createPoseStackOps(0.0, (double) doubleValue2, 0.0)
          .createPoseStackOps(0.0F, 1.0F)
          .createPoseStackOps(intValue, intValue2, intValue3, intValue4)
          .execute();
      poseStackOps
          .createPoseStackOps((double) doubleValue, (double) doubleValue2, 0.0)
          .createPoseStackOps(1.0F, 1.0F)
          .createPoseStackOps(intValue, intValue2, intValue3, intValue4)
          .execute();
      poseStackOps
          .createPoseStackOps((double) doubleValue, 0.0, 0.0)
          .createPoseStackOps(1.0F, 0.0F)
          .createPoseStackOps(intValue, intValue2, intValue3, intValue4)
          .execute();
      PoseStackProvider.resetState();
      MC_CLASS4A.MC_METHOD6B().set(matrix4f);
      MC_CLASS4A.MC_METHOD7B().set(matrix4f2);
    } catch (Exception exception) {
      exception.printStackTrace();
    }
  }

  @Override
  public int getInt() {
    return this.mcBB.MC_FIELDtA;
  }

  @Override
  public int buildInt() {
    return mcIA.MC_METHOD$A().MC_FIELDRA;
  }

  @Override
  public void setInt(int frameBufferId) {
    mcIA.MC_METHOD$A().MC_FIELDRA = frameBufferId;
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public boolean isValid() {
    return (!(this.mcBB == null) && this.mcBB.MC_FIELDSC);
  }
}
