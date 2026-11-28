package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.event.OnHurtCamHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.gl.GlFramebufferPool26_1;
import com.doomsdayclient.render.matrix.GuiRenderMatrixAdapter;
import com.doomsdayclient.render.matrix.MatrixStackRenderHook;
import com.doomsdayclient.render.matrix.MatrixStackView26_3;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;
import com.doomsdayclient.render.mesh.VertexBufferRenderer26_3;
import com.doomsdayclient.util.io.VarIntCodec;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSOF;
import net.minecraft.obf.MC_CLASSOJ;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASSUF;
import net.minecraft.obf.MC_CLASSUI;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSaG;
import net.minecraft.obf.MC_CLASSbG;
import net.minecraft.obf.MC_CLASSdC;
import net.minecraft.obf.MC_CLASSdF;
import net.minecraft.obf.MC_CLASSgC;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShG;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSpC;
import net.minecraft.obf.MC_CLASSyG;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;

public class DrawContext26_3 extends VertexDrawContextBase {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private float x;
  private float y;
  private float z;
  private float width;
  public MatrixStackRenderHook matrixStackRenderHook;
  public MC_CLASSdC mcdC;
  private final HashMap hashMap = new HashMap();
  private final VarIntCodec varIntCodec = new VarIntCodec();
  private MC_CLASSdC mcdC2 = new MC_CLASSdC("");
  private MC_CLASSMF mcMF;
  private MC_CLASSTF mcTF2;
  private float height;
  private float yaw;
  private boolean enabled;
  private float pitch;
  private float scale;

  @Override
  public void applyInt(int intValue, int intValue2) {}

  @Override
  public int getInt() {
    return MC_CLASSKF.MC_METHODkI().MC_METHODxT().MC_METHODyT().MC_METHODzT();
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
      float portalEffectIntensity = player.MC_FIELDoE;
      float effectBlendFactor = player.MC_METHOD1T(MC_CLASSUI.MC_FIELDVI, 1.0F);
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

  private void applyMcgC(MC_CLASSgC cameraRenderState, MC_CLASSGA poseStack) {
    if (cameraRenderState.MC_FIELDUK.MC_FIELDVK) {
      float backwardsInterpolatedWalkDistance = cameraRenderState.MC_FIELDUK.MC_FIELDWK;
      float bob = cameraRenderState.MC_FIELDUK.MC_FIELDXK;
      poseStack.MC_METHODvS(
          MC_CLASSBD.MC_METHOD2T(backwardsInterpolatedWalkDistance * (float) Math.PI) * bob * 0.5F,
          -MathHelper.parseFloat(
              MC_CLASSBD.MC_METHOD3T(backwardsInterpolatedWalkDistance * (float) Math.PI) * bob),
          0.0F);
      poseStack.MC_METHODWP(
          MC_CLASShG.MC_FIELDRK.MC_METHODxL(
              MC_CLASSBD.MC_METHOD2T(backwardsInterpolatedWalkDistance * (float) Math.PI)
                  * bob
                  * 3.0F));
      poseStack.MC_METHODWP(
          MC_CLASShG.MC_FIELDzF.MC_METHODxL(
              MathHelper.parseFloat(
                      MC_CLASSBD.MC_METHOD3T(
                              backwardsInterpolatedWalkDistance * (float) Math.PI - 0.2F)
                          * bob)
                  * 5.0F));
    }
  }

  private void updateMcgC(MC_CLASSgC cameraRenderState, MC_CLASSGA poseStack) {
    if (!OnHurtCamHook.isValid()) {
      if (cameraRenderState.MC_FIELDUK.MC_FIELDYK) {
        float hurtTime = cameraRenderState.MC_FIELDUK.MC_FIELDZK;
        if (cameraRenderState.MC_FIELDUK.MC_FIELDaK) {
          float floatValue = MathHelper.createFloat(cameraRenderState.MC_FIELDUK.MC_FIELDbK, 20.0F);
          poseStack.MC_METHODWP(
              MC_CLASShG.MC_FIELDRK.MC_METHODxL(40.0F - 8000.0F / (floatValue + 200.0F)));
        }

        if (hurtTime < 0.0F) {
          return;
        }

        float floatValue2;
        hurtTime =
            MC_CLASSBD.MC_METHOD2T(
                hurtTime
                    / cameraRenderState.MC_FIELDUK.MC_FIELDcK
                    * (floatValue2 = hurtTime / cameraRenderState.MC_FIELDUK.MC_FIELDcK)
                    * floatValue2
                    * floatValue2
                    * (float) Math.PI);
        float hurtDir = cameraRenderState.MC_FIELDUK.MC_FIELDdK;
        poseStack.MC_METHODWP(MC_CLASShG.MC_FIELD1F.MC_METHODxL(-hurtDir));
        float floatValue3 =
            (float)
                (-hurtTime * 14.0 * ((MC_CLASSpC) Vec3dAccess.getObject20()).MC_FIELDeK.MC_FIELDfK);
        poseStack.MC_METHODWP(MC_CLASShG.MC_FIELDRK.MC_METHODxL(floatValue3));
        poseStack.MC_METHODWP(MC_CLASShG.MC_FIELD1F.MC_METHODxL(hurtDir));
      }
    }
  }

  @Override
  public void setObject(Object object) {
    if (this.matrixStackRenderHook == null) {
      this.matrixStackRenderHook = new GuiRenderMatrixAdapter();
      this.mcdC =
          (MC_CLASSdC)
              ClientSessionStateAdapter.memberAccessorBase81.readObject(this.mcAA.MC_FIELDmH);
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(
          this.mcAA.MC_FIELDmH, this.matrixStackRenderHook);
    }

    if (this.matrixStackRenderHook.getMatrix4f() != null) {
      if (object instanceof FloatBuffer) {
        this.matrixStackRenderHook.getMatrix4f().get((FloatBuffer) object);
      } else {
        ((Matrix4f) object).set(this.matrixStackRenderHook.getMatrix4f());
      }
    } else {
      try {
        float gameTimeDeltaPartialTick = this.mcAA.MC_METHODxR().MC_METHODyR(true);
        MC_CLASSOJ optionsRenderState = ((MC_CLASSpC) Vec3dAccess.getObject20()).MC_FIELDeK;
        MC_CLASSgC cameraRenderState =
            ((MC_CLASSpC) Vec3dAccess.getObject20()).MC_FIELDqH.MC_FIELDCE;
        Matrix4f matrix4f = new Matrix4f(cameraRenderState.MC_FIELDgK);
        MC_CLASSGA poseStack = new MC_CLASSGA();
        this.updateMcgC(cameraRenderState, poseStack);
        if (optionsRenderState.MC_FIELDhK) {
          this.applyMcgC(cameraRenderState, poseStack);
        }

        matrix4f.mul(poseStack.MC_METHOD4T().MC_METHOD5T());
        float screenEffectScale = optionsRenderState.MC_FIELDiK;
        MC_CLASSBA player = this.mcAA.MC_FIELDWA;
        if (this.mcAA.MC_FIELDWA != null) {
          float floatValue =
              MC_CLASSBD.MC_METHODIJ(
                  gameTimeDeltaPartialTick, player.MC_FIELDpE, player.MC_FIELDoE);
          float effectBlendFactor =
              player.MC_METHOD1T(MC_CLASSUI.MC_FIELDVI, gameTimeDeltaPartialTick);
          float floatValue2;
          if ((floatValue2 =
                  MathHelper.computeFloat(floatValue, effectBlendFactor)
                      * (screenEffectScale * screenEffectScale))
              > 0.0F) {
            float product =
                (5.0F / (floatValue2 * floatValue2 + 5.0F) - floatValue2 * 0.04F)
                    * (5.0F / (floatValue2 * floatValue2 + 5.0F) - floatValue2 * 0.04F);
            Vector3f vector3f =
                new Vector3f(0.0F, MC_CLASSBD.MC_FIELDjK / 2.0F, MC_CLASSBD.MC_FIELDjK / 2.0F);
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
    return MC_CLASSKF.MC_METHODfJ()
        .MC_METHODgJ(
            new Matrix4f((Matrix4f) matrix4f),
            new Vector4f((Vector4f) vector4f),
            new Vector3f((Vector3f) vector3f),
            new Matrix4f((Matrix4f) matrix4f2));
  }

  @Override
  public void applyObject(Object renderPass, Object value, Object gpuTextureView) {
    ((MC_CLASSRF) renderPass)
        .MC_METHODVJ(
            value.toString(),
            (MC_CLASSaC) gpuTextureView,
            MC_CLASSKF.MC_METHODTJ().MC_METHODUJ(MC_CLASSdF.MC_FIELDOE));
  }

  private MC_CLASSaC getMcaC(int index) {
    HashMap hashMap2 = this.hashMap;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    MatrixStackView26_3 matrixStackView26_3;
    if ((matrixStackView26_3 = (MatrixStackView26_3) hashMap2.get(varIntCodec2)) == null) {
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

      MC_CLASSjF rgba8Unorm = MC_CLASSjF.MC_FIELDyF;
      matrixStackView26_3 = new MatrixStackView26_3(rgba8Unorm, intValue, intValue2, 1, index);
      this.hashMap.put(new VarIntCodec(index), matrixStackView26_3);
    }

    return (MC_CLASSaC) matrixStackView26_3.getObject();
  }

  @Override
  public void onObject(Object renderPass) {
    int intValue;
    if ((intValue = GL11.glGetInteger(32873)) > 0) {
      ((MC_CLASSRF) renderPass)
          .MC_METHODVJ(
              "Sampler0",
              this.getMcaC(intValue),
              MC_CLASSKF.MC_METHODTJ().MC_METHODUJ(MC_CLASSdF.MC_FIELDKG));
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
    if (this.mcdC2 != null) {
      MC_CLASSKF.MC_METHODsM(
          (MC_CLASSTF) this.createObject(floatValue2, floatValue3, floatValue5, floatValue6, true),
          MC_CLASSyG.MC_FIELDIK);
    }
  }

  @Override
  public void applyObject(Object matrix4f) {
    if (this.mcdC2 != null) {
      MC_CLASSKF.MC_METHODsM(this.mcdC2.MC_METHODwT((Matrix4f) matrix4f), MC_CLASSyG.MC_FIELDkK);
    }
  }

  @Override
  public void execute5() {
    if (this.matrixStackRenderHook != null) {
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(this.mcAA.MC_FIELDmH, this.mcdC);
      ((MC_CLASSdC) this.matrixStackRenderHook).MC_METHOD6T();
      this.matrixStackRenderHook = null;
      this.mcdC = null;
    }

    if (this.mcdC2 != null) {
      this.mcdC2.MC_METHOD6T();
      this.mcdC2 = null;
    }

    if (this.mcMF != null) {
      this.mcMF.MC_METHOD2S();
      this.mcMF = null;
    }

    this.hashMap.clear();
    this.reset2();
    GlFramebufferPool26_1.initialize();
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

    MC_CLASSbG.MC_METHOD3M(byteValue);
  }

  @Override
  public Object getObject(Object gpuTexture) {
    return MC_CLASSKF.MC_METHODkI().MC_METHODqJ((MC_CLASSWC) gpuTexture);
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
    return MC_CLASSKF.MC_METHODkI()
        .MC_METHOD7T(
            text, intValue, (MC_CLASSjF) gpuFormat, intValue2, intValue3, intValue4, intValue5);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue, Object gpuTexture2, double doubleValue) {
    MC_CLASSKF.MC_METHODkI()
        .MC_METHODlI()
        .MC_METHOD8T(
            (MC_CLASSWC) gpuTexture,
            MC_CLASSaG.MC_METHODDN(intValue),
            (MC_CLASSWC) gpuTexture2,
            1.0 - doubleValue);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue) {
    MC_CLASSKF.MC_METHODkI()
        .MC_METHODlI()
        .MC_METHODEN((MC_CLASSWC) gpuTexture, MC_CLASSaG.MC_METHODDN(intValue));
  }

  @Override
  public void applyVertexBufferRender(
      VertexBufferRenderer vertexBufferRenderer26_3, Object renderTarget2, Object gpuBufferSlice) {
    net.minecraft.obf.MC_CLASSJB renderTarget = (net.minecraft.obf.MC_CLASSJB) renderTarget2;
    VertexBufferRenderer26_3 vertexBufferRenderer26_32;
    MC_CLASSMF gpuBuffer =
        (MC_CLASSMF)
            (vertexBufferRenderer26_32 = (VertexBufferRenderer26_3) vertexBufferRenderer26_3)
                .getObject2();
    MC_CLASSMF gpuBuffer2 = (MC_CLASSMF) vertexBufferRenderer26_32.getObject3();
    MC_CLASSRF renderPass;
    (renderPass =
            MC_CLASSKF.MC_METHODkI()
                .MC_METHODlI()
                .MC_METHODwI(
                    UnsafeMemory.directBufferUtil,
                    renderTarget.MC_METHODtI(),
                    Optional.empty(),
                    renderTarget.MC_METHODuI() ? renderTarget.MC_METHODvI() : null,
                    OptionalDouble.empty()))
        .MC_METHODyI(MC_CLASSKF.MC_METHODxI((MC_CLASSXC) vertexBufferRenderer26_32.getMcXC2()));
    MC_CLASSKF.MC_METHODzI(renderPass);
    renderPass.MC_METHODiJ("DynamicTransforms", (MC_CLASSTF) gpuBufferSlice);
    if (vertexBufferRenderer26_32.getMcOB2() == MC_CLASSgF.MC_FIELDIH
        || vertexBufferRenderer26_32.getMcOB2() == MC_CLASSgF.MC_FIELDRE) {
      this.onObject(renderPass);
    }

    renderPass.MC_METHOD3I(0, gpuBuffer.MC_METHOD2I());
    renderPass.MC_METHOD5I(gpuBuffer2, MC_CLASSUF.MC_FIELDlK);
    VertexBufferRenderer26_3.ready = true;
    renderPass.MC_METHOD6I(vertexBufferRenderer26_32.getSize(), 1, 0, 0, 0);
    VertexBufferRenderer26_3.ready = false;
    renderPass.MC_METHOD7I();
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
    if (this.mcMF == null) {
      this.mcMF = (MC_CLASSMF) BlockPosAccess.computeObject(136, MC_CLASSKF.MC_FIELDmK);
      this.mcTF2 = (MC_CLASSTF) BlockPosAccess.computeObject(this.mcMF, 0, MC_CLASSKF.MC_FIELDmK);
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
              MC_CLASSOF
                  .MC_METHOD9T(memoryStack, MC_CLASSKF.MC_FIELDmK)
                  .MC_METHOD0T(matrix4f)
                  .MC_METHOD$T();
          MC_CLASSKF.MC_METHODkI().MC_METHODlI().MC_METHODHT(this.mcMF.MC_METHOD2I(), buffer);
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

    return this.mcTF2;
  }
}
