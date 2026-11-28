package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.PositionTexColorVertexFormat;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASS_A;
import org.joml.Matrix4f;

public class FramebufferAdapter1_21_2 extends FramebufferAdapter {
  public MC_CLASSJB mcJB;
  public static MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODMA();

  @Override
  public Object getObject() {
    return this.mcJB;
  }

  @Override
  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, boolean flag3) {
    if (this.mcJB != null) {
      this.mcJB.MC_METHODNC();
      this.mcJB = null;
    }

    try {
      this.mcJB = new MC_CLASSJB(intValue, intValue2, flag);
    } catch (Exception exception) {
      this.mcJB = new MC_CLASSJB(intValue, intValue2, false);
    }

    super.size = this.mcJB.MC_FIELDuA;
    super.length = this.mcJB.MC_FIELDvA;
    super.index = this.mcJB.MC_FIELDwA;
    super.count = this.mcJB.MC_FIELDxA;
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
    this.mcJB.MC_METHODOC(intValue);
  }

  @Override
  public void applyBoolean(boolean flag) {
    this.mcJB.MC_METHODPC(flag);
  }

  @Override
  public void dispatch() {
    this.mcJB.MC_METHODQC();
  }

  @Override
  public void execute2() {
    this.mcJB.MC_METHODRC();
  }

  @Override
  public void update() {
    if (this.mcJB != null) {
      this.mcJB.MC_METHODNC();
      this.mcJB = null;
    }
  }

  @Override
  public void tick() {
    this.mcJB.MC_METHODSC();
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.mcJB.MC_METHODTC(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void execute() {
    this.mcJB.MC_METHODSC();
    this.mcJB.MC_METHODPC(false);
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
    return this.mcJB == null ? -1 : this.mcJB.MC_METHODUC();
  }

  @Override
  public void execute3() {
    if (this.getCapacity() >= 0) {
      PoseStackOps poseStackOps =
          PoseStackProvider.computePoseStackOps(MC_CLASS0A.MC_FIELDeA, MC_CLASS_A.MC_FIELDtA);
      MC_CLASSAB.MC_METHODVC(0, this.getCapacity());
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
    MC_CLASSIA.MC_METHODMA().MC_METHODOB().MC_METHODMC(true);
  }

  public static void writeBoolean(boolean flag) {
    MC_CLASSIA.MC_METHODMA().MC_METHODOB().MC_METHODMC(flag);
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
      Matrix4f matrix4f = (Matrix4f) MC_CLASSAB.MC_METHODJC().clone();
      Matrix4f matrix4f2 = (Matrix4f) MC_CLASSAB.MC_METHODKC().clone();
      Matrix4f matrix4f3;
      (matrix4f3 = new Matrix4f()).translation(0.0F, 0.0F, -2000.0F);
      MC_CLASSAB.MC_METHODJC().set(matrix4f3);
      (matrix4f3 = new Matrix4f()).setOrtho(0.0F, size2, length2, 0.0F, 1000.0F, 3000.0F);
      MC_CLASSAB.MC_METHODKC().set(matrix4f3);
      MC_CLASSAB.MC_METHODWC(this.getCapacity());
      MC_CLASSAB.MC_METHODVC(0, this.getCapacity());
      DrawContextHelper.setObject4(PositionTexColorVertexFormat.buildObject());
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS0A.MC_FIELDeA, MC_CLASS_A.MC_FIELDtA))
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
      MC_CLASSAB.MC_METHODJC().set(matrix4f);
      MC_CLASSAB.MC_METHODKC().set(matrix4f2);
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
      Matrix4f matrix4f = (Matrix4f) MC_CLASSAB.MC_METHODJC().clone();
      Matrix4f matrix4f2 = (Matrix4f) MC_CLASSAB.MC_METHODKC().clone();
      Matrix4f matrix4f3;
      (matrix4f3 = new Matrix4f()).translation(0.0F, 0.0F, -2000.0F);
      MC_CLASSAB.MC_METHODJC().set(matrix4f3);
      (matrix4f3 = new Matrix4f()).setOrtho(0.0F, size2, length2, 0.0F, 1000.0F, 3000.0F);
      MC_CLASSAB.MC_METHODKC().set(matrix4f3);
      MC_CLASSAB.MC_METHODWC(this.getCapacity());
      MC_CLASSAB.MC_METHODVC(0, this.getCapacity());
      DrawContextHelper.setObject4(PositionTexColorVertexFormat.buildObject());
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS0A.MC_FIELDeA, MC_CLASS_A.MC_FIELDtA))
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
      MC_CLASSAB.MC_METHODJC().set(matrix4f);
      MC_CLASSAB.MC_METHODKC().set(matrix4f2);
    } catch (Exception exception) {
      exception.printStackTrace();
    }
  }

  @Override
  public int getInt() {
    return this.mcJB.MC_FIELDyA;
  }

  @Override
  public int buildInt() {
    return mcIA.MC_METHODOB().MC_FIELDWA;
  }

  @Override
  public void setInt(int frameBufferId) {
    mcIA.MC_METHODOB().MC_FIELDWA = frameBufferId;
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public boolean isValid() {
    return this.mcJB.MC_FIELDPC;
  }
}
