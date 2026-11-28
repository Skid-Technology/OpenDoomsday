package com.doomsdayclient.gui.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.gui.atlas.AtlasTextureUploadTask;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccessAdapter26_1;
import com.doomsdayclient.mc.block.BlockPosAccessAdapter26_2;
import com.doomsdayclient.mc.registry.Registry26_3;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.shader.ShaderUniformBridge;
import com.doomsdayclient.render.vulkan.VulkanShaderPipeline1_21_11;
import com.doomsdayclient.render.vulkan.VulkanShaderPipeline1_21_9;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.VarIntCodec;
import com.doomsdayclient.util.io.VarIntCodecEntry;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public abstract class UiItemRenderer {
  public static final int INDEX = 64;
  public static final int COUNT = 10;
  public static int index;
  public GlyphAtlas glyphAtlas;
  private float x;
  public float y;
  public ModuleManager moduleManager;
  public VarIntCodec varIntCodec = new VarIntCodec(0);
  public FastArrayList fastArrayList = new FastArrayList();
  public IntBuffer intBuffer;
  public int count;
  public int size;
  public ByteBuffer byteBuffer;
  public GuiFontResourceCoordinator guiFontResourceCoordinator;
  private int length;
  public final long address;
  public VarIntCodecEntry varIntCodecEntry = this.getVarIntCodecEntry();
  public VarIntCodecEntry varIntCodecEntry2 = this.readVarIntCodecEntry();
  public HashMap<Object, AtlasDrawQuadAdapter> hashMap = new HashMap<>();
  public static int capacity = 16;
  public static int offset = 3;
  public static boolean enabled = false;
  public static FramebufferTarget framebufferTarget;
  public int delay;
  private long handle;

  public static boolean isValid() {
    return (index < 10);
  }

  public VarIntCodecEntry getVarIntCodecEntry() {
    return new VarIntCodecEntry();
  }

  public VarIntCodecEntry readVarIntCodecEntry() {
    return new VarIntCodecEntry();
  }

  public static UiItemRenderer createUiItemRenderer(
      ModuleManager moduleManager2, GlyphAtlas glyphAtlas2, float floatValue) {
    Object uiItemRenderer = null;

    try {
      ProtectedString ljavaLangObjectV = StringTable.STR_LJAVA_LANG_OBJECT_V;
      MinecraftVersion minecraftVersion = moduleManager2.clientState.minecraftVersion;
      if (ClientState.dirty
          && !minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_2)
          && !ShaderUniformBridge.getShaderUniformBridg().isValid()) {
        uiItemRenderer = new UiItemRenderer1_21_2(glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(
                    UiItemRendererPotion1_8_9.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(
                    UiItemRendererPotion1_9.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(
                    UiItemRendererPotion1_13.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(UiItemRenderer1_14.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_19_2)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(UiItemRenderer1_17.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, MinecraftVersion.V1_19_3)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(UiItemRenderer1_19_3.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, MinecraftVersion.V1_19_4)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(UiItemRenderer1_19_4.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, MinecraftVersion.V1_21_4)) {
        if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_21, MinecraftVersion.V1_21_1)) {
          uiItemRenderer =
              (UiItemRenderer)
                  Reflector.createObject(UiItemRenderer1_21.class, ljavaLangObjectV, glyphAtlas2);
        } else {
          uiItemRenderer =
              (UiItemRenderer)
                  Reflector.createObject(
                      UiItemRendererAdapter1_21.class, ljavaLangObjectV, glyphAtlas2);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(UiItemRenderer1_21_5.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(UiItemRenderer1_21_6.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(
                    VulkanShaderPipeline1_21_9.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(
                    VulkanShaderPipeline1_21_11.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(
                    BlockPosAccessAdapter26_1.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(
                    BlockPosAccessAdapter26_2.class, ljavaLangObjectV, glyphAtlas2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
        uiItemRenderer =
            (UiItemRenderer)
                Reflector.createObject(Registry26_3.class, ljavaLangObjectV, glyphAtlas2);
      }

      ((UiItemRenderer) uiItemRenderer).setX(floatValue);
      ((UiItemRenderer) uiItemRenderer).moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(UiItemRenderer.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return (UiItemRenderer) uiItemRenderer;
  }

  public UiItemRenderer(GlyphAtlas glyphAtlas2) {
    this.glyphAtlas = glyphAtlas2;
    this.address = DoomsDay.getLong();
  }

  public final void setX(float x2) {
    this.x = x2;
  }

  public final synchronized void setFloat(float x2) {
    if (this.x != x2) {
      this.x = x2;
      this.execute();
    }
  }

  public boolean matchesGlyphAtlas(GlyphAtlas glyphAtlas2, Object atlasDrawQuadAdapter) {
    if (atlasDrawQuadAdapter instanceof AtlasDrawQuadAdapter) {
      AtlasDrawQuadAdapter atlasDrawQuadAdapter2;
      if ((atlasDrawQuadAdapter2 = (AtlasDrawQuadAdapter) atlasDrawQuadAdapter).isEnabled()) {
        return true;
      } else {
        if (atlasDrawQuadAdapter2.flags < 32767) {
          atlasDrawQuadAdapter2.flags++;
        }

        return atlasDrawQuadAdapter2.isActive();
      }
    } else if (atlasDrawQuadAdapter instanceof HashMap) {
      Iterator iterator = ((HashMap) atlasDrawQuadAdapter).entrySet().iterator();

      while (iterator.hasNext()) {
        Entry item = (Entry) iterator.next();
        if (this.matchesGlyphAtlas(glyphAtlas2, item.getValue())
            && (!(item.getValue() instanceof AtlasDrawQuadAdapter)
                || ((AtlasDrawQuadAdapter) item.getValue()).isEnabled())) {
          iterator.remove();
        }
      }

      return (((HashMap) atlasDrawQuadAdapter).size() == 0);
    } else {
      if (atlasDrawQuadAdapter instanceof AtlasDrawQuadAdapter[]) {
        AtlasDrawQuadAdapter[] atlasDrawQuadAdapters =
            (AtlasDrawQuadAdapter[]) atlasDrawQuadAdapter;
        byte byteValue = 1;

        for (int atlasDrawQuadAdapterIndex = 0;
            atlasDrawQuadAdapterIndex < atlasDrawQuadAdapters.length;
            atlasDrawQuadAdapterIndex++) {
          if (this.matchesGlyphAtlas(glyphAtlas2, atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex])
              && atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex].isEnabled()) {
            atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] = null;
          }

          if (atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] != null) {
            byteValue = 0;
          }
        }

        if (byteValue != 0) {
          return true;
        }
      } else if (atlasDrawQuadAdapter instanceof Object[]) {
        Object[] arguments = (Object[]) atlasDrawQuadAdapter;
        byte byteValue2 = 1;

        for (int argumentIndex = 0; argumentIndex < arguments.length; argumentIndex++) {
          if (this.matchesGlyphAtlas(glyphAtlas2, arguments[argumentIndex])
              && (!(arguments[argumentIndex] instanceof AtlasDrawQuadAdapter)
                  || ((AtlasDrawQuadAdapter) arguments[argumentIndex]).isEnabled())) {
            arguments[argumentIndex] = null;
          }

          if (arguments[argumentIndex] != null) {
            byteValue2 = 0;
          }
        }

        if (byteValue2 != 0) {
          return true;
        }
      }

      return false;
    }
  }

  public void reset2() {
    long handle2;
    if ((handle2 = DoomsDay.getLong()) - this.address >= 20000L) {
      if (handle2 - this.handle > 10000L) {
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry.hashMap);
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry.hashMap2);
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry.hashMap3);
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry.hashMap4);
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry.hashMap5);
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry2.hashMap);
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry2.hashMap2);
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry2.hashMap3);
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry2.hashMap4);
        this.matchesGlyphAtlas(this.glyphAtlas, this.varIntCodecEntry2.hashMap5);
        this.execute3();
        this.handle = handle2;
      }
    }
  }

  public void execute3() {}

  public synchronized int getLength() {
    return this.length;
  }

  public synchronized void reset3() {
    this.length++;
  }

  public synchronized float getX() {
    return this.x;
  }

  public final int[] getIntArray() {
    if (this.intBuffer == null) {
      return new int[0];
    } else {
      int[] intArray = new int[this.intBuffer.limit()];
      int count2 = this.count;
      int count3 = this.size;

      for (int index2 = 0; index2 < count3; index2++) {
        int difference = count3 - 1 - index2;
        int product = index2 * count2;
        difference *= count2;
        ((Buffer) this.intBuffer).position(difference);
        this.intBuffer.get(intArray, product, count2);
      }

      ((Buffer) this.intBuffer).position(0);
      return intArray;
    }
  }

  public void applyIntArray(
      int[] integers,
      AtlasDrawQuadAdapter cachedQuad2,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter,
      int count2,
      int intValue,
      int intValue2,
      float floatValue) {
    try {
      int port = 0;
      int code = 0;
      int intValue3 = count2;
      int count3 = intValue;

      for (int integerIndex = 0; integerIndex < integers.length; integerIndex++) {
        if (integers[integerIndex] >>> 24 > 1) {
          code = integerIndex / count2;
          break;
        }
      }

      for (int integerIndex2 = integers.length - 1; integerIndex2 >= 0; integerIndex2 += -1) {
        if (integers[integerIndex2] >>> 24 > 1) {
          count3 = integerIndex2 / count2 + 1;
          break;
        }
      }

      boolean opaquePixelFound = false;
      for (int index2 = 0; (index2 < count2) && !opaquePixelFound; index2++) {
        for (int index3 = code; index3 < count3; index3++) {
          if (integers[index3 * count2 + index2] >>> 24 > 10) {
            port = index2;
            opaquePixelFound = true;
            break;
          }
        }
      }

      boolean opaquePixelFound2 = false;
      for (int index4 = count2 - 1; (index4 > 0) && !opaquePixelFound2; index4 += -1) {
        for (int index5 = code; index5 < count3; index5++) {
          if (integers[index5 * count2 + index4] >>> 24 > 1) {
            intValue3 = index4 + 1;
            opaquePixelFound2 = true;
            break;
          }
        }
      }

      if (port < 0) {
        port = 0;
      }

      if (code < 0) {
        code = 0;
      }

      if (intValue3 > count2) {
        intValue3 = count2;
      }

      if (count3 > intValue) {
        count3 = intValue;
      }

      if (atlasDrawQuadAdapter == null) {
        cachedQuad2.port = (short) port;
        cachedQuad2.code = (short) code;
        cachedQuad2.codePoint = (char) (intValue3 - port);
        cachedQuad2.separator = (char) (count3 - code);
        GlyphAtlas glyphAtlas2 = this.glyphAtlas;
        AtlasDrawQuadAdapter cachedQuad = cachedQuad2;
        AtlasTextureUploadTask atlasTextureUploadTask = () -> cachedQuad;
        glyphAtlas2.createAtlasDrawQuad(
            integers, port, code, intValue3, count3, count2, atlasTextureUploadTask);
        cachedQuad2.setActive(true);
        if (intValue2 != this.getLength()) {
          this.glyphAtlas.matchesAtlasDrawQuad(cachedQuad2);
        }

        return;
      }

      this.glyphAtlas.createAtlasDrawQuad(
          integers, port, code, intValue3, count3, count2, atlasDrawQuadAdapter);
      cachedQuad2.setActive(true);
      if (intValue2 != this.getLength()) {
        this.glyphAtlas.matchesAtlasDrawQuad(atlasDrawQuadAdapter);
      }
    } finally {
      cachedQuad2.setActive(true);
    }
  }

  public abstract void tick();

  public abstract void execute();

  public abstract void applyRenderHelper(
      RenderHelper renderHelper, Object value, float floatValue, float floatValue2);

  public abstract void applyRenderHelper(
      RenderHelper renderHelper,
      Object value,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4);

  public final void updateRenderHelper(
      RenderHelper renderHelper, Object value, float floatValue, float floatValue2) {
    this.applyRenderHelper(renderHelper, value, floatValue, floatValue2, -1);
  }

  public final void updateRenderHelper(
      RenderHelper renderHelper,
      Object value,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    this.applyRenderHelper(
        renderHelper, value, floatValue, floatValue2, floatValue3, floatValue4, -1);
  }

  public final void applyRenderHelper(
      RenderHelper renderHelper, int intValue, float floatValue, float floatValue2) {
    this.applyRenderHelper(renderHelper, intValue, floatValue, floatValue2, -1);
  }

  public final void applyRenderHelper(
      RenderHelper renderHelper,
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    this.applyRenderHelper(
        renderHelper, intValue, floatValue, floatValue2, floatValue3, floatValue4, -1);
  }

  public final void applyRenderHelper(
      RenderHelper renderHelper, int intValue, float floatValue, float floatValue2, int intValue2) {
    float floatValue3 = 0.0F;
    float floatValue4 = 0.0F;
    this.applyRenderHelper(
        renderHelper, intValue, floatValue, floatValue2, floatValue4, floatValue3, intValue2);
  }

  public final void applyRenderHelper(
      RenderHelper renderHelper, Object value, float floatValue, float floatValue2, int intValue) {
    float floatValue3 = 0.0F;
    float floatValue4 = 0.0F;
    this.applyRenderHelper(
        renderHelper, value, floatValue, floatValue2, floatValue4, floatValue3, intValue);
  }

  public final void applyRenderHelper(
      RenderHelper renderHelper,
      Object value,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue) {
    int intValue2 = RegistryAccessor.parseInt(value);
    this.applyRenderHelper(
        renderHelper, intValue2, floatValue, floatValue2, floatValue3, floatValue4, intValue);
  }

  public abstract void applyRenderHelper(
      RenderHelper renderHelper,
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue2);

  public void dispatch() {}

  public static void initialize() {
    if (framebufferTarget != null) {
      framebufferTarget.update();
      framebufferTarget = null;
    }
  }

  private static AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(
      AtlasDrawQuadAdapter atlasDrawQuadAdapt) {
    return atlasDrawQuadAdapt;
  }
}
