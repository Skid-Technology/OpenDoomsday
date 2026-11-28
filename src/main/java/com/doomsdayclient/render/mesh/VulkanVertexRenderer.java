package com.doomsdayclient.render.mesh;

import org.lwjgl.system.MemoryUtil;

public class VulkanVertexRenderer extends VulkanVertexMeshPass implements VertexDrawCallback {
  public long address;
  public long handle;
  public int offset;
  public double x;
  public double y;

  public VulkanVertexRenderer(GlVertexBufferRenderer glVertexBufferRenderer2, int intValue) {
    super(glVertexBufferRenderer2, intValue);
  }

  @Override
  public void execute() {
    super.execute();
    this.address = super.glVertexBufferRenderer.windowHandle;
    this.handle = super.glVertexBufferRenderer.seed;
    this.offset =
        (int) (super.glVertexBufferRenderer.startTime - super.glVertexBufferRenderer.seed);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    super.glVertexBufferRenderer.applyVulkanVertexMeshPa(this, booleanValue);
  }

  @Override
  public void applyDouble(double x2, double y2) {
    float floatValue = (float) (x2 - this.x);
    float floatValue2 = (float) (y2 - this.y);
    if (floatValue != 0.0F || floatValue2 != 0.0F) {
      int ticks = super.glVertexBufferRenderer.ticks;
      long count2 = this.handle + this.offset;

      for (long index2 = this.handle; index2 < count2; index2 += ticks) {
        MemoryUtil.memPutFloat(index2, MemoryUtil.memGetFloat(index2) - floatValue);
        MemoryUtil.memPutFloat(index2 + 8L, MemoryUtil.memGetFloat(index2 + 8L) - floatValue2);
      }

      this.x = x2;
      this.y = y2;
      super.glVertexBufferRenderer.onInt(super.length);
      super.glVertexBufferRenderer.render(34962, this.handle, this.offset, 35048);
      super.glVertexBufferRenderer.onInt(0);
    }
  }
}
