package com.doomsdayclient.render.mesh;

import org.lwjgl.system.MemoryUtil;

public class MeshDrawCallback implements VertexDrawCallback {
  private MeshBuilder meshBuilder;
  public long address;
  public int index;
  public double x;
  public double y;
  private boolean enabled;
  public int count;

  public MeshDrawCallback(MeshBuilder meshBuilder2, long address2, int index2, int count2) {
    this.meshBuilder = meshBuilder2;
    this.address = address2;
    this.index = index2;
    this.count = count2;
  }

  @Override
  public void update() {
    if (!this.enabled) {
      this.meshBuilder.setMeshDrawCallback(this);
      this.enabled = true;
    }
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.meshBuilder.applyMeshDrawCallback(this, booleanValue);
  }

  @Override
  public void applyDouble(double x2, double y2) {
    float floatValue = (float) (x2 - this.x);
    float floatValue2 = (float) (y2 - this.y);
    if (floatValue != 0.0F || floatValue2 != 0.0F) {
      int size = this.meshBuilder.size;
      long count2 = this.address + this.index * size;

      for (long index2 = this.address; index2 < count2; index2 += size) {
        MemoryUtil.memPutFloat(index2, MemoryUtil.memGetFloat(index2) - floatValue);
        MemoryUtil.memPutFloat(index2 + 8L, MemoryUtil.memGetFloat(index2 + 8L) - floatValue2);
      }

      this.x = x2;
      this.y = y2;
    }
  }

  @Override
  public boolean isEnabled() {
    return this.enabled;
  }
}
