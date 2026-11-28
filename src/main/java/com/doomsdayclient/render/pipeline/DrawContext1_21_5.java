package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.event.listener.TickListener;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.reflect.FieldInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackView1_21_5;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;
import com.doomsdayclient.render.vulkan.VulkanShaderPipeline;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.VarIntCodec;
import java.nio.FloatBuffer;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSdA;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class DrawContext1_21_5 extends DrawContextHelper {
  private final HashMap hashMap = new HashMap();
  private final VarIntCodec varIntCodec = new VarIntCodec();
  public static FieldInvoker fieldInvoker;
  public MC_CLASSbA mcbA;

  @Override
  public Object readObject() {
    return null;
  }

  @Override
  public int getInt() {
    return MC_CLASSKA.MC_METHODRA().MC_METHODgB();
  }

  @Override
  public void writeObject(Object value) {}

  @Override
  public void applyObject(Object value, String text, int intValue) {
    throw new ClientRuntimeException(StringTable.STR_BINDSAMPLERIMPL);
  }

  @Override
  public void dispatch() {
    MC_CLASSaA.MC_METHOD3A();
  }

  @Override
  public void execute2() {
    MC_CLASSaA.MC_METHOD4A(770, 771, 1, 0);
  }

  @Override
  public void execute4() {
    MC_CLASSaA.MC_METHOD5A();
  }

  @Override
  public void applyString(String text, int intValue) {}

  @Override
  public void setInt(int intValue) {
    MC_CLASSaA.MC_METHOD6A(intValue);
  }

  @Override
  public void applyInt(int intValue, boolean flag) {
    MC_CLASSaA.MC_METHOD6A(intValue);
  }

  @Override
  public void applyInt(int intValue, int index) {
    if (ClientState.dirty) {
      if (fieldInvoker == null) {
        Class classValue = MC_CLASSKA.MC_METHODaA(0).getClass();
        ProtectedString init = StringTable.STR_INIT;
        fieldInvoker =
            Reflector.getJvmFieldAccessor(
                Reflector.constructorInvoker.computeReflectionBinding(classValue, init));
      }

      HashMap hashMap2 = this.hashMap;
      VarIntCodec varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index;
      MC_CLASSQA gpuTexture;
      if ((gpuTexture = (MC_CLASSQA) hashMap2.get(varIntCodec2)) == null) {
        int intValue2 = 16;
        int intValue3 = 16;
        int[] intArray;
        if ((intArray = TesselatorHelper.getIntArray(index)) != null) {
          intValue2 = intArray[0];
          intValue3 = intArray[1];
        }

        MatrixStackView1_21_5 matrixStackView1_21_5 =
            new MatrixStackView1_21_5(MC_CLASSWA.MC_FIELDJA, intValue2, intValue3, 0, index);
        gpuTexture =
            (MC_CLASSQA)
                fieldInvoker.getObject(
                    matrixStackView1_21_5.MC_METHODtA(),
                    matrixStackView1_21_5.MC_METHODoA(),
                    matrixStackView1_21_5.MC_METHODlA(0),
                    matrixStackView1_21_5.MC_METHODmA(0),
                    matrixStackView1_21_5.MC_METHODnA(),
                    matrixStackView1_21_5.MC_METHODtB(),
                    VulkanShaderPipeline.getShaderUniformBridg()
                        .getObject(matrixStackView1_21_5.MC_METHODtB()));
        this.hashMap.put(new VarIntCodec(index), gpuTexture);
      }

      MC_CLASSKA.MC_METHOD7A(intValue, gpuTexture);
    } else {
      HashMap hashMap3 = this.hashMap;
      VarIntCodec varIntCodec3 = this.varIntCodec;
      this.varIntCodec.index = index;
      MatrixStackView1_21_5 matrixStackView1_21_52;
      if ((matrixStackView1_21_52 = (MatrixStackView1_21_5) hashMap3.get(varIntCodec3)) == null) {
        int intValue4 = 16;
        int intValue5 = 16;
        int[] intArray2;
        if ((intArray2 = TesselatorHelper.getIntArray(index)) != null) {
          intValue4 = intArray2[0];
          intValue5 = intArray2[1];
        }

        matrixStackView1_21_52 =
            new MatrixStackView1_21_5(MC_CLASSWA.MC_FIELDJA, intValue4, intValue5, 0, index);
        this.hashMap.put(new VarIntCodec(index), matrixStackView1_21_52);
      }

      MC_CLASSKA.MC_METHOD7A(intValue, matrixStackView1_21_52);
    }
  }

  @Override
  public void refresh() {
    if (this.mcbA == null) {
      this.mcbA = MC_CLASSKA.MC_METHOD8A();
    }

    MC_CLASSKA.MC_METHODDB(
        new MC_CLASSbA(
            150.0F,
            200.0F,
            this.mcbA.MC_METHOD$A(),
            this.mcbA.MC_METHOD_A(),
            this.mcbA.MC_METHODAB(),
            this.mcbA.MC_METHODBB(),
            this.mcbA.MC_METHODCB()));
  }

  @Override
  public void clearState() {
    MC_CLASSKA.MC_METHODDB(
        new MC_CLASSbA(
            this.mcbA.MC_METHOD9A(),
            this.mcbA.MC_METHOD0A(),
            this.mcbA.MC_METHOD$A(),
            this.mcbA.MC_METHOD_A(),
            this.mcbA.MC_METHODAB(),
            this.mcbA.MC_METHODBB(),
            this.mcbA.MC_METHODCB()));
    this.mcbA = null;
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASSaA.MC_METHODEB(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyInt(int intValue) {
    MC_CLASSaA.MC_METHODFB(intValue);
  }

  @Override
  public void tick() {
    MC_CLASSaA.MC_METHODGB();
  }

  @Override
  public void onUpdate() {
    MC_CLASSaA.MC_METHODHB();
  }

  @Override
  public void execute3() {
    MC_CLASSaA.MC_METHODIB();
  }

  @Override
  public void setDeferredRenderTask(DeferredRenderTaskQueue deferredRenderTask) {
    TickListener.setRunnable(
        (Runnable) DeferredRenderTaskQueue.getRenderTaskCallback(deferredRenderTask));
  }

  @Override
  public void execute() {
    MC_CLASSaA.MC_METHOD4A(770, 771, 1, 771);
  }

  @Override
  public boolean isValid() {
    return MC_CLASSKA.MC_METHODJB();
  }

  @Override
  public void applyBoolean(boolean flag, boolean flag2, boolean flag3, boolean flag4) {
    MC_CLASSaA.MC_METHODKB(flag, flag2, flag3, flag4);
  }

  @Override
  public int createInt() {
    return MC_CLASSaA.MC_METHODLB();
  }

  @Override
  public void onInt(int intValue) {
    MC_CLASSaA.MC_METHODMB(intValue);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASSKA.MC_METHODNB(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public float[] getFloats() {
    return MC_CLASSKA.MC_METHOD1A();
  }

  @Override
  public void update() {}

  @Override
  public void setObject(Object object) {
    if (object instanceof FloatBuffer) {
      MC_CLASSKA.MC_METHODxA().get((FloatBuffer) object);
    } else {
      ((Matrix4f) object).set(MC_CLASSKA.MC_METHODxA());
    }
  }

  @Override
  public void applyObject(Object matrix4f) {
    MC_CLASSKA.MC_METHODxA().set((Matrix4f) matrix4f);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    MC_CLASSKA.MC_METHODxA().identity();
    MC_CLASSKA.MC_METHODxA()
        .ortho(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6);
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return new Matrix4f().setOrtho(0.0F, intValue, 0.0F, intValue2, 0.1F, 1000.0F);
  }

  @Override
  public void execute7() {
    MC_CLASSdA.MC_METHODOB();
  }

  @Override
  public int readInt() {
    return MC_CLASSKA.MC_FIELDIA.MC_METHODPB();
  }

  @Override
  public int buildInt() {
    return MC_CLASSKA.MC_FIELDIA.MC_METHODQB();
  }

  @Override
  public int computeInt() {
    return MC_CLASSKA.MC_FIELDIA.MC_METHODRB();
  }

  @Override
  public int getInt2() {
    return MC_CLASSKA.MC_FIELDIA.MC_METHODSB();
  }

  @Override
  public boolean isActive() {
    return MC_CLASSKA.MC_FIELDIA.MC_METHODYA();
  }

  @Override
  public void execute6() {
    MC_CLASSKA.MC_METHODTB();
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASSKA.MC_METHODUB(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyObject(Object vector3f, Object vector3f2) {
    MC_CLASSKA.MC_METHODVB((Vector3f) vector3f, (Vector3f) vector3f2);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    MC_CLASSKA.MC_METHOD5E(
        new Vector3f(floatValue, floatValue2, floatValue3),
        new Vector3f(floatValue4, floatValue5, floatValue6));
  }

  @Override
  public void applyObject(Object buffer, float floatValue) {
    MC_CLASSMA instance = MC_CLASSMA.MC_METHODPA();
    Matrix4f matrix4f;
    (matrix4f = new Matrix4f())
        .perspective(
            floatValue * (float) (Math.PI / 180.0),
            (float) instance.MC_METHODCE().MC_METHODDE() / instance.MC_METHODCE().MC_METHODFE(),
            0.05F,
            instance.MC_FIELDcC.MC_METHODBF());
    MC_CLASSAB poseStack = new MC_CLASSAB();
    matrix4f.mul(poseStack.MC_METHODCF().MC_METHODDF());
    if (buffer instanceof FloatBuffer) {
      matrix4f.get((FloatBuffer) buffer);
    } else {
      ((Matrix4f) buffer).set(matrix4f);
    }
  }

  @Override
  public Object getObject() {
    return MC_CLASSKA.MC_METHODQE();
  }

  @Override
  public Object createObject(Object value, Object value2, Object value3, Object value4) {
    return null;
  }

  @Override
  public void execute8() {
    MC_CLASSMA.MC_METHODPA().MC_METHODQA().MC_METHODvF();
  }

  @Override
  public Object getObject(Object value) {
    return null;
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
    return MC_CLASSKA
        .MC_METHODRA()
        .MC_METHODhB(text, (MC_CLASSWA) textureFormat, intValue2, intValue3, intValue5);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue, Object gpuTexture2, double doubleValue) {
    MC_CLASSKA
        .MC_METHODRA()
        .MC_METHODSA()
        .MC_METHODnB((MC_CLASSQA) gpuTexture, intValue, (MC_CLASSQA) gpuTexture2, 1.0);
  }

  @Override
  public void applyObject(Object gpuTexture, int intValue) {
    MC_CLASSKA.MC_METHODRA().MC_METHODSA().MC_METHODoB((MC_CLASSQA) gpuTexture, intValue);
  }

  @Override
  public void applyVertexBufferRender(
      VertexBufferRenderer vertexBufferRenderer, Object value, Object value2) {}

  @Override
  public Object createObject(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, boolean flag) {
    return null;
  }
}
