package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.event.OnHurtCamHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.GuiRenderMatrixAdapter;
import com.doomsdayclient.render.matrix.MatrixStackRenderHook;
import com.doomsdayclient.render.matrix.MatrixStackView26_1;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;
import com.doomsdayclient.render.mesh.VertexBufferRenderer1_21_6;
import com.doomsdayclient.util.io.VarIntCodec;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4fc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;

public class DrawContext26_1 extends VertexDrawContextBase {
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODHA();
  private float x;
  private float y;
  private float z;
  private float width;
  public MatrixStackRenderHook matrixStackRenderHook;
  public MC_CLASS9B mc9B;
  private final HashMap hashMap = new HashMap();
  private final VarIntCodec varIntCodec = new VarIntCodec();
  private MC_CLASS9B mc9B2 = new MC_CLASS9B("");
  private MC_CLASSqA mcqA;
  private MC_CLASSJB mcJB;
  private float height;
  private float yaw;
  private boolean enabled;
  private float pitch;
  private float scale;

  @Override
  public void applyInt(int intValue, int intValue2) {}

  @Override
  public int getInt() {
    return MC_CLASSoA.MC_METHODWA().MC_METHODPD();
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public void applyObject(Object value, Object value2) {}

  @Override
  public void update() {
    MC_CLASSZA player = this.mcMA.MC_FIELDCA;
    if (this.mcMA.MC_FIELDCA != null) {
      float portalEffectIntensity = player.MC_FIELDDB;
      float effectBlendFactor = player.MC_METHODQD(MC_CLASS0B.MC_FIELDEB, 1.0F);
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

  private void applyMcVA(MC_CLASSVA cameraRenderState, MC_CLASSEA poseStack) {
    if (cameraRenderState.MC_FIELDFB.MC_FIELDGB) {
      float backwardsInterpolatedWalkDistance = cameraRenderState.MC_FIELDFB.MC_FIELDHB;
      float bob = cameraRenderState.MC_FIELDFB.MC_FIELDIB;
      poseStack.MC_METHODyC(
          MC_CLASS7B.MC_METHODRD(backwardsInterpolatedWalkDistance * (float) Math.PI) * bob * 0.5F,
          -MathHelper.parseFloat(
              MC_CLASS7B.MC_METHODSD((double) (backwardsInterpolatedWalkDistance * (float) Math.PI))
                  * bob),
          0.0F);
      poseStack.MC_METHODUD(
          MC_CLASS_B.MC_FIELDJB.MC_METHODTD(
              MC_CLASS7B.MC_METHODRD(backwardsInterpolatedWalkDistance * (float) Math.PI)
                  * bob
                  * 3.0F));
      poseStack.MC_METHODUD(
          MC_CLASS_B.MC_FIELDKB.MC_METHODTD(
              MathHelper.parseFloat(
                      MC_CLASS7B.MC_METHODSD(
                              (double) (backwardsInterpolatedWalkDistance * (float) Math.PI - 0.2F))
                          * bob)
                  * 5.0F));
    }
  }

  private void updateMcVA(MC_CLASSVA cameraRenderState, MC_CLASSEA poseStack) {
    if (!OnHurtCamHook.isValid()) {
      if (cameraRenderState.MC_FIELDFB.MC_FIELDLB) {
        float hurtTime = cameraRenderState.MC_FIELDFB.MC_FIELDMB;
        if (cameraRenderState.MC_FIELDFB.MC_FIELDNB) {
          float floatValue = MathHelper.createFloat(cameraRenderState.MC_FIELDFB.MC_FIELDOB, 20.0F);
          poseStack.MC_METHODUD(
              MC_CLASS_B.MC_FIELDJB.MC_METHODTD(40.0F - 8000.0F / (floatValue + 200.0F)));
        }

        if (hurtTime < 0.0F) {
          return;
        }

        float floatValue2;
        hurtTime =
            MC_CLASS7B.MC_METHODRD(
                hurtTime
                    / cameraRenderState.MC_FIELDFB.MC_FIELDPB
                    * (floatValue2 = hurtTime / cameraRenderState.MC_FIELDFB.MC_FIELDPB)
                    * floatValue2
                    * floatValue2
                    * (float) Math.PI);
        float hurtDir = cameraRenderState.MC_FIELDFB.MC_FIELDQB;
        poseStack.MC_METHODUD(MC_CLASS_B.MC_FIELDRB.MC_METHODTD(-hurtDir));
        float floatValue3 =
            (float) (-hurtTime * 14.0 * this.mcMA.MC_FIELDaA.MC_METHODWC().MC_FIELDSB.MC_FIELDTB);
        poseStack.MC_METHODUD(MC_CLASS_B.MC_FIELDJB.MC_METHODTD(floatValue3));
        poseStack.MC_METHODUD(MC_CLASS_B.MC_FIELDRB.MC_METHODTD(hurtDir));
      }
    }
  }

  @Override
  public void setObject(Object object) {
    if (this.matrixStackRenderHook == null) {
      this.matrixStackRenderHook = new GuiRenderMatrixAdapter();
      this.mc9B =
          (MC_CLASS9B)
              ClientSessionStateAdapter.memberAccessorBase81.readObject(this.mcMA.MC_FIELDaA);
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(
          this.mcMA.MC_FIELDaA, this.matrixStackRenderHook);
    }

    if (this.matrixStackRenderHook.getMatrix4f() != null) {
      if (object instanceof FloatBuffer) {
        this.matrixStackRenderHook.getMatrix4f().get((FloatBuffer) object);
      } else {
        ((Matrix4f) object).set(this.matrixStackRenderHook.getMatrix4f());
      }
    } else {
      try {
        float gameTimeDeltaPartialTick = this.mcMA.MC_METHODVD().MC_METHODWD(true);
        MC_CLASSAC optionsRenderState = this.mcMA.MC_FIELDaA.MC_METHODWC().MC_FIELDSB;
        MC_CLASSVA cameraRenderState = this.mcMA.MC_FIELDaA.MC_METHODWC().MC_FIELD5A.MC_FIELDPA;
        Matrix4f matrix4f = new Matrix4f(cameraRenderState.MC_FIELDUB);
        MC_CLASSEA poseStack = new MC_CLASSEA();
        this.updateMcVA(cameraRenderState, poseStack);
        if (optionsRenderState.MC_FIELDVB) {
          this.applyMcVA(cameraRenderState, poseStack);
        }

        matrix4f.mul(poseStack.MC_METHODXD().MC_METHODYD());
        float screenEffectScale = optionsRenderState.MC_FIELDWB;
        MC_CLASSZA player = this.mcMA.MC_FIELDCA;
        if (this.mcMA.MC_FIELDCA != null) {
          float floatValue =
              MC_CLASS7B.MC_METHODZD(
                  gameTimeDeltaPartialTick, player.MC_FIELDXB, player.MC_FIELDDB);
          float effectBlendFactor =
              player.MC_METHODQD(MC_CLASS0B.MC_FIELDEB, gameTimeDeltaPartialTick);
          float floatValue2;
          if ((floatValue2 =
                  MathHelper.computeFloat(floatValue, effectBlendFactor)
                      * (screenEffectScale * screenEffectScale))
              > 0.0F) {
            float product =
                (5.0F / (floatValue2 * floatValue2 + 5.0F) - floatValue2 * 0.04F)
                    * (5.0F / (floatValue2 * floatValue2 + 5.0F) - floatValue2 * 0.04F);
            Vector3f vector3f =
                new Vector3f(0.0F, MC_CLASS7B.MC_FIELDYB / 2.0F, MC_CLASS7B.MC_FIELDYB / 2.0F);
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
  public Object createObject(
      Object matrix4fc, Object vector4fc, Object vector3fc, Object matrix4fc2) {
    return MC_CLASSoA.MC_METHODLB()
        .MC_METHODMB(
            (Matrix4fc) matrix4fc,
            (Vector4fc) vector4fc,
            (Vector3fc) vector3fc,
            (Matrix4fc) matrix4fc2);
  }

  @Override
  public void applyObject(Object renderPass, Object value, Object gpuTextureView) {
    ((MC_CLASSvA) renderPass)
        .MC_METHOD$A(
            value.toString(),
            (MC_CLASSbA) gpuTextureView,
            MC_CLASSoA.MC_METHOD9A().MC_METHOD0A(A.MC_FIELDdA));
  }

  private MC_CLASSbA getMcbA(int index) {
    HashMap hashMap2 = this.hashMap;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    MatrixStackView26_1 matrixStackView26_1;
    if ((matrixStackView26_1 = (MatrixStackView26_1) hashMap2.get(varIntCodec2)) == null) {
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

      MC_CLASSKB rgba8 = MC_CLASSKB.MC_FIELDnA;
      matrixStackView26_1 = new MatrixStackView26_1(rgba8, intValue, intValue2, 1, index);
      this.hashMap.put(new VarIntCodec(index), matrixStackView26_1);
    }

    return (MC_CLASSbA) matrixStackView26_1.getObject();
  }

  @Override
  public void onObject(Object renderPass) {
    int intValue;
    if ((intValue = GL11.glGetInteger(32873)) > 0) {
      ((MC_CLASSvA) renderPass)
          .MC_METHOD$A(
              "Sampler0",
              this.getMcbA(intValue),
              MC_CLASSoA.MC_METHOD9A().MC_METHOD0A(A.MC_FIELDuA));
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
    if (this.mc9B2 != null) {
      MC_CLASSoA.MC_METHOD$B(
          (MC_CLASSJB) this.createObject(floatValue2, floatValue3, floatValue5, floatValue6, true),
          MC_CLASSXB.MC_FIELDZB);
    }
  }

  @Override
  public void applyObject(Object matrix4f) {
    if (this.mc9B2 != null) {
      MC_CLASSoA.MC_METHOD$B(this.mc9B2.MC_METHODaD((Matrix4f) matrix4f), MC_CLASSXB.MC_FIELDaB);
    }
  }

  @Override
  public void execute5() {
    if (this.matrixStackRenderHook != null) {
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(this.mcMA.MC_FIELDaA, this.mc9B);
    }

    this.mc9B2.MC_METHODbD();
    this.mc9B2 = null;
    if (this.mcqA != null) {
      this.mcqA.MC_METHOD_C();
      this.mcqA = null;
    }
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

    MC_CLASSOB.MC_METHODIC(byteValue);
  }

  @Override
  public Object getObject(Object gpuTexture) {
    return MC_CLASSoA.MC_METHODWA().MC_METHODWB((MC_CLASS8A) gpuTexture);
  }

  @Override
  public Object createObject(
      String text,
      int intValue,
      Object textureFormat,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5) {
    return MC_CLASSoA.MC_METHODWA()
        .MC_METHODcD(
            text, intValue, (MC_CLASSKB) textureFormat, intValue2, intValue3, intValue4, intValue5);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue, Object gpuTexture2, double doubleValue) {
    MC_CLASSoA.MC_METHODWA()
        .MC_METHODXA()
        .MC_METHODdD((MC_CLASS8A) gpuTexture, intValue, (MC_CLASS8A) gpuTexture2, 1.0);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue) {
    MC_CLASSoA.MC_METHODWA().MC_METHODXA().MC_METHODSC((MC_CLASS8A) gpuTexture, intValue);
  }

  @Override
  public void applyVertexBufferRender(
      VertexBufferRenderer vertexBufferRenderer1_21_6,
      Object renderTarget2,
      Object gpuBufferSlice) {
    net.minecraft.obf.MC_CLASSRA renderTarget = (net.minecraft.obf.MC_CLASSRA) renderTarget2;
    VertexBufferRenderer1_21_6 vertexBufferRenderer1_21_62;
    MC_CLASSqA gpuBuffer =
        (MC_CLASSqA)
            (vertexBufferRenderer1_21_62 = (VertexBufferRenderer1_21_6) vertexBufferRenderer1_21_6)
                .getObject2();
    MC_CLASSqA gpuBuffer2 = (MC_CLASSqA) vertexBufferRenderer1_21_62.getObject3();
    MC_CLASSvA renderPass;
    (renderPass =
            MC_CLASSoA.MC_METHODWA()
                .MC_METHODXA()
                .MC_METHODhA(
                    UnsafeMemory.directBufferUtil,
                    renderTarget.MC_METHODIA(),
                    OptionalInt.empty(),
                    renderTarget.MC_FIELDLA ? renderTarget.MC_METHODgA() : null,
                    OptionalDouble.empty()))
        .MC_METHODiA((MC_CLASSwA) vertexBufferRenderer1_21_62.getMcwA2());
    MC_CLASSoA.MC_METHODjA(renderPass);
    renderPass.MC_METHODOB("DynamicTransforms", (MC_CLASSJB) gpuBufferSlice);
    if (vertexBufferRenderer1_21_62.getMcCB2() == MC_CLASSDB.MC_FIELDzA
        || vertexBufferRenderer1_21_62.getMcCB2() == MC_CLASSDB.MC_FIELDgA) {
      this.onObject(renderPass);
    }

    renderPass.MC_METHODlA(0, gpuBuffer);
    renderPass.MC_METHODnA(gpuBuffer2, MC_CLASSxA.MC_FIELDbB);
    VertexBufferRenderer1_21_6.ready = true;
    renderPass.MC_METHODoA(0, 0, vertexBufferRenderer1_21_62.getSize(), 1);
    VertexBufferRenderer1_21_6.ready = false;
    renderPass.MC_METHODpA();
  }

  @Override
  public Object createObject(
      float pitch2, float scale2, float height2, float yaw2, boolean enabled2) {
    if (this.mcqA == null) {
      this.mcqA = (MC_CLASSqA) BlockPosAccess.computeObject(136, MC_CLASSoA.MC_FIELDcB);
      this.mcJB = (MC_CLASSJB) BlockPosAccess.computeObject(this.mcqA, 0, MC_CLASSoA.MC_FIELDcB);
    }

    if (this.pitch != pitch2
        || this.scale != scale2
        || this.height != height2
        || this.yaw != yaw2
        || this.enabled != enabled2) {
      Matrix4f matrix4f =
          new Matrix4f()
              .setOrtho(
                  0.0F, pitch2, enabled2 ? scale2 : 0.0F, enabled2 ? 0.0F : scale2, height2, yaw2);
      Throwable exception = null;

      {
        MemoryStack memoryStack = MemoryStack.stackPush();

        try {
          ByteBuffer buffer =
              MC_CLASSsA.MC_METHODeD(memoryStack, MC_CLASSoA.MC_FIELDcB)
                  .MC_METHODfD(matrix4f)
                  .MC_METHODgD();
          MC_CLASSoA.MC_METHODWA().MC_METHODXA().MC_METHODiD(this.mcqA.MC_METHODhD(), buffer);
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

    return this.mcJB;
  }
}
