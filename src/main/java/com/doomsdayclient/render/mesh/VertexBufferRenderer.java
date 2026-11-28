package com.doomsdayclient.render.mesh;

import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.util.collections.FastArrayList;

public abstract class VertexBufferRenderer {
  public static final int INDEX = 34962;
  public static final int COUNT = 34963;
  public static final int SIZE = 35048;
  public FastArrayList fastArrayList = new FastArrayList();
  public boolean enabled = true;
  public VertexRenderOverlay vertexRenderOverlay;

  public abstract void execute();

  public abstract void tick();

  public abstract void update();

  public abstract void applyModuleSessionAdapt(
      ModuleSessionAdapter moduleSessionAdapter,
      MeshVertexFormats meshVertexFormats,
      VertexAttributeMode... vertexAttributeModes);

  public abstract void applyObject(Object value, Object value2);

  public abstract VertexAttributeMode[] getVertexAttributeModes();

  public abstract void setVertexAttributeModArray(VertexAttributeMode... vertexAttributeModArray);

  public abstract void clearState();

  public abstract void setInt(int intValue);

  public abstract MeshRenderTarget getMeshRenderTarget();

  public abstract VertexDrawCallback createVertexDrawCallback(
      double doubleValue, double doubleValue2);

  public abstract void reset2();

  public abstract void reset3();

  public abstract VertexBufferRenderer append(
      double doubleValue, double doubleValue2, double doubleValue3);

  public abstract VertexBufferRenderer append(double doubleValue, double doubleValue2);

  public abstract VertexBufferRenderer append(
      float floatValue, float floatValue2, float floatValue3);

  public abstract VertexBufferRenderer append(float floatValue, float floatValue2);

  public abstract VertexBufferRenderer createVertexBufferRender(
      float floatValue, float floatValue2, float floatValue3, float floatValue4);

  public abstract VertexBufferRenderer appendPackedColorUtil(PackedColorUtil packedColorUtil);

  public abstract VertexBufferRenderer getVertexBufferRender(ColorSetting colorSetting);

  public abstract VertexBufferRenderer getVertexBufferRender(int intValue);

  public abstract int getInt();

  public abstract void applyInt(int intValue, int intValue2);

  public abstract void applyInt(int intValue, int intValue2, int intValue3, int intValue4);

  public abstract void applyInt(int intValue, int intValue2, int intValue3);

  public abstract void reset4();

  public abstract void reset5();

  public abstract void onUpdate();

  public abstract Object getObject();

  public abstract Object readObject();

  public abstract void setObject(Object object);

  @Deprecated
  public abstract void refresh();

  public abstract boolean isVisible();

  public void execute2() {
    for (int index = this.fastArrayList.getIndex() - 1; index >= 0; index += -1) {
      ((MeshRenderTarget) this.fastArrayList.getObject(index)).update();
    }

    this.reset2();
  }

  public abstract void reset6();

  public void execute3() {}
}
