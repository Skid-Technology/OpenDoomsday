package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.event.OnHurtCamHook;
import com.doomsdayclient.event.listener.GetFovModifierFloatListener;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.GuiRenderMatrixAdapter;
import com.doomsdayclient.render.matrix.MatrixStackRenderHook;
import com.doomsdayclient.render.matrix.MatrixStackView1_21_6;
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
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASSBC;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSuB;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4fc;
import org.lwjgl.system.MemoryStack;

public class DrawContext1_21_6 extends VertexDrawContextBase {
  private final MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODBA();
  private final HashMap hashMap = new HashMap();
  private final VarIntCodec varIntCodec = new VarIntCodec();
  private float x;
  private float y;
  private float z;
  private float width;
  public MatrixStackRenderHook matrixStackRenderHook;
  public MC_CLASSBC mcBC;
  private MC_CLASSBC mcBC2 = new MC_CLASSBC("");
  private MC_CLASSTB mcTB;
  private MC_CLASSIB mcIB;
  private float height;
  private float yaw;
  private boolean enabled;
  private float pitch;
  private float scale;

  @Override
  public Object getObject() {
    return MC_CLASSSB.MC_METHODdB();
  }

  @Override
  public int getInt() {
    return MC_CLASSSB.MC_METHOD_B().MC_METHODEC();
  }

  @Override
  public int createInt() {
    return MC_CLASSRB.MC_METHODeB();
  }

  @Override
  public void applyInt(int intValue, int index) {
    HashMap hashMap2 = this.hashMap;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    MatrixStackView1_21_6 matrixStackView1_21_6;
    if ((matrixStackView1_21_6 = (MatrixStackView1_21_6) hashMap2.get(varIntCodec2)) == null) {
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

      MC_CLASSbB rgba8 = MC_CLASSbB.MC_FIELDrB;
      matrixStackView1_21_6 = new MatrixStackView1_21_6(rgba8, intValue2, intValue3, 0, index);
      this.hashMap.put(new VarIntCodec(index), matrixStackView1_21_6);
    }

    MC_CLASSSB.MC_METHOD9C(intValue, (MC_CLASSOB) matrixStackView1_21_6.getObject());
  }

  @Override
  public Object createObject(
      Object matrix4fc, Object vector4fc, Object vector3fc, Object matrix4fc2) {
    return MC_CLASSSB.MC_METHODsB()
        .MC_METHODtB(
            (Matrix4fc) matrix4fc,
            (Vector4fc) vector4fc,
            (Vector3fc) vector3fc,
            (Matrix4fc) matrix4fc2,
            1.0F);
  }

  @Override
  public void applyObject(Object renderPass, Object value, Object gpuTextureView) {
    ((MC_CLASSuB) renderPass).MC_METHOD0C(value.toString(), (MC_CLASSOB) gpuTextureView);
  }

  @Override
  public void update() {
    this.reset3();
    MC_CLASSPA player = this.mcHA.MC_FIELDeA;
    if (this.mcHA.MC_FIELDeA != null) {
      float portalEffectIntensity = player.MC_FIELDKC;
      float effectBlendFactor = player.MC_METHODaD(MC_CLASSCC.MC_FIELDLC, 1.0F);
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
    if (this.mcHA.MC_METHODbD() instanceof MC_CLASSgA) {
      MC_CLASSgA cameraEntity = (MC_CLASSgA) this.mcHA.MC_METHODbD();
      MC_CLASSDC options = this.mcHA.MC_FIELDMC;
      boolean firstPerson = this.mcHA.MC_FIELDMC.MC_METHODcD().MC_METHODdD();
      float floatValue = ((Double) options.MC_METHODeD().MC_METHODfD()).floatValue();
      fieldOfViewModifier = cameraEntity.MC_METHODgD(firstPerson, floatValue);
    } else {
      fieldOfViewModifier = 1.0F;
    }

    this.y = this.x;
    this.x = this.x + (fieldOfViewModifier - this.x) * 0.5F;
    this.x = MC_CLASShA.MC_METHODhD(this.x, 0.1F, 1.5F);
  }

  private float createFloat(MC_CLASSLB camera, float floatValue, boolean flag) {
    float floatValue2 = 70.0F;
    if (flag) {
      floatValue2 =
          ((Integer) this.mcHA.MC_FIELDMC.MC_METHODiD().MC_METHODfD()).intValue()
              * MC_CLASShA.MC_METHODPA(floatValue, this.y, this.x);
    }

    MC_CLASSSA entity;
    if (camera.MC_METHODjD() instanceof MC_CLASSSA
        && (entity = (MC_CLASSSA) camera.MC_METHODjD()).MC_METHODkD()) {
      floatValue = MathHelper.createFloat(entity.MC_FIELDNC + floatValue, 20.0F);
      floatValue2 /= (1.0F - 500.0F / (floatValue + 500.0F)) * 2.0F + 1.0F;
    }

    MC_CLASSGC fluidInCamera;
    if ((fluidInCamera = camera.MC_METHODlD()) == MC_CLASSGC.MC_FIELDOC
        || fluidInCamera == MC_CLASSGC.MC_FIELDPC) {
      floatValue = ((Double) this.mcHA.MC_FIELDMC.MC_METHODeD().MC_METHODfD()).floatValue();
      floatValue2 *= MC_CLASShA.MC_METHODPA(floatValue, 1.0F, 0.85714287F);
    }

    return GetFovModifierFloatListener.getFloat(floatValue2);
  }

  private void applyMcEA(MC_CLASSEA poseStack, float hurtDir) {
    if (!OnHurtCamHook.isValid()) {
      if (this.mcHA.MC_METHODbD() instanceof MC_CLASSSA) {
        MC_CLASSSA cameraEntity;
        float difference =
            (cameraEntity = (MC_CLASSSA) this.mcHA.MC_METHODbD()).MC_FIELDQC - hurtDir;
        if (cameraEntity.MC_METHODkD()) {
          hurtDir = MathHelper.createFloat(cameraEntity.MC_FIELDNC + hurtDir, 20.0F);
          poseStack.MC_METHODKB(
              MC_CLASSMB.MC_FIELDRC.MC_METHODJB(40.0F - 8000.0F / (hurtDir + 200.0F)));
        }

        if (difference < 0.0F) {
          return;
        }

        float floatValue;
        difference =
            (float)
                MathHelper.getDouble13(
                    difference
                        / cameraEntity.MC_FIELDSC
                        * (floatValue = difference / cameraEntity.MC_FIELDSC)
                        * floatValue
                        * floatValue
                        * (float) Math.PI);
        hurtDir = cameraEntity.MC_METHODmD();
        poseStack.MC_METHODKB(MC_CLASSMB.MC_FIELDeB.MC_METHODJB(-hurtDir));
        float floatValue2 =
            (float)
                (-difference * 14.0 * (Double) this.mcHA.MC_FIELDMC.MC_METHODnD().MC_METHODfD());
        poseStack.MC_METHODKB(MC_CLASSMB.MC_FIELDRC.MC_METHODJB(floatValue2));
        poseStack.MC_METHODKB(MC_CLASSMB.MC_FIELDeB.MC_METHODJB(hurtDir));
      }
    }
  }

  private void updateMcEA(MC_CLASSEA poseStack, float floatValue) {
    if (this.mcHA.MC_METHODbD() instanceof MC_CLASSgA) {
      MC_CLASSgA cameraEntity;
      float floatValue2 =
          BlockPosAccess.readFloat(cameraEntity = (MC_CLASSgA) this.mcHA.MC_METHODbD(), floatValue);
      floatValue = BlockPosAccess.findFloat(cameraEntity, floatValue);
      poseStack.MC_METHODoD(
          (float) MathHelper.getDouble13(floatValue2 * (float) Math.PI) * floatValue * 0.5F,
          (float)
              (-MathHelper.getDouble2(
                  MathHelper.getDouble14(floatValue2 * (float) Math.PI) * floatValue)),
          0.0F);
      poseStack.MC_METHODKB(
          MC_CLASSMB.MC_FIELDRC.MC_METHODJB(
              (float) (MathHelper.getDouble13(floatValue2 * (float) Math.PI) * floatValue * 3.0)));
      poseStack.MC_METHODKB(
          MC_CLASSMB.MC_FIELDdB.MC_METHODJB(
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
            (float) this.mcHA.MC_METHOD2B().MC_METHODpD() / this.mcHA.MC_METHOD2B().MC_METHODqD(),
            0.05F,
            this.mcHA.MC_FIELDbB.MC_METHODrD());
    MC_CLASSEA poseStack = new MC_CLASSEA();
    matrix4f.mul(poseStack.MC_METHODsD().MC_METHODtD());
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
      this.mcBC =
          (MC_CLASSBC)
              ClientSessionStateAdapter.memberAccessorBase81.readObject(this.mcHA.MC_FIELDbB);
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(
          this.mcHA.MC_FIELDbB, this.matrixStackRenderHook);
    }

    if (this.matrixStackRenderHook.getMatrix4f() != null) {
      if (object instanceof FloatBuffer) {
        this.matrixStackRenderHook.getMatrix4f().get((FloatBuffer) object);
      } else {
        ((Matrix4f) object).set(this.matrixStackRenderHook.getMatrix4f());
      }
    } else {
      try {
        float gameTimeDeltaPartialTick = this.mcHA.MC_METHODuD().MC_METHODvD(true);
        MC_CLASSLB mainCamera = this.mcHA.MC_FIELDbB.MC_METHODHB();
        float floatValue = this.createFloat(mainCamera, gameTimeDeltaPartialTick, true);
        Matrix4f projectionMatrix = this.mcHA.MC_FIELDbB.MC_METHODwD(floatValue);
        MC_CLASSEA poseStack = new MC_CLASSEA();
        this.applyMcEA(poseStack, mainCamera.MC_METHODxD());
        if ((Boolean) this.mcHA.MC_FIELDMC.MC_METHODyD().MC_METHODfD()) {
          this.updateMcEA(poseStack, mainCamera.MC_METHODxD());
        }

        projectionMatrix.mul(poseStack.MC_METHODsD().MC_METHODtD());
        if (this.mcHA.MC_FIELDeA != null) {
          float floatValue2 =
              ((Double) this.mcHA.MC_FIELDMC.MC_METHODzD().MC_METHODfD()).floatValue();
          float floatValue3 =
              MC_CLASShA.MC_METHODPA(
                  gameTimeDeltaPartialTick,
                  this.mcHA.MC_FIELDeA.MC_FIELDTC,
                  this.mcHA.MC_FIELDeA.MC_FIELDKC);
          float effectBlendFactor =
              this.mcHA.MC_FIELDeA.MC_METHODaD(MC_CLASSCC.MC_FIELDLC, gameTimeDeltaPartialTick);
          float floatValue4;
          if ((floatValue4 =
                  MathHelper.computeFloat(floatValue3, effectBlendFactor)
                      * (floatValue2 * floatValue2))
              > 0.0F) {
            float product =
                (5.0F / (floatValue4 * floatValue4 + 5.0F) - floatValue4 * 0.04F)
                    * (5.0F / (floatValue4 * floatValue4 + 5.0F) - floatValue4 * 0.04F);
            Vector3f vector3f =
                new Vector3f(0.0F, MC_CLASShA.MC_FIELDUC / 2.0F, MC_CLASShA.MC_FIELDUC / 2.0F);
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
    if (this.mcBC2 != null) {
      MC_CLASSSB.MC_METHOD2D(
          (MC_CLASSIB) this.createObject(floatValue2, floatValue3, floatValue5, floatValue6, true),
          MC_CLASSJC.MC_FIELDYC);
    }
  }

  @Override
  public void applyObject(Object matrix4f) {
    if (this.mcBC2 != null) {
      MC_CLASSSB.MC_METHOD2D(this.mcBC2.MC_METHOD1D((Matrix4f) matrix4f), MC_CLASSJC.MC_FIELDVC);
    }
  }

  @Override
  public void execute5() {
    if (this.matrixStackRenderHook != null) {
      ClientSessionStateAdapter.memberAccessorBase81.writeObject(this.mcHA.MC_FIELDbB, this.mcBC);
    }

    this.mcBC2.MC_METHOD3D();
    this.mcBC2 = null;
    if (this.mcTB != null) {
      this.mcTB.MC_METHOD6D();
      this.mcTB = null;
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
    MC_CLASSRB.MC_METHOD4D(flag, flag2, flag3, flag4);
  }

  @Override
  public Object getObject(Object gpuTexture) {
    return MC_CLASSSB.MC_METHOD_B().MC_METHODAC((MC_CLASS5A) gpuTexture);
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
    return MC_CLASSSB
        .MC_METHOD_B()
        .MC_METHODFC(
            text, intValue, (MC_CLASSbB) textureFormat, intValue2, intValue3, intValue4, intValue5);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue, Object gpuTexture2, double doubleValue) {
    MC_CLASSSB
        .MC_METHOD_B()
        .MC_METHODLC()
        .MC_METHODMC((MC_CLASS5A) gpuTexture, intValue, (MC_CLASS5A) gpuTexture2, 1.0);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue) {
    MC_CLASSSB.MC_METHOD_B().MC_METHODLC().MC_METHODNC((MC_CLASS5A) gpuTexture, intValue);
  }

  @Override
  public void applyVertexBufferRender(
      VertexBufferRenderer vertexBufferRenderer1_21_6,
      Object renderTarget2,
      Object gpuBufferSlice) {
    net.minecraft.obf.MC_CLASSNB renderTarget = (net.minecraft.obf.MC_CLASSNB) renderTarget2;
    VertexBufferRenderer1_21_6 vertexBufferRenderer1_21_62;
    MC_CLASSTB gpuBuffer =
        (MC_CLASSTB)
            (vertexBufferRenderer1_21_62 = (VertexBufferRenderer1_21_6) vertexBufferRenderer1_21_6)
                .getObject2();
    MC_CLASSTB gpuBuffer2 = (MC_CLASSTB) vertexBufferRenderer1_21_62.getObject3();
    MC_CLASSuB renderPass;
    (renderPass =
            MC_CLASSSB
                .MC_METHOD_B()
                .MC_METHODLC()
                .MC_METHODlC(
                    UnsafeMemory.directBufferUtil,
                    renderTarget.MC_METHODPB(),
                    OptionalInt.empty(),
                    renderTarget.MC_FIELD2B ? renderTarget.MC_METHODQB() : null,
                    OptionalDouble.empty()))
        .MC_METHODmC((MC_CLASSqB) vertexBufferRenderer1_21_62.getMcwA2());
    MC_CLASSSB.MC_METHODnC(renderPass);
    renderPass.MC_METHODoC("DynamicTransforms", (MC_CLASSIB) gpuBufferSlice);
    if (vertexBufferRenderer1_21_62.getMcCB2() != MC_CLASSnB.MC_FIELDBC) {
      vertexBufferRenderer1_21_62.getMcCB2();
    }

    renderPass.MC_METHODpC(0, gpuBuffer);
    renderPass.MC_METHODxC(gpuBuffer2, MC_CLASStB.MC_FIELDWC);
    TesselatorHelper.applyInt(3553, 10241, 9729);
    TesselatorHelper.applyInt(3553, 10240, 9729);
    VertexBufferRenderer1_21_6.ready = true;
    renderPass.MC_METHODyC(0, 0, vertexBufferRenderer1_21_62.getSize(), 1);
    VertexBufferRenderer1_21_6.ready = false;
    renderPass.MC_METHODzC();
  }

  @Override
  public Object createObject(
      float pitch2, float scale2, float height2, float yaw2, boolean enabled2) {
    if (this.mcTB == null) {
      this.mcTB = (MC_CLASSTB) BlockPosAccess.computeObject(136, MC_CLASSSB.MC_FIELDXC);
      this.mcIB = (MC_CLASSIB) BlockPosAccess.computeObject(this.mcTB, 0, MC_CLASSSB.MC_FIELDXC);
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
              MC_CLASSKC
                  .MC_METHOD7D(memoryStack, MC_CLASSSB.MC_FIELDXC)
                  .MC_METHOD8D(matrix4f)
                  .MC_METHOD9D();
          MC_CLASSSB.MC_METHOD_B().MC_METHODLC().MC_METHOD$D(this.mcTB.MC_METHOD0D(), buffer);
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

    return this.mcIB;
  }
}
