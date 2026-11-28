package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;
import java.nio.FloatBuffer;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSzA;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class DrawContext1_21_4 extends DrawContextHelper {
  public MC_CLASS8B mc8B;

  @Override
  public Object readObject() {
    return MC_CLASS4A.MC_METHODyD();
  }

  @Override
  public int getInt() {
    return MC_CLASS4A.MC_METHODZG();
  }

  @Override
  public void writeObject(Object shaderProgram) {
    if (shaderProgram instanceof MC_CLASS7B) {
      MC_CLASS4A.MC_METHODzD((MC_CLASS7B) shaderProgram);
    } else {
      MC_CLASS4A.MC_METHOD1D((MC_CLASSCB) shaderProgram);
    }
  }

  @Override
  public void applyObject(Object compiledShaderProgram, String text, int intValue) {
    ((MC_CLASSCB) compiledShaderProgram).MC_METHODOC(text, intValue);
  }

  @Override
  public void dispatch() {
    MC_CLASS4A.MC_METHOD2D();
  }

  @Override
  public void execute2() {
    MC_CLASS4A.MC_METHOD3D();
  }

  @Override
  public void execute4() {
    MC_CLASS4A.MC_METHOD4D();
  }

  @Override
  public void applyString(String text, int intValue) {
    MC_CLASS4A.MC_METHODyD().MC_METHODOC(text, intValue);
  }

  @Override
  public void setInt(int intValue) {
    MC_CLASS4A.MC_METHOD5D(intValue);
  }

  @Override
  public void applyInt(int intValue, boolean flag) {
    MC_CLASS4A.MC_METHOD5D(intValue);
  }

  @Override
  public void applyInt(int intValue, int intValue2) {
    MC_CLASS4A.MC_METHODFC(intValue, intValue2);
  }

  @Override
  public void refresh() {
    if (this.mc8B == null) {
      this.mc8B = MC_CLASS4A.MC_METHOD6D();
    }

    MC_CLASS4A.MC_METHODBE(
        new MC_CLASS8B(
            150.0F,
            200.0F,
            this.mc8B.MC_METHOD9D(),
            this.mc8B.MC_METHOD0D(),
            this.mc8B.MC_METHOD$D(),
            this.mc8B.MC_METHOD_D(),
            this.mc8B.MC_METHODAE()));
  }

  @Override
  public void clearState() {
    MC_CLASS4A.MC_METHODBE(
        new MC_CLASS8B(
            this.mc8B.MC_METHOD7D(),
            this.mc8B.MC_METHOD8D(),
            this.mc8B.MC_METHOD9D(),
            this.mc8B.MC_METHOD0D(),
            this.mc8B.MC_METHOD$D(),
            this.mc8B.MC_METHOD_D(),
            this.mc8B.MC_METHODAE()));
    this.mc8B = null;
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASS4A.MC_METHODCE(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyInt(int intValue) {
    MC_CLASS4A.MC_METHODGC(intValue);
  }

  @Override
  public void tick() {
    MC_CLASS4A.MC_METHODDE();
  }

  @Override
  public void onUpdate() {
    MC_CLASS4A.MC_METHODEE();
  }

  @Override
  public void execute3() {
    MC_CLASS4A.MC_METHODFE();
  }

  @Override
  public void setDeferredRenderTask(DeferredRenderTaskQueue deferredRenderTask) {
    MC_CLASS4A.MC_METHODGE(
        (MC_CLASSDA) DeferredRenderTaskQueue.getRenderTaskCallback(deferredRenderTask));
  }

  @Override
  public void execute() {
    MC_CLASS4A.MC_METHODHE(
        MC_CLASS0B.MC_FIELDjB, B.MC_FIELDkB, MC_CLASS0B.MC_FIELDlB, B.MC_FIELDkB);
  }

  @Override
  public boolean isValid() {
    return MC_CLASS4A.MC_METHODdD();
  }

  @Override
  public void applyBoolean(boolean flag, boolean flag2, boolean flag3, boolean flag4) {
    MC_CLASS4A.MC_METHODjB(flag, flag2, flag3, flag4);
  }

  @Override
  public int createInt() {
    return MC_CLASSzA.MC_METHODiF();
  }

  @Override
  public void onInt(int intValue) {
    MC_CLASSzA.MC_METHODjF(intValue);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASS4A.MC_METHOD8B(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public float[] getFloats() {
    return MC_CLASS4A.MC_METHODlF();
  }

  @Override
  public void setObject(Object object) {
    if (object instanceof FloatBuffer) {
      MC_CLASS4A.MC_METHOD7B().get((FloatBuffer) object);
    } else {
      ((Matrix4f) object).set(MC_CLASS4A.MC_METHOD7B());
    }
  }

  @Override
  public void applyObject(Object matrix4f) {
    MC_CLASS4A.MC_METHOD7B().set((Matrix4f) matrix4f);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    MC_CLASS4A.MC_METHOD7B().identity();
    MC_CLASS4A
        .MC_METHOD7B()
        .ortho(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6);
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return new Matrix4f().setOrtho(0.0F, intValue, 0.0F, intValue2, 0.1F, 1000.0F);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    MC_CLASS4A.MC_METHOD5F(
        new Vector3f(floatValue, floatValue2, floatValue3),
        new Vector3f(floatValue4, floatValue5, floatValue6));
    MC_CLASSLC.MC_METHODiG();
  }

  @Override
  public void execute7() {
    MC_CLASSLC.MC_METHODmF();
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
    MC_CLASS4A.MC_METHODnF();
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASS4A.MC_METHODoF(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyObject(Object vector3f, Object vector3f2) {
    MC_CLASS4A.MC_METHODpF((Vector3f) vector3f, (Vector3f) vector3f2);
  }

  @Override
  public void update() {}

  @Override
  public void applyObject(Object buffer, float floatValue) {
    MC_CLASSIA instance = MC_CLASSIA.MC_METHODDA();
    Matrix4f matrix4f;
    (matrix4f = new Matrix4f())
        .perspective(
            floatValue * (float) (Math.PI / 180.0),
            (float) instance.MC_METHOD8A().MC_METHOD9A() / instance.MC_METHOD8A().MC_METHOD0A(),
            0.05F,
            instance.MC_FIELDTA.MC_METHOD7F());
    MC_CLASScA poseStack = new MC_CLASScA();
    matrix4f.mul(poseStack.MC_METHODwD().MC_METHODxD());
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
