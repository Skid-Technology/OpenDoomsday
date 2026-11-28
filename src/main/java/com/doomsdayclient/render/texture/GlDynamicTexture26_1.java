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
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSLF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSNF;
import net.minecraft.obf.MC_CLASSQJ;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSdF;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSuC;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public class GlDynamicTexture26_1 extends DynamicTexture {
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
  private static final LockGuard LOCK_GUARD = new GlTextureCleanupTask26_1(null);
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
  private GlTextureAllocator26_1 glTextureAllocator26_1;
  private MC_CLASSMF mcMF;
  private final FastArrayList fastArrayList3 = new FastArrayList();
  private int capacity;
  private static final int HEIGHT = 4;

  private GlTextureAllocator26_1 getGlTextureAllocator(int index2) {
    if (index2 <= 0) {
      return null;
    } else {
      FastHashMap fastHashMap2 = this.fastHashMap;
      VarIntCodec varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index2;
      return (GlTextureAllocator26_1) fastHashMap2.getObject(varIntCodec2);
    }
  }

  private GlTextureAllocator26_1 getGlTextureAllocator() {
    GlTextureAllocator26_1 glTextureAllocator = new GlTextureAllocator26_1(this.size++);
    this.fastHashMap.createObject(new VarIntCodec(glTextureAllocator.index), glTextureAllocator);
    this.fastArrayList2.matchesObject(glTextureAllocator);
    return glTextureAllocator;
  }

  private void setGlTextureAllocator(GlTextureAllocator26_1 glTextureAllocator) {
    FastHashMap fastHashMap2 = this.fastHashMap;
    int index2 = glTextureAllocator.index;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index2;
    fastHashMap2.findObject(varIntCodec2);
    this.fastArrayList2.containsObject(glTextureAllocator);
    if (!glTextureAllocator.enabled && glTextureAllocator.mcWC != null) {
      this.identityHashMap.remove(glTextureAllocator.mcWC);
    }

    this.applyGlTextureAllocator(glTextureAllocator);
    onGlTextureAllocator(glTextureAllocator);
    if (this.length == glTextureAllocator.index) {
      this.length = 0;
    }
  }

  private GlTextureAllocator26_1 readGlTextureAllocator() {
    GlTextureAllocator26_1 glTextureAllocator;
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
    GlTextureAllocator26_1 glTextureAllocator;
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
    GlTextureAllocator26_1 glTextureAllocator;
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
    GlTextureAllocator26_1 glTextureAllocator;
    if (!(glTextureAllocator = this.readGlTextureAllocator()).enabled) {
      throw new ClientIllegalStateException(StringTable.STR_CANNOT_REPLACE_EXTERNAL_TEXTURE);
    } else {
      if (longValue != 0L) {
        writeInt(intValue, intValue2);
      }

      if (count2 > 0 && size2 > 0) {
        this.applyGlTextureAllocator(glTextureAllocator);
        if (glTextureAllocator.mcWC == null
            || glTextureAllocator.count != count2
            || glTextureAllocator.size != size2) {
          onGlTextureAllocator(glTextureAllocator);
          MC_CLASSuC device = MC_CLASSKF.MC_METHODkI();
          glTextureAllocator.mcWC =
              device.MC_METHODpJ(
                  UnsafeMemory.directBufferUtil, 7, MC_CLASSjF.MC_FIELDyF, count2, size2, 1, 1);
          glTextureAllocator.mcaC = device.MC_METHODqJ(glTextureAllocator.mcWC);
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
            new GlTexturePixels26_1(glTextureAllocator, 0, 0, count2, size2, longValue2));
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
    GlTextureAllocator26_1 glTextureAllocator;
    if ((glTextureAllocator = this.readGlTextureAllocator()).enabled
        && glTextureAllocator.mcWC != null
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
            new GlTexturePixels26_1(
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

  private void applyGlTextureAllocator(GlTextureAllocator26_1 glTextureAllocator26_12) {
    for (int index2 = this.fastArrayList.getIndex() - 1; index2 >= 0; index2 += -1) {
      GlTexturePixels26_1 glTexturePixels26_1;
      if ((glTexturePixels26_1 = (GlTexturePixels26_1) this.fastArrayList.getObject(index2))
              .glTextureAllocator26_1
          == glTextureAllocator26_12) {
        glTexturePixels26_1.update();
        this.fastArrayList.findObject(index2);
      }
    }
  }

  @Override
  public void setInt(int intValue) {
    GlTextureAllocator26_1 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null) {
      this.setGlTextureAllocator(glTextureAllocator);
    }
  }

  private static void onGlTextureAllocator(GlTextureAllocator26_1 glTextureAllocator26_12) {
    if (glTextureAllocator26_12.active && glTextureAllocator26_12.mcaC != null) {
      glTextureAllocator26_12.mcaC.MC_METHODrJ();
    }

    if (glTextureAllocator26_12.enabled && glTextureAllocator26_12.mcWC != null) {
      glTextureAllocator26_12.mcWC.MC_METHODsJ();
    }

    glTextureAllocator26_12.mcaC = null;
    glTextureAllocator26_12.mcWC = null;
    glTextureAllocator26_12.active = false;
  }

  @Override
  public int[] getIntArray(int intValue) {
    GlTextureAllocator26_1 glTextureAllocator;
    return (glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
            && glTextureAllocator.mcWC != null
        ? new int[] {glTextureAllocator.count, glTextureAllocator.size}
        : null;
  }

  @Override
  public boolean matchesInt(int intValue, int count2, ByteBuffer buffer) {
    GlTextureAllocator26_1 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(this.length)) != null
        && glTextureAllocator.mcWC != null
        && !glTextureAllocator.mcWC.MC_METHODmJ()) {
      int intValue2 = DynamicTextureAllocator.createInt(intValue, count2);
      if (DynamicTextureAllocator.supportsInt(intValue, count2) && intValue != 6410) {
        this.execute();
        count2 = glTextureAllocator.count;
        int count3 = glTextureAllocator.size;
        long longValue;
        long longValue2 = MemoryUtil.nmemAlloc(longValue = (long) count2 * count3 << 2);

        try {
          MC_CLASSWC mcWC = glTextureAllocator.mcWC;
          if (!this.matchesMcWC(mcWC, count2, count3, longValue2, longValue)) {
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
    MC_CLASSWC texture = (MC_CLASSWC) texture2;
    this.refresh();
    if (texture != null && !texture.MC_METHODmJ()) {
      GlTextureAllocator26_1 glTextureAllocator;
      if ((glTextureAllocator = (GlTextureAllocator26_1) this.identityHashMap.get(texture))
          != null) {
        return glTextureAllocator.index;
      } else {
        (glTextureAllocator = this.getGlTextureAllocator()).mcWC = texture;
        glTextureAllocator.mcaC = MC_CLASSKF.MC_METHODkI().MC_METHODqJ(texture);
        glTextureAllocator.active = true;
        glTextureAllocator.count = texture.MC_METHODnJ(0);
        glTextureAllocator.size = texture.MC_METHODoJ(0);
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
        GlTextureAllocator26_1 item;
        if ((item = (GlTextureAllocator26_1) texture.next()).mcWC == null
            || item.mcWC.MC_METHODmJ()) {
          texture.remove();
          item.mcWC = null;
          this.setGlTextureAllocator(item);
        }
      }
    }
  }

  @Override
  public int createInt(int intValue, Object gpuTexture2, Object mcaC) {
    net.minecraft.obf.MC_CLASSWC gpuTexture = (net.minecraft.obf.MC_CLASSWC) gpuTexture2;
    GlTextureAllocator26_1 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) == null) {
      glTextureAllocator = this.getGlTextureAllocator();
    } else {
      if (!glTextureAllocator.enabled && glTextureAllocator.mcWC != null) {
        this.identityHashMap.remove(glTextureAllocator.mcWC);
      }

      this.applyGlTextureAllocator(glTextureAllocator);
      onGlTextureAllocator(glTextureAllocator);
    }
    glTextureAllocator.enabled = false;
    glTextureAllocator.mcWC = gpuTexture;
    glTextureAllocator.mcaC = (MC_CLASSaC) mcaC;
    glTextureAllocator.active = false;
    glTextureAllocator.count = gpuTexture == null ? 0 : gpuTexture.MC_METHODnJ(0);
    glTextureAllocator.size = gpuTexture == null ? 0 : gpuTexture.MC_METHODoJ(0);
    glTextureAllocator.loaded = false;
    return glTextureAllocator.index;
  }

  @Override
  public Object getObject(int intValue) {
    GlTextureAllocator26_1 glTextureAllocator;
    return (glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
            && glTextureAllocator.mcWC != null
            && !glTextureAllocator.mcWC.MC_METHODmJ()
            && glTextureAllocator.mcaC != null
        ? glTextureAllocator.mcaC
        : null;
  }

  @Override
  public Object findObject(int intValue) {
    GlTextureAllocator26_1 glTextureAllocator;
    int intValue2 =
        (glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
                && !glTextureAllocator.visible
            ? 0
            : 1;
    intValue = glTextureAllocator != null && glTextureAllocator.initialized ? 1 : 0;
    MC_CLASSdF filterMode = intValue2 != 0 ? MC_CLASSdF.MC_FIELDKG : MC_CLASSdF.MC_FIELDOE;
    return intValue != 0
        ? MC_CLASSKF.MC_METHODTJ().MC_METHODIU(filterMode)
        : MC_CLASSKF.MC_METHODTJ().MC_METHODUJ(filterMode);
  }

  @Override
  public Object getObject() {
    if (this.glTextureAllocator26_1 == null) {
      int length2 = this.length;
      int intValue = this.getInt();
      this.glTextureAllocator26_1 = this.getGlTextureAllocator(intValue);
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

    return this.glTextureAllocator26_1.mcaC;
  }

  @Override
  public void execute() {
    if (this.glTextureAllocator26_1 == null) {
      this.getObject();
    }

    this.refresh();
    if (this.fastArrayList.getIndex() != 0) {
      MC_CLASSLF commandEncoder = MC_CLASSKF.MC_METHODkI().MC_METHODlI();

      for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
        GlTexturePixels26_1 glTexturePixels26_1;
        MC_CLASSWC mcWC;
        if ((mcWC =
                    (glTexturePixels26_1 =
                            (GlTexturePixels26_1) this.fastArrayList.getObject(index2))
                        .mcWC)
                != null
            && !mcWC.MC_METHODmJ()
            && mcWC == glTexturePixels26_1.glTextureAllocator26_1.mcWC) {
          if (glTexturePixels26_1.address == 0L) {
            commandEncoder.MC_METHODEN(mcWC, VECTOR4F);
          } else {
            long longValue = (long) glTexturePixels26_1.size << 2;
            int intValue = (int) MathHelper.computeLong(1L, 4194304L / longValue);

            for (int glTexturePixels26_1Index = 0;
                glTexturePixels26_1Index < glTexturePixels26_1.length;
                glTexturePixels26_1Index += intValue) {
              int intValue2 =
                  MathHelper.createInt(
                      intValue, glTexturePixels26_1.length - glTexturePixels26_1Index);
              ByteBuffer buffer =
                  MemoryUtil.memByteBuffer(
                      glTexturePixels26_1.address + glTexturePixels26_1Index * longValue,
                      (int) (intValue2 * longValue));
              commandEncoder.MC_METHODJU(
                  mcWC,
                  buffer,
                  0,
                  0,
                  glTexturePixels26_1.index,
                  glTexturePixels26_1.count + glTexturePixels26_1Index,
                  glTexturePixels26_1.size,
                  intValue2);
            }
          }
        }

        glTexturePixels26_1.update();
      }

      this.fastArrayList.update();
    }
  }

  @Override
  public boolean matchesObject(Object gpuTexture, int longValue, int intValue, ByteBuffer buffer) {
    long longValue2 = (long) longValue * intValue << 2;
    MC_CLASSWC gpuTexture2 = (MC_CLASSWC) gpuTexture;
    long longValue3 = MathHelper.createLong(longValue2, buffer.remaining());
    long longValue4 = MemoryUtil.memAddress(buffer);
    return this.matchesMcWC(gpuTexture2, longValue, intValue, longValue4, longValue3);
  }

  private boolean matchesMcWC(
      MC_CLASSWC gpuTexture, int longValue, int intValue, long longValue2, long longValue3) {
    if (gpuTexture != null && !gpuTexture.MC_METHODmJ()) {
      long longValue4 = (long) longValue * intValue << 2;
      if (this.mcMF == null || this.mcMF.MC_METHODFT() || this.mcMF.MC_METHODGT() < longValue4) {
        if (this.mcMF != null && !this.mcMF.MC_METHODFT()) {
          this.mcMF.MC_METHOD2S();
        }

        this.mcMF =
            MC_CLASSKF.MC_METHODkI().MC_METHODlQ(UnsafeMemory.directBufferUtil, 9, longValue4);
      }

      MC_CLASSLF commandEncoder;
      (commandEncoder = MC_CLASSKF.MC_METHODkI().MC_METHODlI())
          .MC_METHODKU(gpuTexture, this.mcMF, 0L, LOCK_GUARD, 0, 0, 0, longValue, intValue);
      MC_CLASSQJ fence = commandEncoder.MC_METHODLU();
      commandEncoder.MC_METHODMU();

      try {
        if (!fence.MC_METHODNU(1000000000L)) {
          return false;
        }
      } finally {
        fence.MC_METHODOU();
      }
      {
        MC_CLASSNF mappedView = this.mcMF.MC_METHODkQ(0L, longValue4).MC_METHODHU(true, false);

        try {
          MemoryUtil.memCopy(
              MemoryUtil.memAddress(mappedView.MC_METHODnI()),
              longValue2,
              MathHelper.createLong(longValue4, longValue3));
        } finally {
          if (mappedView != null) {
            mappedView.MC_METHODqI();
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
    GlTextureAllocator26_1 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
        && glTextureAllocator.mcWC != null) {
      GlTextureUploadHandle26_1 glTextureUploadHandle26_1;
      (glTextureUploadHandle26_1 = new GlTextureUploadHandle26_1(null)).textureAllocatorCallback =
          textureAllocatorCallback;
      return this.matchesInt(
          intValue,
          0,
          0,
          glTextureAllocator.mcWC.MC_METHODnJ(0),
          glTextureAllocator.mcWC.MC_METHODoJ(0),
          new GlTextureUploader26_1(glTextureUploadHandle26_1));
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
    GlTextureAllocator26_1 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null
        && glTextureAllocator.mcWC != null
        && !glTextureAllocator.mcWC.MC_METHODmJ()
        && (glTextureAllocator.mcWC.MC_METHODPU() & 2) != 0) {
      MC_CLASSWC mcWC;
      int offset = (mcWC = glTextureAllocator.mcWC).MC_METHODnJ(0);
      int delay = mcWC.MC_METHODoJ(0);
      int count2 = MathHelper.computeInt(0, length2);
      int size2 = MathHelper.computeInt(0, capacity2);
      length2 = MathHelper.createInt(offset, length2 + intValue2) - count2;
      capacity2 = MathHelper.createInt(delay, capacity2 + intValue3) - size2;
      if (length2 > 0 && capacity2 > 0) {
        this.execute();
        long address = (long) length2 * capacity2 << 2;
        MC_CLASSMF mcMF2 = this.getMcMF(address);
        GlTextureTarget26_1 glTextureTarget26_1;
        (glTextureTarget26_1 = new GlTextureTarget26_1(null)).glDynamicTexture26_1 = this;
        glTextureTarget26_1.mcMF = mcMF2;
        glTextureTarget26_1.address = address;
        glTextureTarget26_1.index = this.capacity;
        glTextureTarget26_1.textureUploadCallback = textureUploadCallback;
        glTextureTarget26_1.count = count2;
        glTextureTarget26_1.size = size2;
        glTextureTarget26_1.length = length2;
        glTextureTarget26_1.capacity = capacity2;
        glTextureTarget26_1.offset = offset;
        glTextureTarget26_1.delay = delay;
        MC_CLASSKF.MC_METHODkI()
            .MC_METHODlI()
            .MC_METHODKU(
                mcWC,
                mcMF2,
                0L,
                new GlTextureReleaseTask26_1(glTextureTarget26_1),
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
    GlTextureAllocator26_1 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null) {
      glTextureAllocator.length = glTextureAllocator.length < 0 ? 1 : glTextureAllocator.length + 1;
    }
  }

  @Override
  public int getInt(int intValue) {
    GlTextureAllocator26_1 glTextureAllocator;
    return (glTextureAllocator = this.getGlTextureAllocator(intValue)) == null
        ? -1
        : glTextureAllocator.length;
  }

  @Override
  public void applyInt(int intValue, int capacity2, int offset, int intValue2, int intValue3) {
    GlTextureAllocator26_1 glTextureAllocator;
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
    GlTextureAllocator26_1 glTextureAllocator;
    if ((glTextureAllocator = this.getGlTextureAllocator(intValue)) != null) {
      glTextureAllocator.loaded = false;
    }
  }

  @Override
  public int[] findIntArray(int intValue) {
    GlTextureAllocator26_1 glTextureAllocator;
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

  private MC_CLASSMF getMcMF(long longValue) {
    for (int index2 = 0; index2 < this.fastArrayList3.getIndex(); index2++) {
      MC_CLASSMF mcMF2;
      if ((mcMF2 = (MC_CLASSMF) this.fastArrayList3.getObject(index2)).MC_METHODGT() >= longValue
          && mcMF2.MC_METHODGT() <= longValue << 1) {
        this.fastArrayList3.findObject(index2);
        return mcMF2;
      }
    }

    return MC_CLASSKF.MC_METHODkI().MC_METHODlQ(UnsafeMemory.directBufferUtil, 9, longValue);
  }

  private void applyMcMF(MC_CLASSMF gpuBuffer, int intValue) {
    if (!gpuBuffer.MC_METHODFT()) {
      if (intValue == this.capacity && this.fastArrayList3.getIndex() < 4) {
        this.fastArrayList3.matchesObject(gpuBuffer);
      } else {
        gpuBuffer.MC_METHOD2S();
      }
    }
  }

  @Override
  public void update() {
    this.capacity++;

    for (int index2 = 0; index2 < this.fastArrayList3.getIndex(); index2++) {
      ((MC_CLASSMF) this.fastArrayList3.getObject(index2)).MC_METHOD2S();
    }

    this.fastArrayList3.update();

    for (int index3 = 0; index3 < this.fastArrayList.getIndex(); index3++) {
      ((GlTexturePixels26_1) this.fastArrayList.getObject(index3)).update();
    }

    this.fastArrayList.update();

    for (int index4 = 0; index4 < this.fastArrayList2.getIndex(); index4++) {
      onGlTextureAllocator((GlTextureAllocator26_1) this.fastArrayList2.getObject(index4));
    }

    this.fastArrayList2.update();
    this.fastHashMap.execute();
    this.identityHashMap.clear();
    this.glTextureAllocator26_1 = null;
    this.length = 0;
    if (this.mcMF != null) {
      if (!this.mcMF.MC_METHODFT()) {
        this.mcMF.MC_METHOD2S();
      }

      this.mcMF = null;
    }
  }

  public static void applyGlDynamicTexture26(
      GlDynamicTexture26_1 glDynamicTexture26_1, MC_CLASSMF gpuBuffer, int intValue) {
    glDynamicTexture26_1.applyMcMF(gpuBuffer, intValue);
  }
}
