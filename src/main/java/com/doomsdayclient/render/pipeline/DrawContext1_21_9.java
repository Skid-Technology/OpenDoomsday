package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.event.OnHurtCamHook;
import com.doomsdayclient.event.listener.GetFovModifierFloatListener;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.GuiRenderMatrixAdapter;
import com.doomsdayclient.render.matrix.MatrixStackRenderHook;
import com.doomsdayclient.render.matrix.MatrixStackView1_21_9;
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
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSyA;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4fc;
import org.lwjgl.system.MemoryStack;

public class DrawContext1_21_9 extends VertexDrawContextBase {
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODCA();
  private final HashMap hashMap = new HashMap();
  private final VarIntCodec varIntCodec = new VarIntCodec();
  private float x;
  private float y;
  private float z;
  private float width;
  public MatrixStackRenderHook matrixStackRenderHook;
  public MC_CLASSbB mcbB;
  private MC_CLASSbB mcbB2 = new MC_CLASSbB("");
  private MC_CLASS4A mc4A;
  private MC_CLASSKA mcKA;
  private float height;
  private float yaw;
  private boolean enabled;
  private float pitch;
  private float scale;

  @Override
  public int getInt() {
    return MC_CLASSJA.MC_METHODeA().MC_METHODjA();
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public void applyInt(int intValue, int index) {
    HashMap hashMap2 = this.hashMap;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    MatrixStackView1_21_9 matrixStackView1_21_9;
    if ((matrixStackView1_21_9 = (MatrixStackView1_21_9) hashMap2.get(varIntCodec2)) == null) {
      int intValue2 = 16;
      int intValue3 = 16;
      int[] intArray;
      if ((intArray = TesselatorHelper.getIntArray(index)) != null) {
        intValue2 = intArray[0];
        intValue3 = intArray[1];
        if (intValue2 == 0) {
          intValue2 = 16;
        }

        if (intValue3 == 0) {
          intValue3 = 16;
        }
      }

      MC_CLASSiA rgba8 = MC_CLASSiA.MC_FIELDKA;
      matrixStackView1_21_9 = new MatrixStackView1_21_9(rgba8, intValue2, intValue3, 0, index);
      this.hashMap.put(new VarIntCodec(index), matrixStackView1_21_9);
    }

    MC_CLASSJA.MC_METHODgB(intValue, (MC_CLASSnA) matrixStackView1_21_9.getObject());
  }

  @Override
  public Object createObject(
      Object matrix4fc, Object vector4fc, Object vector3fc, Object matrix4fc2) {
    return MC_CLASSJA
        .MC_METHODAA()
        .MC_METHODBA(
            (Matrix4fc) matrix4fc,
            (Vector4fc) vector4fc,
            (Vector3fc) vector3fc,
            (Matrix4fc) matrix4fc2,
            1.0F);
  }

  @Override
  public void applyObject(Object renderPass, Object value, Object gpuTextureView) {
    ((MC_CLASS8A) renderPass).MC_METHODhB(value.toString(), (MC_CLASSnA) gpuTextureView);
  }

  @Override
  public void update() {
    this.reset3();
    MC_CLASSIB player = this.mcMA.MC_FIELDoA;
    if (this.mcMA.MC_FIELDoA != null) {
      float portalEffectIntensity = player.MC_FIELDwA;
      float effectBlendFactor = player.MC_METHODKC(MC_CLASSdB.MC_FIELDxA, 1.0F);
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
    if (this.mcMA.MC_METHODLC() instanceof MC_CLASSeB) {
      MC_CLASSeB cameraEntity = (MC_CLASSeB) this.mcMA.MC_METHODLC();
      MC_CLASSfB options = this.mcMA.MC_FIELDyA;
      boolean firstPerson = this.mcMA.MC_FIELDyA.MC_METHODMC().MC_METHODNC();
      float floatValue = ((Double) options.MC_METHODOC().MC_METHODPC()).floatValue();
      fieldOfViewModifier = cameraEntity.MC_METHODQC(firstPerson, floatValue);
    } else {
      fieldOfViewModifier = 1.0F;
    }

    this.y = this.x;
    this.x = this.x + (fieldOfViewModifier - this.x) * 0.5F;
    this.x = MC_CLASSiB.MC_METHODRC(this.x, 0.1F, 1.5F);
  }

  private float createFloat(MC_CLASSAB camera, float floatValue, boolean flag) {
    float floatValue2 = 70.0F;
    if (flag) {
      floatValue2 =
          ((Integer) this.mcMA.MC_FIELDyA.MC_METHODSC().MC_METHODPC()).intValue()
              * MC_CLASSiB.MC_METHODTC(floatValue, this.y, this.x);
    }

    MC_CLASSWB entity;
    if (camera.MC_METHODUC() instanceof MC_CLASSWB
        && (entity = (MC_CLASSWB) camera.MC_METHODUC()).MC_METHODVC()) {
      floatValue = MathHelper.createFloat(entity.MC_FIELDzA + floatValue, 20.0F);
      floatValue2 /= (1.0F - 500.0F / (floatValue + 500.0F)) * 2.0F + 1.0F;
    }

    MC_CLASSjB fluidInCamera;
    if ((fluidInCamera = camera.MC_METHODWC()) == MC_CLASSjB.MC_FIELD1A
        || fluidInCamera == MC_CLASSjB.MC_FIELD2A) {
      floatValue = ((Double) this.mcMA.MC_FIELDyA.MC_METHODOC().MC_METHODPC()).floatValue();
      floatValue2 *= MC_CLASSiB.MC_METHODTC(floatValue, 1.0F, 0.85714287F);
    }

    return GetFovModifierFloatListener.getFloat(floatValue2);
  }

  private void applyMcEA(MC_CLASSEA poseStack, float hurtDir) {
    if (!OnHurtCamHook.isValid()) {
      if (this.mcMA.MC_METHODLC() instanceof MC_CLASSWB) {
        MC_CLASSWB cameraEntity;
        float difference =
            (cameraEntity = (MC_CLASSWB) this.mcMA.MC_METHODLC()).MC_FIELD3A - hurtDir;
        if (cameraEntity.MC_METHODVC()) {
          hurtDir = MathHelper.createFloat(cameraEntity.MC_FIELDzA + hurtDir, 20.0F);
          poseStack.MC_METHODYC(
              MC_CLASSkB.MC_FIELD4A.MC_METHODXC(40.0F - 8000.0F / (hurtDir + 200.0F)));
        }

        if (difference < 0.0F) {
          return;
        }

        float floatValue;
        difference =
            (float)
                MathHelper.getDouble13(
                    difference
                        / cameraEntity.MC_FIELD5A
                        * (floatValue = difference / cameraEntity.MC_FIELD5A)
                        * floatValue
                        * floatValue
                        * (float) Math.PI);
        hurtDir = cameraEntity.MC_METHODZC();
        poseStack.MC_METHODYC(MC_CLASSkB.MC_FIELD6A.MC_METHODXC(-hurtDir));
        float floatValue2 =
            (float)
                (-difference * 14.0 * (Double) this.mcMA.MC_FIELDyA.MC_METHODaC().MC_METHODPC());
        poseStack.MC_METHODYC(MC_CLASSkB.MC_FIELD4A.MC_METHODXC(floatValue2));
        poseStack.MC_METHODYC(MC_CLASSkB.MC_FIELD6A.MC_METHODXC(hurtDir));
      }
    }
  }

  private void updateMcEA(MC_CLASSEA poseStack, float floatValue) {
    if (this.mcMA.MC_METHODLC() instanceof MC_CLASSeB) {
      MC_CLASSeB cameraEntity;
      float floatValue2 =
          BlockPosAccess.readFloat(cameraEntity = (MC_CLASSeB) this.mcMA.MC_METHODLC(), floatValue);
      floatValue = BlockPosAccess.findFloat(cameraEntity, floatValue);
      poseStack.MC_METHODbC(
          (float) MathHelper.getDouble13(floatValue2 * (float) Math.PI) * floatValue * 0.5F,
          (float)
              (-MathHelper.getDouble2(
                  MathHelper.getDouble14(floatValue2 * (float) Math.PI) * floatValue)),
          0.0F);
      poseStack.MC_METHODYC(
          MC_CLASSkB.MC_FIELD4A.MC_METHODXC(
              (float) (MathHelper.getDouble13(floatValue2 * (float) Math.PI) * floatValue * 3.0)));
      poseStack.MC_METHODYC(
          MC_CLASSkB.MC_FIELD7A.MC_METHODXC(
              (float)
                  (MathHelper.getDouble2(
                          MathHelper.getDouble14(floatValue2 * (float) Math.PI - 0.2F) * floatValue)
                      * 5.0)));
    }
  }

  @Override
  public void applyObject(Object buffer, float floatValue) {
    Matrix4f matrix4f;
    (matrix4f = new Matrix4f())
        .perspective(
            floatValue * (float) (Math.PI / 180.0),
            (float) this.mcMA.MC_METHODRA().MC_METHODcC() / this.mcMA.MC_METHODRA().MC_METHODdC(),
            0.05F,
            this.mcMA.MC_FIELDDA.MC_METHODeC());
    MC_CLASSEA poseStack = new MC_CLASSEA();
    matrix4f.mul(poseStack.MC_METHODfC().MC_METHODgC());
    if (buffer instanceof FloatBuffer) {
      matrix4f.get((FloatBuffer) buffer);
    } else {
      ((Matrix4f) buffer).set(matrix4f);
    }
  }

  @Override
  public void setObject(Object object) {
    if (this.matrixStackRenderHook == null) {
      this.matrixStackRenderHook = new GuiRenderMatrixAdapter();
      this.mcbB =
          (MC_CLASSbB)
              ClientSessionStateAdapter.memberAccessorBase81.readObject(this.mcMA.MC_FIELDDA);
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(
          this.mcMA.MC_FIELDDA, this.matrixStackRenderHook);
    }

    if (this.matrixStackRenderHook.getMatrix4f() != null) {
      if (object instanceof FloatBuffer) {
        this.matrixStackRenderHook.getMatrix4f().get((FloatBuffer) object);
      } else {
        ((Matrix4f) object).set(this.matrixStackRenderHook.getMatrix4f());
      }
    } else {
      try {
        float gameTimeDeltaPartialTick = this.mcMA.MC_METHODhC().MC_METHODiC(true);
        MC_CLASSAB mainCamera = this.mcMA.MC_FIELDDA.MC_METHODjC();
        float floatValue = this.createFloat(mainCamera, gameTimeDeltaPartialTick, true);
        Matrix4f projectionMatrix = this.mcMA.MC_FIELDDA.MC_METHODkC(floatValue);
        MC_CLASSEA poseStack = new MC_CLASSEA();
        this.applyMcEA(poseStack, mainCamera.MC_METHODlC());
        if ((Boolean) this.mcMA.MC_FIELDyA.MC_METHODmC().MC_METHODPC()) {
          this.updateMcEA(poseStack, mainCamera.MC_METHODlC());
        }

        projectionMatrix.mul(poseStack.MC_METHODfC().MC_METHODgC());
        if (this.mcMA.MC_FIELDoA != null) {
          float floatValue2 =
              ((Double) this.mcMA.MC_FIELDyA.MC_METHODnC().MC_METHODPC()).floatValue();
          float floatValue3 =
              MC_CLASSiB.MC_METHODTC(
                  gameTimeDeltaPartialTick,
                  this.mcMA.MC_FIELDoA.MC_FIELD8A,
                  this.mcMA.MC_FIELDoA.MC_FIELDwA);
          float effectBlendFactor =
              this.mcMA.MC_FIELDoA.MC_METHODKC(MC_CLASSdB.MC_FIELDxA, gameTimeDeltaPartialTick);
          float floatValue4;
          if ((floatValue4 =
                  MathHelper.computeFloat(floatValue3, effectBlendFactor)
                      * (floatValue2 * floatValue2))
              > 0.0F) {
            float product =
                (5.0F / (floatValue4 * floatValue4 + 5.0F) - floatValue4 * 0.04F)
                    * (5.0F / (floatValue4 * floatValue4 + 5.0F) - floatValue4 * 0.04F);
            Vector3f vector3f =
                new Vector3f(0.0F, MC_CLASSiB.MC_FIELD9A / 2.0F, MC_CLASSiB.MC_FIELD9A / 2.0F);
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
    if (this.mcbB2 != null) {
      MC_CLASSJA.MC_METHODpC(
          (MC_CLASSKA) this.createObject(floatValue2, floatValue3, floatValue5, floatValue6, true),
          MC_CLASSnB.MC_FIELDHB);
    }
  }

  @Override
  public void applyObject(Object matrix4f) {
    if (this.mcbB2 != null) {
      MC_CLASSJA.MC_METHODpC(this.mcbB2.MC_METHODoC((Matrix4f) matrix4f), MC_CLASSnB.MC_FIELD0A);
    }
  }

  @Override
  public void execute5() {
    if (this.matrixStackRenderHook != null) {
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(this.mcMA.MC_FIELDDA, this.mcbB);
    }

    this.mcbB2.MC_METHODqC();
    this.mcbB2 = null;
    if (this.mc4A != null) {
      this.mc4A.MC_METHODsC();
      this.mc4A = null;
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
    MC_CLASSkA.MC_METHODrC(flag, flag2, flag3, flag4);
  }

  @Override
  public Object getObject(Object gpuTexture) {
    return MC_CLASSJA.MC_METHODeA().MC_METHODfA((MC_CLASSjA) gpuTexture);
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
    return MC_CLASSJA.MC_METHODeA()
        .MC_METHODkA(
            text, intValue, (MC_CLASSiA) textureFormat, intValue2, intValue3, intValue4, intValue5);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue, Object gpuTexture2, double doubleValue) {
    MC_CLASSJA.MC_METHODeA()
        .MC_METHODqA()
        .MC_METHODrA((MC_CLASSjA) gpuTexture, intValue, (MC_CLASSjA) gpuTexture2, 1.0);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue) {
    MC_CLASSJA.MC_METHODeA().MC_METHODqA().MC_METHODsA((MC_CLASSjA) gpuTexture, intValue);
  }

  @Override
  public void applyVertexBufferRender(
      VertexBufferRenderer vertexBufferRenderer1_21_6,
      Object renderTarget2,
      Object gpuBufferSlice) {
    net.minecraft.obf.MC_CLASSgA renderTarget = (net.minecraft.obf.MC_CLASSgA) renderTarget2;
    VertexBufferRenderer1_21_6 vertexBufferRenderer1_21_62;
    MC_CLASS4A gpuBuffer =
        (MC_CLASS4A)
            (vertexBufferRenderer1_21_62 = (VertexBufferRenderer1_21_6) vertexBufferRenderer1_21_6)
                .getObject2();
    MC_CLASS4A gpuBuffer2 = (MC_CLASS4A) vertexBufferRenderer1_21_62.getObject3();
    MC_CLASS8A renderPass;
    (renderPass =
            MC_CLASSJA.MC_METHODeA()
                .MC_METHODqA()
                .MC_METHODEB(
                    UnsafeMemory.directBufferUtil,
                    renderTarget.MC_METHODXB(),
                    OptionalInt.empty(),
                    renderTarget.MC_FIELDUA ? renderTarget.MC_METHODYB() : null,
                    OptionalDouble.empty()))
        .MC_METHODFB((MC_CLASS3A) vertexBufferRenderer1_21_62.getMcwA2());
    MC_CLASSJA.MC_METHODGB(renderPass);
    renderPass.MC_METHODHB("DynamicTransforms", (MC_CLASSKA) gpuBufferSlice);
    if (vertexBufferRenderer1_21_62.getMcCB2() != MC_CLASSyA.MC_FIELDhA) {
      vertexBufferRenderer1_21_62.getMcCB2();
    }

    renderPass.MC_METHODIB(0, gpuBuffer);
    renderPass.MC_METHODQB(gpuBuffer2, MC_CLASS7A.MC_FIELD$A);
    TesselatorHelper.applyInt(3553, 10241, 9729);
    TesselatorHelper.applyInt(3553, 10240, 9729);
    VertexBufferRenderer1_21_6.ready = true;
    renderPass.MC_METHODRB(0, 0, vertexBufferRenderer1_21_62.getSize(), 1);
    VertexBufferRenderer1_21_6.ready = false;
    renderPass.MC_METHODSB();
  }

  @Override
  public Object createObject(
      float pitch2, float scale2, float height2, float yaw2, boolean enabled2) {
    if (this.mc4A == null) {
      this.mc4A = (MC_CLASS4A) BlockPosAccess.computeObject(136, MC_CLASSJA.MC_FIELD_A);
      this.mcKA = (MC_CLASSKA) BlockPosAccess.computeObject(this.mc4A, 0, MC_CLASSJA.MC_FIELD_A);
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
              MC_CLASSoB.MC_METHODtC(memoryStack, MC_CLASSJA.MC_FIELD_A)
                  .MC_METHODuC(matrix4f)
                  .MC_METHODvC();
          MC_CLASSJA.MC_METHODeA().MC_METHODqA().MC_METHODxC(this.mc4A.MC_METHODwC(), buffer);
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

    return this.mcKA;
  }
}
