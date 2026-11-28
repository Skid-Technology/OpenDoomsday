package com.doomsdayclient.render.mesh;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;

public abstract class GlVertexBufferRenderer extends VertexBufferRenderer {
  public static final float[] FLOATS = new float[] {1.0F, 1.0F, 1.0F, 1.0F};
  public MeshVertexFormats meshVertexFormats;
  public int index;
  public int count;
  public int size;
  public int length;
  public boolean active = false;
  public ByteBuffer byteBuffer;
  public long address;
  public long handle;
  public long timestamp;
  public long startTime;
  public ByteBuffer byteBuffer2;
  public long lastTime;
  public long duration;
  public long pointer;
  public int capacity;
  public int offset;
  public boolean visible;
  public long windowHandle;
  public long seed;
  public int delay;
  public int ticks;
  public boolean initialized;
  public boolean running;
  public VertexAttributeMode[] vertexAttributeModes;
  public ClientSessionStateAdapter clientSessionStateAdapter;
  public boolean loaded;
  public int color = -1;
  public static int width;
  public static IntBuffer intBuffer = NativeByteBufferHelper.getIntBuffer(1);
  public static int height;

  @Override
  public final VertexAttributeMode[] getVertexAttributeModes() {
    return this.vertexAttributeModes;
  }

  @Override
  public final void reset6() {
    if (this.length >= 0) {
      this.updateInt(this.length);
      this.length = -1;
    }

    if (this.size >= 0) {
      this.updateInt(this.size);
      this.size = -1;
    }

    if (this.count >= 0) {
      this.setInt3(this.count);
      this.count = -1;
    }
  }

  @Override
  public final void reset2() {
    if (!DrawContextHelper.isReady()) {
      DrawContextHelper.applyDeferredRenderTask(new MeshDrawTask(this));
    } else {
      this.reset6();
    }

    this.loaded = false;
  }

  @Override
  public final void clearState() {
    if (!this.initialized && !this.running) {
      this.initialized = true;
      this.delay = this.offset;
      this.windowHandle = this.duration + ((long) this.offset << 2);
      this.seed = this.startTime;
    } else {
      throw new ClientIllegalStateException(StringTable.STR_STARTCACHE_CALLED_WHILE_ALREADY_CA);
    }
  }

  @Override
  public final MeshRenderTarget getMeshRenderTarget() {
    if (!this.initialized) {
      throw new ClientIllegalStateException(StringTable.STR_ENDCACHE_CALLED_WHILE_NOT_CACHING);
    } else {
      this.initialized = false;
      if (this.offset == 0) {
        return null;
      } else {
        int difference = this.offset - this.delay;
        VulkanVertexMeshPass meshRenderTarget = new VulkanVertexMeshPass(this, difference);
        super.fastArrayList.matchesObject(meshRenderTarget);
        return meshRenderTarget;
      }
    }
  }

  @Override
  public final VertexDrawCallback createVertexDrawCallback(double x, double y) {
    if (!this.initialized) {
      throw new ClientIllegalStateException(StringTable.STR_ENDCACHE_CALLED_WHILE_NOT_CACHING);
    } else {
      this.initialized = false;
      if (this.offset == 0) {
        return null;
      } else {
        int difference = this.offset - this.delay;
        VulkanVertexRenderer vertexDrawCallback = new VulkanVertexRenderer(this, difference);
        super.fastArrayList.matchesObject(vertexDrawCallback);
        vertexDrawCallback.x = x;
        vertexDrawCallback.y = y;
        return vertexDrawCallback;
      }
    }
  }

  @Override
  public final void reset3() {
    if (this.loaded) {
      if (this.visible) {
        throw new ClientIllegalStateException(StringTable.STR_MESH_BEGIN_CALLED_WHILE_ALREADY_BU);
      } else {
        render();
        if (super.fastArrayList.getIndex() > 0) {
          long handle2 = this.address;
          long address2 = this.lastTime;
          int count2 = 0;

          for (int index2 = super.fastArrayList.getIndex(); count2 < index2; count2++) {
            MeshRenderTarget vulkanVertexRenderer;
            if ((vulkanVertexRenderer = (MeshRenderTarget) super.fastArrayList.getObject(count2))
                instanceof VulkanVertexRenderer) {
              VulkanVertexRenderer vulkanVertexRenderer2;
              int offset2 =
                  (vulkanVertexRenderer2 = (VulkanVertexRenderer) vulkanVertexRenderer).offset;
              if (vulkanVertexRenderer2.handle != handle2) {
                MemoryUtil.memCopy(vulkanVertexRenderer2.handle, handle2, offset2);
                vulkanVertexRenderer2.handle = handle2;
              }

              handle2 += offset2;
              offset2 = vulkanVertexRenderer2.index << 2;
              if (vulkanVertexRenderer2.address != address2) {
                MemoryUtil.memCopy(vulkanVertexRenderer2.address, address2, offset2);
                vulkanVertexRenderer2.address = address2;
              }

              address2 += offset2;
            }
          }

          this.handle = handle2;
          this.duration = address2;
        } else {
          this.handle = this.address;
          this.duration = this.lastTime;
        }

        this.startTime = this.handle;
        this.capacity = 0;
        this.offset = 0;
        this.visible = true;
      }
    }
  }

  @Override
  public final void reset4() {
    if (this.startTime + 10 * this.ticks >= this.timestamp) {
      int intValue = (int) (this.startTime - this.address);
      int total;
      if ((total = this.byteBuffer.capacity() * 3 / 2) % this.index != 0) {
        total += total % this.index;
      }

      ByteBuffer byteBuffer3 = NativeByteBufferHelper.getByteBuffer(total);
      MemoryUtil.memCopy(
          MemoryUtil.memAddress0(this.byteBuffer), MemoryUtil.memAddress0(byteBuffer3), intValue);
      this.byteBuffer = byteBuffer3;
      long address2 = MemoryUtil.memAddress0(this.byteBuffer);

      for (int index2 = 0; index2 < super.fastArrayList.getIndex(); index2++) {
        MeshRenderTarget vulkanVertexRenderer;
        if ((vulkanVertexRenderer = (MeshRenderTarget) super.fastArrayList.getObject(index2))
            instanceof VulkanVertexRenderer) {
          VulkanVertexRenderer vulkanVertexRenderer2;
          long difference =
              (vulkanVertexRenderer2 = (VulkanVertexRenderer) vulkanVertexRenderer).handle
                  - this.address;
          vulkanVertexRenderer2.handle = address2 + difference;
        }
      }

      this.seed = address2 + (this.seed - this.address);
      this.handle = address2 + (this.handle - this.address);
      this.address = address2;
      this.timestamp = this.address + this.byteBuffer.capacity();
      this.startTime = this.address + intValue;
    }

    if (this.duration + (this.offset << 2) * 10 >= this.pointer) {
      int intValue2 = (int) (this.duration + ((long) this.offset << 2) - this.lastTime);
      int total2;
      if ((total2 = this.byteBuffer2.capacity() * 3 / 2) % this.meshVertexFormats.index != 0) {
        total2 += total2 % (this.meshVertexFormats.index << 2);
      }

      ByteBuffer byteBuffer22 = NativeByteBufferHelper.getByteBuffer(total2);
      MemoryUtil.memCopy(
          MemoryUtil.memAddress0(this.byteBuffer2),
          MemoryUtil.memAddress0(byteBuffer22),
          intValue2);
      this.byteBuffer2 = byteBuffer22;
      long lastTime2 = MemoryUtil.memAddress0(this.byteBuffer2);

      for (int index3 = 0; index3 < super.fastArrayList.getIndex(); index3++) {
        MeshRenderTarget vulkanVertexRenderer3;
        if ((vulkanVertexRenderer3 = (MeshRenderTarget) super.fastArrayList.getObject(index3))
            instanceof VulkanVertexRenderer) {
          VulkanVertexRenderer vulkanVertexRenderer4;
          long difference2 =
              (vulkanVertexRenderer4 = (VulkanVertexRenderer) vulkanVertexRenderer3).address
                  - this.lastTime;
          vulkanVertexRenderer4.address = lastTime2 + difference2;
        }
      }

      this.windowHandle = lastTime2 + (this.windowHandle - this.lastTime);
      this.duration = lastTime2 + (this.duration - this.lastTime);
      this.lastTime = lastTime2;
      this.pointer = this.lastTime + this.byteBuffer2.capacity();
    }
  }

  @Override
  public final void reset5() {
    if (this.visible && this.loaded) {
      this.visible = false;
      if (this.offset > 0) {
        this.onInt(this.size);
        this.render(34962, this.handle, (int) (this.startTime - this.handle), 35048);
        this.onInt(0);
        this.writeInt(this.length);
        this.render(34963, this.duration, this.offset << 2, 35048);
        this.writeInt(0);
      }
    }
  }

  public abstract void reset7();

  @Override
  public final void setInt(int color2) {
    this.color = color2;
    DrawContextHelper.updateInt(0, color2);
  }

  @Override
  public final void onUpdate() {
    if (this.loaded) {
      if (this.visible) {
        this.reset5();
      }

      if (this.offset > 0) {
        this.reset7();
        this.applyInt(this.count);
        this.updateInt(this.meshVertexFormats.getInt(), this.offset, 5125);
        this.applyInt(0);
      }
    }
  }

  public final void applyVulkanVertexMeshPa(
      VulkanVertexMeshPass vulkanVertexMeshPass, boolean flag) {
    if (this.loaded) {
      super.vertexRenderOverlay.writeBoolean(flag);
      this.reset7();
      this.applyInt(vulkanVertexMeshPass.size);
      this.updateInt(this.meshVertexFormats.getInt(), vulkanVertexMeshPass.index, 5125);
      this.dispatch();
      this.applyInt(0);
      super.vertexRenderOverlay.execute25();
    }
  }

  public abstract void dispatch();

  @Override
  public final boolean isVisible() {
    return this.visible;
  }

  public abstract void applyInt(int intValue);

  public abstract void onInt(int intValue);

  public abstract int readInt();

  public static void render() {
    GL11.glGetIntegerv(34965, intBuffer);
    width = intBuffer.get(0);
  }

  public abstract void writeInt(int intValue);

  public abstract void updateInt(int intValue);

  public abstract void setInt2(int int2);

  public abstract void applyInt(
      int intValue, int intValue2, int intValue3, boolean flag, int intValue4, long longValue);

  public abstract void setInt3(int int3);

  public abstract void render(int intValue, long longValue, int intValue2, int intValue3);

  public abstract void updateInt(int intValue, int intValue2, int intValue3);

  public final void setMeshRenderTarget(MeshRenderTarget meshRenderTarget) {
    super.fastArrayList.containsObject(meshRenderTarget);
  }

  public final GlVertexBufferRenderer append(
      float floatValue, float floatValue2, float floatValue3) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, floatValue3);
    this.startTime += 12L;
    return this;
  }

  public final GlVertexBufferRenderer append(float floatValue, float floatValue2) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    this.startTime += 8L;
    return this;
  }

  public final GlVertexBufferRenderer append(
      double floatValue, double floatValue2, double floatValue3) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, (float) floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, (float) floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, (float) floatValue3);
    this.startTime += 12L;
    return this;
  }

  public final GlVertexBufferRenderer append(double floatValue, double floatValue2) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, (float) floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, (float) floatValue2);
    this.startTime += 8L;
    return this;
  }

  @Override
  public final VertexBufferRenderer createVertexBufferRender(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 12L, floatValue2);
    this.startTime += 16L;
    return this;
  }

  @Override
  public final VertexBufferRenderer getVertexBufferRender(ColorSetting colorSetting) {
    MemoryUtil.memPutInt(this.startTime, colorSetting.height);
    this.startTime += 4L;
    return this;
  }

  public final GlVertexBufferRenderer appendPackedColorUtil(PackedColorUtil packedColorUtil) {
    MemoryUtil.memPutInt(this.startTime, packedColorUtil.size);
    this.startTime += 4L;
    return this;
  }

  @Override
  public final VertexBufferRenderer getVertexBufferRender(int intValue) {
    MemoryUtil.memPutInt(this.startTime, intValue);
    this.startTime += 4L;
    return this;
  }

  @Override
  public final int getInt() {
    return this.capacity++;
  }

  @Override
  public final void applyInt(int intValue, int intValue2) {
    long longValue;
    MemoryUtil.memPutInt(longValue = this.duration + ((long) this.offset << 2), intValue);
    MemoryUtil.memPutInt(longValue + 4L, intValue2);
    this.offset += 2;
    this.reset4();
  }

  @Override
  public final void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    long longValue;
    MemoryUtil.memPutInt(longValue = this.duration + ((long) this.offset << 2), intValue);
    MemoryUtil.memPutInt(longValue + 4L, intValue2);
    MemoryUtil.memPutInt(longValue + 8L, intValue3);
    MemoryUtil.memPutInt(longValue + 12L, intValue3);
    MemoryUtil.memPutInt(longValue + 16L, intValue4);
    MemoryUtil.memPutInt(longValue + 20L, intValue);
    this.offset += 6;
    this.reset4();
  }

  @Override
  public final void applyInt(int intValue, int intValue2, int intValue3) {
    long longValue;
    MemoryUtil.memPutInt(longValue = this.duration + ((long) this.offset << 2), intValue);
    MemoryUtil.memPutInt(longValue + 4L, intValue2);
    MemoryUtil.memPutInt(longValue + 8L, intValue3);
    this.offset += 3;
    this.reset4();
  }
}
