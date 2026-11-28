package com.doomsdayclient.render.mesh;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.text.StringTable;
import java.lang.reflect.Field;
import net.minecraft.obf.MC_CLASSIA;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;
import sun.misc.Unsafe;

public class LegacyUnsafeMeshBuilder extends MeshBuilder {
  public int capacity;
  public static final Unsafe UNSAFE = getUnsafe();
  public static long duration;
  public static long pointer;
  public static long windowHandle;

  @Override
  public void setMeshDrawCallback(MeshDrawCallback meshDrawCallback) {
    super.arrayList.remove(meshDrawCallback);
  }

  public static Unsafe getUnsafe() {
    try {
      Field declaredField;
      (declaredField = Unsafe.class.getDeclaredField("theUnsafe")).setAccessible(true);
      return (Unsafe) declaredField.get(null);
    } catch (Exception exception) {
      throw new ClientRuntimeException(StringTable.STR_UNABLE_TO_GET_UNSAFE);
    }
  }

  @Override
  public void applyInt(int index2, VertexAttributeMode... vertexAttributeModes2) {
    super.index = index2;

    for (VertexAttributeMode vertexAttributeMode : vertexAttributeModes2) {
      super.size = super.size + vertexAttributeMode.count;
    }

    super.vertexAttributeModes = vertexAttributeModes2;
    this.capacity = 262144;
    super.address = UNSAFE.allocateMemory(this.capacity);
    super.handle = super.address + this.capacity;
    super.startTime = super.address;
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
        LegacyMeshVertexConsumer meshRenderTarget =
            new LegacyMeshVertexConsumer(this, super.lastTime, difference, super.size * difference);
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
      int capacity2;
      if ((capacity2 = this.capacity * 3 / 2) % super.size != 0) {
        capacity2 += capacity2 % super.size;
      }

      long address2 = UNSAFE.allocateMemory(capacity2);
      UNSAFE.copyMemory(super.address, address2, this.capacity);
      this.capacity = capacity2;
      UNSAFE.freeMemory(super.address);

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
      super.handle = super.address + this.capacity;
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
            UNSAFE.copyMemory(meshDrawCallback.address, address2, count2);
            meshDrawCallback.address = address2;
          }

          address2 += count2;
        }

        super.startTime = address2;
      } else {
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
    UNSAFE.putFloat(startTime2, floatValue);
    UNSAFE.putFloat(startTime2 + 4L, floatValue2);
    UNSAFE.putFloat(startTime2 + 8L, floatValue3);
    super.startTime += 12L;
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

  public LegacyUnsafeMeshBuilder append(double floatValue, double floatValue2, double floatValue3) {
    long startTime2 = super.startTime;
    UNSAFE.putFloat(startTime2, (float) floatValue);
    UNSAFE.putFloat(startTime2 + 4L, (float) floatValue2);
    UNSAFE.putFloat(startTime2 + 8L, (float) floatValue3);
    super.startTime += 12L;
    return this;
  }

  public LegacyUnsafeMeshBuilder createMeshBuilder(double floatValue, double floatValue2) {
    long startTime2 = super.startTime;
    UNSAFE.putFloat(startTime2, (float) floatValue);
    UNSAFE.putFloat(startTime2 + 4L, (float) floatValue2);
    super.startTime += 8L;
    return this;
  }

  public LegacyUnsafeMeshBuilder createMeshBuilder(float floatValue, float floatValue2) {
    long startTime2 = super.startTime;
    UNSAFE.putFloat(startTime2, floatValue);
    UNSAFE.putFloat(startTime2 + 4L, floatValue2);
    super.startTime += 8L;
    return this;
  }

  @Override
  public MeshBuilder createMeshBuilder(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    long startTime2 = super.startTime;
    UNSAFE.putFloat(startTime2, floatValue);
    UNSAFE.putFloat(startTime2 + 4L, floatValue2);
    UNSAFE.putFloat(startTime2 + 8L, floatValue3);
    UNSAFE.putFloat(startTime2 + 12L, floatValue4);
    super.startTime += 16L;
    return this;
  }

  public LegacyUnsafeMeshBuilder appendColorSetting(ColorSetting colorSetting) {
    long startTime2 = super.startTime;
    UNSAFE.putInt(startTime2, colorSetting.height);
    super.startTime += 4L;
    return this;
  }

  public LegacyUnsafeMeshBuilder appendPackedColorUtil(PackedColorUtil packedColorUtil) {
    long startTime2 = super.startTime;
    UNSAFE.putInt(startTime2, packedColorUtil.size);
    super.startTime += 4L;
    return this;
  }

  @Override
  public MeshBuilder getMeshBuilder(int intValue) {
    long startTime2 = super.startTime;
    UNSAFE.putInt(startTime2, intValue);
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
      this.render(super.timestamp, super.count);
    }
  }

  public static void render(int intValue, int intValue2, int intValue3, long longValue) {
    GL11.glVertexPointer(intValue, intValue2, intValue3, longValue);
  }

  public static void draw(int intValue, int intValue2, int intValue3, long longValue) {
    GL11.glTexCoordPointer(intValue, intValue2, intValue3, longValue);
  }

  public static void bind(int intValue, int intValue2, int intValue3, long longValue) {
    GL11.glColorPointer(intValue, intValue2, intValue3, longValue);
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
          render(index2, intValue2, super.size, total);
          GL11.glEnableClientState(32884);
          break;
        case VEC2UV:
          draw(index2, intValue2, super.size, total);
          GL11.glEnableClientState(32888);
          break;
        case COLOR:
          bind(index2, intValue2, super.size, total);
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
            MC_CLASSIA.MC_METHOD5J();
          }
      }
    }
  }

  @Override
  public boolean isActive() {
    return super.active;
  }

  @Override
  public void tick() {
    if (super.address != 0L) {
      UNSAFE.freeMemory(super.address);
      super.address = 0L;
    }

    super.tick();
  }
}
