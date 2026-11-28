package com.doomsdayclient.gui.atlas;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.render.GlStateGuard;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.font.FontGlyphQuadCache;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL44;

public class GlyphAtlas {
  private final FastArrayList fastArrayList = new FastArrayList();
  private final FastArrayList fastArrayList2 = new FastArrayList();
  private final FastArrayList fastArrayList3 = new FastArrayList();
  private final FastArrayList fastArrayList4 = new FastArrayList();
  private boolean enabled;
  private int index = 1;
  private int count;
  private int size;
  private int length = -1;
  private final FastArrayList fastArrayList5 = new FastArrayList();
  private final FastArrayList fastArrayList6 = new FastArrayList();
  private final FastArrayList fastArrayList7 = new FastArrayList();
  private final FastArrayList fastArrayList8 = new FastArrayList();
  private int capacity;
  private int offset;
  private int delay;
  private ByteAtlasPixelBuffer byteAtlasPixelBuffer;
  private IntAtlasPixelBuffer intAtlasPixelBuffer;
  private ByteBuffer byteBuffer;
  private final ProtectedAppendable protectedAppendable = new ProtectedAppendable();
  private final ProtectedAppendable protectedAppendable2 = new ProtectedAppendable();
  private IntBuffer intBuffer;
  private boolean active;
  private final ProtectedAppendable protectedAppendable3 = new ProtectedAppendable();
  private final ProtectedAppendable protectedAppendable4 = new ProtectedAppendable();
  private int ticks = 1024;
  private int color = 1024;
  private long address;
  public static boolean visible = false;
  public static boolean initialized = false;
  private static boolean running;
  private IntBuffer intBuffer2;
  private static int width;
  public static int height;
  private boolean loaded;
  private final ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
  private int x = 0;
  private boolean ready;
  private static Thread thread;
  private int y;
  private long handle;
  private int z = 0;
  private final ProtectedAppendable protectedAppendable5 = new ProtectedAppendable();
  private ByteBuffer byteBuffer2;
  private boolean cancelled;

  static {
    if (MinecraftVersion.minecraftVersion == null) {
      running = false;
    } else {
      running = MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17);
    }

    height = 34030;
  }

  public GlyphAtlas() {
    this(AtlasUploadMode.INDEX, (byte) 0);
  }

  public final int getTicks() {
    return this.ticks;
  }

  public final int getColor() {
    return this.color;
  }

  public final int getInt() {
    return this.fastArrayList.getIndex();
  }

  public final int readInt() {
    return this.fastArrayList2.getIndex();
  }

  public final int buildInt() {
    return this.fastArrayList4.getIndex();
  }

  public final int createInt() {
    if (RenderBackend.isValid()) {
      return 0;
    } else {
      if (this.intBuffer2 == null) {
        this.intBuffer2 = NativeByteBufferHelper.getIntBuffer(4);
      }

      try {
        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13)) {
          try {
            GL11.glGetTexLevelParameteriv(3553, 0, 4099, this.intBuffer2);
          } catch (Throwable exception) {
            GL11.glGetTexLevelParameteriv(3553, 0, 4099, this.intBuffer2);
          }
        } else {
          try {
            GL11.glGetTexLevelParameteriv(3553, 0, 4099, this.intBuffer2);
          } catch (Throwable exception2) {
            GL11.glGetTexLevelParameteriv(3553, 0, 4099, this.intBuffer2);
          }
        }
      } catch (Throwable exception3) {
        ClientLog.applyThrowable(exception3);
      }

      return this.intBuffer2.get(0);
    }
  }

  public final int computeInt() {
    try {
      int count2 = 0;

      for (int index2 = this.fastArrayList.getIndex() - 1; index2 >= 0; index2 += -1) {
        if (((AtlasDrawQuad) this.fastArrayList.getObject(index2)).isActive()) {
          count2++;
        }
      }

      return count2;
    } catch (Throwable exception) {
      return -1;
    }
  }

  private GlyphAtlas(int intValue, byte byteValue) {
    this(intValue);
  }

  private GlyphAtlas(int capacity2) {
    if (ClientState.dirty) {
      visible = false;
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_2, MinecraftVersion.V1_20_6)) {
        capacity2 = AtlasUploadMode.COUNT;
      }
    }

    this.offset = 6408;
    this.delay = 9729;
    this.capacity = capacity2;
    if (this.capacity == AtlasUploadMode.COUNT) {
      if (this.isActive()) {
        this.byteBuffer = NativeByteBufferHelper.getByteBuffer(this.ticks * this.color << 2);
        this.intBuffer = this.byteBuffer.asIntBuffer();
        return;
      }

      this.byteBuffer = NativeByteBufferHelper.getByteBuffer(this.ticks * this.color);
    }
  }

  private int getInt2() {
    if (this.isActive()) {
      return 6408;
    } else {
      return running && this.isValid() ? 6403 : 6406;
    }
  }

  private boolean isActive() {
    return (this.offset == 6408);
  }

  private boolean isValid() {
    return (this.offset == 6406);
  }

  private void update() {
    if (!this.isReady()) {
      this.length = TesselatorHelper.readInt();
      TesselatorHelper.setInt(this.length);
      TesselatorHelper.applyInt(3553, 33085, 0);
      TesselatorHelper.applyInt(3553, 33082, 0);
      TesselatorHelper.applyInt(3553, 33083, 0);
      TesselatorHelper.applyInt(3553, 10241, this.delay);
      TesselatorHelper.applyInt(3553, 10240, this.delay);
      TesselatorHelper.applyInt(3553, 10242, 33071);
      TesselatorHelper.applyInt(3553, 10243, 33071);
      synchronized (this.protectedAppendable4) {
        this.setInt(this.ticks);
        this.render();
      }

      thread = Thread.currentThread();
      this.address = DoomsDay.getLong();
    }
  }

  public final void refresh() {
    this.loaded = true;
    this.render();
    this.loaded = false;
  }

  private void render() {
    if (this.loaded) {
      TesselatorHelper.setInt(this.length);
      this.setInt(this.ticks);
    }

    if (visible && RenderBackend.isValid()) {
      visible = false;
    }

    int intValue = this.getInt2();
    if (running && this.isValid()) {
      TesselatorHelper.applyInt(
          3553, 0, 32855, this.ticks, this.color, 0, intValue, 5121, this.byteBuffer);
      TesselatorHelper.applyInt(3553, 36418, 1);
      TesselatorHelper.applyInt(3553, 36419, 1);
      TesselatorHelper.applyInt(3553, 36420, 1);
      TesselatorHelper.applyInt(3553, 36421, 6403);
    } else if (visible) {
      if (this.isActive()) {
        if (this.byteBuffer == null) {
          ByteBuffer byteBuffer3 =
              NativeByteBufferHelper.getByteBuffer(this.ticks * this.color << 2);
          if (width == 0) {
            TesselatorHelper.applyInt(
                3553, 0, 34030, this.ticks, this.color, 0, this.getInt2(), 5121, byteBuffer3);
            width = 1;
            int intValue2;
            if (!this.loaded
                && (intValue2 = this.createInt()) != 36492
                && intValue2 != 33778
                && intValue2 != 33779) {
              TesselatorHelper.applyInt(
                  3553, 0, 6408, this.ticks, this.color, 0, this.getInt2(), 5121, byteBuffer3);
              ClientLog.setProtectedCharSeque(StringTable.STR_GL_COMPRESSED_RGBA_NOT_SUPPORTED_U);
              width = 2;
            }
          } else if (width == 1) {
            TesselatorHelper.applyInt(
                3553, 0, 34030, this.ticks, this.color, 0, this.getInt2(), 5121, byteBuffer3);
          } else if (width == 2) {
            TesselatorHelper.applyInt(
                3553, 0, 6408, this.ticks, this.color, 0, this.getInt2(), 5121, byteBuffer3);
          }
        } else if (this.loaded) {
          TesselatorHelper.applyInt(
              3553,
              0,
              6408,
              this.ticks,
              this.color,
              0,
              this.getInt2(),
              5121,
              NativeByteBufferHelper.getByteBuffer(this.ticks * this.color << 2));
          TesselatorHelper.applyInt(
              3553, 0, height, this.ticks, this.color, 0, this.getInt2(), 5121, this.byteBuffer);
        } else if (width == 0) {
          TesselatorHelper.applyInt(
              3553, 0, 34030, this.ticks, this.color, 0, this.getInt2(), 5121, this.byteBuffer);
          width = 1;
          int intValue3;
          if ((intValue3 = this.createInt()) != 36492 && intValue3 != 33778 && intValue3 != 33779) {
            TesselatorHelper.applyInt(
                3553, 0, 6408, this.ticks, this.color, 0, this.getInt2(), 5121, this.byteBuffer);
            ClientLog.setProtectedCharSeque(StringTable.STR_GL_COMPRESSED_RGBA_NOT_SUPPORTED_U);
            width = 2;
          }
        } else if (width == 1) {
          TesselatorHelper.applyInt(
              3553, 0, 34030, this.ticks, this.color, 0, this.getInt2(), 5121, this.byteBuffer);
        } else if (width == 2) {
          TesselatorHelper.applyInt(
              3553, 0, 6408, this.ticks, this.color, 0, this.getInt2(), 5121, this.byteBuffer);
        }
      } else if (this.byteBuffer == null) {
        TesselatorHelper.applyInt(
            3553,
            0,
            34025,
            this.ticks,
            this.color,
            0,
            this.getInt2(),
            5121,
            NativeByteBufferHelper.getByteBuffer(this.ticks * this.color));
      } else {
        TesselatorHelper.applyInt(
            3553, 0, 34025, this.ticks, this.color, 0, this.getInt2(), 5121, this.byteBuffer);
      }
    } else {
      TesselatorHelper.applyInt(
          3553, 0, intValue, this.ticks, this.color, 0, intValue, 5121, this.byteBuffer);
    }

    if (this.byteBuffer == null && !visible) {
      if (RenderBackend.isValid() || !initialized) {
        if (this.isActive()) {
          TesselatorHelper.applyInt(
              3553,
              0,
              6408,
              this.ticks,
              this.color,
              0,
              this.getInt2(),
              5121,
              NativeByteBufferHelper.getByteBuffer(this.ticks * this.color << 2));
          return;
        }

        TesselatorHelper.applyInt(
            3553,
            0,
            6406,
            this.ticks,
            this.color,
            0,
            this.getInt2(),
            5121,
            NativeByteBufferHelper.getByteBuffer(this.ticks * this.color));
        return;
      }

      GL44.glClearTexImage(this.length, 0, intValue, 5121, (ByteBuffer) null);
    }
  }

  private final int getInt3() {
    return this.delay == 9729 ? 1 : 0;
  }

  private void execute() {
    TesselatorHelper.applyInt(3314, 0);
    TesselatorHelper.applyInt(3316, 0);
    TesselatorHelper.applyInt(3315, 0);
  }

  private void setInt(int intValue) {
    if (!ClientState.dirty && intValue == this.ticks) {
      TesselatorHelper.applyInt(3314, 0);
    } else {
      TesselatorHelper.applyInt(3314, intValue);
    }

    TesselatorHelper.applyInt(3316, 0);
    TesselatorHelper.applyInt(3315, 0);
  }

  public final boolean isReady() {
    return (this.length != -1);
  }

  private boolean matchesAtlasDrawQuad(
      AtlasDrawQuad atlasDrawQuad, int intValue, int intValue2, int intValue3, int intValue4) {
    if (atlasDrawQuad instanceof AtlasQuadSupplier) {
      char glyph = atlasDrawQuad.glyph;
      char delimiter = atlasDrawQuad.delimiter;
      int sum = glyph + this.getInt(atlasDrawQuad.getInt());
      int sum2 = delimiter + this.findInt(atlasDrawQuad.readInt());
      if (sum <= intValue || intValue3 <= glyph) {
        return false;
      } else {
        return (sum2 > intValue2 && intValue4 > delimiter);
      }
    } else {
      return atlasDrawQuad.matchesInt(intValue, intValue2, intValue3, intValue4);
    }
  }

  private boolean matchesFastArrayList(
      FastArrayList fastArrayList9, int intValue, int intValue2, int intValue3, int intValue4) {
    for (int index2 = 0; index2 < fastArrayList9.getIndex(); index2++) {
      AtlasImageData atlasImageData;
      if ((atlasImageData = (AtlasImageData) fastArrayList9.getObject(index2)).isEnabled()) {
        int sum = intValue + intValue3;
        int sum2 = intValue2 + intValue4;
        int intValue5 = atlasImageData.getInt();
        int intValue6 = atlasImageData.readInt();
        if (atlasImageData.atlasDrawQuad instanceof AtlasQuadSupplier) {
          intValue5 = this.getInt(intValue5);
          intValue6 = this.findInt(intValue6);
        }

        int glyph = atlasImageData.getGlyph();
        int symbol = atlasImageData.getSymbol();
        if ((glyph + intValue5 > intValue
                    && sum > glyph
                    && symbol + intValue6 > intValue2
                    && sum2 > symbol
                ? 1
                : 0)
            != 0) {
          return true;
        }
      }
    }

    return false;
  }

  private boolean matchesInt(int intValue, int intValue2, int intValue3, int intValue4) {
    synchronized (this.fastArrayList) {
      for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
        if (((AtlasDrawQuad) this.fastArrayList.getObject(index2))
            .matchesInt(intValue, intValue2, intValue + intValue3, intValue2 + intValue4)) {
          return true;
        }
      }

      return false;
    }
  }

  private boolean matchesInt(
      int intValue, int intValue2, int intValue3, int intValue4, AtlasDrawQuad atlasDrawQuad) {
    synchronized (this.fastArrayList) {
      for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
        AtlasDrawQuad atlasDrawQuad2;
        if ((atlasDrawQuad2 = (AtlasDrawQuad) this.fastArrayList.getObject(index2)) != atlasDrawQuad
            && atlasDrawQuad2.matchesInt(
                intValue, intValue2, intValue + intValue3, intValue2 + intValue4)) {
          return true;
        }
      }

      return false;
    }
  }

  private boolean supportsInt(int intValue, int intValue2, int intValue3, int intValue4) {
    synchronized (this.fastArrayList) {
      for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
        AtlasDrawQuad atlasDrawQuad = (AtlasDrawQuad) this.fastArrayList.getObject(index2);
        if (this.matchesAtlasDrawQuad(
            atlasDrawQuad, intValue, intValue2, intValue + intValue3, intValue2 + intValue4)) {
          return true;
        }
      }

      for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
        if (((AtlasDrawQuad) this.fastArrayList2.getObject(index3))
            .matchesInt(intValue, intValue2, intValue + intValue3, intValue2 + intValue4)) {
          return true;
        }
      }

      return false;
    }
  }

  private boolean supportsInt(
      int intValue, int intValue2, int intValue3, int intValue4, AtlasDrawQuad atlasDrawQuad) {
    synchronized (this.fastArrayList) {
      for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
        AtlasDrawQuad atlasDrawQuad2;
        if ((atlasDrawQuad2 = (AtlasDrawQuad) this.fastArrayList.getObject(index2)) != atlasDrawQuad
            && this.matchesAtlasDrawQuad(
                atlasDrawQuad2, intValue, intValue2, intValue + intValue3, intValue2 + intValue4)) {
          return true;
        }
      }

      for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
        AtlasDrawQuad atlasDrawQuad3;
        if ((atlasDrawQuad3 = (AtlasDrawQuad) this.fastArrayList2.getObject(index3))
                != atlasDrawQuad
            && atlasDrawQuad3.matchesInt(
                intValue, intValue2, intValue + intValue3, intValue2 + intValue4)) {
          return true;
        }
      }

      return false;
    }
  }

  private int createInt(int intValue, int intValue2, int intValue3, int intValue4) {
    int count2 = 0;
    FastArrayList fastArrayList9 = new FastArrayList();
    FastArrayList fastArrayList10 = new FastArrayList();
    FastArrayList fastArrayList11 = new FastArrayList();
    synchronized (this.fastArrayList) {
      for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
        AtlasDrawQuad atlasDrawQuad;
        if ((atlasDrawQuad = (AtlasDrawQuad) this.fastArrayList.getObject(index2))
            .matchesInt(intValue, intValue2, intValue + intValue3, intValue2 + intValue4)) {
          count2++;
          fastArrayList9.matchesObject(atlasDrawQuad);
          fastArrayList11.matchesObject(atlasDrawQuad);
        }
      }

      for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
        AtlasDrawQuad atlasDrawQuad2;
        if ((atlasDrawQuad2 = (AtlasDrawQuad) this.fastArrayList2.getObject(index3))
            .matchesInt(intValue, intValue2, intValue + intValue3, intValue2 + intValue4)) {
          count2++;
          fastArrayList9.matchesObject(atlasDrawQuad2);
          fastArrayList10.matchesObject(atlasDrawQuad2);
        }
      }
    }

    if (fastArrayList9.getIndex() > 1) {
      for (int index4 = 0; index4 < fastArrayList9.getIndex(); index4++) {
        if (fastArrayList9.getObject(index4) instanceof FontGlyphQuadCache) {
          FontGlyphQuadCache fontGlyphQuadCache =
              (FontGlyphQuadCache) fastArrayList9.getObject(index4);
          setObjectArray(
              StringTable.STR_OVERLAP,
              Integer.valueOf(((AtlasDrawQuad) fastArrayList9.getObject(index4)).glyph),
              ' ',
              Integer.valueOf(((AtlasDrawQuad) fastArrayList9.getObject(index4)).delimiter),
              ' ',
              Integer.valueOf(((AtlasDrawQuad) fastArrayList9.getObject(index4)).symbol),
              ' ',
              Integer.valueOf(((AtlasDrawQuad) fastArrayList9.getObject(index4)).prefix),
              ' ',
              fontGlyphQuadCache.glyph3,
              StringTable.STR_REMOVED,
              fastArrayList11.supportsObject(fontGlyphQuadCache));
        } else {
          setObjectArray(
              StringTable.STR_OVERLAP,
              Integer.valueOf(((AtlasDrawQuad) fastArrayList9.getObject(index4)).glyph),
              ' ',
              Integer.valueOf(((AtlasDrawQuad) fastArrayList9.getObject(index4)).delimiter),
              ' ',
              Integer.valueOf(((AtlasDrawQuad) fastArrayList9.getObject(index4)).symbol),
              ' ',
              Integer.valueOf(((AtlasDrawQuad) fastArrayList9.getObject(index4)).prefix),
              ' ',
              StringTable.STR_REMOVED,
              fastArrayList11.supportsObject(fastArrayList9.getObject(index4)));
        }
      }
    }

    return count2;
  }

  private void setAtlasDrawQuad(AtlasDrawQuad atlasDrawQuad) {
    int intValue = this.getInt(atlasDrawQuad.getInt());
    int intValue2 = this.findInt(atlasDrawQuad.readInt());
    AtlasDrawQuad atlasDrawQuad2 = atlasDrawQuad;
    GlyphAtlas glyphAtlas = this;
    int intValue3 = this.getInt(atlasDrawQuad.getInt());
    int count2 = this.findInt(atlasDrawQuad.readInt());

    boolean reachedBottom = false;
    while (!glyphAtlas.supportsInt(
        atlasDrawQuad2.glyph, atlasDrawQuad2.delimiter, intValue3, count2 + 1, atlasDrawQuad2)) {
      if (atlasDrawQuad2.delimiter + count2 >= glyphAtlas.color) {
        reachedBottom = true;
        break;
      }
      count2++;
    }

    if (!reachedBottom) {
      while (!this.supportsInt(
              atlasDrawQuad.glyph,
              atlasDrawQuad.delimiter,
              this.getInt(intValue + 1),
              this.findInt(intValue2 + 1),
              atlasDrawQuad)
          && atlasDrawQuad.glyph + intValue < this.ticks
          && atlasDrawQuad.delimiter + intValue2 < this.color) {
        intValue = this.getInt(intValue + 1);
        intValue2 = this.findInt(intValue2 + 1);
      }

      while (!this.supportsInt(
              atlasDrawQuad.glyph,
              atlasDrawQuad.delimiter,
              intValue,
              this.findInt(intValue2 + 1),
              atlasDrawQuad)
          && atlasDrawQuad.glyph + intValue < this.ticks
          && atlasDrawQuad.delimiter + intValue2 < this.color
          && intValue2 <= intValue << 1) {
        intValue2 = this.findInt(intValue2 + 1);
      }

      while (!this.supportsInt(
              atlasDrawQuad.glyph,
              atlasDrawQuad.delimiter,
              this.getInt(intValue + 1),
              intValue2,
              atlasDrawQuad)
          && atlasDrawQuad.glyph + intValue < this.ticks
          && atlasDrawQuad.delimiter + intValue2 < this.color
          && intValue <= intValue2 << 1) {
        intValue = this.getInt(intValue + 1);
      }

      atlasDrawQuad.applyInt(atlasDrawQuad.glyph, atlasDrawQuad.glyph + intValue);
      atlasDrawQuad.updateInt(atlasDrawQuad.delimiter, atlasDrawQuad.delimiter + intValue2);
    }
  }

  private boolean matchesAtlasDrawQuad(
      AtlasDrawQuad atlasDrawQuad,
      boolean flag,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    int intValue5 = this.getInt(atlasDrawQuad.getInt());
    int intValue6 = this.findInt(atlasDrawQuad.readInt());
    if (intValue5 >= intValue && intValue6 >= intValue2) {
      if (atlasDrawQuad.glyph + intValue5 > this.ticks) {
        return false;
      } else if (atlasDrawQuad.delimiter + intValue6 > this.color) {
        return false;
      } else if (atlasDrawQuad.delimiter + intValue6 >= this.count) {
        return false;
      } else if (!flag || atlasDrawQuad.glyph % 4 == 0 && atlasDrawQuad.delimiter % 4 == 0) {
        if (this.supportsInt(
            atlasDrawQuad.glyph, atlasDrawQuad.delimiter, intValue5, intValue6, atlasDrawQuad)) {
          return false;
        } else if (!this.supportsInt(
                atlasDrawQuad.glyph,
                atlasDrawQuad.delimiter,
                intValue5 + this.getInt3(),
                intValue6 + this.getInt3(),
                atlasDrawQuad)
            || intValue5 > intValue && intValue6 > intValue2) {
          return !(this.matchesInt(
              atlasDrawQuad.glyph - 1,
              atlasDrawQuad.delimiter - 1,
              intValue3 + (this.getInt3() << 1),
              intValue4 + (this.getInt3() << 1),
              atlasDrawQuad));
        } else {
          return false;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private AtlasDrawQuad createAtlasDrawQuad(
      int intValue, int intValue2, int intValue3, int intValue4) {
    int intValue5 = this.isActive() && visible && this.capacity == AtlasUploadMode.INDEX ? 1 : 0;
    synchronized (this.fastArrayList) {
      int intValue6 = -1;
      int maxValue = Integer.MAX_VALUE;

      for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
        AtlasDrawQuad atlasDrawQuad = (AtlasDrawQuad) this.fastArrayList2.getObject(index2);
        int intValue7;
        if (this.matchesAtlasDrawQuad(
                atlasDrawQuad, (intValue5 != 0), intValue, intValue2, intValue3, intValue4)
            && (intValue7 = atlasDrawQuad.buildInt()) < maxValue) {
          maxValue = intValue7;
          intValue6 = index2;
        }
      }

      if (intValue6 >= 0) {
        return (AtlasDrawQuad) this.fastArrayList2.getObject(intValue6);
      }

      intValue6 = -1;
      maxValue = Integer.MAX_VALUE;

      for (int index3 = 0; index3 < this.fastArrayList.getIndex(); index3++) {
        AtlasDrawQuad atlasDrawQuad2;
        int intValue8;
        if ((atlasDrawQuad2 = (AtlasDrawQuad) this.fastArrayList.getObject(index3)).isActive()
            && this.matchesAtlasDrawQuad(
                atlasDrawQuad2, (intValue5 != 0), intValue, intValue2, intValue3, intValue4)
            && (intValue8 = atlasDrawQuad2.buildInt()) < maxValue) {
          maxValue = intValue8;
          intValue6 = index3;
        }
      }

      if (intValue6 >= 0) {
        AtlasDrawQuad atlasDrawQuad3 = (AtlasDrawQuad) this.fastArrayList.findObject(intValue6);
        this.fastArrayList2.matchesObject(atlasDrawQuad3);
        this.setAtlasDrawQuad(atlasDrawQuad3);
        return atlasDrawQuad3;
      }
    }

    return null;
  }

  private int getInt(int intValue) {
    if (this.capacity == AtlasUploadMode.COUNT) {
      return intValue;
    } else if (this.isValid()) {
      return intValue + 3 & -4;
    } else {
      return this.isActive() && visible ? intValue + 3 & -4 : intValue;
    }
  }

  private int findInt(int intValue) {
    if (this.capacity == AtlasUploadMode.COUNT) {
      return intValue;
    } else {
      return this.isActive() && visible ? intValue + 3 & -4 : intValue;
    }
  }

  private void sleep() {
    if (Thread.currentThread() != thread) {
      for (int index2 = 0; index2 < 10; index2++) {
        int index3;
        synchronized (this.fastArrayList) {
          index3 = this.fastArrayList4.getIndex();
        }

        if (index3 == 0) {
          return;
        }

        try {
          Thread.sleep(50L);
        } catch (Throwable exception) {
        }
      }
    }
  }

  private void clearState() {
    Thread thread2 = thread;
    if (thread != null) {
      int x2 = Thread.currentThread() == thread2 ? 1 : 2;
      int x3 = this.x;
      if (this.x == 0) {
        this.x = x2;
      } else {
        if (x3 != x2 && !this.ready) {
          this.ready = true;
          ClientLog.setProtectedCharSeque(StringTable.STR_TEXTUREATLAS_ADD_REPLACE_CALLED_FR);
          ClientLog.resetState();
        }
      }
    }
  }

  private AtlasDrawQuad createAtlasDrawQuad(
      Object bytes,
      int intValue,
      int count2,
      int intValue2,
      int intValue3,
      int intValue4,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter,
      AtlasTextureUploadTask atlasTextureUploadTask) {
    this.clearState();
    byte[] bytes2 = null;
    int[] integers = null;
    IntBuffer buffer = null;
    if (bytes instanceof byte[]) {
      bytes2 = (byte[]) bytes;
    } else if (bytes instanceof int[]) {
      integers = (int[]) bytes;
    } else if (bytes instanceof IntBuffer) {
      buffer = (IntBuffer) bytes;
    }

    int difference = intValue2 - intValue;
    int difference2 = intValue3 - count2;
    Object atlasDrawQuad =
        atlasDrawQuadAdapter != null
            ? atlasDrawQuadAdapter
            : (atlasTextureUploadTask != null
                ? (AtlasDrawQuad) atlasTextureUploadTask.get()
                : new AtlasDrawQuad());
    int capacity2 = this.getInt(difference);
    int offset2 = this.findInt(difference2);
    int intValue5 = visible && this.isActive() ? 1 : 0;
    int intValue6 = this.getInt3();
    AtlasDrawQuad atlasDrawQuad2 = null;
    Object atlasPixelBuffer;
    synchronized (this.protectedAppendable2) {
      this.tick();
      int length2;
      int size2;
      if (atlasDrawQuadAdapter != null) {
        size2 = atlasDrawQuadAdapter.glyph;
        length2 = atlasDrawQuadAdapter.delimiter;
        synchronized (this.fastArrayList) {
          if (this.fastArrayList.getInt(atlasDrawQuadAdapter) < 0) {
            ClientLog.setProtectedCharSeque(StringTable.STR_TEXTUREATLAS_NOT_FOUND_REPLACED);
            ClientLog.resetState();
            return null;
          }

          this.fastArrayList4.matchesObject(atlasDrawQuadAdapter);
        }
      } else {
        if ((atlasDrawQuad2 = this.createAtlasDrawQuad(capacity2, offset2, difference, difference2))
            == null) {

          for (int allocationAttempt = 0; ; allocationAttempt++) {
            if ((size2 = intValue5 != 0 ? this.index + 3 & -4 : this.index) + capacity2
                > this.ticks) {
              this.index = 0;
              this.count = this.size + intValue6;
              if (intValue5 != 0) {
                this.count = this.count + 3 & -4;
              }

              size2 = 0;
            }

            if (size2 + capacity2 <= this.ticks && this.count + offset2 <= this.color) {
              length2 = this.count;
              size2 = this.index;
              this.supportsInt(
                  size2 - intValue6,
                  length2 - intValue6,
                  capacity2 + (intValue6 << 1),
                  offset2 + (intValue6 << 1));

              while (length2 > 0
                  && !this.supportsInt(
                      size2 - intValue6,
                      length2 - 1 - intValue6,
                      capacity2 + (intValue6 << 1),
                      offset2 + (intValue6 << 1))) {
                length2 += -1;
              }

              if (intValue5 != 0) {
                size2 = size2 + 3 & -4;
                length2 = length2 + 3 & -4;
              }

              if (capacity2 > difference) {
                this.index += capacity2;
              } else {
                this.index += capacity2 + intValue6;
              }

              if (intValue5 != 0) {
                this.index = this.index + 3 & -4;
              }

              if (this.matchesInt(size2 - 1, length2 - 1, difference + 2, difference2 + 2)) {
                setObjectArray(
                    StringTable.STR_OVERLAP_PUTED,
                    size2,
                    ' ',
                    length2,
                    ' ',
                    difference,
                    ' ',
                    difference2,
                    ' ',
                    StringTable.STR_R,
                    ' ',
                    atlasDrawQuad2);
              }
              break;
            }

            if (allocationAttempt >= 4) {
              ClientLog.setProtectedCharSeque(StringTable.STR_TEXTUREATLAS_ENTRY_DOES_NOT_FIT_MA);
              return null;
            }

            this.sleep();
            byte byteValue = 2;
            if (allocationAttempt == 0 && capacity2 <= this.ticks) {
              float floatValue = this.createFloat(this.fromInt(1), this.parseInt(1), offset2);
              setObjectArray(
                  StringTable.STR_NEED_EXPAND_TEXTURE,
                  floatValue,
                  ' ',
                  this.fastArrayList.getIndex(),
                  StringTable.STR_UPD,
                  this.fastArrayList4.getIndex());
              if (floatValue < 0.75F) {
                byteValue = 1;
                setObjectArray(StringTable.STR_NOT_EXPAND);
              }
            }

            if (byteValue > 1
                && (this.fromInt(byteValue) > 16384 || this.parseInt(byteValue) > 16384)) {
              ClientLog.setProtectedCharSeque(StringTable.STR_TEXTUREATLAS_ENTRY_DOES_NOT_FIT_MA);
              return null;
            }

            this.applyInt(byteValue);
          }
        } else {
          size2 = atlasDrawQuad2.glyph;
          length2 = atlasDrawQuad2.delimiter;
          capacity2 = this.getInt(atlasDrawQuad2.getInt());
          offset2 = this.findInt(atlasDrawQuad2.readInt());
          if (this.matchesInt(size2 - 1, length2 - 1, difference + 2, difference2 + 2)) {
            setObjectArray(
                StringTable.STR_OVERLAP_REMOVED,
                size2,
                ' ',
                length2,
                ' ',
                difference,
                ' ',
                difference2,
                ' ',
                StringTable.STR_R,
                ' ',
                atlasDrawQuad2);
          }
        }

        if (length2 + offset2 > this.size) {
          this.size = length2 + offset2;
        }

        ((AtlasDrawQuad) atlasDrawQuad).applyInt(size2, size2 + difference);
        ((AtlasDrawQuad) atlasDrawQuad).updateInt(length2, length2 + difference2);
        synchronized (this.fastArrayList) {
          if (atlasDrawQuad2 != null) {
            this.fastArrayList2.supportsAtlasDrawQuad(atlasDrawQuad2);
            atlasDrawQuad2.update();
            atlasDrawQuad2.execute();
          }

          this.fastArrayList.matchesObject(atlasDrawQuad);
          this.fastArrayList4.matchesObject(atlasDrawQuad);
        }
      }

      synchronized (this.protectedAppendable) {
        atlasPixelBuffer =
            this.isValid()
                ? this.acquireBytePixelBuffer(capacity2, offset2)
                : this.acquireIntPixelBuffer(capacity2, offset2);

        ((AtlasPixelBuffer) atlasPixelBuffer).refresh();
        if (atlasDrawQuad2 != null) {
          ((AtlasPixelBuffer) atlasPixelBuffer).setEnabled(true);
        }

        ((AtlasPixelBuffer) atlasPixelBuffer).size = size2;
        ((AtlasPixelBuffer) atlasPixelBuffer).length = length2;
        ((AtlasPixelBuffer) atlasPixelBuffer).capacity = capacity2;
        ((AtlasPixelBuffer) atlasPixelBuffer).offset = offset2;
      }
    }

    if (this.isValid()) {
      ByteBuffer intBuffer3 = (ByteBuffer) ((AtlasPixelBuffer) atlasPixelBuffer).getIntBuffer();
      if (bytes2 != null) {
        for (int index2 = 0; count2 < intValue3; index2++) {
          int product = count2 * intValue4;
          int product2 = index2 * capacity2;
          ((Buffer) intBuffer3).position(product2);
          intBuffer3.put(bytes2, product + intValue, intValue2 - intValue);
          count2++;
        }

        ((Buffer) intBuffer3).position(0);
      } else if (integers != null) {
        for (int index3 = 0; count2 < intValue3; index3++) {
          int product3 = count2 * intValue4;
          int product4 = index3 * capacity2;
          int count4 = intValue;

          for (int index4 = 0; count4 < intValue2; index4++) {
            byte byteValue2 = (byte) (integers[product3 + count4] >>> 24);
            intBuffer3.put(product4 + index4, byteValue2);
            count4++;
          }

          count2++;
        }
      } else if (buffer != null) {
        for (int index5 = 0; count2 < intValue3; index5++) {
          int product5 = count2 * intValue4;
          int product6 = index5 * capacity2;
          int count5 = intValue;

          for (int index6 = 0; count5 < intValue2; index6++) {
            byte byteValue3 = (byte) (buffer.get(product5 + count5) >>> 24);
            intBuffer3.put(product6 + index6, byteValue3);
            count5++;
          }

          count2++;
        }
      }
    } else {
      IntBuffer intBuffer4 = (IntBuffer) ((AtlasPixelBuffer) atlasPixelBuffer).getIntBuffer();
      if (bytes2 != null) {
        for (int index7 = 0; count2 < intValue3; index7++) {
          int product7 = count2 * intValue4;
          int product8 = index7 * capacity2;
          int count6 = intValue;

          for (int index8 = 0; count6 < intValue2; index8++) {
            int intValue7;
            if ((intValue7 = bytes2[product7 + count6]) == 0) {
              intValue7 = 8355711;
            } else {
              intValue7 = intValue7 << 24 | 16777215;
            }

            intBuffer4.put(product8 + index8, intValue7);
            count6++;
          }

          count2++;
        }
      } else if (integers != null) {
        for (int index9 = 0; count2 < intValue3; index9++) {
          int product9 = count2 * intValue4;
          int product10 = index9 * capacity2;
          ((Buffer) intBuffer4).position(product10);
          intBuffer4.put(integers, product9 + intValue, intValue2 - intValue);
          count2++;
        }

        ((Buffer) intBuffer4).position(0);
      } else if (buffer != null) {
        for (int index10 = 0; count2 < intValue3; index10++) {
          int product11 = count2 * intValue4;
          int product12 = index10 * capacity2;
          int count7 = intValue;

          for (int index11 = 0; count7 < intValue2; index11++) {
            int intValue8 = buffer.get(product11 + count7);
            intBuffer4.put(product12 + index11, intValue8);
            count7++;
          }

          count2++;
        }

        ((Buffer) intBuffer4).position(0);
      }
    }

    ((AtlasPixelBuffer) atlasPixelBuffer).update();
    this.setBoolean(true);
    return (AtlasDrawQuad) atlasDrawQuad;
  }

  private ByteAtlasPixelBuffer acquireBytePixelBuffer(int width, int height) {
    if (this.byteAtlasPixelBuffer == null) {
      this.byteAtlasPixelBuffer = new ByteAtlasPixelBuffer(128, 128);
      this.fastArrayList5.matchesObject(this.byteAtlasPixelBuffer);
    }
    for (int index = 0; index < this.fastArrayList5.getIndex(); index++) {
      ByteAtlasPixelBuffer buffer = (ByteAtlasPixelBuffer) this.fastArrayList5.getObject(index);
      if (buffer.matchesInt(width, height)) {
        buffer.execute();
        buffer.address = DoomsDay.getLong();
        return buffer;
      }
    }
    ByteAtlasPixelBuffer buffer = new ByteAtlasPixelBuffer(width, height);
    this.fastArrayList5.matchesObject(buffer);
    buffer.address = DoomsDay.getLong();
    return buffer;
  }

  private IntAtlasPixelBuffer acquireIntPixelBuffer(int width, int height) {
    if (this.intAtlasPixelBuffer == null) {
      this.intAtlasPixelBuffer = new IntAtlasPixelBuffer(128, 128);
      this.fastArrayList6.matchesObject(this.intAtlasPixelBuffer);
    }
    for (int index = 0; index < this.fastArrayList6.getIndex(); index++) {
      IntAtlasPixelBuffer buffer = (IntAtlasPixelBuffer) this.fastArrayList6.getObject(index);
      if (buffer.matchesInt(width, height)) {
        buffer.execute();
        buffer.address = DoomsDay.getLong();
        return buffer;
      }
    }
    IntAtlasPixelBuffer buffer = new IntAtlasPixelBuffer(width, height);
    this.fastArrayList6.matchesObject(buffer);
    buffer.address = DoomsDay.getLong();
    return buffer;
  }

  private AtlasDrawQuad computeAtlasDrawQuad(
      Object intBuffer3,
      int intValue,
      int count2,
      int intValue2,
      int intValue3,
      int intValue4,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter,
      AtlasTextureUploadTask atlasTextureUploadTask) {
    this.clearState();
    byte[] bytes = null;
    int[] integers = null;
    IntBuffer buffer = null;
    if (intBuffer3 instanceof byte[]) {
      bytes = (byte[]) intBuffer3;
    } else if (intBuffer3 instanceof int[]) {
      integers = (int[]) intBuffer3;
    } else {
      buffer = (IntBuffer) intBuffer3;
    }

    int intValue5 = this.getInt3();
    int ticks2 = intValue2 - intValue;
    int difference = intValue3 - count2;
    Object atlasDrawQuad =
        atlasDrawQuadAdapter != null
            ? atlasDrawQuadAdapter
            : (atlasTextureUploadTask != null
                ? (AtlasDrawQuad) atlasTextureUploadTask.get()
                : new AtlasDrawQuad());
    AtlasDrawQuad atlasDrawQuad2 = null;
    int index2;
    ByteBuffer byteBuffer3;
    int total;
    synchronized (this.protectedAppendable2) {
      this.tick();
      if (atlasDrawQuadAdapter == null) {
        if ((atlasDrawQuad2 = this.createAtlasDrawQuad(ticks2, difference, ticks2, difference))
            == null) {

          for (int allocationAttempt = 0; ; allocationAttempt++) {
            if (this.index + ticks2 > this.ticks) {
              this.index = 0;
              this.count = this.size + intValue5;
            }

            if (this.index + ticks2 <= this.ticks && this.count + difference <= this.color) {
              total = this.count;
              index2 = this.index;

              while (total > 0
                  && !this.supportsInt(
                      index2 - intValue5,
                      total - 1 - intValue5,
                      ticks2 + (intValue5 << 1),
                      difference + (intValue5 << 1))) {
                total += -1;
              }

              if (total + difference > this.size) {
                this.size = total + difference;
              }

              ((AtlasDrawQuad) atlasDrawQuad).applyInt(index2, index2 + ticks2);
              ((AtlasDrawQuad) atlasDrawQuad).updateInt(total, total + difference);
              this.index += ticks2 + intValue5;
              break;
            }

            if (allocationAttempt >= 4) {
              ClientLog.setProtectedCharSeque(StringTable.STR_TEXTUREATLAS_ENTRY_DOES_NOT_FIT_MA);
              return null;
            }

            this.sleep();
            byte byteValue = 2;
            if (allocationAttempt == 0
                && ticks2 <= this.ticks
                && this.createFloat(this.fromInt(1), this.parseInt(1), difference) < 0.75F) {
              byteValue = 1;
            }

            if (byteValue > 1
                && (this.fromInt(byteValue) > 16384 || this.parseInt(byteValue) > 16384)) {
              ClientLog.setProtectedCharSeque(StringTable.STR_TEXTUREATLAS_ENTRY_DOES_NOT_FIT_MA);
              return null;
            }

            this.applyInt(byteValue);
          }
        } else {
          index2 = atlasDrawQuad2.glyph;
          total = atlasDrawQuad2.delimiter;
          ((AtlasDrawQuad) atlasDrawQuad).applyInt(index2, index2 + ticks2);
          ((AtlasDrawQuad) atlasDrawQuad).updateInt(total, total + difference);
        }

        synchronized (this.fastArrayList) {
          if (atlasDrawQuad2 != null) {
            this.fastArrayList2.supportsAtlasDrawQuad(atlasDrawQuad2);
            atlasDrawQuad2.update();
            atlasDrawQuad2.execute();
          }

          this.fastArrayList.matchesObject(atlasDrawQuad);
          this.fastArrayList4.matchesObject(atlasDrawQuad);
        }
      } else {
        index2 = atlasDrawQuadAdapter.glyph;
        total = atlasDrawQuadAdapter.delimiter;
        synchronized (this.fastArrayList) {
          if (this.fastArrayList.getInt(atlasDrawQuadAdapter) < 0) {
            ClientLog.setProtectedCharSeque(StringTable.STR_TEXTUREATLAS_NOT_FOUND_ENTRY_FOR_R);
            ClientLog.resetState();
            return null;
          }
          this.fastArrayList4.matchesObject(atlasDrawQuadAdapter);
        }
      }

      intBuffer3 = this.intBuffer;
      byteBuffer3 = this.byteBuffer;
      this.reentrantReadWriteLock.readLock().lock();
    }

    try {
      if (this.isValid()) {
        if (atlasDrawQuad2 != null
            && !atlasDrawQuad2.matchesAtlasDrawQuad((AtlasDrawQuad) atlasDrawQuad)) {
          ByteBuffer buffer2 = byteBuffer3;
          ticks2 = this.ticks;

          for (int index3 = atlasDrawQuad2.delimiter; index3 < atlasDrawQuad2.prefix; index3++) {
            int product = index3 * ticks2;

            for (int index4 = atlasDrawQuad2.glyph; index4 < atlasDrawQuad2.symbol; index4++) {
              buffer2.put(product + index4, (byte) 0);
            }
          }
        }

        ByteBuffer buffer3 = byteBuffer3;
        int ticks3 = this.ticks;
        if (bytes == null) {
          if (integers != null) {
            while (count2 < intValue3) {
              ticks2 = count2 * intValue4;
              difference = total * ticks3;
              int count4 = intValue;

              for (int index5 = index2; count4 < intValue2; index5++) {
                byte byteValue2 = (byte) (integers[ticks2 + count4] >>> 24);
                buffer3.put(difference + index5, byteValue2);
                count4++;
              }

              count2++;
              total++;
            }
          } else if (buffer != null) {
            while (count2 < intValue3) {
              ticks2 = count2 * intValue4;
              difference = total * ticks3;
              int count5 = intValue;

              for (int index6 = index2; count5 < intValue2; index6++) {
                byte byteValue3 = (byte) (buffer.get(ticks2 + count5) >>> 24);
                buffer3.put(difference + index6, byteValue3);
                count5++;
              }

              count2++;
              total++;
            }
          }
        } else {
          while (count2 < intValue3) {
            ticks2 = count2 * intValue4;
            difference = total * ticks3;
            int count6 = intValue;

            for (int index7 = index2; count6 < intValue2; index7++) {
              byte byteValue4 = bytes[ticks2 + count6];
              buffer3.put(difference + index7, byteValue4);
              count6++;
            }

            count2++;
            total++;
          }
        }
      } else {
        if (atlasDrawQuad2 != null
            && !atlasDrawQuad2.matchesAtlasDrawQuad((AtlasDrawQuad) atlasDrawQuad)) {
          IntBuffer buffer4 = (IntBuffer) intBuffer3;
          ticks2 = this.ticks;

          for (int index8 = atlasDrawQuad2.delimiter; index8 < atlasDrawQuad2.prefix; index8++) {
            int product2 = index8 * ticks2;

            for (int index9 = atlasDrawQuad2.glyph; index9 < atlasDrawQuad2.symbol; index9++) {
              buffer4.put(product2 + index9, 0);
            }
          }
        }

        IntBuffer buffer5 = (IntBuffer) intBuffer3;
        int ticks4 = this.ticks;
        if (bytes == null) {
          if (integers != null) {
            while (count2 < intValue3) {
              ticks2 = count2 * intValue4;
              difference = total * ticks4;
              int count7 = intValue;

              for (int index10 = index2; count7 < intValue2; index10++) {
                int intValue6 = integers[ticks2 + count7];
                buffer5.put(difference + index10, intValue6);
                count7++;
              }

              count2++;
              total++;
            }
          } else if (buffer != null) {
            while (count2 < intValue3) {
              ticks2 = count2 * intValue4;
              difference = total * ticks4;
              int count8 = intValue;

              for (int index11 = index2; count8 < intValue2; index11++) {
                int intValue7 = buffer.get(ticks2 + count8);
                buffer5.put(difference + index11, intValue7);
                count8++;
              }

              count2++;
              total++;
            }
          }
        } else {
          while (count2 < intValue3) {
            difference = count2 * intValue4;
            int product3 = total * ticks4;
            int count9 = intValue;

            for (int index12 = index2; count9 < intValue2; index12++) {
              int intValue8;
              if ((intValue8 = bytes[difference + count9]) == 0) {
                intValue8 = 8355711;
              } else {
                intValue8 = intValue8 << 24 | 16777215;
              }

              buffer5.put(product3 + index12, intValue8);
              count9++;
            }

            count2++;
            total++;
          }
        }
      }
    } finally {
      this.reentrantReadWriteLock.readLock().unlock();
    }

    this.setBoolean(true);
    return (AtlasDrawQuad) atlasDrawQuad;
  }

  public final AtlasDrawQuad createAtlasDrawQuad(
      int[] integers,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    return this.capacity == AtlasUploadMode.INDEX
        ? this.createAtlasDrawQuad(
            integers,
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            atlasDrawQuadAdapter,
            null)
        : this.computeAtlasDrawQuad(
            integers,
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            atlasDrawQuadAdapter,
            null);
  }

  public final AtlasDrawQuad createAtlasDrawQuad(
      byte[] bytes,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      AtlasTextureUploadTask atlasTextureUploadTask) {
    return this.capacity == AtlasUploadMode.INDEX
        ? this.createAtlasDrawQuad(
            bytes,
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            null,
            atlasTextureUploadTask)
        : this.computeAtlasDrawQuad(
            bytes,
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            null,
            atlasTextureUploadTask);
  }

  public final AtlasDrawQuad createAtlasDrawQuad(
      int[] integers,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      AtlasTextureUploadTask atlasTextureUploadTask) {
    return this.capacity == AtlasUploadMode.INDEX
        ? this.createAtlasDrawQuad(
            integers,
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            null,
            atlasTextureUploadTask)
        : this.computeAtlasDrawQuad(
            integers,
            intValue,
            intValue2,
            intValue3,
            intValue4,
            intValue5,
            null,
            atlasTextureUploadTask);
  }

  public final boolean matchesAtlasDrawQuad(AtlasDrawQuad atlasDrawQuad) {
    synchronized (this.fastArrayList) {
      boolean flag;
      if (flag = this.fastArrayList.supportsAtlasDrawQuad(atlasDrawQuad)) {
        this.fastArrayList2.matchesObject(atlasDrawQuad);
        this.fastArrayList3.matchesObject(atlasDrawQuad);
      }

      return flag;
    }
  }

  private void tick() {
    synchronized (this.fastArrayList) {
      int count2 = 0;

      for (int index2 = this.fastArrayList3.getIndex(); count2 < index2; count2++) {
        AtlasDrawQuad atlasDrawQuad = (AtlasDrawQuad) this.fastArrayList3.getObject(count2);
        if (this.fastArrayList2.matchesAtlasDrawQuad(atlasDrawQuad)) {
          this.setAtlasDrawQuad(atlasDrawQuad);
        }
      }

      this.fastArrayList3.update();
    }
  }

  private float createFloat(int intValue, int intValue2, int intValue3) {
    int intValue4 = this.getInt3();
    FastArrayList fastArrayList9 = this.getFastArrayList();
    this.setFastArrayList(fastArrayList9);
    int total = 1;
    int floatValue = 0;
    int intValue5 = 0;
    int intValue6 = this.isActive() && visible && this.capacity == AtlasUploadMode.INDEX ? 1 : 0;

    for (int index2 = 0; index2 < fastArrayList9.getIndex(); index2++) {
      AtlasImageData atlasImageData;
      int intValue7 = (atlasImageData = (AtlasImageData) fastArrayList9.getObject(index2)).getInt();
      int intValue8 = atlasImageData.readInt();
      int intValue9 = intValue7;
      int intValue10 = intValue8;
      if (atlasImageData.atlasDrawQuad instanceof AtlasQuadSupplier) {
        if (intValue6 != 0) {
          total = total + 3 & -4;
        }

        intValue9 = this.getInt(intValue7);
        intValue10 = this.findInt(intValue8);
      }

      if (total + intValue9 > intValue) {
        total = 0;
        floatValue = intValue5 + intValue4;
        if (intValue6 != 0 && atlasImageData.atlasDrawQuad instanceof AtlasQuadSupplier) {
          floatValue = floatValue + 3 & -4;
        }
      }

      int total2 = floatValue;
      int intValue11 = total;

      while (total2 > 0
          && !this.matchesFastArrayList(
              fastArrayList9,
              intValue11 - intValue4,
              total2 - 1 - intValue4,
              intValue9 + 1 + intValue4,
              intValue10 + (intValue4 << 1))) {
        total2 += -1;
      }

      if (intValue6 != 0 && atlasImageData.atlasDrawQuad instanceof AtlasQuadSupplier) {
        intValue11 = intValue11 + 3 & -4;
        total2 = total2 + 3 & -4;
      }

      if (total2 + intValue10 > intValue5) {
        intValue5 = total2 + intValue10;
      }

      if (total2 + intValue10 > intValue2) {
        return 1.0F;
      }

      atlasImageData.applyInt(intValue11, intValue11 + intValue7);
      atlasImageData.updateInt(total2, total2 + intValue8);
      atlasImageData.update();
      if (intValue9 > intValue7) {
        total += intValue9;
      } else {
        total += intValue9 + intValue4;
      }
    }

    return (floatValue = intValue5 + intValue4) + intValue3 + 1 > intValue2
        ? 1.0F
        : (float) floatValue / intValue2;
  }

  private boolean matchesByteBuffer(
      ByteBuffer buffer,
      ByteBuffer buffer2,
      int ticks2,
      FastArrayList fastArrayList9,
      int intValue,
      boolean flag) {
    if (this.isValid()) {
      boolean flag2 = flag;
      int intValue2 = intValue;
      int intValue3 = ticks2;
      FastArrayList fastArrayList10 = fastArrayList9;
      intValue = ticks2;
      ByteBuffer buffer3 = buffer2;
      ticks2 = this.ticks;
      buffer2 = buffer;
      GlyphAtlas glyphAtlas = this;
      this.setFastArrayList(fastArrayList9);
      int intValue4 = this.getInt3();
      this.index = 1;
      this.count = 0;
      this.size = 0;
      int intValue5 = this.isActive() && visible && this.capacity == AtlasUploadMode.INDEX ? 1 : 0;
      byte byteValue = 1;

      for (int index2 = 0; index2 < fastArrayList10.getIndex(); index2++) {
        AtlasImageData atlasImageData;
        int intValue6 =
            (atlasImageData = (AtlasImageData) fastArrayList10.getObject(index2)).getInt();
        int intValue7 = atlasImageData.readInt();
        int intValue8 = intValue6;
        int count2 = intValue7;
        if (atlasImageData.atlasDrawQuad instanceof AtlasQuadSupplier) {
          if (intValue5 != 0) {
            glyphAtlas.index = glyphAtlas.index + 3 & -4;
          }

          intValue8 = glyphAtlas.getInt(intValue6);
          count2 = glyphAtlas.findInt(intValue7);
        }

        if (glyphAtlas.index + intValue8 > intValue3) {
          glyphAtlas.index = 0;
          glyphAtlas.count = glyphAtlas.size + intValue4;
          if (intValue5 != 0 && atlasImageData.atlasDrawQuad instanceof AtlasQuadSupplier) {
            glyphAtlas.count = glyphAtlas.count + 3 & -4;
          }
        }

        int total = glyphAtlas.count;
        int index3 = glyphAtlas.index;

        while (total > 0
            && !glyphAtlas.matchesFastArrayList(
                fastArrayList10,
                index3 - intValue4,
                total - 1 - intValue4,
                intValue8 + 1 + intValue4,
                count2 + (intValue4 << 1))) {
          total += -1;
        }

        if (intValue5 != 0 && atlasImageData.atlasDrawQuad instanceof AtlasQuadSupplier) {
          index3 = index3 + 3 & -4;
          total = total + 3 & -4;
        }

        if (total + count2 > glyphAtlas.size) {
          glyphAtlas.size = total + count2;
        }

        if (total + count2 > intValue2) {
          if (flag2) {
            return false;
          }

          byteValue = 0;
          ClientLog.setProtectedCharSeque(StringTable.STR_TEXTURE_ATLAS_EXPAND_OUT_OF_BOUNDS);
        }

        int glyph = atlasImageData.getGlyph();
        int symbol = atlasImageData.getSymbol();
        int intValue9 = intValue;
        int intValue10 = ticks2;
        int count3 = total;
        int intValue11 = index3;
        ByteBuffer buffer4 = buffer3;
        ByteBuffer buffer5 = buffer2;
        int intValue12 = glyph;
        int sum = glyph + intValue6;
        int count4 = symbol + intValue7;

        for (int index4 = symbol; index4 < count4; count3++) {
          int product = index4 * intValue10;
          int product2 = count3 * intValue9;
          count2 = intValue12;

          for (int index5 = intValue11; count2 < sum; index5++) {
            byte byteValue2 = buffer5.get(product + count2);
            buffer4.put(product2 + index5, byteValue2);
            count2++;
          }

          index4++;
        }

        atlasImageData.applyInt(index3, index3 + intValue6);
        atlasImageData.updateInt(total, total + intValue7);
        atlasImageData.update();
        if (intValue8 > intValue6) {
          glyphAtlas.index += intValue8;
        } else {
          glyphAtlas.index += intValue8 + intValue4;
        }
      }

      if (intValue5 != 0) {
        glyphAtlas.index = glyphAtlas.index + 3 & -4;
      }

      return (byteValue != 0);
    } else {
      IntBuffer buffer6 = buffer.asIntBuffer();
      int glyph2 = this.ticks;
      IntBuffer buffer7 = buffer2.asIntBuffer();
      boolean flag3 = flag;
      int intValue13 = intValue;
      int intValue14 = ticks2;
      FastArrayList fastArrayList11 = fastArrayList9;
      intValue = ticks2;
      ticks2 = glyph2;
      GlyphAtlas glyphAtlas2 = this;
      this.setFastArrayList(fastArrayList9);
      int intValue15 = this.getInt3();
      this.index = 1;
      this.count = 0;
      this.size = 0;
      int intValue16 = this.isActive() && visible && this.capacity == AtlasUploadMode.INDEX ? 1 : 0;
      byte byteValue3 = 1;

      for (int index6 = 0; index6 < fastArrayList11.getIndex(); index6++) {
        AtlasImageData atlasImageData2;
        int intValue17 =
            (atlasImageData2 = (AtlasImageData) fastArrayList11.getObject(index6)).getInt();
        int intValue18 = atlasImageData2.readInt();
        int intValue19 = intValue17;
        int count5 = intValue18;
        if (atlasImageData2.atlasDrawQuad instanceof AtlasQuadSupplier) {
          if (intValue16 != 0) {
            glyphAtlas2.index = glyphAtlas2.index + 3 & -4;
          }

          intValue19 = glyphAtlas2.getInt(intValue17);
          count5 = glyphAtlas2.findInt(intValue18);
        }

        if (glyphAtlas2.index + intValue19 > intValue14) {
          glyphAtlas2.index = 0;
          glyphAtlas2.count = glyphAtlas2.size + intValue15;
          if (intValue16 != 0 && atlasImageData2.atlasDrawQuad instanceof AtlasQuadSupplier) {
            glyphAtlas2.count = glyphAtlas2.count + 3 & -4;
          }
        }

        int total2 = glyphAtlas2.count;
        int index7 = glyphAtlas2.index;

        while (total2 > 0
            && !glyphAtlas2.matchesFastArrayList(
                fastArrayList11,
                index7 - intValue15,
                total2 - 1 - intValue15,
                intValue19 + 1 + intValue15,
                count5 + (intValue15 << 1))) {
          total2 += -1;
        }

        if (intValue16 != 0 && atlasImageData2.atlasDrawQuad instanceof AtlasQuadSupplier) {
          total2 = total2 + 3 & -4;
          index7 = index7 + 3 & -4;
        }

        if (total2 + count5 > glyphAtlas2.size) {
          glyphAtlas2.size = total2 + count5;
        }

        if (total2 + count5 > intValue13) {
          if (flag3) {
            return false;
          }

          byteValue3 = 0;
          ClientLog.setProtectedCharSeque(StringTable.STR_TEXTURE_ATLAS_EXPAND_OUT_OF_BOUNDS);
        }

        glyph2 = atlasImageData2.getGlyph();
        int symbol2 = atlasImageData2.getSymbol();
        int intValue20 = intValue;
        int intValue21 = ticks2;
        int count6 = total2;
        int intValue22 = index7;
        int intValue23 = glyph2;
        IntBuffer buffer8 = buffer7;
        IntBuffer buffer9 = buffer6;
        int intValue24 = intValue23;
        int sum2 = intValue23 + intValue17;
        int count7 = symbol2 + intValue18;

        for (int index8 = symbol2; index8 < count7; count6++) {
          int product3 = index8 * intValue21;
          int product4 = count6 * intValue20;
          count5 = intValue24;

          for (int index9 = intValue22; count5 < sum2; index9++) {
            int intValue25 = buffer9.get(product3 + count5);
            buffer8.put(product4 + index9, intValue25);
            count5++;
          }

          index8++;
        }

        atlasImageData2.applyInt(index7, index7 + intValue17);
        atlasImageData2.updateInt(total2, total2 + intValue18);
        atlasImageData2.update();
        if (intValue19 > intValue17) {
          glyphAtlas2.index += intValue19;
        } else {
          glyphAtlas2.index += intValue19 + intValue15;
        }
      }

      if (intValue16 != 0) {
        glyphAtlas2.index = glyphAtlas2.index + 3 & -4;
      }

      return (byteValue3 != 0);
    }
  }

  private int fromInt(int intValue) {
    return this.ticks == this.color ? this.ticks : this.ticks * intValue;
  }

  private int parseInt(int intValue) {
    return this.ticks == this.color ? this.color * intValue : this.color;
  }

  private FastArrayList getFastArrayList() {
    synchronized (this.fastArrayList) {
      FastArrayList fastArrayList9 = new FastArrayList(this.fastArrayList.getIndex());

      for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
        AtlasDrawQuad atlasDrawQuad;
        char delimiter =
            (atlasDrawQuad = (AtlasDrawQuad) this.fastArrayList.getObject(index2)).delimiter;
        char prefix = atlasDrawQuad.prefix;
        char glyph = atlasDrawQuad.glyph;
        char symbol = atlasDrawQuad.symbol;
        int difference = symbol - glyph;
        int difference2 = prefix - delimiter;
        Object atlasImageData =
            difference < 128 && difference2 < 128
                ? new ByteAtlasImageData(atlasDrawQuad)
                : new IntAtlasImageData(atlasDrawQuad);
        Object atlasImageData2 = atlasImageData;
        ((AtlasImageData) atlasImageData).applyInt(glyph, symbol);
        ((AtlasImageData) atlasImageData2).updateInt(delimiter, prefix);
        fastArrayList9.matchesObject(atlasImageData2);
      }

      return fastArrayList9;
    }
  }

  private void applyInt(int intValue) {
    int intValue2;
    if ((intValue2 = this.capacity == AtlasUploadMode.COUNT ? 1 : 0) != 0) {
      this.reentrantReadWriteLock.writeLock().lock();
    }

    try {
      this.onInt(intValue);
    } finally {
      if (intValue2 != 0) {
        this.reentrantReadWriteLock.writeLock().unlock();
      }
    }
  }

  private void onInt(int intValue) {
    this.setBoolean(false);
    this.getFastArrayList();
    FastArrayList fastArrayList9;
    synchronized (this.fastArrayList) {
      for (int index2 = this.fastArrayList.getIndex() - 1; index2 >= 0; index2 += -1) {
        AtlasDrawQuad atlasDrawQuad;
        if ((atlasDrawQuad = (AtlasDrawQuad) this.fastArrayList.getObject(index2)).isActive()) {
          this.fastArrayList.findObject(index2);
          this.fastArrayList2.matchesObject(atlasDrawQuad);
        }
      }

      for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
        ((AtlasDrawQuad) this.fastArrayList2.getObject(index3)).update();
        ((AtlasDrawQuad) this.fastArrayList2.getObject(index3)).execute();
      }

      this.fastArrayList2.update();
      this.fastArrayList3.update();
      fastArrayList9 = this.getFastArrayList();
    }

    int color2 = this.parseInt(intValue);
    int ticks2 = this.fromInt(intValue);
    int intValue2 = this.isActive() ? 4 : 1;
    int intValue3;
    int intValue4;
    ByteBuffer byteBuffer3 =
        NativeByteBufferHelper.getByteBuffer(
            intValue4 = (intValue3 = this.color * this.ticks * intValue2) * intValue);
    int intValue5 = color2;
    ((Buffer) byteBuffer3).limit(byteBuffer3.capacity());
    this.onUpdate();
    ByteBuffer byteBuffer4;
    if (this.capacity == AtlasUploadMode.INDEX) {
      if (intValue > 1) {
        ((Buffer) byteBuffer3).position(intValue4 - intValue3);
        ByteBuffer buffer = byteBuffer3.slice().order(ByteOrder.nativeOrder());
        this.matchesByteBuffer(buffer);
        ((Buffer) byteBuffer3).position(0);
        byteBuffer4 = buffer;
        intValue5 = (intValue4 - intValue3) / (ticks2 * intValue2);
      } else {
        byteBuffer4 = NativeByteBufferHelper.getByteBuffer(intValue3);
        this.matchesByteBuffer(byteBuffer4);
      }
    } else {
      byteBuffer4 = this.byteBuffer;
    }

    if (intValue5 < color2) {
      if (!this.matchesByteBuffer(
          byteBuffer4, byteBuffer3, ticks2, fastArrayList9, intValue5, true)) {
        setObjectArray(StringTable.STR_EXPAND_FALLBACK, intValue5, ' ', color2);
        ByteBuffer byteBuffer5 = NativeByteBufferHelper.getByteBuffer(intValue3);
        ((Buffer) byteBuffer4).position(0);
        byteBuffer5.put(byteBuffer4);
        ((Buffer) byteBuffer5).flip();
        this.setByteBuffer(byteBuffer3);
        byteBuffer4 = byteBuffer5;
        fastArrayList9 = this.getFastArrayList();
        this.matchesByteBuffer(byteBuffer5, byteBuffer3, ticks2, fastArrayList9, color2, false);
      }
    } else {
      this.matchesByteBuffer(byteBuffer4, byteBuffer3, ticks2, fastArrayList9, color2, false);
    }

    this.setByteBuffer(byteBuffer4);
    ByteBuffer byteBuffer6;
    synchronized (this.protectedAppendable4) {
      byteBuffer6 = this.byteBuffer;
      this.byteBuffer = byteBuffer3;
      if (this.isActive()) {
        this.intBuffer = this.byteBuffer.asIntBuffer();
      }

      this.ticks = ticks2;
      this.color = color2;
      synchronized (this.fastArrayList) {
        for (int index4 = 0; index4 < fastArrayList9.getIndex(); index4++) {
          AtlasImageData atlasImageData;
          AtlasDrawQuad atlasDrawQuad2;
          (atlasDrawQuad2 =
                      (atlasImageData = (AtlasImageData) fastArrayList9.getObject(index4))
                          .atlasDrawQuad)
                  .glyph =
              (char) atlasImageData.getGlyph();
          atlasDrawQuad2.symbol = (char) atlasImageData.getDelimiter();
          atlasDrawQuad2.delimiter = (char) atlasImageData.getSymbol();
          atlasDrawQuad2.prefix = (char) atlasImageData.getPrefix();
        }

        this.enabled = true;
      }
    }

    if (byteBuffer6 != null && byteBuffer6 != byteBuffer4) {
      this.setByteBuffer(byteBuffer6);
    }

    setObjectArray(StringTable.STR_EXPANDED_TO, this.ticks, ' ', this.color);
    this.setBoolean(true);
  }

  private int getInt4() {
    synchronized (this.fastArrayList) {
      if (this.enabled) {
        int count2 = this.fastArrayList.getIndex();

        for (int index2 = 0; index2 < count2; index2++) {
          AtlasDrawQuad atlasDrawQuad;
          AtlasDrawQuad atlasDrawQuad2 =
              atlasDrawQuad = (AtlasDrawQuad) this.fastArrayList.getObject(index2);
          atlasDrawQuad2.x = (float) atlasDrawQuad2.glyph / this.ticks;
          atlasDrawQuad.z = (float) atlasDrawQuad.symbol / this.ticks;
          atlasDrawQuad.y = (float) atlasDrawQuad.delimiter / this.color;
          atlasDrawQuad.width = (float) atlasDrawQuad.prefix / this.color;
        }

        this.enabled = false;
        return count2;
      } else {
        int index3 = this.fastArrayList4.getIndex();

        for (int index4 = 0; index4 < this.fastArrayList4.getIndex(); index4++) {
          AtlasDrawQuad atlasDrawQuad3;
          AtlasDrawQuad atlasDrawQuad4 =
              atlasDrawQuad3 = (AtlasDrawQuad) this.fastArrayList4.getObject(index4);
          atlasDrawQuad4.x = (float) atlasDrawQuad4.glyph / this.ticks;
          atlasDrawQuad3.z = (float) atlasDrawQuad3.symbol / this.ticks;
          atlasDrawQuad3.y = (float) atlasDrawQuad3.delimiter / this.color;
          atlasDrawQuad3.width = (float) atlasDrawQuad3.prefix / this.color;
        }

        this.fastArrayList4.update();
        return index3;
      }
    }
  }

  private void setByteBuffer(ByteBuffer byteBuffer3) {
    ((Buffer) byteBuffer3).limit(byteBuffer3.capacity());

    for (int index2 = 0; index2 < byteBuffer3.limit(); index2++) {
      byteBuffer3.put(index2, (byte) 0);
    }
  }

  private void setFastArrayList(FastArrayList fastArrayList9) {
    this.applyFastArrayList(fastArrayList9, 0, fastArrayList9.getIndex() - 1);
  }

  private boolean matchesFastArrayList(FastArrayList fastArrayList9, int intValue, int intValue2) {
    return (((AtlasImageData) fastArrayList9.getObject(intValue)).getInt()
        <= ((AtlasImageData) fastArrayList9.getObject(intValue2)).getInt());
  }

  private void applyFastArrayList(FastArrayList fastArrayList9, int intValue, int intValue2) {
    while (intValue < intValue2) {
      int count2 = intValue;
      int total = intValue2;
      int difference = intValue - (intValue - intValue2) / 2;

      while (count2 < total) {
        while (count2 < difference
            && this.matchesFastArrayList(fastArrayList9, difference, count2)) {
          count2++;
        }

        while (total > difference && this.matchesFastArrayList(fastArrayList9, total, difference)) {
          total += -1;
        }

        if (count2 < total) {
          fastArrayList9.matchesInt(count2, total);
          if (count2 == difference) {
            difference = total;
          } else if (total == difference) {
            difference = count2;
          }
        }
      }

      this.applyFastArrayList(fastArrayList9, intValue, difference);
      intValue = difference + 1;
    }
  }

  private boolean isSupported() {
    int intValue = this.getInt2();
    byte byteValue = 0;
    if (this.capacity == AtlasUploadMode.COUNT) {
      synchronized (this.protectedAppendable4) {
        this.getInt4();
        TesselatorHelper.setInt(this.length);
        this.setInt(this.ticks);
        this.render();
        this.execute();
      }

      int intValue2;
      synchronized (this.fastArrayList) {
        intValue2 = this.fastArrayList4.getIndex() > 0 ? 1 : 0;
      }

      this.setBoolean((intValue2 != 0));
      return false;
    } else {
      int count2 = 0;
      ByteBuffer byteBuffer3 = null;
      synchronized (this.protectedAppendable4) {
        if (this.byteBuffer != null) {
          TesselatorHelper.setInt(this.length);
          byteValue = 1;
          this.setInt(this.ticks);
          this.render();
          this.execute();
          byteBuffer3 = this.byteBuffer;
          this.byteBuffer = null;
          this.intBuffer = null;
        }

        this.getInt4();
      }

      if (byteBuffer3 != null) {
        this.setByteBuffer(byteBuffer3);
      }

      if (this.isValid()) {
        synchronized (this.protectedAppendable) {
          int count3 = 0;

          for (int index2 = this.fastArrayList5.getIndex(); count3 < index2; count3++) {
            ByteAtlasPixelBuffer byteAtlasPixelBuffer2;
            if ((byteAtlasPixelBuffer2 =
                    (ByteAtlasPixelBuffer) this.fastArrayList5.getObject(count3))
                .isEnabled()) {
              int delay2;
              if ((delay2 = byteAtlasPixelBuffer2.getDelay()) == 2) {
                this.fastArrayList7.matchesObject(byteAtlasPixelBuffer2);
              } else if (delay2 != 0) {
                count2++;
              }
            }
          }

          int count4 = 0;

          for (int index3 = this.fastArrayList5.getIndex(); count4 < index3; count4++) {
            ByteAtlasPixelBuffer byteAtlasPixelBuffer3;
            if (!(byteAtlasPixelBuffer3 =
                    (ByteAtlasPixelBuffer) this.fastArrayList5.getObject(count4))
                .isEnabled()) {
              int delay3;
              if ((delay3 = byteAtlasPixelBuffer3.getDelay()) == 2) {
                this.fastArrayList7.matchesObject(byteAtlasPixelBuffer3);
              } else if (delay3 != 0) {
                count2++;
              }
            }
          }
        }

        int count5 = 0;

        for (int index4 = this.fastArrayList7.getIndex(); count5 < index4; count5++) {
          ByteAtlasPixelBuffer byteAtlasPixelBuffer4 =
              (ByteAtlasPixelBuffer) this.fastArrayList7.getObject(count5);
          if (byteValue == 0) {
            byteValue = 1;
            TesselatorHelper.setInt(this.length);
          }

          this.setInt(byteAtlasPixelBuffer4.capacity);
          this.createInt(
              byteAtlasPixelBuffer4.size,
              byteAtlasPixelBuffer4.length,
              byteAtlasPixelBuffer4.capacity,
              byteAtlasPixelBuffer4.offset);
          TesselatorHelper.updateInt(
              3553,
              0,
              byteAtlasPixelBuffer4.size,
              byteAtlasPixelBuffer4.length,
              byteAtlasPixelBuffer4.capacity,
              byteAtlasPixelBuffer4.offset,
              intValue,
              5121,
              byteAtlasPixelBuffer4.byteBuffer);
          this.y++;
        }
      } else {
        synchronized (this.protectedAppendable) {
          int count6 = 0;

          for (int index5 = this.fastArrayList6.getIndex(); count6 < index5; count6++) {
            IntAtlasPixelBuffer intAtlasPixelBuffer2;
            if ((intAtlasPixelBuffer2 = (IntAtlasPixelBuffer) this.fastArrayList6.getObject(count6))
                .isEnabled()) {
              int delay4;
              if ((delay4 = intAtlasPixelBuffer2.getDelay()) == 2) {
                this.fastArrayList8.matchesObject(intAtlasPixelBuffer2);
              } else if (delay4 != 0) {
                count2++;
              }
            }
          }

          int count7 = 0;

          for (int index6 = this.fastArrayList6.getIndex(); count7 < index6; count7++) {
            IntAtlasPixelBuffer intAtlasPixelBuffer3;
            if (!(intAtlasPixelBuffer3 =
                    (IntAtlasPixelBuffer) this.fastArrayList6.getObject(count7))
                .isEnabled()) {
              int delay5;
              if ((delay5 = intAtlasPixelBuffer3.getDelay()) == 2) {
                this.fastArrayList8.matchesObject(intAtlasPixelBuffer3);
              } else if (delay5 != 0) {
                count2++;
              }
            }
          }
        }

        int count8 = 0;

        for (int index7 = this.fastArrayList8.getIndex(); count8 < index7; count8++) {
          IntAtlasPixelBuffer intAtlasPixelBuffer4 =
              (IntAtlasPixelBuffer) this.fastArrayList8.getObject(count8);
          if (byteValue == 0) {
            byteValue = 1;
            TesselatorHelper.setInt(this.length);
          }

          this.setInt(intAtlasPixelBuffer4.capacity);
          TesselatorHelper.applyInt(
              3553,
              0,
              intAtlasPixelBuffer4.size,
              intAtlasPixelBuffer4.length,
              intAtlasPixelBuffer4.capacity,
              intAtlasPixelBuffer4.offset,
              intValue,
              5121,
              intAtlasPixelBuffer4.intBuffer);
          this.y++;
        }
      }

      if (this.fastArrayList7.getIndex() > 0 || this.fastArrayList8.getIndex() > 0) {
        synchronized (this.protectedAppendable) {
          int count9 = 0;

          for (int index8 = this.fastArrayList8.getIndex(); count9 < index8; count9++) {
            IntAtlasPixelBuffer intAtlasPixelBuffer5;
            (intAtlasPixelBuffer5 = (IntAtlasPixelBuffer) this.fastArrayList8.getObject(count9))
                .setEnabled(false);
            intAtlasPixelBuffer5.clearState();
          }

          int count10 = 0;

          for (int index9 = this.fastArrayList7.getIndex(); count10 < index9; count10++) {
            ByteAtlasPixelBuffer byteAtlasPixelBuffer5;
            (byteAtlasPixelBuffer5 = (ByteAtlasPixelBuffer) this.fastArrayList7.getObject(count10))
                .setEnabled(false);
            byteAtlasPixelBuffer5.clearState();
          }
        }
      }

      this.fastArrayList8.update();
      this.fastArrayList7.update();
      if (count2 == 0) {
        int intValue3;
        synchronized (this.fastArrayList) {
          intValue3 = this.fastArrayList4.getIndex() > 0 ? 1 : 0;
        }

        this.setBoolean((intValue3 != 0));
      }

      this.execute();
      return (byteValue != 0);
    }
  }

  public final boolean canRun() {
    this.y = 0;
    if (!this.isReady()) {
      this.update();
    }

    GlyphAtlas glyphAtlas = this;
    long handle2;
    if (this.capacity == AtlasUploadMode.INDEX
        && (handle2 = DoomsDay.getLong()) - this.handle > 8000L) {
      synchronized (this.protectedAppendable) {
        for (int index2 = glyphAtlas.fastArrayList6.getIndex() - 1; index2 > 0; index2 += -1) {
          IntAtlasPixelBuffer intAtlasPixelBuffer2 =
              (IntAtlasPixelBuffer) glyphAtlas.fastArrayList6.getObject(index2);
          if (handle2 - intAtlasPixelBuffer2.address > 20000L) {
            ((IntAtlasPixelBuffer) glyphAtlas.fastArrayList6.findObject(index2)).execute();
          }
        }

        for (int index3 = glyphAtlas.fastArrayList5.getIndex() - 1; index3 > 0; index3 += -1) {
          ByteAtlasPixelBuffer byteAtlasPixelBuffer2 =
              (ByteAtlasPixelBuffer) glyphAtlas.fastArrayList5.getObject(index3);
          if (handle2 - byteAtlasPixelBuffer2.address > 20000L) {
            ((ByteAtlasPixelBuffer) glyphAtlas.fastArrayList5.findObject(index3)).execute();
          }
        }
      }

      glyphAtlas.handle = handle2;
    }

    boolean supported = false;
    synchronized (this.protectedAppendable5) {
      if (this.byteBuffer2 != null) {
        supported = this.isSupported();
        int intValue;
        synchronized (this.fastArrayList) {
          intValue = this.fastArrayList4.getIndex() > 0 ? 1 : 0;
        }

        if (intValue != 0 && this.z <= 10) {
          ClientLog.setProtectedCharSeque(StringTable.STR_WAIT_FOR_FULL_UPLOAD_BEFORE_READ);
          this.z++;
        } else {
          if (!supported) {
            supported = true;
            TesselatorHelper.setInt(this.length);
          }

          TesselatorHelper.applyInt(3333, 4);
          TesselatorHelper.applyInt(3330, 0);
          TesselatorHelper.applyInt(3332, 0);
          TesselatorHelper.applyInt(3331, 0);
          TesselatorHelper.applyInt(3553, 0, this.getInt2(), 5121, this.byteBuffer2);
          this.protectedAppendable5.notifyAll();
          this.cancelled = true;
          this.byteBuffer2 = null;
          this.z = 0;
        }
      }
    }

    if (this.isActive2()) {
      supported = this.isSupported();
    }

    return (supported);
  }

  private boolean isActive2() {
    synchronized (this.protectedAppendable3) {
      return this.active;
    }
  }

  private void setBoolean(boolean active2) {
    synchronized (this.protectedAppendable3) {
      this.active = active2;
    }
  }

  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.getRenderHelper().setInt(this.length);

    for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
      AtlasDrawQuad atlasDrawQuad;
      if ((atlasDrawQuad = (AtlasDrawQuad) this.fastArrayList.getObject(index2)) != null) {
        char glyph = atlasDrawQuad.glyph;
        char delimiter = atlasDrawQuad.delimiter;
        char symbol = atlasDrawQuad.symbol;
        char prefix = atlasDrawQuad.prefix;
        if (atlasDrawQuad.isActive()) {
          uiRenderHelper.applyInt(glyph, delimiter, symbol, prefix, -4259649);
        } else {
          uiRenderHelper.applyInt(glyph, delimiter, symbol, prefix, -13385984);
        }
      }
    }

    for (int index3 = 0; index3 < this.fastArrayList.getIndex(); index3++) {
      AtlasDrawQuad atlasDrawQuad2;
      if ((atlasDrawQuad2 = (AtlasDrawQuad) this.fastArrayList.getObject(index3)) != null) {
        char glyph2 = atlasDrawQuad2.glyph;
        char delimiter2 = atlasDrawQuad2.delimiter;
        char symbol2 = atlasDrawQuad2.symbol;
        char prefix2 = atlasDrawQuad2.prefix;
        int difference = this.getInt(symbol2 - glyph2) - (symbol2 - glyph2);
        int difference2 = this.findInt(prefix2 - delimiter2) - (prefix2 - delimiter2);
        uiRenderHelper.applyInt(symbol2, delimiter2, symbol2 + difference, prefix2, -4259840);
        uiRenderHelper.applyInt(glyph2, prefix2, symbol2, prefix2 + difference2, -4259840);
        if (difference > 0 && difference2 > 0) {
          uiRenderHelper.applyInt(
              symbol2, prefix2, symbol2 + difference, prefix2 + difference2, -4259840);
        }
      }
    }

    for (int index4 = 0; index4 < this.fastArrayList2.getIndex(); index4++) {
      AtlasDrawQuad atlasDrawQuad3;
      if ((atlasDrawQuad3 = (AtlasDrawQuad) this.fastArrayList2.getObject(index4)) != null) {
        char glyph3 = atlasDrawQuad3.glyph;
        char delimiter3 = atlasDrawQuad3.delimiter;
        char symbol3 = atlasDrawQuad3.symbol;
        char prefix3 = atlasDrawQuad3.prefix;
        uiRenderHelper.applyInt(glyph3, delimiter3, symbol3, prefix3, -13421633);
      }
    }

    for (int index5 = 0; index5 < this.fastArrayList2.getIndex(); index5++) {
      AtlasDrawQuad atlasDrawQuad4;
      if ((atlasDrawQuad4 = (AtlasDrawQuad) this.fastArrayList2.getObject(index5)) != null) {
        char glyph4 = atlasDrawQuad4.glyph;
        char delimiter4 = atlasDrawQuad4.delimiter;
        char symbol4 = atlasDrawQuad4.symbol;
        char prefix4 = atlasDrawQuad4.prefix;
        int difference3 = this.getInt(symbol4 - glyph4) - (symbol4 - glyph4);
        int difference4 = this.findInt(prefix4 - delimiter4) - (prefix4 - delimiter4);
        uiRenderHelper.applyInt(symbol4, delimiter4, symbol4 + difference3, prefix4, -4259840);
        uiRenderHelper.applyInt(glyph4, prefix4, symbol4, prefix4 + difference4, -4259840);
        if (difference3 > 0 && difference4 > 0) {
          uiRenderHelper.applyInt(
              symbol4, prefix4, symbol4 + difference3, prefix4 + difference4, -4259840);
        }
      }
    }

    RenderHelper renderHelper = uiRenderHelper.getRenderHelper();
    float sum = 0.0F + this.ticks;
    float sum2 = 0.0F + this.color;
    float floatValue = 1.0F;
    float floatValue2 = 1.0F;
    float floatValue3 = 0.0F;
    float floatValue4 = 0.0F;
    float floatValue5 = 0.0F;
    float floatValue6 = 0.0F;
    renderHelper.writeFloat(
        floatValue6, floatValue5, sum, sum2, floatValue4, floatValue3, floatValue2, floatValue, -1);
  }

  public final void draw() {
    GlStateGuard.draw(3553);

    for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
      AtlasDrawQuad atlasDrawQuad;
      if ((atlasDrawQuad = (AtlasDrawQuad) this.fastArrayList.getObject(index2)).isActive()) {
        GL11.glColor4f(0.75F, 0.0F, 0.75F, 1.0F);
      } else {
        GL11.glColor4f(0.0F, 0.75F, 0.2F, 1.0F);
      }

      char glyph = atlasDrawQuad.glyph;
      char delimiter = atlasDrawQuad.delimiter;
      char symbol = atlasDrawQuad.symbol;
      char prefix = atlasDrawQuad.prefix;
      GL11.glBegin(7);
      GL11.glVertex2f(glyph, delimiter);
      GL11.glVertex2f(glyph, prefix);
      GL11.glVertex2f(symbol, prefix);
      GL11.glVertex2f(symbol, delimiter);
      GL11.glEnd();
    }

    for (int index3 = 0; index3 < this.fastArrayList.getIndex(); index3++) {
      AtlasDrawQuad atlasDrawQuad2 = (AtlasDrawQuad) this.fastArrayList.getObject(index3);
      GL11.glColor4f(0.0F, 0.0F, 0.75F, 1.0F);
      char glyph2 = atlasDrawQuad2.glyph;
      char delimiter2 = atlasDrawQuad2.delimiter;
      char symbol2 = atlasDrawQuad2.symbol;
      char prefix2 = atlasDrawQuad2.prefix;
      int difference = this.getInt(symbol2 - glyph2) - (symbol2 - glyph2);
      int difference2 = this.findInt(prefix2 - delimiter2) - (prefix2 - delimiter2);
      GL11.glBegin(7);
      GL11.glVertex2f(symbol2, delimiter2);
      GL11.glVertex2f(symbol2, prefix2);
      GL11.glVertex2f(symbol2 + difference, prefix2);
      GL11.glVertex2f(symbol2 + difference, delimiter2);
      GL11.glVertex2f(glyph2, prefix2);
      GL11.glVertex2f(glyph2, prefix2 + difference2);
      GL11.glVertex2f(symbol2, prefix2 + difference2);
      GL11.glVertex2f(symbol2, prefix2);
      if (difference > 0 && difference2 > 0) {
        GL11.glVertex2f(symbol2, prefix2);
        GL11.glVertex2f(symbol2, prefix2 + difference2);
        GL11.glVertex2f(symbol2 + difference, prefix2 + difference2);
        GL11.glVertex2f(symbol2 + difference, prefix2);
      }

      GL11.glEnd();
    }

    for (int index4 = 0; index4 < this.fastArrayList2.getIndex(); index4++) {
      GL11.glColor4f(0.75F, 0.2F, 0.2F, 1.0F);
      AtlasDrawQuad atlasDrawQuad3;
      char glyph3 = (atlasDrawQuad3 = (AtlasDrawQuad) this.fastArrayList2.getObject(index4)).glyph;
      char delimiter3 = atlasDrawQuad3.delimiter;
      char symbol3 = atlasDrawQuad3.symbol;
      char prefix3 = atlasDrawQuad3.prefix;
      GL11.glBegin(7);
      GL11.glVertex2f(glyph3, delimiter3);
      GL11.glVertex2f(glyph3, prefix3);
      GL11.glVertex2f(symbol3, prefix3);
      GL11.glVertex2f(symbol3, delimiter3);
      GL11.glEnd();
    }

    for (int index5 = 0; index5 < this.fastArrayList2.getIndex(); index5++) {
      GL11.glColor4f(0.0F, 0.0F, 0.75F, 1.0F);
      AtlasDrawQuad atlasDrawQuad4;
      char glyph4 = (atlasDrawQuad4 = (AtlasDrawQuad) this.fastArrayList2.getObject(index5)).glyph;
      char delimiter4 = atlasDrawQuad4.delimiter;
      char symbol4 = atlasDrawQuad4.symbol;
      char prefix4 = atlasDrawQuad4.prefix;
      int difference3 = this.getInt(symbol4 - glyph4) - (symbol4 - glyph4);
      int difference4 = this.findInt(prefix4 - delimiter4) - (prefix4 - delimiter4);
      GL11.glBegin(7);
      GL11.glVertex2f(symbol4, delimiter4);
      GL11.glVertex2f(symbol4, prefix4);
      GL11.glVertex2f(symbol4 + difference3, prefix4);
      GL11.glVertex2f(symbol4 + difference3, delimiter4);
      GL11.glVertex2f(glyph4, prefix4);
      GL11.glVertex2f(glyph4, prefix4 + difference4);
      GL11.glVertex2f(symbol4, prefix4 + difference4);
      GL11.glVertex2f(symbol4, prefix4);
      if (difference3 > 0 && difference4 > 0) {
        GL11.glVertex2f(symbol4, prefix4);
        GL11.glVertex2f(symbol4, prefix4 + difference4);
        GL11.glVertex2f(symbol4 + difference3, prefix4 + difference4);
        GL11.glVertex2f(symbol4 + difference3, prefix4);
      }

      GL11.glEnd();
    }

    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    GlStateGuard.render(3553);
    TesselatorHelper.setInt(this.length);
    GL11.glBegin(7);
    GL11.glTexCoord2f(0.0F, 0.0F);
    GL11.glVertex2f(0.0F, 0.0F);
    GL11.glTexCoord2f(0.0F, 1.0F);
    GL11.glVertex2f(0.0F, 0.0F + this.color);
    GL11.glTexCoord2f(1.0F, 1.0F);
    GL11.glVertex2f(0.0F + this.ticks, 0.0F + this.color);
    GL11.glTexCoord2f(1.0F, 0.0F);
    GL11.glVertex2f(0.0F + this.ticks, 0.0F);
    GL11.glEnd();
  }

  private void onUpdate() {
    try {
      if (this.isValid()) {
        int count2 = 0;

        for (int index2 = this.fastArrayList5.getIndex(); count2 < index2; count2++) {
          ByteAtlasPixelBuffer byteAtlasPixelBuffer2 =
              (ByteAtlasPixelBuffer) this.fastArrayList5.getObject(count2);

          while (byteAtlasPixelBuffer2.isActive()) {
            Thread.sleep(1L);
          }
        }
      } else {
        int count3 = 0;

        for (int index3 = this.fastArrayList6.getIndex(); count3 < index3; count3++) {
          IntAtlasPixelBuffer intAtlasPixelBuffer2 =
              (IntAtlasPixelBuffer) this.fastArrayList6.getObject(count3);

          while (intAtlasPixelBuffer2.isActive()) {
            Thread.sleep(1L);
          }
        }
      }
    } catch (InterruptedException interruptedException) {
    }
  }

  private boolean matchesByteBuffer(ByteBuffer byteBuffer22) {
    if (Thread.currentThread() == thread) {
      if (!this.isReady()) {
        this.update();
      }

      if (!this.isSupported()) {
        TesselatorHelper.setInt(this.length);
      }

      TesselatorHelper.applyInt(3333, 4);
      TesselatorHelper.applyInt(3330, 0);
      TesselatorHelper.applyInt(3332, 0);
      TesselatorHelper.applyInt(3331, 0);
      TesselatorHelper.applyInt(3553, 0, this.getInt2(), 5121, byteBuffer22);
      this.isActive();
      return true;
    } else {
      synchronized (this.protectedAppendable5) {
        try {
          this.byteBuffer2 = byteBuffer22;
          this.cancelled = false;
          long sum = DoomsDay.getLong() + 2500L;

          long longValue;
          while (this.byteBuffer2 != null && (longValue = sum - DoomsDay.getLong()) > 0L) {
            this.protectedAppendable5.wait(longValue);
          }

          this.byteBuffer2 = null;
        } catch (Throwable exception) {
          UnsafeMemory.setThrowable(exception);
        }
      }

      return this.cancelled;
    }
  }

  public final void reset2() {
    this.x = 0;
    this.ready = false;
    if (this.length > 0) {
      TesselatorHelper.onInt(this.length);
      this.length = -1;
    }

    synchronized (this.protectedAppendable) {
      for (int index2 = this.fastArrayList6.getIndex() - 1; index2 >= 0; index2 += -1) {
        ((IntAtlasPixelBuffer) this.fastArrayList6.findObject(index2)).execute();
      }

      for (int index3 = this.fastArrayList5.getIndex() - 1; index3 >= 0; index3 += -1) {
        ((ByteAtlasPixelBuffer) this.fastArrayList5.findObject(index3)).execute();
      }
    }

    if (this.byteBuffer != null) {
      this.setByteBuffer(this.byteBuffer);
    }

    synchronized (this.fastArrayList) {
      this.fastArrayList.update();
      this.fastArrayList4.update();

      for (int index4 = 0; index4 < this.fastArrayList2.getIndex(); index4++) {
        ((AtlasDrawQuad) this.fastArrayList2.getObject(index4)).update();
        ((AtlasDrawQuad) this.fastArrayList2.getObject(index4)).execute();
      }

      this.fastArrayList2.update();
      this.fastArrayList3.update();
    }
  }

  public final int getLength() {
    return this.length;
  }

  private static void setObjectArray(Object... objectArray) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();

    for (int objectIndex = 0; objectIndex < objectArray.length; objectIndex++) {
      if (objectArray[objectIndex] instanceof ProtectedCharSequence) {
        ProtectedCharSequence text = (ProtectedCharSequence) objectArray[objectIndex];
        builder.appendProtectedCharSeque(text);
      } else if (objectArray[objectIndex] instanceof Character) {
        builder.appendChar((Character) objectArray[objectIndex]);
      } else {
        builder.withObject(objectArray[objectIndex]);
      }
    }

    ClientLog.setProtectedCharSeque(builder);
  }
}
