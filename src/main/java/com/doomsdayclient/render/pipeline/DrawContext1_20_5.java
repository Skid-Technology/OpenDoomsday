package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;
import java.nio.FloatBuffer;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSLA;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class DrawContext1_20_5 extends ModernDrawContextBase {
  @Override
  public void setObject(Object object) {
    if (object instanceof FloatBuffer) {
      MC_CLASS2A.MC_METHODqA().get((FloatBuffer) object);
    } else {
      ((Matrix4f) object).set(MC_CLASS2A.MC_METHODqA());
    }
  }

  @Override
  public int getInt() {
    return MC_CLASS2A.MC_METHODnG();
  }

  @Override
  public void applyObject(Object matrix4f) {
    MC_CLASS2A.MC_METHODqA().set((Matrix4f) matrix4f);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    MC_CLASS2A.MC_METHODqA().identity();
    MC_CLASS2A.MC_METHODqA()
        .ortho(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6);
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return new Matrix4f().setOrtho(0.0F, intValue, 0.0F, intValue2, 0.1F, 1000.0F);
  }

  @Override
  public float[] getFloats() {
    return MC_CLASS2A.MC_METHODxF();
  }

  @Override
  public void applyObject(Object vector3f, Object vector3f2) {
    MC_CLASS2A.MC_METHODyF((Vector3f) vector3f, (Vector3f) vector3f2);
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
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_20_6)) {
      Matrix4f matrix4f;
      Vector3f vector3f =
          (matrix4f =
                  new Matrix4f()
                      .scaling(1.0F, -1.0F, 1.0F)
                      .rotateYXZ(1.0821041F, 3.2375858F, 0.0F)
                      .rotateYXZ((float) (-Math.PI / 8), (float) (Math.PI * 3.0 / 4.0), 0.0F))
              .transformDirection(floatValue, floatValue2, floatValue3, new Vector3f());
      Vector3f vector3f2 =
          matrix4f.transformDirection(floatValue4, floatValue5, floatValue6, new Vector3f());
      MC_CLASS2A.MC_METHODAG(
          new Vector3f(vector3f.x, vector3f.y, vector3f.z),
          new Vector3f(vector3f2.x, vector3f2.y, vector3f2.z));
    } else {
      Matrix4f matrix4f2;
      Vector3f vector3f3 =
          (matrix4f2 =
                  new Matrix4f()
                      .rotationYXZ(1.0821041F, 3.2375858F, 0.0F)
                      .rotateYXZ((float) (-Math.PI / 8), (float) (Math.PI * 3.0 / 4.0), 0.0F))
              .transformDirection(floatValue, floatValue2, floatValue3, new Vector3f());
      Vector3f vector3f4 =
          matrix4f2.transformDirection(floatValue4, floatValue5, floatValue6, new Vector3f());
      MC_CLASS2A.MC_METHODAG(
          new Vector3f(vector3f3.x, vector3f3.y, vector3f3.z),
          new Vector3f(vector3f4.x, vector3f4.y, vector3f4.z));
    }
  }

  @Override
  public void applyObject(Object buffer, float floatValue) {
    MC_CLASSLA instance = MC_CLASSLA.MC_METHODBA();
    Matrix4f matrix4f;
    (matrix4f = new Matrix4f())
        .perspective(
            floatValue * (float) (Math.PI / 180.0),
            (float) instance.MC_METHODgC().MC_METHODhC() / instance.MC_METHODgC().MC_METHODiC(),
            0.05F,
            instance.MC_FIELD9A.MC_METHODCG());
    MC_CLASSBB poseStack = new MC_CLASSBB();
    matrix4f.mul(poseStack.MC_METHODVF().MC_METHODWF());
    if (buffer instanceof FloatBuffer) {
      matrix4f.get((FloatBuffer) buffer);
    } else {
      ((Matrix4f) buffer).set(matrix4f);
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
