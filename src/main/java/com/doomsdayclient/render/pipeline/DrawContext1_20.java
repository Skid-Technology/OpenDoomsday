package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;
import java.nio.FloatBuffer;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSfA;

public class DrawContext1_20 extends ModernDrawContextBase {
  @Override
  public void setObject(Object object) {
    if (object instanceof FloatBuffer) {
      MC_CLASSfA.MC_METHOD6A().MC_METHODXA((FloatBuffer) object);
    } else {
      ((MC_CLASSAA) object).MC_METHODsE(MC_CLASSfA.MC_METHOD6A());
    }
  }

  @Override
  public int getInt() {
    return MC_CLASSfA.MC_METHODaH();
  }

  @Override
  public void applyObject(Object matrix4f) {
    MC_CLASSfA.MC_METHOD6A().MC_METHODsE((MC_CLASSAA) matrix4f);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    MC_CLASSfA.MC_METHODZH(
        MC_CLASSAA.MC_METHOD4E(floatValue2, floatValue3, floatValue5, floatValue6));
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return MC_CLASSAA.MC_METHODyE(0.0F, intValue, intValue2, 0.0F, 0.1F, 1000.0F);
  }

  @Override
  public float[] getFloats() {
    return MC_CLASSfA.MC_METHOD5G();
  }

  @Override
  public void applyObject(Object vector3f, Object vector3f2) {
    MC_CLASSfA.MC_METHOD6G((MC_CLASSBA) vector3f, (MC_CLASSBA) vector3f2);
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
    MC_CLASSAA matrix4f;
    (matrix4f = new MC_CLASSAA()).MC_METHODrE();
    matrix4f.MC_METHODpE(MC_CLASSBA.MC_FIELD4A.MC_METHODmB(62.0F));
    matrix4f.MC_METHODpE(MC_CLASSBA.MC_FIELD6A.MC_METHODmB(185.5F));
    matrix4f.MC_METHODpE(MC_CLASSBA.MC_FIELD4A.MC_METHODmB(-22.5F));
    matrix4f.MC_METHODpE(MC_CLASSBA.MC_FIELD6A.MC_METHODmB(135.0F));
    MC_CLASSeA vector4f;
    (vector4f = new MC_CLASSeA(floatValue, floatValue2, floatValue3, 1.0F)).MC_METHODzA(matrix4f);
    MC_CLASSeA vector4f2;
    (vector4f2 = new MC_CLASSeA(floatValue4, floatValue5, floatValue6, 1.0F)).MC_METHODzA(matrix4f);
    MC_CLASSfA.MC_METHOD8G(new MC_CLASSBA(vector4f), new MC_CLASSBA(vector4f2));
  }

  @Override
  public void applyObject(Object buffer, float floatValue) {
    MC_CLASSQA instance = MC_CLASSQA.MC_METHODDA();
    MC_CLASSUA poseStack;
    (poseStack = new MC_CLASSUA()).MC_METHODVA().MC_METHODWA().MC_METHODrE();
    poseStack
        .MC_METHODVA()
        .MC_METHODWA()
        .MC_METHODuE(
            MC_CLASSAA.MC_METHOD$G(
                floatValue,
                (float) instance.MC_METHODeA().MC_METHODfA() / instance.MC_METHODeA().MC_METHODgA(),
                0.05F,
                instance.MC_FIELDOC.MC_METHOD0G()));
    if (buffer instanceof FloatBuffer) {
      poseStack.MC_METHODVA().MC_METHODWA().MC_METHODXA((FloatBuffer) buffer);
    } else {
      ((MC_CLASSAA) buffer).MC_METHODsE(poseStack.MC_METHODVA().MC_METHODWA());
    }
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
