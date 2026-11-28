package com.doomsdayclient.mc.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.PositionTexColorVertexFormat;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.Buffer;
import java.nio.IntBuffer;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSzA;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11C;

public class Framebuffer1_21_4 extends FramebufferAdapter {
  public int offset;
  public boolean active;
  public int delay = -1;
  private int ticks;
  public float[] floats;
  public int color;
  private static final int INDEX = 36160;
  private static final int COUNT = 36064;
  private static final int SIZE = 36096;
  public boolean visible;
  public static MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();

  public void applyInt(int intValue, int intValue2, boolean flag) {
    this.updateInt(intValue, intValue2, flag);
  }

  private void updateInt(int intValue, int intValue2, boolean flag) {
    MC_CLASSzA.MC_METHODsB();
    if (this.delay >= 0) {
      this.update();
    }

    this.render(intValue, intValue2, flag);
    if (this.delay >= 0) {
      MC_CLASSzA.MC_METHODtB(36160, 0);
    }
  }

  @Override
  public void update() {
    this.execute5();
    this.dispatch();
    if (this.ticks >= 0) {
      MC_CLASSAB.MC_METHODuB(this.ticks);
      this.ticks = -1;
    }

    if (this.getCapacity() >= 0) {
      MC_CLASSAB.MC_METHODuB(this.getCapacity());
      super.capacity = -1;
    }

    if (this.delay >= 0) {
      MC_CLASSzA.MC_METHODtB(36160, 0);
      MC_CLASSzA.MC_METHODvB(this.delay);
      this.delay = -1;
    }
  }

  private void render(int size2, int length2, boolean flag) {
    if (!this.visible) {
      try {
        if (!ClientState.dirty) {
          super.size = size2;
          super.length = length2;
          super.index = size2;
          super.count = length2;
          this.delay = MC_CLASSzA.MC_METHODwB();
          super.capacity = MC_CLASSAB.MC_METHODxB();
          if (this.active) {
            this.ticks = MC_CLASSAB.MC_METHODxB();
            TesselatorHelper.setInt(this.ticks);
            MC_CLASSzA.MC_METHODyB(3553, 10241, 9728);
            MC_CLASSzA.MC_METHODyB(3553, 10240, 9728);
            MC_CLASSzA.MC_METHODyB(3553, 34892, 0);
            MC_CLASSzA.MC_METHODyB(3553, 10242, 33071);
            MC_CLASSzA.MC_METHODyB(3553, 10243, 33071);
            TesselatorHelper.applyInt(
                3553, 0, 6402, super.index, super.count, 0, 6402, 5126, (java.nio.ByteBuffer) null);
          }

          this.applyInt(9728);
          TesselatorHelper.setInt(this.getCapacity());
          MC_CLASSzA.MC_METHODyB(3553, 33085, 0);
          MC_CLASSzA.MC_METHODyB(3553, 33082, 0);
          MC_CLASSzA.MC_METHODyB(3553, 33083, 0);
          if (this.offset == 1) {
            TesselatorHelper.applyInt(
                3553,
                0,
                32855,
                super.index,
                super.count,
                0,
                6408,
                5121,
                (java.nio.ByteBuffer) null);
          } else if (this.offset == 2) {
            IntBuffer intBuffer;
            (intBuffer = NativeByteBufferHelper.getIntBuffer(4)).put(new int[] {1, 1, 1, 6403});
            ((Buffer) intBuffer).position(0);
            GL11C.glTexParameteriv(3553, 36422, intBuffer);
            TesselatorHelper.applyInt(
                3553, 0, 6403, super.index, super.count, 0, 6403, 5121, (java.nio.ByteBuffer) null);
          } else {
            TesselatorHelper.applyInt(
                3553,
                0,
                32856,
                super.index,
                super.count,
                0,
                6408,
                5121,
                (java.nio.ByteBuffer) null);
          }

          MC_CLASSzA.MC_METHODtB(36160, this.delay);
          MC_CLASSzA.MC_METHODzB(36160, 36064, 3553, this.getCapacity(), 0);
          if (this.active) {
            MC_CLASSzA.MC_METHODzB(36160, 36096, 3553, this.ticks, 0);
          }

          this.execute4();
          this.updateBoolean(flag);
          this.execute5();
        }
      } catch (Throwable exception) {
        this.delay = -1;
        this.visible = true;
        ClientLog.applyThrowable(exception);
      }
    }
  }

  @Override
  public void applyInt(int color2) {
    this.color = color2;
    if (this.delay >= 0) {
      TesselatorHelper.setInt(this.getCapacity());
      MC_CLASSzA.MC_METHODyB(3553, 10241, color2);
      MC_CLASSzA.MC_METHODyB(3553, 10240, color2);
      MC_CLASSzA.MC_METHOD1B(0);
    }
  }

  private void execute4() {
    int intValue;
    if ((intValue = MC_CLASSzA.MC_METHOD2B(36160)) != 36053) {
      if (intValue == 36054) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_ATTACHME);
      } else if (intValue == 36055) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_MISSING);
      } else if (intValue == 36059) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUF);
      } else if (intValue == 36060) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_READ_BUF);
      } else {
        throw new ClientRuntimeException(
            new ProtectedStringBuilder(StringTable.STR_GLCHECKFRAMEBUFFERSTATUS_RETURNED)
                .appendInt(intValue));
      }
    }
  }

  @Override
  public void execute2() {
    TesselatorHelper.setInt(this.getCapacity());
  }

  public void execute5() {
    TesselatorHelper.setInt(0);
  }

  @Override
  public void applyBoolean(boolean flag) {
    this.writeBoolean(flag);
  }

  private void writeBoolean(boolean flag) {
    if (this.delay >= 0) {
      MC_CLASSzA.MC_METHODtB(36160, this.delay);
      if (flag) {
        MC_CLASSzA.MC_METHOD3B(0, 0, super.size, super.length);
      }
    }
  }

  @Override
  public void dispatch() {
    if (this.delay >= 0) {
      MC_CLASSzA.MC_METHODtB(36160, 0);
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.floats[0] = floatValue;
    this.floats[1] = floatValue2;
    this.floats[2] = floatValue3;
    this.floats[3] = floatValue4;
  }

  @Override
  public void tick() {
    this.updateBoolean(MC_CLASSIA.MC_FIELDnA);
  }

  @Override
  public void execute() {
    if (this.delay >= 0) {
      this.applyBoolean(true);
      MC_CLASSzA.MC_METHOD4B(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
      int clearMask = 16384;
      if (this.active) {
        MC_CLASSzA.MC_METHOD5B(1.0);
        clearMask = 16640;
      }

      DrawContextHelper.updateInt(clearMask);
    }
  }

  public void updateBoolean(boolean flag) {
    if (this.delay >= 0) {
      this.applyBoolean(true);
      MC_CLASSzA.MC_METHOD4B(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
      int clearMask = 16384;
      if (this.active) {
        MC_CLASSzA.MC_METHOD5B(1.0);
        clearMask = 16640;
      }

      DrawContextHelper.updateInt(clearMask);
      this.dispatch();
    }
  }

  public void writeInt(int intValue, int intValue2, int intValue3, int intValue4) {}

  public void applyInt(
      int intValue,
      int intValue2,
      boolean flag,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {}

  @Override
  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, boolean flag3) {
    int intValue3 = flag3 ? 1 : 0;
    this.applyInt(intValue, intValue2, flag, flag2, intValue3);
  }

  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2) {
    this.applyInt(intValue, intValue2, flag, flag2, false);
  }

  @Override
  public void applyInt(int intValue, int intValue2, boolean active2, boolean flag, int offset2) {
    this.active = active2;
    this.offset = offset2;
    this.delay = -1;
    super.capacity = -1;
    this.ticks = -1;
    this.floats = new float[4];
    this.floats[0] = 1.0F;
    this.floats[1] = 1.0F;
    this.floats[2] = 1.0F;
    this.floats[3] = 0.0F;
    this.applyInt(intValue, intValue2, flag);
  }

  @Override
  public void execute3() {
    if (this.getCapacity() >= 0) {
      PoseStackOps poseStackOps =
          PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDoA);
      DrawContextHelper.updateInt(0, this.getCapacity());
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
      DrawContextHelper.setInt2(this.getCapacity());
      DrawContextHelper.updateInt(0, this.getCapacity());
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
      DrawContextHelper.setInt2(this.getCapacity());
      DrawContextHelper.updateInt(0, this.getCapacity());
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
      MC_CLASS4A.MC_METHOD8B(
          intValue / 255.0F, intValue2 / 255.0F, intValue3 / 255.0F, intValue4 / 255.0F);
      PoseStackProvider.resetState();
      MC_CLASS4A.MC_METHOD6B().set(matrix4f);
      MC_CLASS4A.MC_METHOD7B().set(matrix4f2);
    } catch (Exception exception) {
      exception.printStackTrace();
    }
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
  public void onUpdate() {
    resetState();
  }

  public static void resetState() {
    mcIA.MC_METHOD$A().MC_METHOD9B(true);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    setBoolean2(booleanValue);
  }

  public static void setBoolean2(boolean boolean2) {
    mcIA.MC_METHOD$A().MC_METHOD9B(boolean2);
  }

  @Override
  public int readInt() {
    return this.offset;
  }

  @Override
  public int getInt() {
    return this.delay;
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
    return this.active;
  }
}
