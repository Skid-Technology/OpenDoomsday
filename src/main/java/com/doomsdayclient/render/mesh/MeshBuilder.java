package com.doomsdayclient.render.mesh;

import com.doomsdayclient.setting.ColorSetting;
import java.util.ArrayList;

public abstract class MeshBuilder {
  public int index;
  public boolean enabled;
  public ImmediateMeshRenderer immediateMeshRenderer;
  public long address;
  public long handle;
  public long timestamp;
  public long startTime;
  public boolean active;
  public int count;
  public int size;
  public VertexAttributeMode[] vertexAttributeModes;
  public boolean visible;
  public long lastTime;
  public int length;
  public ArrayList arrayList = new ArrayList();

  public VertexAttributeMode[] getVertexAttributeModes() {
    return this.vertexAttributeModes;
  }

  public void setVertexAttributeModArray(VertexAttributeMode... vertexAttributeModes2) {
    if (this.vertexAttributeModes != vertexAttributeModes2) {
      this.size = 0;

      for (VertexAttributeMode vertexAttributeMode : vertexAttributeModes2) {
        this.size = this.size + vertexAttributeMode.count;
      }

      this.vertexAttributeModes = vertexAttributeModes2;
    }
  }

  public abstract void applyInt(int intValue, VertexAttributeMode... vertexAttributeModes2);

  public abstract void setMeshDrawCallback(MeshDrawCallback meshDrawCallback);

  public abstract MeshRenderTarget getMeshRenderTarget();

  public abstract VertexDrawCallback createVertexDrawCallback(
      double doubleValue, double doubleValue2);

  public abstract void update();

  public abstract void refresh();

  public abstract void clearState();

  public abstract MeshBuilder append(double doubleValue, double doubleValue2, double doubleValue3);

  public abstract MeshBuilder createMeshBuilder(
      float floatValue, float floatValue2, float floatValue3);

  public abstract MeshBuilder createMeshBuilder(double doubleValue, double doubleValue2);

  public abstract MeshBuilder createMeshBuilder(float floatValue, float floatValue2);

  public abstract MeshBuilder createMeshBuilder(
      float floatValue, float floatValue2, float floatValue3, float floatValue4);

  public abstract MeshBuilder createMeshBuilder(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5);

  public abstract MeshBuilder appendColorSetting(ColorSetting colorSetting);

  public abstract MeshBuilder appendPackedColorUtil(PackedColorUtil packedColorUtil);

  public abstract MeshBuilder getMeshBuilder(int intValue);

  public abstract int getInt();

  public abstract void reset2();

  public abstract void execute();

  public abstract void applyMeshDrawCallback(MeshDrawCallback meshDrawCallback, boolean flag);

  public abstract boolean isActive();

  public void tick() {
    for (int index2 = this.arrayList.size() - 1; index2 >= 0; index2 += -1) {
      ((MeshDrawCallback) this.arrayList.get(index2)).update();
    }
  }
}
