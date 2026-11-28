package com.doomsdayclient.mc.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.Buffer;
import java.nio.IntBuffer;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSLA;
import org.lwjgl.opengl.GL11C;

public abstract class GlFramebufferAdapter extends FramebufferAdapter {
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
  public static MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();

  public void applyInt(int intValue, int intValue2, boolean flag) {
    this.updateInt(intValue, intValue2, flag);
  }

  private void updateInt(int intValue, int intValue2, boolean flag) {
    MC_CLASS7B.MC_METHODKD();
    if (this.delay >= 0) {
      this.update();
    }

    this.render(intValue, intValue2, flag);
    if (this.delay >= 0) {
      MC_CLASS7B.MC_METHODLD(36160, 0);
    }
  }

  @Override
  public void update() {
    this.execute5();
    this.dispatch();
    if (this.ticks >= 0) {
      MC_CLASSAC.MC_METHODMD(this.ticks);
      this.ticks = -1;
    }

    if (this.getCapacity() >= 0) {
      MC_CLASSAC.MC_METHODMD(this.getCapacity());
      super.capacity = -1;
    }

    if (this.delay >= 0) {
      MC_CLASS7B.MC_METHODLD(36160, 0);
      MC_CLASS7B.MC_METHODND(this.delay);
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
          this.delay = MC_CLASS7B.MC_METHODOD();
          super.capacity = MC_CLASSAC.MC_METHODPD();
          if (this.active) {
            this.ticks = MC_CLASSAC.MC_METHODPD();
            TesselatorHelper.setInt(this.ticks);
            MC_CLASS7B.MC_METHODQD(3553, 10241, 9728);
            MC_CLASS7B.MC_METHODQD(3553, 10240, 9728);
            MC_CLASS7B.MC_METHODQD(3553, 34892, 0);
            MC_CLASS7B.MC_METHODQD(3553, 10242, 33071);
            MC_CLASS7B.MC_METHODQD(3553, 10243, 33071);
            TesselatorHelper.applyInt(
                3553, 0, 6402, super.index, super.count, 0, 6402, 5126, (java.nio.ByteBuffer) null);
          }

          this.applyInt(9728);
          TesselatorHelper.setInt(this.getCapacity());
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

          MC_CLASS7B.MC_METHODLD(36160, this.delay);
          MC_CLASS7B.MC_METHODRD(36160, 36064, 3553, this.getCapacity(), 0);
          if (this.active) {
            MC_CLASS7B.MC_METHODRD(36160, 36096, 3553, this.ticks, 0);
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
      MC_CLASS7B.MC_METHODQD(3553, 10241, color2);
      MC_CLASS7B.MC_METHODQD(3553, 10240, color2);
      MC_CLASS7B.MC_METHODSD(0);
    }
  }

  private void execute4() {
    int intValue;
    if ((intValue = MC_CLASS7B.MC_METHODTD(36160)) != 36053) {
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
      MC_CLASS7B.MC_METHODLD(36160, this.delay);
      if (flag) {
        MC_CLASS7B.MC_METHODUD(0, 0, super.size, super.length);
      }
    }
  }

  @Override
  public void dispatch() {
    if (this.delay >= 0) {
      MC_CLASS7B.MC_METHODLD(36160, 0);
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
    this.updateBoolean(MC_CLASSLA.MC_FIELDpA);
  }

  @Override
  public void execute() {
    if (this.delay >= 0) {
      this.applyBoolean(true);
      MC_CLASS7B.MC_METHODVD(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
      int clearMask = 16384;
      if (this.active) {
        MC_CLASS7B.MC_METHODWD(1.0);
        clearMask = 16640;
      }

      DrawContextHelper.updateInt(clearMask);
    }
  }

  public void updateBoolean(boolean flag) {
    if (this.delay >= 0) {
      this.applyBoolean(true);
      MC_CLASS7B.MC_METHODVD(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
      int clearMask = 16384;
      if (this.active) {
        MC_CLASS7B.MC_METHODWD(1.0);
        clearMask = 16640;
      }

      DrawContextHelper.updateInt(clearMask);
      this.dispatch();
    }
  }

  @Override
  public abstract void applyInt(int intValue, int intValue2, int intValue3, int intValue4);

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
          PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDkA);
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
    MC_CLASSLA.MC_METHODBA().MC_METHOD2A().MC_METHOD3A(true);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    setBoolean2(booleanValue);
  }

  public static void setBoolean2(boolean boolean2) {
    MC_CLASSLA.MC_METHODBA().MC_METHOD2A().MC_METHOD3A(boolean2);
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
    return mcLA.MC_METHOD2A().MC_FIELDHB;
  }

  @Override
  public void setInt(int frameBufferId) {
    mcLA.MC_METHOD2A().MC_FIELDHB = frameBufferId;
  }

  @Override
  public boolean isActive() {
    return false;
  }
}
