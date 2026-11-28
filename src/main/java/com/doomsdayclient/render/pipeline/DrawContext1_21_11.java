package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.event.OnHurtCamHook;
import com.doomsdayclient.event.listener.GetFovModifierFloatListener;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.GuiRenderMatrixAdapter;
import com.doomsdayclient.render.matrix.MatrixStackRenderHook;
import com.doomsdayclient.render.matrix.MatrixStackView1_21_11;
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
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSxA;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4fc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;

public class DrawContext1_21_11 extends VertexDrawContextBase {
  public MC_CLASSNA mcNA = MC_CLASSNA.MC_METHODEA();
  private final HashMap hashMap = new HashMap();
  private final VarIntCodec varIntCodec = new VarIntCodec();
  private float x;
  private float y;
  private float z;
  private float width;
  public MatrixStackRenderHook matrixStackRenderHook;
  public MC_CLASSTB mcTB;
  private MC_CLASSTB mcTB2 = new MC_CLASSTB("");
  private MC_CLASSeA mceA;
  private MC_CLASSdA mcdA;
  private float height;
  private float yaw;
  private boolean enabled;
  private float pitch;
  private float scale;

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public int getInt() {
    return MC_CLASScA.MC_METHODiA().MC_METHODGC();
  }

  @Override
  public void applyInt(int intValue, int intValue2) {}

  @Override
  public Object createObject(
      Object matrix4fc, Object vector4fc, Object vector3fc, Object matrix4fc2) {
    return MC_CLASScA.MC_METHODdB()
        .MC_METHODeB(
            (Matrix4fc) matrix4fc,
            (Vector4fc) vector4fc,
            (Vector3fc) vector3fc,
            (Matrix4fc) matrix4fc2);
  }

  @Override
  public void applyObject(Object renderPass, Object value, Object gpuTextureView) {
    ((MC_CLASSlA) renderPass)
        .MC_METHODhB(
            value.toString(),
            (MC_CLASSkA) gpuTextureView,
            MC_CLASScA.MC_METHODfB().MC_METHODgB(MC_CLASSWB.MC_FIELDoA));
  }

  private MC_CLASSkA getMckA(int index) {
    HashMap hashMap2 = this.hashMap;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    MatrixStackView1_21_11 matrixStackView1_21_11;
    if ((matrixStackView1_21_11 = (MatrixStackView1_21_11) hashMap2.get(varIntCodec2)) == null) {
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

      MC_CLASSlB rgba8 = MC_CLASSlB.MC_FIELD7A;
      matrixStackView1_21_11 = new MatrixStackView1_21_11(rgba8, intValue, intValue2, 1, index);
      this.hashMap.put(new VarIntCodec(index), matrixStackView1_21_11);
    }

    return (MC_CLASSkA) matrixStackView1_21_11.getObject();
  }

  @Override
  public void onObject(Object renderPass) {
    int intValue;
    if ((intValue = GL11.glGetInteger(32873)) > 0) {
      ((MC_CLASSlA) renderPass)
          .MC_METHODhB(
              "Sampler0",
              this.getMckA(intValue),
              MC_CLASScA.MC_METHODfB().MC_METHODgB(MC_CLASSWB.MC_FIELDWB));
    }
  }

  @Override
  public void update() {
    this.reset3();
    MC_CLASSxA player = this.mcNA.MC_FIELDSA;
    if (this.mcNA.MC_FIELDSA != null) {
      float portalEffectIntensity = player.MC_FIELDpA;
      float effectBlendFactor = player.MC_METHODiB(MC_CLASSYB.MC_FIELDqA, 1.0F);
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

  private void reset3() {
    float fieldOfViewModifier;
    if (this.mcNA.MC_METHODjB() instanceof MC_CLASSZB) {
      MC_CLASSZB cameraEntity = (MC_CLASSZB) this.mcNA.MC_METHODjB();
      MC_CLASSaB options = this.mcNA.MC_FIELDrA;
      boolean firstPerson = this.mcNA.MC_FIELDrA.MC_METHODkB().MC_METHODlB();
      float floatValue = ((Double) options.MC_METHODmB().MC_METHODnB()).floatValue();
      fieldOfViewModifier = cameraEntity.MC_METHODoB(firstPerson, floatValue);
    } else {
      fieldOfViewModifier = 1.0F;
    }

    this.y = this.x;
    this.x = this.x + (fieldOfViewModifier - this.x) * 0.5F;
    this.x = MC_CLASSdB.MC_METHODpB(this.x, 0.1F, 1.5F);
  }

  private float createFloat(MC_CLASSMA camera, float floatValue, boolean flag) {
    float floatValue2 = 70.0F;
    if (flag) {
      floatValue2 =
          ((Integer) this.mcNA.MC_FIELDrA.MC_METHODqB().MC_METHODnB()).intValue()
              * MC_CLASSdB.MC_METHODrB(floatValue, this.y, this.x);
    }

    MC_CLASS_A livingEntity;
    if (camera.MC_METHODsB() instanceof MC_CLASS_A
        && (livingEntity = (MC_CLASS_A) camera.MC_METHODsB()).MC_METHODtB()) {
      floatValue = MathHelper.createFloat(livingEntity.MC_FIELDsA + floatValue, 20.0F);
      floatValue2 /= (1.0F - 500.0F / (floatValue + 500.0F)) * 2.0F + 1.0F;
    }

    MC_CLASSeB fluidInCamera;
    if ((fluidInCamera = camera.MC_METHODuB()) == MC_CLASSeB.MC_FIELDtA
        || fluidInCamera == MC_CLASSeB.MC_FIELDuA) {
      floatValue = ((Double) this.mcNA.MC_FIELDrA.MC_METHODmB().MC_METHODnB()).floatValue();
      floatValue2 *= MC_CLASSdB.MC_METHODrB(floatValue, 1.0F, 0.85714287F);
    }

    return GetFovModifierFloatListener.getFloat(floatValue2);
  }

  private void applyMcEA(MC_CLASSEA poseStack, float hurtDir) {
    if (!OnHurtCamHook.isValid()) {
      if (this.mcNA.MC_METHODjB() instanceof MC_CLASS_A) {
        MC_CLASS_A cameraEntity;
        float difference =
            (cameraEntity = (MC_CLASS_A) this.mcNA.MC_METHODjB()).MC_FIELDvA - hurtDir;
        if (cameraEntity.MC_METHODtB()) {
          hurtDir = MathHelper.createFloat(cameraEntity.MC_FIELDsA + hurtDir, 20.0F);
          poseStack.MC_METHODwB(
              MC_CLASSfB.MC_FIELDwA.MC_METHODvB(40.0F - 8000.0F / (hurtDir + 200.0F)));
        }

        if (difference < 0.0F) {
          return;
        }

        float floatValue;
        difference =
            (float)
                MathHelper.getDouble13(
                    difference
                        / cameraEntity.MC_FIELDxA
                        * (floatValue = difference / cameraEntity.MC_FIELDxA)
                        * floatValue
                        * floatValue
                        * (float) Math.PI);
        hurtDir = cameraEntity.MC_METHODxB();
        poseStack.MC_METHODwB(MC_CLASSfB.MC_FIELDyA.MC_METHODvB(-hurtDir));
        float floatValue2 =
            (float)
                (-difference * 14.0 * (Double) this.mcNA.MC_FIELDrA.MC_METHODyB().MC_METHODnB());
        poseStack.MC_METHODwB(MC_CLASSfB.MC_FIELDwA.MC_METHODvB(floatValue2));
        poseStack.MC_METHODwB(MC_CLASSfB.MC_FIELDyA.MC_METHODvB(hurtDir));
      }
    }
  }

  private void updateMcEA(MC_CLASSEA poseStack, float floatValue) {
    if (this.mcNA.MC_METHODjB() instanceof MC_CLASSZB) {
      MC_CLASSZB cameraEntity;
      float floatValue2 =
          BlockPosAccess.readFloat(cameraEntity = (MC_CLASSZB) this.mcNA.MC_METHODjB(), floatValue);
      floatValue = BlockPosAccess.findFloat(cameraEntity, floatValue);
      poseStack.MC_METHODzB(
          (float) MathHelper.getDouble13(floatValue2 * (float) Math.PI) * floatValue * 0.5F,
          (float)
              (-MathHelper.getDouble2(
                  MathHelper.getDouble14(floatValue2 * (float) Math.PI) * floatValue)),
          0.0F);
      poseStack.MC_METHODwB(
          MC_CLASSfB.MC_FIELDwA.MC_METHODvB(
              (float) (MathHelper.getDouble13(floatValue2 * (float) Math.PI) * floatValue * 3.0)));
      poseStack.MC_METHODwB(
          MC_CLASSfB.MC_FIELDzA.MC_METHODvB(
              (float)
                  (MathHelper.getDouble2(
                          MathHelper.getDouble14(floatValue2 * (float) Math.PI - 0.2F) * floatValue)
                      * 5.0)));
    }
  }

  @Override
  public void setObject(Object object) {
    if (this.matrixStackRenderHook == null) {
      this.matrixStackRenderHook = new GuiRenderMatrixAdapter();
      this.mcTB =
          (MC_CLASSTB)
              ClientSessionStateAdapter.memberAccessorBase81.readObject(this.mcNA.MC_FIELDRA);
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(
          this.mcNA.MC_FIELDRA, this.matrixStackRenderHook);
    }

    if (this.matrixStackRenderHook.getMatrix4f() != null) {
      if (object instanceof FloatBuffer) {
        this.matrixStackRenderHook.getMatrix4f().get((FloatBuffer) object);
      } else {
        ((Matrix4f) object).set(this.matrixStackRenderHook.getMatrix4f());
      }
    } else {
      try {
        float gameTimeDeltaPartialTick = this.mcNA.MC_METHOD1B().MC_METHOD2B(true);
        MC_CLASSMA mainCamera = this.mcNA.MC_FIELDRA.MC_METHOD3B();
        float floatValue = this.createFloat(mainCamera, gameTimeDeltaPartialTick, true);
        Matrix4f projectionMatrix = this.mcNA.MC_FIELDRA.MC_METHOD4B(floatValue);
        MC_CLASSEA poseStack = new MC_CLASSEA();
        this.applyMcEA(poseStack, mainCamera.MC_METHOD5B());
        if ((Boolean) this.mcNA.MC_FIELDrA.MC_METHOD6B().MC_METHODnB()) {
          this.updateMcEA(poseStack, mainCamera.MC_METHOD5B());
        }

        projectionMatrix.mul(poseStack.MC_METHOD7B().MC_METHOD8B());
        if (this.mcNA.MC_FIELDSA != null) {
          float floatValue2 =
              ((Double) this.mcNA.MC_FIELDrA.MC_METHOD9B().MC_METHODnB()).floatValue();
          float floatValue3 =
              MC_CLASSdB.MC_METHODrB(
                  gameTimeDeltaPartialTick,
                  this.mcNA.MC_FIELDSA.MC_FIELD1A,
                  this.mcNA.MC_FIELDSA.MC_FIELDpA);
          float effectBlendFactor =
              this.mcNA.MC_FIELDSA.MC_METHODiB(MC_CLASSYB.MC_FIELDqA, gameTimeDeltaPartialTick);
          float floatValue4;
          if ((floatValue4 =
                  MathHelper.computeFloat(floatValue3, effectBlendFactor)
                      * (floatValue2 * floatValue2))
              > 0.0F) {
            float product =
                (5.0F / (floatValue4 * floatValue4 + 5.0F) - floatValue4 * 0.04F)
                    * (5.0F / (floatValue4 * floatValue4 + 5.0F) - floatValue4 * 0.04F);
            Vector3f vector3f =
                new Vector3f(0.0F, MC_CLASSdB.MC_FIELD2A / 2.0F, MC_CLASSdB.MC_FIELD2A / 2.0F);
            gameTimeDeltaPartialTick =
                (this.z + gameTimeDeltaPartialTick * this.width) * (float) (Math.PI / 180.0);
            projectionMatrix.rotate(gameTimeDeltaPartialTick, vector3f);
            projectionMatrix.scale(1.0F / product, 1.0F, 1.0F);
            projectionMatrix.rotate(-gameTimeDeltaPartialTick, vector3f);
          }
        }

        if (object instanceof FloatBuffer) {
          projectionMatrix.get((FloatBuffer) object);
        } else {
          ((Matrix4f) object).set(projectionMatrix);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  @Override
  public void applyObject(Object value, Object value2) {}

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    if (this.mcTB2 != null) {
      MC_CLASScA.MC_METHOD$B(
          (MC_CLASSdA) this.createObject(floatValue2, floatValue3, floatValue5, floatValue6, true),
          MC_CLASSiB.MC_FIELDIB);
    }
  }

  @Override
  public void applyObject(Object matrix4f) {
    if (this.mcTB2 != null) {
      MC_CLASScA.MC_METHOD$B(this.mcTB2.MC_METHOD0B((Matrix4f) matrix4f), MC_CLASSiB.MC_FIELD3A);
    }
  }

  @Override
  public void execute5() {
    if (this.matrixStackRenderHook != null) {
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(this.mcNA.MC_FIELDRA, this.mcTB);
    }

    this.mcTB2.MC_METHOD_B();
    this.mcTB2 = null;
    if (this.mceA != null) {
      this.mceA.MC_METHODcC();
      this.mceA = null;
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
  public void applyBoolean(boolean flag, boolean flag2, boolean flag3, boolean flag4) {
    MC_CLASSjB.MC_METHODAC(flag, flag2, flag3, flag4);
  }

  @Override
  public Object getObject(Object gpuTexture) {
    return MC_CLASScA.MC_METHODiA().MC_METHODBC((MC_CLASSkB) gpuTexture);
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
    return MC_CLASScA.MC_METHODiA()
        .MC_METHODCC(
            text, intValue, (MC_CLASSlB) textureFormat, intValue2, intValue3, intValue4, intValue5);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue, Object gpuTexture2, double doubleValue) {
    MC_CLASScA.MC_METHODiA()
        .MC_METHODjA()
        .MC_METHODDC((MC_CLASSkB) gpuTexture, intValue, (MC_CLASSkB) gpuTexture2, 1.0);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue) {
    MC_CLASScA.MC_METHODiA().MC_METHODjA().MC_METHODEC((MC_CLASSkB) gpuTexture, intValue);
  }

  @Override
  public void applyVertexBufferRender(
      VertexBufferRenderer vertexBufferRenderer1_21_6,
      Object renderTarget2,
      Object gpuBufferSlice) {
    net.minecraft.obf.MC_CLASSTA renderTarget = (net.minecraft.obf.MC_CLASSTA) renderTarget2;
    VertexBufferRenderer1_21_6 vertexBufferRenderer1_21_62;
    MC_CLASSeA gpuBuffer =
        (MC_CLASSeA)
            (vertexBufferRenderer1_21_62 = (VertexBufferRenderer1_21_6) vertexBufferRenderer1_21_6)
                .getObject2();
    MC_CLASSeA gpuBuffer2 = (MC_CLASSeA) vertexBufferRenderer1_21_62.getObject3();
    MC_CLASSlA renderPass;
    (renderPass =
            MC_CLASScA.MC_METHODiA()
                .MC_METHODjA()
                .MC_METHODmA(
                    UnsafeMemory.directBufferUtil,
                    renderTarget.MC_METHODkA(),
                    OptionalInt.empty(),
                    renderTarget.MC_FIELDOA ? renderTarget.MC_METHODlA() : null,
                    OptionalDouble.empty()))
        .MC_METHODnA((MC_CLASSSA) vertexBufferRenderer1_21_62.getMcwA2());
    MC_CLASScA.MC_METHODvA(renderPass);
    renderPass.MC_METHODwA("DynamicTransforms", (MC_CLASSdA) gpuBufferSlice);
    if (vertexBufferRenderer1_21_62.getMcCB2() == MC_CLASSYA.MC_FIELDJA
        || vertexBufferRenderer1_21_62.getMcCB2() == MC_CLASSYA.MC_FIELDFA) {
      this.onObject(renderPass);
    }

    renderPass.MC_METHODxA(0, gpuBuffer);
    renderPass.MC_METHODyA(gpuBuffer2, MC_CLASShA.MC_FIELD4A);
    VertexBufferRenderer1_21_6.ready = true;
    renderPass.MC_METHODzA(0, 0, vertexBufferRenderer1_21_62.getSize(), 1);
    VertexBufferRenderer1_21_6.ready = false;
    renderPass.MC_METHOD1A();
  }

  @Override
  public Object createObject(
      float pitch2, float scale2, float height2, float yaw2, boolean enabled2) {
    if (this.mceA == null) {
      this.mceA = (MC_CLASSeA) BlockPosAccess.computeObject(136, MC_CLASScA.MC_FIELDAB);
      this.mcdA = (MC_CLASSdA) BlockPosAccess.computeObject(this.mceA, 0, MC_CLASScA.MC_FIELDAB);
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
              MC_CLASSrB.MC_METHODdC(memoryStack, MC_CLASScA.MC_FIELDAB)
                  .MC_METHODeC(matrix4f)
                  .MC_METHODfC();
          MC_CLASScA.MC_METHODiA().MC_METHODjA().MC_METHODhC(this.mceA.MC_METHODgC(), buffer);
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

    return this.mcdA;
  }
}
