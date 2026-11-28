package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;
import java.nio.FloatBuffer;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSBC;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSmA;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class DrawContext1_21_2 extends DrawContextHelper {
  public MC_CLASS_B mc_B;

  @Override
  public Object readObject() {
    return MC_CLASSAB.MC_METHOD7E();
  }

  @Override
  public int getInt() {
    return MC_CLASSAB.MC_METHODIG();
  }

  @Override
  public void writeObject(Object b) {
    if (b instanceof B) {
      MC_CLASSAB.MC_METHOD8E((B) b);
    } else {
      MC_CLASSAB.MC_METHOD9E((MC_CLASSWB) b);
    }
  }

  @Override
  public void applyObject(Object compiledShaderProgram, String text, int intValue) {
    ((MC_CLASSWB) compiledShaderProgram).MC_METHOD5D(text, intValue);
  }

  @Override
  public void dispatch() {
    MC_CLASSAB.MC_METHOD0E();
  }

  @Override
  public void execute2() {
    MC_CLASSAB.MC_METHOD$E();
  }

  @Override
  public void execute4() {
    MC_CLASSAB.MC_METHOD_E();
  }

  @Override
  public void applyString(String text, int intValue) {
    MC_CLASSAB.MC_METHOD7E().MC_METHOD5D(text, intValue);
  }

  @Override
  public void setInt(int intValue) {
    MC_CLASSAB.MC_METHODAF(intValue);
  }

  @Override
  public void applyInt(int intValue, boolean flag) {
    MC_CLASSAB.MC_METHODAF(intValue);
  }

  @Override
  public void applyInt(int intValue, int intValue2) {
    MC_CLASSAB.MC_METHODVC(intValue, intValue2);
  }

  @Override
  public void refresh() {
    if (this.mc_B == null) {
      this.mc_B = MC_CLASSAB.MC_METHODBF();
    }

    MC_CLASSAB.MC_METHODJF(
        new MC_CLASS_B(
            150.0F,
            200.0F,
            this.mc_B.MC_METHODEF(),
            this.mc_B.MC_METHODFF(),
            this.mc_B.MC_METHODGF(),
            this.mc_B.MC_METHODHF(),
            this.mc_B.MC_METHODIF()));
  }

  @Override
  public void clearState() {
    MC_CLASSAB.MC_METHODJF(
        new MC_CLASS_B(
            this.mc_B.MC_METHODCF(),
            this.mc_B.MC_METHODDF(),
            this.mc_B.MC_METHODEF(),
            this.mc_B.MC_METHODFF(),
            this.mc_B.MC_METHODGF(),
            this.mc_B.MC_METHODHF(),
            this.mc_B.MC_METHODIF()));
    this.mc_B = null;
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASSAB.MC_METHODKF(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyInt(int intValue) {
    MC_CLASSAB.MC_METHODWC(intValue);
  }

  @Override
  public void tick() {
    MC_CLASSAB.MC_METHODLF();
  }

  @Override
  public void onUpdate() {
    MC_CLASSAB.MC_METHODMF();
  }

  @Override
  public void execute3() {
    MC_CLASSAB.MC_METHODNF();
  }

  @Override
  public void setDeferredRenderTask(DeferredRenderTaskQueue deferredRenderTask) {
    MC_CLASSAB.MC_METHODOF(
        (MC_CLASSTA) DeferredRenderTaskQueue.getRenderTaskCallback(deferredRenderTask));
  }

  @Override
  public void execute() {
    MC_CLASSAB.MC_METHODPF(
        MC_CLASSBC.MC_FIELDFC, MC_CLASSCC.MC_FIELDGC, MC_CLASSBC.MC_FIELDHC, MC_CLASSCC.MC_FIELDGC);
  }

  @Override
  public boolean isValid() {
    return MC_CLASSAB.MC_METHODmE();
  }

  @Override
  public void applyBoolean(boolean flag, boolean flag2, boolean flag3, boolean flag4) {
    MC_CLASSAB.MC_METHODzB(flag, flag2, flag3, flag4);
  }

  @Override
  public int createInt() {
    return MC_CLASS9A.MC_METHODRF();
  }

  @Override
  public void onInt(int intValue) {
    MC_CLASS9A.MC_METHODSF(intValue);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASSAB.MC_METHODLC(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void setObject(Object object) {
    if (object instanceof FloatBuffer) {
      MC_CLASSAB.MC_METHODKC().get((FloatBuffer) object);
    } else {
      ((Matrix4f) object).set(MC_CLASSAB.MC_METHODKC());
    }
  }

  @Override
  public void applyObject(Object matrix4f) {
    MC_CLASSAB.MC_METHODKC().set((Matrix4f) matrix4f);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    MC_CLASSAB.MC_METHODKC().identity();
    MC_CLASSAB
        .MC_METHODKC()
        .ortho(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6);
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return new Matrix4f().setOrtho(0.0F, intValue, 0.0F, intValue2, 0.1F, 1000.0F);
  }

  @Override
  public float[] getFloats() {
    return MC_CLASSAB.MC_METHODVF();
  }

  @Override
  public void execute7() {
    MC_CLASSEC.MC_METHODWF();
  }

  @Override
  public int readInt() {
    return 0;
  }

  @Override
  public int buildInt() {
    return 0;
  }

  @Override
  public int computeInt() {
    return 0;
  }

  @Override
  public int getInt2() {
    return 0;
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public void execute6() {
    MC_CLASSAB.MC_METHODXF();
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASSAB.MC_METHODYF(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyObject(Object vector3f, Object vector3f2) {
    MC_CLASSAB.MC_METHODZF((Vector3f) vector3f, (Vector3f) vector3f2);
  }

  @Override
  public void update() {}

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    MC_CLASSAB.MC_METHODnF(
        new Vector3f(floatValue, floatValue2, floatValue3),
        new Vector3f(floatValue4, floatValue5, floatValue6));
  }

  @Override
  public void applyObject(Object buffer, float floatValue) {
    MC_CLASSIA instance = MC_CLASSIA.MC_METHODMA();
    Matrix4f matrix4f;
    (matrix4f = new Matrix4f())
        .perspective(
            floatValue * (float) (Math.PI / 180.0),
            (float) instance.MC_METHODLB().MC_METHODMB() / instance.MC_METHODLB().MC_METHODNB(),
            0.05F,
            instance.MC_FIELDYA.MC_METHODpF());
    MC_CLASSmA poseStack = new MC_CLASSmA();
    matrix4f.mul(poseStack.MC_METHOD5E().MC_METHOD6E());
    if (buffer instanceof FloatBuffer) {
      matrix4f.get((FloatBuffer) buffer);
    } else {
      ((Matrix4f) buffer).set(matrix4f);
    }
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public Object createObject(Object value, Object value2, Object value3, Object value4) {
    return null;
  }

  @Override
  public Object getObject(Object value) {
    return null;
  }

  @Override
  public Object createObject(
      String text,
      int intValue,
      Object value,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5) {
    return null;
  }

  @Override
  public void applyObject(Object value, int intValue, Object value2, double doubleValue) {
    throw new ClientRuntimeException();
  }

  @Override
  public void applyObject(Object value, int intValue) {
    throw new ClientRuntimeException();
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
