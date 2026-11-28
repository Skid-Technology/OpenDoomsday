package com.doomsdayclient.render.texture;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.exception.ClientUnsupportedOperationException;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.concurrent.LockGuard;
import com.doomsdayclient.util.io.VarIntCodec;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.ByteBuffer;
import java.util.IdentityHashMap;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS5C;
import net.minecraft.obf.MC_CLASSHD;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSZE;
import net.minecraft.obf.MC_CLASStC;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public class GlDynamicTexture1_21 extends DynamicTexture {
  private static final int INDEX = 10240;
  private static final int COUNT = 10242;
  private static final int SIZE = 9728;
  private static final int LENGTH = 9984;
  private static final int CAPACITY = 9986;
  private static final int OFFSET = 10497;
  private static final int DELAY = 3330;
  private static final int TICKS = 3333;
  private static final int COLOR = 4194304;
  private static final int WIDTH = 7;
  private static final Vector4f VECTOR4F = new Vector4f(0.0F, 0.0F, 0.0F, 0.0F);
  private static final LockGuard LOCK_GUARD = new GlTextureCleanupTask1_21(null);
  private final FastHashMap fastHashMap = new FastHashMap();
  private final IdentityHashMap identityHashMap = new IdentityHashMap();
  private final FastArrayList fastArrayList = new FastArrayList();
  private final FastArrayList fastArrayList2 = new FastArrayList();
  private final VarIntCodec varIntCodec = new VarIntCodec();
  private final DynamicTextureAllocator dynamicTextureAllocator = new DynamicTextureAllocator();
  private int index = 4;
  private int count;
  private int size = 1;
  private int length;
  private GlTextureAllocator1_21 glTextureAllocator1_21;
  private MC_CLASS4C mc4C;
  private final FastArrayList fastArrayList3 = new FastArrayList();
  private int capacity;
  private static final int HEIGHT = 4;

  private GlTextureAllocator1_21 getGlTextureAllocator(int index2) {
    if (index2 <= 0) {
      return null;
    } else {
      FastHashMap fastHashMap2 = this.fastHashMap;
      VarIntCodec varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index2;
      return (GlTextureAllocator1_21) fastHashMap2.getObject(varIntCodec2);
    }
  }

  private GlTextureAllocator1_21 getGlTextureAllocator() {
    GlTextureAllocator1_21 glTextureAllocator = new GlTextureAllocator1_21(this.size++);
    this.fastHashMap.createObject(new VarIntCodec(glTextureAllocator.index), glTextureAllocator);
    this.fastArrayList2.matchesObject(glTextureAllocator);
    return glTextureAllocator;
  }

  private void setGlTextureAllocator(GlTextureAllocator1_21 glTextureAllocator) {
    FastHashMap fastHashMap2 = this.fastHashMap;
    int index2 = glTextureAllocator.index;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index2;
    fastHashMap2.findObject(varIntCodec2);
    this.fastArrayList2.containsObject(glTextureAllocator);
    if (!glTextureAllocator.enabled && glTextureAllocator.mcVC != null) {
      this.identityHashMap.remove(glTextureAllocator.mcVC);
    }

    this.applyGlTextureAllocator(glTextureAllocator);
    onGlTextureAllocator(glTextureAllocator);
    if (this.length == glTextureAllocator.index) {
      this.length = 0;
    }
  }

  private GlTextureAllocator1_21 readGlTextureAllocator() {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(this.length)) == null) {
      throw new ClientIllegalStateException(
          new ProtectedStringBuilder(StringTable.STR_TEXTURE_IS_NOT_GENERATED)
              .appendInt(this.length));
    } else {
      return glTextureAllocator;
    }
  }

  @Override
  public int getInt() {
    GlTextureAllocator1_21 glTextureAllocator;
    (glTextureAllocator = this.getGlTextureAllocator()).enabled = true;
    this.length = glTextureAllocator.index;
    return glTextureAllocator.index;
  }

  @Override
  public void setLength(int length2) {
    this.length = length2;
  }

  @Override
  public int getLength() {
    return this.length;
  }

  @Override
  public void applyInt(int intValue, int index2) {
    if (intValue == 3333) {
      this.index = index2;
    } else if (intValue == 3330) {
      this.count = index2;
    } else {
      this.dynamicTextureAllocator.matchesInt(intValue, index2);
    }
  }

  @Override
  public void updateInt(int intValue, int intValue2) {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(this.length)) != null) {
      if (intValue != 10240) {
        if (intValue == 10242) {
          glTextureAllocator.initialized = (intValue2 == 10497);
        }
      } else {
        glTextureAllocator.visible = (intValue2 != 9728 && intValue2 != 9984 && intValue2 != 9986);
      }
    }
  }

  private static void writeInt(int intValue, int intValue2) {
    if (!DynamicTextureAllocator.supportsInt(intValue, intValue2)) {
      throw new ClientUnsupportedOperationException(
          new ProtectedStringBuilder(StringTable.STR_UNSUPPORTED_TEXTURE_FORMAT)
              .appendInt(intValue)
              .appendProtectedCharSeque(StringTable.STR_TYPE)
              .appendInt(intValue2));
    }
  }

  private static boolean matchesInt(int intValue) {
    return !(intValue != 6403 && intValue != 6406);
  }

  @Override
  public void applyInt(int count2, int size2, int intValue, int intValue2, long longValue) {
    GlTextureAllocator1_21 glTextureAllocator;
    if (!(glTextureAllocator = this.readGlTextureAllocator()).enabled) {
      throw new ClientIllegalStateException(StringTable.STR_CANNOT_REPLACE_EXTERNAL_TEXTURE);
    } else {
      if (longValue != 0L) {
        writeInt(intValue, intValue2);
      }

      if (count2 > 0 && size2 > 0) {
        this.applyGlTextureAllocator(glTextureAllocator);
        if (glTextureAllocator.mcVC == null
            || glTextureAllocator.count != count2
            || glTextureAllocator.size != size2) {
          onGlTextureAllocator(glTextureAllocator);
          MC_CLASStC device = MC_CLASS2C.MC_METHODjB();
          glTextureAllocator.mcVC =
              device.MC_METHODfC(
                  UnsafeMemory.directBufferUtil, 7, MC_CLASSOD.MC_FIELD5B, count2, size2, 1, 1);
          glTextureAllocator.mcZC = device.MC_METHODgC(glTextureAllocator.mcVC);
          glTextureAllocator.active = true;
          glTextureAllocator.count = count2;
          glTextureAllocator.size = size2;
        }

        glTextureAllocator.running = matchesInt(intValue);
        long longValue2 = 0L;
        if (longValue != 0L) {
          longValue2 = MemoryUtil.nmemAlloc((long) count2 * size2 << 2);
          long longValue3 = (long) count2 << 2;
          this.dynamicTextureAllocator.applyLong(
              longValue, count2, size2, intValue, intValue2, longValue2, longValue3);
        }

        this.fastArrayList.matchesObject(
            new GlTexturePixels1_21(glTextureAllocator, 0, 0, count2, size2, longValue2));
      }
    }
  }

  @Override
  public void applyInt(
      int intValue,
      int intValue2,
      int longValue,
      int intValue3,
      int intValue4,
      int intValue5,
      long longValue2) {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.readGlTextureAllocator()).enabled
        && glTextureAllocator.mcVC != null
        && longValue2 != 0L
        && longValue > 0
        && intValue3 > 0) {
      writeInt(intValue4, intValue5);
      if (intValue >= 0
          && intValue2 >= 0
          && intValue + longValue <= glTextureAllocator.count
          && intValue2 + intValue3 <= glTextureAllocator.size) {
        long longValue3 = MemoryUtil.nmemAlloc((long) longValue * intValue3 << 2);
        long longValue4 = (long) longValue << 2;
        this.dynamicTextureAllocator.applyLong(
            longValue2, longValue, intValue3, intValue4, intValue5, longValue3, longValue4);
        this.fastArrayList.matchesObject(
            new GlTexturePixels1_21(
                glTextureAllocator, intValue, intValue2, longValue, intValue3, longValue3));
      } else {
        throw new ClientIllegalStateException(
            new ProtectedStringBuilder(StringTable.STR_TEXSUBIMAGE2D_OUT_OF_BOUNDS)
                .appendInt(intValue)
                .appendChar(' ')
                .appendInt(intValue2)
                .appendChar(' ')
                .appendInt(longValue)
                .appendChar(' ')
                .appendInt(intValue3));
      }
    }
  }

  private void applyGlTextureAllocator(GlTextureAllocator1_21 glTextureAllocator1_212) {
    for (int index2 = this.fastArrayList.getIndex() - 1; index2 >= 0; index2 += -1) {
      GlTexturePixels1_21 glTexturePixels1_21;
      if ((glTexturePixels1_21 = (GlTexturePixels1_21) this.fastArrayList.getObject(index2))
              .glTextureAllocator1_21
          == glTextureAllocator1_212) {
        glTexturePixels1_21.update();
        this.fastArrayList.findObject(index2);
      }
    }
  }

  @Override
  public void setInt(int intValue) {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null) {
      this.setGlTextureAllocator(glTextureAllocator);
    }
  }

  private static void onGlTextureAllocator(GlTextureAllocator1_21 glTextureAllocator1_212) {
    if (glTextureAllocator1_212.active && glTextureAllocator1_212.mcZC != null) {
      glTextureAllocator1_212.mcZC.MC_METHODhC();
    }

    if (glTextureAllocator1_212.enabled && glTextureAllocator1_212.mcVC != null) {
      glTextureAllocator1_212.mcVC.MC_METHODiC();
    }

    glTextureAllocator1_212.mcZC = null;
    glTextureAllocator1_212.mcVC = null;
    glTextureAllocator1_212.active = false;
  }

  @Override
  public int[] getIntArray(int intValue) {
    GlTextureAllocator1_21 glTextureAllocator;
    return (glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
            && glTextureAllocator.mcVC != null
        ? new int[] {glTextureAllocator.count, glTextureAllocator.size}
        : null;
  }

  @Override
  public boolean matchesInt(int intValue, int count2, ByteBuffer buffer) {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(this.length)) != null
        && glTextureAllocator.mcVC != null
        && !glTextureAllocator.mcVC.MC_METHODcC()) {
      int intValue2 = DynamicTextureAllocator.createInt(intValue, count2);
      if (DynamicTextureAllocator.supportsInt(intValue, count2) && intValue != 6410) {
        this.execute();
        count2 = glTextureAllocator.count;
        int count3 = glTextureAllocator.size;
        long longValue;
        long longValue2 = MemoryUtil.nmemAlloc(longValue = (long) count2 * count3 << 2);

        try {
          MC_CLASSVC mcVC = glTextureAllocator.mcVC;
          if (!this.matchesMcVC(mcVC, count2, count3, longValue2, longValue)) {
            return false;
          }

          int longValue3 = this.count > 0 ? this.count : count2;
          int intValue3 = this.index > 0 ? this.index : 4;
          long product = ((long) longValue3 * intValue2 + intValue3 - 1L) / intValue3 * intValue3;
          long longValue4 = MemoryUtil.memAddress(buffer);
          long remaining = buffer.remaining();

          for (int index2 = 0; index2 < count3; index2++) {
            long sum = longValue4 + index2 * product;
            if (index2 * product + (long) count2 * intValue2 > remaining) {
              break;
            }

            long sum2 = longValue2 + ((long) index2 * count2 << 2);

            for (int index3 = 0; index3 < count2; index3++) {
              applyInt(
                  MemoryUtil.memGetInt(sum2 + ((long) index3 << 2)),
                  intValue,
                  glTextureAllocator.running,
                  sum + (long) index3 * intValue2);
            }
          }
        } finally {
          MemoryUtil.nmemFree(longValue2);
        }

        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static void applyInt(int intValue, int selector, boolean flag, long longValue) {
    int byteValue = intValue & 0xFF;
    int byteValue2 = intValue >>> 8 & 0xFF;
    int byteValue3 = intValue >>> 16 & 0xFF;
    int intValue2 = intValue >>> 24;
    switch (selector) {
      case 6403:
      case 6406:
        MemoryUtil.memPutByte(
            longValue, (byte) (!flag && selector != 6406 ? byteValue : intValue2));
        return;
      case 6407:
        MemoryUtil.memPutByte(longValue, (byte) byteValue);
        MemoryUtil.memPutByte(longValue + 1L, (byte) byteValue2);
        MemoryUtil.memPutByte(longValue + 2L, (byte) byteValue3);
        return;
      case 6409:
        MemoryUtil.memPutByte(longValue, (byte) byteValue);
        return;
      case 32993:
        MemoryUtil.memPutInt(
            longValue, intValue2 << 24 | byteValue << 16 | byteValue2 << 8 | byteValue3);
        return;
      default:
        MemoryUtil.memPutInt(longValue, intValue);
    }
  }

  @Override
  public int getInt(Object texture2) {
    MC_CLASSVC texture = (MC_CLASSVC) texture2;
    this.refresh();
    if (texture != null && !texture.MC_METHODcC()) {
      GlTextureAllocator1_21 glTextureAllocator;
      if ((glTextureAllocator = (GlTextureAllocator1_21) this.identityHashMap.get(texture))
          != null) {
        return glTextureAllocator.index;
      } else {
        (glTextureAllocator = this.getGlTextureAllocator()).mcVC = texture;
        glTextureAllocator.mcZC = MC_CLASS2C.MC_METHODjB().MC_METHODgC(texture);
        glTextureAllocator.active = true;
        glTextureAllocator.count = texture.MC_METHODdC(0);
        glTextureAllocator.size = texture.MC_METHODeC(0);
        this.identityHashMap.put(texture, glTextureAllocator);
        return glTextureAllocator.index;
      }
    } else {
      return -1;
    }
  }

  private void refresh() {
    if (!this.identityHashMap.isEmpty()) {
      Iterator texture = this.identityHashMap.values().iterator();

      while (texture.hasNext()) {
        GlTextureAllocator1_21 item;
        if ((item = (GlTextureAllocator1_21) texture.next()).mcVC == null
            || item.mcVC.MC_METHODcC()) {
          texture.remove();
          item.mcVC = null;
          this.setGlTextureAllocator(item);
        }
      }
    }
  }

  @Override
  public int createInt(int intValue, Object gpuTexture2, Object mcZC) {
    net.minecraft.obf.MC_CLASSVC gpuTexture = (net.minecraft.obf.MC_CLASSVC) gpuTexture2;
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) == null) {
      glTextureAllocator = this.getGlTextureAllocator();
    } else {
      if (!glTextureAllocator.enabled && glTextureAllocator.mcVC != null) {
        this.identityHashMap.remove(glTextureAllocator.mcVC);
      }

      this.applyGlTextureAllocator(glTextureAllocator);
      onGlTextureAllocator(glTextureAllocator);
    }
    glTextureAllocator.enabled = false;
    glTextureAllocator.mcVC = gpuTexture;
    glTextureAllocator.mcZC = (MC_CLASSZC) mcZC;
    glTextureAllocator.active = false;
    glTextureAllocator.count = gpuTexture == null ? 0 : gpuTexture.MC_METHODdC(0);
    glTextureAllocator.size = gpuTexture == null ? 0 : gpuTexture.MC_METHODeC(0);
    glTextureAllocator.loaded = false;
    return glTextureAllocator.index;
  }

  @Override
  public Object getObject(int intValue) {
    GlTextureAllocator1_21 glTextureAllocator;
    return (glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
            && glTextureAllocator.mcVC != null
            && !glTextureAllocator.mcVC.MC_METHODcC()
            && glTextureAllocator.mcZC != null
        ? glTextureAllocator.mcZC
        : null;
  }

  @Override
  public Object findObject(int intValue) {
    GlTextureAllocator1_21 glTextureAllocator;
    int intValue2 =
        (glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
                && !glTextureAllocator.visible
            ? 0
            : 1;
    intValue = glTextureAllocator != null && glTextureAllocator.initialized ? 1 : 0;
    MC_CLASSHD filterMode = intValue2 != 0 ? MC_CLASSHD.MC_FIELD9B : MC_CLASSHD.MC_FIELDtB;
    return intValue != 0
        ? MC_CLASS2C.MC_METHODJC().MC_METHOD3F(filterMode)
        : MC_CLASS2C.MC_METHODJC().MC_METHODKC(filterMode);
  }

  @Override
  public Object getObject() {
    if (this.glTextureAllocator1_21 == null) {
      int length2 = this.length;
      int intValue = this.getInt();
      this.glTextureAllocator1_21 = this.getGlTextureAllocator(intValue);
      ByteBuffer buffer = MemoryUtil.memAlloc(4);

      try {
        buffer.putInt(0, -1);
        DynamicTextureAllocator dynamicTextureAllocator2;
        (dynamicTextureAllocator2 = new DynamicTextureAllocator()).index =
            this.dynamicTextureAllocator.index;
        dynamicTextureAllocator2.count = this.dynamicTextureAllocator.count;
        dynamicTextureAllocator2.size = this.dynamicTextureAllocator.size;
        dynamicTextureAllocator2.length = this.dynamicTextureAllocator.length;
        this.dynamicTextureAllocator.update();
        this.applyInt(1, 1, 6408, 5121, MemoryUtil.memAddress(buffer));
        this.dynamicTextureAllocator.index = dynamicTextureAllocator2.index;
        this.dynamicTextureAllocator.count = dynamicTextureAllocator2.count;
        this.dynamicTextureAllocator.size = dynamicTextureAllocator2.size;
        this.dynamicTextureAllocator.length = dynamicTextureAllocator2.length;
      } finally {
        MemoryUtil.memFree(buffer);
      }

      this.length = length2;
    }

    return this.glTextureAllocator1_21.mcZC;
  }

  @Override
  public void execute() {
    if (this.glTextureAllocator1_21 == null) {
      this.getObject();
    }

    this.refresh();
    if (this.fastArrayList.getIndex() != 0) {
      MC_CLASS3C commandEncoder = MC_CLASS2C.MC_METHODjB().MC_METHODkB();

      for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
        GlTexturePixels1_21 glTexturePixels1_21;
        MC_CLASSVC mcVC;
        if ((mcVC =
                    (glTexturePixels1_21 =
                            (GlTexturePixels1_21) this.fastArrayList.getObject(index2))
                        .mcVC)
                != null
            && !mcVC.MC_METHODcC()
            && mcVC == glTexturePixels1_21.glTextureAllocator1_21.mcVC) {
          if (glTexturePixels1_21.address == 0L) {
            commandEncoder.MC_METHODgD(mcVC, VECTOR4F);
          } else {
            long longValue = (long) glTexturePixels1_21.size << 2;
            int intValue = (int) MathHelper.computeLong(1L, 4194304L / longValue);

            for (int glTexturePixels1_21Index = 0;
                glTexturePixels1_21Index < glTexturePixels1_21.length;
                glTexturePixels1_21Index += intValue) {
              int intValue2 =
                  MathHelper.createInt(
                      intValue, glTexturePixels1_21.length - glTexturePixels1_21Index);
              ByteBuffer buffer =
                  MemoryUtil.memByteBuffer(
                      glTexturePixels1_21.address + glTexturePixels1_21Index * longValue,
                      (int) (intValue2 * longValue));
              commandEncoder.MC_METHOD4F(
                  mcVC,
                  buffer,
                  0,
                  0,
                  glTexturePixels1_21.index,
                  glTexturePixels1_21.count + glTexturePixels1_21Index,
                  glTexturePixels1_21.size,
                  intValue2);
            }
          }
        }

        glTexturePixels1_21.update();
      }

      this.fastArrayList.update();
    }
  }

  @Override
  public boolean matchesObject(Object gpuTexture, int longValue, int intValue, ByteBuffer buffer) {
    long longValue2 = (long) longValue * intValue << 2;
    MC_CLASSVC gpuTexture2 = (MC_CLASSVC) gpuTexture;
    long longValue3 = MathHelper.createLong(longValue2, buffer.remaining());
    long longValue4 = MemoryUtil.memAddress(buffer);
    return this.matchesMcVC(gpuTexture2, longValue, intValue, longValue4, longValue3);
  }

  private boolean matchesMcVC(
      MC_CLASSVC gpuTexture, int longValue, int intValue, long longValue2, long longValue3) {
    if (gpuTexture != null && !gpuTexture.MC_METHODcC()) {
      long longValue4 = (long) longValue * intValue << 2;
      if (this.mc4C == null || this.mc4C.MC_METHOD_E() || this.mc4C.MC_METHODAF() < longValue4) {
        if (this.mc4C != null && !this.mc4C.MC_METHOD_E()) {
          this.mc4C.MC_METHOD9E();
        }

        this.mc4C =
            MC_CLASS2C.MC_METHODjB().MC_METHOD5F(UnsafeMemory.directBufferUtil, 9, longValue4);
      }

      MC_CLASS3C commandEncoder;
      (commandEncoder = MC_CLASS2C.MC_METHODjB().MC_METHODkB())
          .MC_METHOD6F(gpuTexture, this.mc4C, 0L, LOCK_GUARD, 0, 0, 0, longValue, intValue);
      MC_CLASSZE fence = commandEncoder.MC_METHOD7F();
      commandEncoder.MC_METHOD8F();

      try {
        if (!fence.MC_METHOD9F(1000000000L)) {
          return false;
        }
      } finally {
        fence.MC_METHOD0F();
      }
      {
        MC_CLASS5C mappedView = this.mc4C.MC_METHOD1F(0L, longValue4).MC_METHOD2F(true, false);

        try {
          MemoryUtil.memCopy(
              MemoryUtil.memAddress(mappedView.MC_METHODmB()),
              longValue2,
              MathHelper.createLong(longValue4, longValue3));
        } finally {
          if (mappedView != null) {
            mappedView.MC_METHODpB();
          }
        }

        return true;
      }
    } else {
      return false;
    }
  }

  @Override
  public boolean matchesInt(int intValue, TextureAllocatorCallback textureAllocatorCallback) {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
        && glTextureAllocator.mcVC != null) {
      GlTextureUploadHandle1_21 glTextureUploadHandle1_21;
      (glTextureUploadHandle1_21 = new GlTextureUploadHandle1_21(null)).textureAllocatorCallback =
          textureAllocatorCallback;
      return this.matchesInt(
          intValue,
          0,
          0,
          glTextureAllocator.mcVC.MC_METHODdC(0),
          glTextureAllocator.mcVC.MC_METHODeC(0),
          new GlTextureUploader1_21(glTextureUploadHandle1_21));
    } else {
      return false;
    }
  }

  @Override
  public boolean matchesInt(
      int intValue,
      int length2,
      int capacity2,
      int intValue2,
      int intValue3,
      TextureUploadCallback textureUploadCallback) {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
        && glTextureAllocator.mcVC != null
        && !glTextureAllocator.mcVC.MC_METHODcC()
        && (glTextureAllocator.mcVC.MC_METHOD$F() & 2) != 0) {
      MC_CLASSVC mcVC;
      int offset = (mcVC = glTextureAllocator.mcVC).MC_METHODdC(0);
      int delay = mcVC.MC_METHODeC(0);
      int count2 = MathHelper.computeInt(0, length2);
      int size2 = MathHelper.computeInt(0, capacity2);
      length2 = MathHelper.createInt(offset, length2 + intValue2) - count2;
      capacity2 = MathHelper.createInt(delay, capacity2 + intValue3) - size2;
      if (length2 > 0 && capacity2 > 0) {
        this.execute();
        long address = (long) length2 * capacity2 << 2;
        MC_CLASS4C mc4C2 = this.getMc4C(address);
        GlTextureTarget1_21 glTextureTarget1_21;
        (glTextureTarget1_21 = new GlTextureTarget1_21(null)).glDynamicTexture1_21 = this;
        glTextureTarget1_21.mc4C = mc4C2;
        glTextureTarget1_21.address = address;
        glTextureTarget1_21.index = this.capacity;
        glTextureTarget1_21.textureUploadCallback = textureUploadCallback;
        glTextureTarget1_21.count = count2;
        glTextureTarget1_21.size = size2;
        glTextureTarget1_21.length = length2;
        glTextureTarget1_21.capacity = capacity2;
        glTextureTarget1_21.offset = offset;
        glTextureTarget1_21.delay = delay;
        MC_CLASS2C.MC_METHODjB()
            .MC_METHODkB()
            .MC_METHOD6F(
                mcVC,
                mc4C2,
                0L,
                new GlTextureReleaseTask1_21(glTextureTarget1_21),
                0,
                count2,
                size2,
                length2,
                capacity2);
        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  @Override
  public void applyInt(int intValue) {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null) {
      glTextureAllocator.length = glTextureAllocator.length < 0 ? 1 : glTextureAllocator.length + 1;
    }
  }

  @Override
  public int getInt(int intValue) {
    GlTextureAllocator1_21 glTextureAllocator;
    return (glTextureAllocator = this.getGlTextureAllocator(intValue)) == null
        ? -1
        : glTextureAllocator.length;
  }

  @Override
  public void applyInt(int intValue, int capacity2, int offset, int intValue2, int intValue3) {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null) {
      glTextureAllocator.loaded = true;
      glTextureAllocator.capacity = capacity2;
      glTextureAllocator.offset = offset;
      glTextureAllocator.delay = MathHelper.computeInt(0, intValue2);
      glTextureAllocator.ticks = MathHelper.computeInt(0, intValue3);
    }
  }

  @Override
  public void onInt(int intValue) {
    GlTextureAllocator1_21 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null) {
      glTextureAllocator.loaded = false;
    }
  }

  @Override
  public int[] findIntArray(int intValue) {
    GlTextureAllocator1_21 glTextureAllocator;
    return (glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
            && glTextureAllocator.loaded
        ? new int[] {
          glTextureAllocator.capacity,
          glTextureAllocator.offset,
          glTextureAllocator.delay,
          glTextureAllocator.ticks
        }
        : null;
  }

  private MC_CLASS4C getMc4C(long longValue) {
    for (int index2 = 0; index2 < this.fastArrayList3.getIndex(); index2++) {
      MC_CLASS4C mc4C2;
      if ((mc4C2 = (MC_CLASS4C) this.fastArrayList3.getObject(index2)).MC_METHODAF() >= longValue
          && mc4C2.MC_METHODAF() <= longValue << 1) {
        this.fastArrayList3.findObject(index2);
        return mc4C2;
      }
    }

    return MC_CLASS2C.MC_METHODjB().MC_METHOD5F(UnsafeMemory.directBufferUtil, 9, longValue);
  }

  private void applyMc4C(MC_CLASS4C gpuBuffer, int intValue) {
    if (!gpuBuffer.MC_METHOD_E()) {
      if (intValue == this.capacity && this.fastArrayList3.getIndex() < 4) {
        this.fastArrayList3.matchesObject(gpuBuffer);
      } else {
        gpuBuffer.MC_METHOD9E();
      }
    }
  }

  @Override
  public void update() {
    this.capacity++;

    for (int index2 = 0; index2 < this.fastArrayList3.getIndex(); index2++) {
      ((MC_CLASS4C) this.fastArrayList3.getObject(index2)).MC_METHOD9E();
    }

    this.fastArrayList3.update();

    for (int index3 = 0; index3 < this.fastArrayList.getIndex(); index3++) {
      ((GlTexturePixels1_21) this.fastArrayList.getObject(index3)).update();
    }

    this.fastArrayList.update();

    for (int index4 = 0; index4 < this.fastArrayList2.getIndex(); index4++) {
      onGlTextureAllocator((GlTextureAllocator1_21) this.fastArrayList2.getObject(index4));
    }

    this.fastArrayList2.update();
    this.fastHashMap.execute();
    this.identityHashMap.clear();
    this.glTextureAllocator1_21 = null;
    this.length = 0;
    if (this.mc4C != null) {
      if (!this.mc4C.MC_METHOD_E()) {
        this.mc4C.MC_METHOD9E();
      }

      this.mc4C = null;
    }
  }

  public static void applyGlDynamicTexture1_(
      GlDynamicTexture1_21 glDynamicTexture1_21, MC_CLASS4C gpuBuffer, int intValue) {
    glDynamicTexture1_21.applyMc4C(gpuBuffer, intValue);
  }
}
