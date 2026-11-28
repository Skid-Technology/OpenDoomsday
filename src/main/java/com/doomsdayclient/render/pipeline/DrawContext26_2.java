package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.event.OnHurtCamHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.gl.GlFramebufferPool1_21_5;
import com.doomsdayclient.render.matrix.GuiRenderMatrixAdapter;
import com.doomsdayclient.render.matrix.MatrixStackRenderHook;
import com.doomsdayclient.render.matrix.MatrixStackView26_2;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;
import com.doomsdayclient.render.mesh.VertexBufferRenderer26_2;
import com.doomsdayclient.util.io.VarIntCodec;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHD;
import net.minecraft.obf.MC_CLASSKD;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSUE;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSVD;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSWE;
import net.minecraft.obf.MC_CLASSXE;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSeD;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASSkD;
import net.minecraft.obf.MC_CLASSoC;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;

public class DrawContext26_2 extends VertexDrawContextBase {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private float x;
  private float y;
  private float z;
  private float width;
  public MatrixStackRenderHook matrixStackRenderHook;
  public MC_CLASScC mccC;
  private final HashMap hashMap = new HashMap();
  private final VarIntCodec varIntCodec = new VarIntCodec();
  private MC_CLASScC mccC2 = new MC_CLASScC("");
  private MC_CLASS4C mc4C;
  private MC_CLASS0C mc0C;
  private float height;
  private float yaw;
  private boolean enabled;
  private float pitch;
  private float scale;

  @Override
  public void applyInt(int intValue, int intValue2) {}

  @Override
  public int getInt() {
    return MC_CLASS2C.MC_METHODjB().MC_METHODeF().MC_METHODfF().MC_METHODgF();
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public void applyObject(Object value, Object value2) {}

  @Override
  public void update() {
    MC_CLASSBA player = this.mcAA.MC_FIELDWA;
    if (this.mcAA.MC_FIELDWA != null) {
      float portalEffectIntensity = player.MC_FIELDnC;
      float effectBlendFactor = player.MC_METHODhF(MC_CLASSUE.MC_FIELDoC, 1.0F);
      if (!(portalEffectIntensity > 0.0F) && !(effectBlendFactor > 0.0F)) {
        this.width = 0.0F;
        return;
      }

      this.width =
          (portalEffectIntensity * 20.0F + effectBlendFactor * 7.0F)
              / (portalEffectIntensity + effectBlendFactor);
      this.z = this.z + this.width;
    }
  }

  private void applyMcfC(MC_CLASSfC cameraRenderState, MC_CLASSGA poseStack) {
    if (cameraRenderState.MC_FIELDpC.MC_FIELDqC) {
      float backwardsInterpolatedWalkDistance = cameraRenderState.MC_FIELDpC.MC_FIELDrC;
      float bob = cameraRenderState.MC_FIELDpC.MC_FIELDsC;
      poseStack.MC_METHODvE(
          MC_CLASSkD.MC_METHODiF(backwardsInterpolatedWalkDistance * (float) Math.PI) * bob * 0.5F,
          -MathHelper.parseFloat(
              MC_CLASSkD.MC_METHODjF(backwardsInterpolatedWalkDistance * (float) Math.PI) * bob),
          0.0F);
      poseStack.MC_METHODEE(
          MC_CLASSWE.MC_FIELDtC.MC_METHODkF(
              MC_CLASSkD.MC_METHODiF(backwardsInterpolatedWalkDistance * (float) Math.PI)
                  * bob
                  * 3.0F));
      poseStack.MC_METHODEE(
          MC_CLASSWE.MC_FIELDuC.MC_METHODkF(
              MathHelper.parseFloat(
                      MC_CLASSkD.MC_METHODjF(
                              backwardsInterpolatedWalkDistance * (float) Math.PI - 0.2F)
                          * bob)
                  * 5.0F));
    }
  }

  private void updateMcfC(MC_CLASSfC cameraRenderState, MC_CLASSGA poseStack) {
    if (!OnHurtCamHook.isValid()) {
      if (cameraRenderState.MC_FIELDpC.MC_FIELDvC) {
        float hurtTime = cameraRenderState.MC_FIELDpC.MC_FIELDwC;
        if (cameraRenderState.MC_FIELDpC.MC_FIELDxC) {
          float floatValue = MathHelper.createFloat(cameraRenderState.MC_FIELDpC.MC_FIELDyC, 20.0F);
          poseStack.MC_METHODEE(
              MC_CLASSWE.MC_FIELDtC.MC_METHODkF(40.0F - 8000.0F / (floatValue + 200.0F)));
        }

        if (hurtTime < 0.0F) {
          return;
        }

        float floatValue2;
        hurtTime =
            MC_CLASSkD.MC_METHODiF(
                hurtTime
                    / cameraRenderState.MC_FIELDpC.MC_FIELDzC
                    * (floatValue2 = hurtTime / cameraRenderState.MC_FIELDpC.MC_FIELDzC)
                    * floatValue2
                    * floatValue2
                    * (float) Math.PI);
        float hurtDir = cameraRenderState.MC_FIELDpC.MC_FIELD1C;
        poseStack.MC_METHODEE(MC_CLASSWE.MC_FIELD2C.MC_METHODkF(-hurtDir));
        float floatValue3 =
            (float)
                (-hurtTime * 14.0 * ((MC_CLASSoC) Vec3dAccess.getObject20()).MC_FIELD3C.MC_FIELD4C);
        poseStack.MC_METHODEE(MC_CLASSWE.MC_FIELDtC.MC_METHODkF(floatValue3));
        poseStack.MC_METHODEE(MC_CLASSWE.MC_FIELD2C.MC_METHODkF(hurtDir));
      }
    }
  }

  @Override
  public void setObject(Object object) {
    if (this.matrixStackRenderHook == null) {
      this.matrixStackRenderHook = new GuiRenderMatrixAdapter();
      this.mccC =
          (MC_CLASScC)
              ClientSessionStateAdapter.memberAccessorBase81.readObject(this.mcAA.MC_FIELDZC);
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(
          this.mcAA.MC_FIELDZC, this.matrixStackRenderHook);
    }

    if (this.matrixStackRenderHook.getMatrix4f() != null) {
      if (object instanceof FloatBuffer) {
        this.matrixStackRenderHook.getMatrix4f().get((FloatBuffer) object);
      } else {
        ((Matrix4f) object).set(this.matrixStackRenderHook.getMatrix4f());
      }
    } else {
      try {
        float gameTimeDeltaPartialTick = this.mcAA.MC_METHODlF().MC_METHODmF(true);
        MC_CLASSXE optionsRenderState = ((MC_CLASSoC) Vec3dAccess.getObject20()).MC_FIELD3C;
        MC_CLASSfC cameraRenderState =
            ((MC_CLASSoC) Vec3dAccess.getObject20()).MC_FIELDfC.MC_FIELDeB;
        Matrix4f matrix4f = new Matrix4f(cameraRenderState.MC_FIELD5C);
        MC_CLASSGA poseStack = new MC_CLASSGA();
        this.updateMcfC(cameraRenderState, poseStack);
        if (optionsRenderState.MC_FIELD6C) {
          this.applyMcfC(cameraRenderState, poseStack);
        }

        matrix4f.mul(poseStack.MC_METHODnF().MC_METHODoF());
        float screenEffectScale = optionsRenderState.MC_FIELD7C;
        MC_CLASSBA player = this.mcAA.MC_FIELDWA;
        if (this.mcAA.MC_FIELDWA != null) {
          float floatValue =
              MC_CLASSkD.MC_METHODpF(
                  gameTimeDeltaPartialTick, player.MC_FIELD8C, player.MC_FIELDnC);
          float effectBlendFactor =
              player.MC_METHODhF(MC_CLASSUE.MC_FIELDoC, gameTimeDeltaPartialTick);
          float floatValue2;
          if ((floatValue2 =
                  MathHelper.computeFloat(floatValue, effectBlendFactor)
                      * (screenEffectScale * screenEffectScale))
              > 0.0F) {
            float product =
                (5.0F / (floatValue2 * floatValue2 + 5.0F) - floatValue2 * 0.04F)
                    * (5.0F / (floatValue2 * floatValue2 + 5.0F) - floatValue2 * 0.04F);
            Vector3f vector3f =
                new Vector3f(0.0F, MC_CLASSkD.MC_FIELD9C / 2.0F, MC_CLASSkD.MC_FIELD9C / 2.0F);
            gameTimeDeltaPartialTick =
                (this.z + gameTimeDeltaPartialTick * this.width) * (float) (Math.PI / 180.0);
            matrix4f.rotate(gameTimeDeltaPartialTick, vector3f);
            matrix4f.scale(1.0F / product, 1.0F, 1.0F);
            matrix4f.rotate(-gameTimeDeltaPartialTick, vector3f);
          }
        }

        if (object instanceof FloatBuffer) {
          matrix4f.get((FloatBuffer) object);
        } else {
          ((Matrix4f) object).set(matrix4f);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  @Override
  public Object createObject(Object matrix4f, Object vector4f, Object vector3f, Object matrix4f2) {
    return MC_CLASS2C
        .MC_METHODVC()
        .MC_METHODWC(
            new Matrix4f((Matrix4f) matrix4f),
            new Vector4f((Vector4f) vector4f),
            new Vector3f((Vector3f) vector3f),
            new Matrix4f((Matrix4f) matrix4f2));
  }

  @Override
  public void applyObject(Object renderPass, Object value, Object gpuTextureView) {
    ((MC_CLASS9C) renderPass)
        .MC_METHODLC(
            value.toString(),
            (MC_CLASSZC) gpuTextureView,
            MC_CLASS2C.MC_METHODJC().MC_METHODKC(MC_CLASSHD.MC_FIELDtB));
  }

  private MC_CLASSZC getMcZC(int index) {
    HashMap hashMap2 = this.hashMap;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    MatrixStackView26_2 matrixStackView26_2;
    if ((matrixStackView26_2 = (MatrixStackView26_2) hashMap2.get(varIntCodec2)) == null) {
      int intValue = 16;
      int intValue2 = 16;
      int[] intArray;
      if ((intArray = TesselatorHelper.getIntArray(index)) != null) {
        if (intArray[0] > 0) {
          intValue = intArray[0];
        }

        if (intArray[1] > 0) {
          intValue2 = intArray[1];
        }
      }

      MC_CLASSOD rgba8Unorm = MC_CLASSOD.MC_FIELD5B;
      matrixStackView26_2 = new MatrixStackView26_2(rgba8Unorm, intValue, intValue2, 1, index);
      this.hashMap.put(new VarIntCodec(index), matrixStackView26_2);
    }

    return (MC_CLASSZC) matrixStackView26_2.getObject();
  }

  @Override
  public void onObject(Object renderPass) {
    int intValue;
    if ((intValue = GL11.glGetInteger(32873)) > 0) {
      ((MC_CLASS9C) renderPass)
          .MC_METHODLC(
              "Sampler0",
              this.getMcZC(intValue),
              MC_CLASS2C.MC_METHODJC().MC_METHODKC(MC_CLASSHD.MC_FIELD9B));
    }
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {}

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    if (this.mccC2 != null) {
      MC_CLASS2C.MC_METHODID(
          (MC_CLASS0C) this.createObject(floatValue2, floatValue3, floatValue5, floatValue6, true),
          MC_CLASSeD.MC_FIELD0C);
    }
  }

  @Override
  public void applyObject(Object matrix4f) {
    if (this.mccC2 != null) {
      MC_CLASS2C.MC_METHODID(this.mccC2.MC_METHODqF((Matrix4f) matrix4f), MC_CLASSeD.MC_FIELD$C);
    }
  }

  @Override
  public void execute5() {
    if (this.matrixStackRenderHook != null) {
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(this.mcAA.MC_FIELDZC, this.mccC);
      ((MC_CLASScC) this.matrixStackRenderHook).MC_METHODrF();
      this.matrixStackRenderHook = null;
      this.mccC = null;
    }

    if (this.mccC2 != null) {
      this.mccC2.MC_METHODrF();
      this.mccC2 = null;
    }

    if (this.mc4C != null) {
      this.mc4C.MC_METHOD9E();
      this.mc4C = null;
    }

    this.hashMap.clear();
    this.reset2();
    GlFramebufferPool1_21_5.initialize();
  }

  @Override
  public void applyBoolean(boolean flag, boolean flag2, boolean flag3, boolean flag4) {
    byte byteValue = 0;
    if (flag) {
      byteValue = 1;
    }

    if (flag2) {
      byteValue |= 2;
    }

    if (flag3) {
      byteValue |= 4;
    }

    if (flag4) {
      byteValue |= 8;
    }

    MC_CLASSWD.MC_METHODSD(byteValue);
  }

  @Override
  public Object getObject(Object gpuTexture) {
    return MC_CLASS2C.MC_METHODjB().MC_METHODgC((MC_CLASSVC) gpuTexture);
  }

  @Override
  public Object createObject(
      String text,
      int intValue,
      Object gpuFormat,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5) {
    return MC_CLASS2C.MC_METHODjB()
        .MC_METHODsF(
            text, intValue, (MC_CLASSOD) gpuFormat, intValue2, intValue3, intValue4, intValue5);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue, Object gpuTexture2, double doubleValue) {
    MC_CLASS2C.MC_METHODjB()
        .MC_METHODkB()
        .MC_METHODtF(
            (MC_CLASSVC) gpuTexture,
            MC_CLASSVD.MC_METHODfD(intValue),
            (MC_CLASSVC) gpuTexture2,
            1.0 - doubleValue);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue) {
    MC_CLASS2C.MC_METHODjB()
        .MC_METHODkB()
        .MC_METHODgD((MC_CLASSVC) gpuTexture, MC_CLASSVD.MC_METHODfD(intValue));
  }

  @Override
  public void applyVertexBufferRender(
      VertexBufferRenderer vertexBufferRenderer26_2, Object renderTarget2, Object gpuBufferSlice) {
    net.minecraft.obf.MC_CLASSIB renderTarget = (net.minecraft.obf.MC_CLASSIB) renderTarget2;
    VertexBufferRenderer26_2 vertexBufferRenderer26_22;
    MC_CLASS4C gpuBuffer =
        (MC_CLASS4C)
            (vertexBufferRenderer26_22 = (VertexBufferRenderer26_2) vertexBufferRenderer26_2)
                .getObject2();
    MC_CLASS4C gpuBuffer2 = (MC_CLASS4C) vertexBufferRenderer26_22.getObject3();
    MC_CLASS9C renderPass;
    (renderPass =
            MC_CLASS2C.MC_METHODjB()
                .MC_METHODkB()
                .MC_METHODuB(
                    UnsafeMemory.directBufferUtil,
                    renderTarget.MC_METHODsB(),
                    Optional.empty(),
                    renderTarget.MC_FIELDaB ? renderTarget.MC_METHODtB() : null,
                    OptionalDouble.empty()))
        .MC_METHODvB((MC_CLASSWC) vertexBufferRenderer26_22.getMcWC2());
    MC_CLASS2C.MC_METHODwB(renderPass);
    renderPass.MC_METHODYC("DynamicTransforms", (MC_CLASS0C) gpuBufferSlice);
    if (vertexBufferRenderer26_22.getMcNB2() == MC_CLASSKD.MC_FIELDKC
        || vertexBufferRenderer26_22.getMcNB2() == MC_CLASSKD.MC_FIELDwB) {
      this.onObject(renderPass);
    }

    renderPass.MC_METHODzB(0, gpuBuffer.MC_METHODyB());
    renderPass.MC_METHOD2B(gpuBuffer2, C.MC_FIELD_C);
    VertexBufferRenderer26_2.ready = true;
    renderPass.MC_METHOD3B(vertexBufferRenderer26_22.getSize(), 1, 0, 0, 0);
    VertexBufferRenderer26_2.ready = false;
    renderPass.MC_METHOD4B();
  }

  public Matrix4f createMatrix4f(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, boolean flag) {
    return new Matrix4f()
        .setOrtho(
            0.0F,
            floatValue,
            flag ? floatValue2 : 0.0F,
            flag ? 0.0F : floatValue2,
            floatValue3,
            floatValue4);
  }

  @Override
  public Object createObject(
      float pitch2, float scale2, float height2, float yaw2, boolean enabled2) {
    if (this.mc4C == null) {
      this.mc4C = (MC_CLASS4C) BlockPosAccess.computeObject(136, MC_CLASS2C.MC_FIELDAD);
      this.mc0C = (MC_CLASS0C) BlockPosAccess.computeObject(this.mc4C, 0, MC_CLASS2C.MC_FIELDAD);
    }

    if (this.pitch != pitch2
        || this.scale != scale2
        || this.height != height2
        || this.yaw != yaw2
        || this.enabled != enabled2) {
      Matrix4f matrix4f = this.createMatrix4f(pitch2, scale2, height2, yaw2, enabled2);
      Throwable exception = null;

      {
        MemoryStack memoryStack = MemoryStack.stackPush();

        try {
          ByteBuffer buffer =
              MC_CLASS6C.MC_METHODuF(memoryStack, MC_CLASS2C.MC_FIELDAD)
                  .MC_METHODvF(matrix4f)
                  .MC_METHODwF();
          MC_CLASS2C.MC_METHODjB().MC_METHODkB().MC_METHODBF(this.mc4C.MC_METHODyB(), buffer);
        } finally {
          if (memoryStack != null) {
            memoryStack.close();
          }
        }
      }

      this.pitch = pitch2;
      this.scale = scale2;
      this.height = height2;
      this.yaw = yaw2;
      this.enabled = enabled2;
    }

    return this.mc0C;
  }
}
