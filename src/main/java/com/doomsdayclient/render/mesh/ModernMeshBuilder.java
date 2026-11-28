package com.doomsdayclient.render.mesh;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import net.minecraft.obf.MC_CLASSZC;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;

public class ModernMeshBuilder extends MeshBuilder {
  public ByteBuffer byteBuffer;

  @Override
  public void setMeshDrawCallback(MeshDrawCallback meshDrawCallback) {
    super.arrayList.remove(meshDrawCallback);
  }

  @Override
  public void applyInt(int index2, VertexAttributeMode... vertexAttributeModes2) {
    super.index = index2;

    for (VertexAttributeMode vertexAttributeMode : vertexAttributeModes2) {
      super.size = super.size + vertexAttributeMode.count;
    }

    this.byteBuffer = NativeByteBufferHelper.getByteBuffer(262144);
    super.address = MemoryUtil.memAddress0(this.byteBuffer);
    super.handle = super.address + this.byteBuffer.capacity();
    super.startTime = super.address;
    super.vertexAttributeModes = vertexAttributeModes2;
  }

  @Override
  public void update() {
    if (super.visible) {
      throw new ClientIllegalStateException(StringTable.STR_STARTCACHE_CALLED_WHILE_ALREADY_CA);
    } else {
      super.visible = true;
      super.lastTime = super.startTime;
      super.length = super.count;
    }
  }

  @Override
  public MeshRenderTarget getMeshRenderTarget() {
    if (!super.visible) {
      throw new ClientIllegalStateException(StringTable.STR_ENDCACHE_CALLED_WHILE_NOT_CACHING);
    } else {
      super.visible = false;
      if (super.count == super.length) {
        return null;
      } else {
        int difference = super.count - super.length;
        MeshDrawCallback meshRenderTarget =
            new MeshDrawCallback(this, super.lastTime, difference, super.size * difference);
        super.arrayList.add(meshRenderTarget);
        return meshRenderTarget;
      }
    }
  }

  @Override
  public VertexDrawCallback createVertexDrawCallback(double x, double y) {
    MeshDrawCallback vertexDrawCallback;
    if ((vertexDrawCallback = (MeshDrawCallback) this.getMeshRenderTarget()) == null) {
      return null;
    } else {
      vertexDrawCallback.x = x;
      vertexDrawCallback.y = y;
      return vertexDrawCallback;
    }
  }

  @Override
  public void refresh() {
    if (super.startTime + 4 * super.size >= super.handle) {
      long difference = super.startTime - super.address;
      int total;
      if ((total = this.byteBuffer.capacity() * 3 / 2) % super.size != 0) {
        total += total % super.size;
      }

      ByteBuffer byteBuffer2 = NativeByteBufferHelper.getByteBuffer(total);
      MemoryUtil.memCopy(
          MemoryUtil.memAddress0(this.byteBuffer), MemoryUtil.memAddress0(byteBuffer2), difference);
      this.byteBuffer = byteBuffer2;
      long address2 = MemoryUtil.memAddress0(this.byteBuffer);

      for (int arrayListIndex = 0; arrayListIndex < super.arrayList.size(); arrayListIndex++) {
        MeshDrawCallback meshDrawCallback;
        long difference2 =
            (meshDrawCallback = (MeshDrawCallback) super.arrayList.get(arrayListIndex)).address
                - super.address;
        meshDrawCallback.address = address2 + difference2;
      }

      super.lastTime = address2 + (super.lastTime - super.address);
      super.timestamp = address2 + (super.timestamp - super.address);
      super.address = address2;
      super.handle = super.address + this.byteBuffer.capacity();
      super.startTime = super.address + difference;
    }
  }

  @Override
  public void clearState() {
    if (super.active) {
      throw new ClientIllegalStateException(StringTable.STR_BEGIN_CALLED_WHILE_ALREADY_BUILDIN);
    } else {
      if (super.arrayList.size() > 0) {
        long address2 = super.address;

        for (int arrayListIndex = 0; arrayListIndex < super.arrayList.size(); arrayListIndex++) {
          MeshDrawCallback meshDrawCallback;
          int count2 =
              (meshDrawCallback = (MeshDrawCallback) super.arrayList.get(arrayListIndex)).count;
          if (meshDrawCallback.address != address2) {
            MemoryUtil.memCopy(meshDrawCallback.address, address2, count2);
            meshDrawCallback.address = address2;
          }

          address2 += count2;
        }

        super.startTime = address2;
        ((Buffer) this.byteBuffer).position((int) (super.startTime - super.address));
      } else {
        ((Buffer) this.byteBuffer).clear();
        super.startTime = super.address;
      }

      super.timestamp = super.startTime;
      super.count = 0;
      super.active = true;
    }
  }

  @Override
  public MeshBuilder createMeshBuilder(float floatValue, float floatValue2, float floatValue3) {
    long startTime2 = super.startTime;
    MemoryUtil.memPutFloat(super.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, floatValue3);
    super.startTime += 12L;
    return this;
  }

  public ModernMeshBuilder append(double floatValue, double floatValue2, double floatValue3) {
    long startTime2 = super.startTime;
    MemoryUtil.memPutFloat(super.startTime, (float) floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, (float) floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, (float) floatValue3);
    super.startTime += 12L;
    return this;
  }

  public ModernMeshBuilder createMeshBuilder(double floatValue, double floatValue2) {
    long startTime2 = super.startTime;
    MemoryUtil.memPutFloat(super.startTime, (float) floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, (float) floatValue2);
    super.startTime += 8L;
    return this;
  }

  @Override
  public MeshBuilder createMeshBuilder(float floatValue, float floatValue2) {
    long startTime2 = super.startTime;
    MemoryUtil.memPutFloat(super.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    super.startTime += 8L;
    return this;
  }

  @Override
  public MeshBuilder createMeshBuilder(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    long startTime2 = super.startTime;
    MemoryUtil.memPutFloat(super.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, floatValue3);
    MemoryUtil.memPutFloat(startTime2 + 12L, floatValue4);
    super.startTime += 16L;
    return this;
  }

  public ModernMeshBuilder appendColorSetting(ColorSetting colorSetting) {
    MemoryUtil.memPutInt(super.startTime, colorSetting.height);
    super.startTime += 4L;
    return this;
  }

  @Override
  public MeshBuilder createMeshBuilder(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    long startTime2 = super.startTime;
    MemoryUtil.memPutFloat(super.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, floatValue3);
    MemoryUtil.memPutFloat(startTime2 + 12L, floatValue4);
    MemoryUtil.memPutFloat(startTime2 + 16L, floatValue5);
    super.startTime += 20L;
    return this;
  }

  @Override
  public MeshBuilder getMeshBuilder(int intValue) {
    MemoryUtil.memPutInt(super.startTime, intValue);
    super.startTime += 4L;
    return this;
  }

  public ModernMeshBuilder appendPackedColorUtil(PackedColorUtil packedColorUtil) {
    MemoryUtil.memPutInt(super.startTime, packedColorUtil.size);
    super.startTime += 4L;
    return this;
  }

  @Override
  public int getInt() {
    this.refresh();
    return super.count++;
  }

  @Override
  public void reset2() {
    super.active = false;
  }

  @Override
  public void applyMeshDrawCallback(MeshDrawCallback meshDrawCallback, boolean flag) {
    super.immediateMeshRenderer.render(flag);
    long address2 = meshDrawCallback.address;
    this.render(address2, meshDrawCallback.index);
    super.immediateMeshRenderer.bind();
  }

  @Override
  public void execute() {
    if (super.active) {
      this.reset2();
    }

    if (super.count > 0) {
      long timestamp2 = super.timestamp;
      this.render(timestamp2, super.count);
    }
  }

  private void render(long total, int intValue) {
    for (int vertexAttributeModeIndex = 0;
        vertexAttributeModeIndex < super.vertexAttributeModes.length;
        vertexAttributeModeIndex++) {
      VertexAttributeMode selector;
      int intValue2 = (selector = super.vertexAttributeModes[vertexAttributeModeIndex]).getInt();
      int index2 = selector.index;
      switch (selector) {
        case VEC2:
        case VEC3:
          GL11.glVertexPointer(index2, intValue2, super.size, total);
          GL11.glEnableClientState(32884);
          break;
        case VEC2UV:
          GL11.glTexCoordPointer(index2, intValue2, super.size, total);
          GL11.glEnableClientState(32888);
          break;
        case COLOR:
          GL11.glColorPointer(index2, intValue2, super.size, total);
          GL11.glEnableClientState(32886);
      }

      total += selector.count;
    }

    GL11.glDrawArrays(super.index, 0, intValue);

    for (int vertexAttributeModeIndex2 = 0;
        vertexAttributeModeIndex2 < super.vertexAttributeModes.length;
        vertexAttributeModeIndex2++) {
      VertexAttributeMode selector2 = super.vertexAttributeModes[vertexAttributeModeIndex2];
      switch (selector2) {
        case VEC2:
        case VEC3:
          GL11.glDisableClientState(32884);
          break;
        case VEC2UV:
          GL11.glDisableClientState(32888);
          break;
        case COLOR:
          GL11.glDisableClientState(32886);
          if (super.immediateMeshRenderer.enabled) {
            MC_CLASSZC.MC_METHODIN();
          }
      }
    }
  }

  @Override
  public boolean isActive() {
    return super.active;
  }
}
