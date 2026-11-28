package com.doomsdayclient.render.mesh;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSbG;
import org.lwjgl.system.MemoryUtil;

public class VulkanVertexMeshPass implements MeshRenderTarget {
  public final GlVertexBufferRenderer glVertexBufferRenderer;
  public int index;
  public int count;
  public final int size;
  public final int length;
  public final int capacity;
  public boolean enabled;

  public VulkanVertexMeshPass(GlVertexBufferRenderer glVertexBufferRenderer2, int index2) {
    this.glVertexBufferRenderer = glVertexBufferRenderer2;
    this.index = index2;
    this.size = MC_CLASSbG.MC_METHODvT();
    glVertexBufferRenderer2.applyInt(this.size);
    this.length = glVertexBufferRenderer2.readInt();
    glVertexBufferRenderer2.onInt(this.length);
    this.capacity = glVertexBufferRenderer2.readInt();
    glVertexBufferRenderer2.writeInt(this.capacity);
    index2 = 0;

    for (VertexAttributeMode vertexAttributeMode : glVertexBufferRenderer2.vertexAttributeModes) {
      index2 += vertexAttributeMode.count;
    }

    int total = 0;

    for (int vertexAttributeModeIndex = 0;
        vertexAttributeModeIndex < glVertexBufferRenderer2.vertexAttributeModes.length;
        vertexAttributeModeIndex++) {
      VertexAttributeMode vertexAttributeMode2 =
          glVertexBufferRenderer2.vertexAttributeModes[vertexAttributeModeIndex];
      glVertexBufferRenderer2.setInt2(vertexAttributeModeIndex);
      glVertexBufferRenderer2.applyInt(
          vertexAttributeModeIndex,
          vertexAttributeMode2.index,
          vertexAttributeMode2.getInt(),
          vertexAttributeMode2.enabled,
          index2,
          total);
      total += vertexAttributeMode2.count;
    }

    this.execute();
    glVertexBufferRenderer2.applyInt(0);
    glVertexBufferRenderer2.onInt(0);
    glVertexBufferRenderer2.writeInt(0);
  }

  public void execute() {
    this.glVertexBufferRenderer.onInt(this.length);
    int count2 = this.index << 2;
    this.glVertexBufferRenderer.render(
        34962,
        this.glVertexBufferRenderer.seed,
        (int) (this.glVertexBufferRenderer.startTime - this.glVertexBufferRenderer.seed),
        35048);
    this.glVertexBufferRenderer.onInt(0);
    this.glVertexBufferRenderer.writeInt(this.capacity);
    int intValue;
    if ((intValue =
            (int) (this.glVertexBufferRenderer.seed - this.glVertexBufferRenderer.handle)
                / this.glVertexBufferRenderer.ticks)
        > 0) {
      for (int index2 = 0; index2 < count2; index2 += 4) {
        int difference =
            MemoryUtil.memGetInt(this.glVertexBufferRenderer.windowHandle + index2) - intValue;
        MemoryUtil.memPutInt(this.glVertexBufferRenderer.windowHandle + index2, difference);
      }
    }

    this.glVertexBufferRenderer.render(
        34963, this.glVertexBufferRenderer.windowHandle, count2, 35048);
    if (intValue > 0) {
      for (int index3 = 0; index3 < count2; index3 += 4) {
        int sum =
            MemoryUtil.memGetInt(this.glVertexBufferRenderer.windowHandle + index3) + intValue;
        MemoryUtil.memPutInt(this.glVertexBufferRenderer.windowHandle + index3, sum);
      }
    }
  }

  private final void tick() {
    this.glVertexBufferRenderer.updateInt(this.capacity);
    this.glVertexBufferRenderer.updateInt(this.length);
    this.glVertexBufferRenderer.setInt3(this.size);
  }

  @Override
  public final void update() {
    if (!this.enabled) {
      if (!MC_CLASSKF.MC_METHOD0J()) {
        DrawContextHelper.applyDeferredRenderTask(new VulkanMeshDrawTask(this));
      } else {
        this.tick();
      }

      this.glVertexBufferRenderer.setMeshRenderTarget(this);
      this.enabled = true;
    }
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.glVertexBufferRenderer.applyVulkanVertexMeshPa(this, booleanValue);
  }

  @Override
  public boolean isEnabled() {
    return this.enabled;
  }
}
