package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.event.listener.TickListener;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import java.nio.FloatBuffer;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSIJ;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASSbG;
import net.minecraft.obf.MC_CLASScC;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public abstract class VertexDrawContextBase extends DrawContextHelper {
  private MC_CLASScC mccC;
  public MC_CLASSTF mcTF;
  public MemberAccessorBase memberAccessorBase;
  public final float[] floats = new float[] {1.0F, 1.0F, 1.0F, 1.0F};

  @Override
  public Object readObject() {
    return null;
  }

  @Override
  public void writeObject(Object value) {}

  @Override
  public void applyObject(Object value, String text, int intValue) {
    throw new ClientRuntimeException(StringTable.STR_BINDSAMPLERIMPL);
  }

  @Override
  public void dispatch() {
    Vec3dAccess.cleanup();
  }

  @Override
  public void execute2() {
    MC_CLASSbG.MC_METHOD_T(770, 771, 1, 0);
  }

  @Override
  public void execute4() {
    MC_CLASSbG.MC_METHODjT();
  }

  @Override
  public void applyObject(Object buffer, float floatValue) {
    MC_CLASSAA instance = MC_CLASSAA.MC_METHODuA();
    Matrix4f matrix4f = new Matrix4f();
    float floatValue2 = instance.MC_FIELDxB.MC_METHODnG() << 4;
    matrix4f.perspective(
        floatValue * (float) (Math.PI / 180.0),
        (float) instance.MC_METHODhB().MC_METHODqG() / instance.MC_METHODhB().MC_METHODrG(),
        0.05F,
        MathHelper.computeFloat(
            floatValue2 * 4.0F, (Integer) instance.MC_FIELDxB.MC_METHODoG().MC_METHODpG() << 4));
    MC_CLASSGA poseStack = new MC_CLASSGA();
    matrix4f.mul(poseStack.MC_METHOD4T().MC_METHOD5T());
    if (buffer instanceof FloatBuffer) {
      matrix4f.get((FloatBuffer) buffer);
    } else {
      ((Matrix4f) buffer).set(matrix4f);
    }
  }

  @Override
  public void applyString(String text, int intValue) {}

  @Override
  public Object createObject(int intValue, int intValue2) {
    return new Matrix4f().setOrtho(0.0F, intValue, 0.0F, intValue2, 0.1F, 1000.0F);
  }

  @Override
  public void setInt(int intValue) {
    MC_CLASSbG.MC_METHODAU(intValue);
  }

  @Override
  public void applyInt(int intValue, boolean flag) {
    MC_CLASSbG.MC_METHODAU(intValue);
  }

  @Override
  public void refresh() {
    if (this.mcTF == null) {
      this.mcTF = MC_CLASSKF.MC_METHODNT();
    }

    if (this.mccC == null) {
      this.mccC = new MC_CLASScC();
    }

    MC_CLASSKF.MC_METHODOT(this.mccC.MC_METHODPT(MC_CLASSIJ.MC_FIELDMK));
  }

  public void reset2() {
    if (this.mcTF != null) {
      MC_CLASSKF.MC_METHODOT(this.mcTF);
      this.mcTF = null;
    }

    if (this.mccC != null) {
      this.mccC.MC_METHODMT();
      this.mccC = null;
    }
  }

  @Override
  public void clearState() {
    MC_CLASSKF.MC_METHODOT(this.mcTF);
    this.mcTF = null;
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASSbG.MC_METHODmS(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyInt(int intValue) {
    MC_CLASSbG.MC_METHODZL(intValue);
  }

  @Override
  public void tick() {
    MC_CLASSbG.MC_METHODBU();
  }

  @Override
  public void onUpdate() {
    MC_CLASSbG.MC_METHODCU();
  }

  @Override
  public void execute3() {
    MC_CLASSbG.MC_METHODoS();
  }

  @Override
  public void setDeferredRenderTask(DeferredRenderTaskQueue deferredRenderTask) {
    TickListener.setRunnable(
        (Runnable) DeferredRenderTaskQueue.getRenderTaskCallback(deferredRenderTask));
  }

  @Override
  public void execute() {
    MC_CLASSbG.MC_METHOD_T(770, 771, 1, 771);
  }

  @Override
  public boolean isValid() {
    return MC_CLASSKF.MC_METHOD0J();
  }

  @Override
  public int createInt() {
    if (ClientState.dirty) {
      try {
        if (this.memberAccessorBase == null) {
          Class type;
          if ((type = (Class) Reflector.getObject(StringTable.STR_NET_VULKANMOD_GL_VKGLTEXTURE))
              == null) {
            return 33984;
          }

          this.memberAccessorBase =
              Reflector.createJvmMemberAccessor(type, StringTable.STR_ACTIVETEXTURE.readString());
        }

        return this.memberAccessorBase.readInt(null) + 33984;
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        return 33984;
      }
    } else {
      int[] intValues = new int[1];
      GL11.glGetIntegerv(34016, intValues);
      return intValues[0];
    }
  }

  @Override
  public void onInt(int intValue) {
    MC_CLASSbG.MC_METHODDU(intValue);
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
  public float[] getFloats() {
    return this.floats;
  }

  @Override
  public void execute7() {
    Vec3dAccess.initialize5();
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASSKF.MC_METHODiT(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void execute6() {
    MC_CLASSKF.MC_METHODkT();
  }

  @Override
  public int getInt2() {
    return MC_CLASSKF.MC_METHODoL().MC_METHODtL();
  }

  @Override
  public int computeInt() {
    return MC_CLASSKF.MC_METHODoL().MC_METHODsL();
  }

  @Override
  public int readInt() {
    return MC_CLASSKF.MC_METHODoL().MC_METHODqL();
  }

  @Override
  public int buildInt() {
    return MC_CLASSKF.MC_METHODoL().MC_METHODrL();
  }

  @Override
  public boolean isActive() {
    return MC_CLASSKF.MC_METHODoL().MC_METHODpL();
  }

  @Override
  public final void execute8() {
    Vec3dAccess.initialize6();
  }
}
