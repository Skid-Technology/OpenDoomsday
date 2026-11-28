package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.shader.PositionTexColorVertexFormat;
import java.util.function.Supplier;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS7A;
import org.joml.Matrix4f;

public class AbstractGlRenderTarget1_19_3 extends AbstractGlRenderTarget {
  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    float size2 = super.size;
    float length2 = super.length;
    float doubleValue = size2;
    float doubleValue2 = length2;

    try {
      Matrix4f matrix4f = (Matrix4f) MC_CLASS2A.MC_METHODpA().clone();
      Matrix4f matrix4f2 = (Matrix4f) MC_CLASS2A.MC_METHODqA().clone();
      Matrix4f matrix4f3;
      (matrix4f3 = new Matrix4f()).translation(0.0F, 0.0F, -2000.0F);
      MC_CLASS2A.MC_METHODpA().set(matrix4f3);
      (matrix4f3 = new Matrix4f()).setOrtho(0.0F, size2, length2, 0.0F, 1000.0F, 3000.0F);
      MC_CLASS2A.MC_METHODqA().set(matrix4f3);
      MC_CLASS2A.MC_METHODrA(this.getCapacity());
      MC_CLASS2A.MC_METHODsA(0, this.getCapacity());
      MC_CLASS2A.MC_METHODmA((Supplier) PositionTexColorVertexFormat.buildObject());
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDkA))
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
      MC_CLASS2A.MC_METHODpA().set(matrix4f);
      MC_CLASS2A.MC_METHODqA().set(matrix4f2);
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
      Matrix4f matrix4f = (Matrix4f) MC_CLASS2A.MC_METHODpA().clone();
      Matrix4f matrix4f2 = (Matrix4f) MC_CLASS2A.MC_METHODqA().clone();
      Matrix4f matrix4f3;
      (matrix4f3 = new Matrix4f()).translation(0.0F, 0.0F, -2000.0F);
      MC_CLASS2A.MC_METHODpA().set(matrix4f3);
      (matrix4f3 = new Matrix4f()).setOrtho(0.0F, size2, length2, 0.0F, 1000.0F, 3000.0F);
      MC_CLASS2A.MC_METHODqA().set(matrix4f3);
      MC_CLASS2A.MC_METHODrA(this.getCapacity());
      MC_CLASS2A.MC_METHODsA(0, this.getCapacity());
      MC_CLASS2A.MC_METHODmA((Supplier) PositionTexColorVertexFormat.buildObject());
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDkA))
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
      MC_CLASS2A.MC_METHODpA().set(matrix4f);
      MC_CLASS2A.MC_METHODqA().set(matrix4f2);
    } catch (Exception exception) {
      exception.printStackTrace();
    }
  }

  @Override
  public int getInt() {
    return super.mc8A.MC_FIELD8A;
  }

  @Override
  public boolean isActive() {
    return false;
  }
}
