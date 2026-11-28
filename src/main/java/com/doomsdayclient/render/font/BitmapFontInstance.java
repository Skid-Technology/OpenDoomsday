package com.doomsdayclient.render.font;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.component.FontSizeObserver;
import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public final class BitmapFontInstance {
  private FastArrayList fastArrayList = new FastArrayList();
  private final FastArrayList fastArrayList2 = new FastArrayList();
  private MinecraftVersion minecraftVersion;
  private FontFamily fontFamily;
  private GuiFontResourceCoordinator guiFontResourceCoordinator;
  public BitmapFontRenderer bitmapFontRenderer;
  private AbstractFontRenderer[] abstractFontRenderers = new AbstractFontRenderer[256];
  private ProtectedString[][] protectedStrings = new ProtectedString[256][];
  private FontDescriptor[] fontDescriptors = new FontDescriptor[256];
  private FastArrayList fastArrayList3 = new FastArrayList();
  private ModuleManager moduleManager;
  public final GlyphAtlas glyphAtlas = new GlyphAtlas();
  private DynamicFontRenderer dynamicFontRenderer = new DynamicFontRenderer(this.glyphAtlas);
  private ScaledFontRenderer scaledFontRenderer = new ScaledFontRenderer(this.glyphAtlas);
  private static boolean enabled =
      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17);

  public BitmapFontInstance(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
    this.fontFamily = moduleManager2.doomsDay.fontFamily;
    this.minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;
  }

  public final AbstractFontRenderer createAbstractFontRender(
      FontDescriptor fontDescriptor, ProtectedString[] texts, int abstractFontRendererIndex) {
    if (this.abstractFontRenderers[abstractFontRendererIndex] != null) {
      AbstractFontRenderer abstractFontRender =
          this.abstractFontRenderers[abstractFontRendererIndex];
      if (this.fontDescriptors[abstractFontRendererIndex] != fontDescriptor) {
        abstractFontRender.applyFontDescriptor(
            fontDescriptor.appendFloat(abstractFontRendererIndex));
        this.fontDescriptors[abstractFontRendererIndex] = fontDescriptor;
      }

      if (this.protectedStrings[abstractFontRendererIndex] != texts) {
        abstractFontRender.setProtectedStringArray(texts);
        this.protectedStrings[abstractFontRendererIndex] = texts;
      }

      return abstractFontRender;
    } else {
      this.abstractFontRenderers[abstractFontRendererIndex] =
          this.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
              fontDescriptor.appendFloat(abstractFontRendererIndex), texts);
      this.protectedStrings[abstractFontRendererIndex] = texts;
      this.fontDescriptors[abstractFontRendererIndex] = fontDescriptor;
      return this.abstractFontRenderers[abstractFontRendererIndex];
    }
  }

  public final void setGuiFontResourceCoo(GuiFontResourceCoordinator guiFontResourceCoordinator2) {
    this.guiFontResourceCoordinator = guiFontResourceCoordinator2;
    synchronized (this.fastArrayList) {
      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        ((FontSizeObserver) this.fastArrayList.getObject(index))
            .setGuiFontResourceCoo(guiFontResourceCoordinator2);
      }
    }

    for (int index2 = 0; index2 < this.fastArrayList3.getIndex(); index2++) {
      ((UiItemRenderer) this.fastArrayList3.getObject(index2)).guiFontResourceCoordinator =
          guiFontResourceCoordinator2;
    }

    this.dynamicFontRenderer.guiFontResourceCoordinator = guiFontResourceCoordinator2;
    this.scaledFontRenderer.guiFontResourceCoordinator = guiFontResourceCoordinator2;
  }

  public final UiItemRenderer getUiItemRenderer(float floatValue) {
    UiItemRenderer uiItemRenderer;
    (uiItemRenderer =
                UiItemRenderer.createUiItemRenderer(
                    this.moduleManager, this.glyphAtlas, floatValue))
            .guiFontResourceCoordinator =
        this.guiFontResourceCoordinator;
    if (uiItemRenderer != null) {
      this.fastArrayList3.matchesObject(uiItemRenderer);
    }

    return uiItemRenderer;
  }

  public final void update() {
    UiItemRenderer.index = 0;

    for (int index = 0; index < this.fastArrayList3.getIndex(); index++) {
      ((UiItemRenderer) this.fastArrayList3.getObject(index)).tick();
    }
  }

  public final void execute() {
    if (!enabled) {
      this.update();
    }

    this.glyphAtlas.canRun();
  }

  public final void setUiItemRenderer(UiItemRenderer uiItemRenderer) {
    this.fastArrayList3.containsObject(uiItemRenderer);
    uiItemRenderer.execute();
  }

  public final DynamicFontRenderer getDynamicFontRenderer() {
    return this.dynamicFontRenderer;
  }

  public final ScaledFontRenderer getScaledFontRenderer() {
    return this.scaledFontRenderer;
  }

  public final BitmapFontRenderer createBitmapFontRenderer(
      FontDescriptor fontDescriptor, ProtectedString text) {
    return this.createBitmapFontRenderer(fontDescriptor, new ProtectedString[] {text});
  }

  public final BitmapFontRenderer createBitmapFontRenderer(
      FontDescriptor fontDescriptor, ProtectedString[] texts) {
    BitmapFontRenderer bitmapFontRenderer2;
    (bitmapFontRenderer2 =
            BitmapFontRenderer.createBitmapFontRenderer(
                fontDescriptor, this.fontFamily, this.glyphAtlas))
        .setProtectedStringArray(texts);
    synchronized (this.fastArrayList) {
      this.fastArrayList.matchesObject(bitmapFontRenderer2);
    }

    bitmapFontRenderer2.guiFontResourceCoordinator = this.guiFontResourceCoordinator;
    return bitmapFontRenderer2;
  }

  public final UnicodeFontRenderer getUnicodeFontRendere(FontDescriptor fontDescriptor) {
    UnicodeFontRenderer unicodeFontRendere =
        UnicodeFontRenderer.createUnicodeFontRendere(
            fontDescriptor, this.fontFamily, this.glyphAtlas);
    synchronized (this.fastArrayList) {
      this.fastArrayList.matchesObject(unicodeFontRendere);
    }

    unicodeFontRendere.guiFontResourceCoordinator = this.guiFontResourceCoordinator;
    return unicodeFontRendere;
  }

  public final void tick() {
    synchronized (this.fastArrayList) {
      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        ((FontSizeObserver) this.fastArrayList.getObject(index)).execute();
      }

      this.fastArrayList.update();
    }

    for (int index2 = 0; index2 < this.fastArrayList3.getIndex(); index2++) {
      ((UiItemRenderer) this.fastArrayList3.getObject(index2)).dispatch();
    }

    UiItemRenderer.initialize();
    this.glyphAtlas.reset2();
  }
}
