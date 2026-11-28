package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.helper.HudModuleHelper;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.render.font.FontCacheKey;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSRA;

public class HudPositionRendererLegacy extends Hud {
  public FastArrayList fastArrayList2 = new FastArrayList();
  public int count;
  public int size;
  public int length;
  private int capacity;
  private double scale;
  private double factor;
  private int offset;
  private int delay;
  private int ticks;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public FontCacheKey fontCacheKey;
  public long handle;
  public double value;
  public FontDescriptor fontDescriptor;
  public ProtectedString[] protectedStrings2;
  public FontDescriptor fontDescriptor2;
  public ProtectedString[] protectedStrings3;

  public HudPositionRendererLegacy(Hud hud) {
    super(hud);
  }

  @Override
  public void update() {}

  private void setAbstractFontRender(AbstractFontRenderer abstractFontRender) {
    byte byteValue = 0;
    if (this.fastArrayList2.getIndex() == super.moduleManager.fastArrayList.getIndex()) {
      for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
        HudModuleHelper hudModuleHelper = (HudModuleHelper) this.fastArrayList2.getObject(index2);
        int index3;
        if ((index3 = abstractFontRender.getInt(hudModuleHelper.moduleFactory.protectedString))
            != hudModuleHelper.index) {
          hudModuleHelper.index = index3;
          byteValue = 1;
        }
      }
    } else {
      this.fastArrayList2.update();
      byteValue = 1;

      for (int index4 = 0; index4 < super.moduleManager.fastArrayList.getIndex(); index4++) {
        ModuleFactory moduleFactory3 =
            (ModuleFactory) super.moduleManager.fastArrayList.getObject(index4);
        HudModuleHelper hudModuleHelper2;
        (hudModuleHelper2 = new HudModuleHelper(moduleFactory3)).index =
            abstractFontRender.getInt(moduleFactory3.protectedString);
        this.fastArrayList2.matchesObject(hudModuleHelper2);
      }
    }

    if (byteValue != 0) {
      this.setFastArrayList(this.fastArrayList2);
    }
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.mcAA.MC_FIELDDA != null) {
      if (!this.mcAA.MC_FIELDAA.MC_FIELDVG || this.mcAA.MC_FIELDiA != null) {
        if (!this.mcAA.MC_FIELDAA.MC_FIELDNC) {
          if (this.ticks == 0) {
            this.setMcAA(this.mcAA);
          }

          long address2 = this.getLong();
          float value2 = super.floatSetting13 == null ? 1.0F : super.floatSetting13.getX();
          int intValue =
              getInt(super.buttonSetting.getFontDescriptor2().count * this.ticks * value2);
          AbstractFontRenderer abstractFontRender =
              super.moduleManager.bitmapFontInstance.createAbstractFontRender(
                  super.buttonSetting.getFontDescriptor2(),
                  super.buttonSetting.getProtectedStrings2(),
                  intValue);
          BitmapFontRenderer bitmapFontRenderer =
              super.moduleManager.bitmapFontInstance.bitmapFontRenderer;
          if (super.moduleManager.bitmapFontInstance.bitmapFontRenderer == null) {
            bitmapFontRenderer =
                super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
                    super.buttonSetting5.getFontDescriptor2(),
                    super.buttonSetting5.getProtectedStrings2());
            super.moduleManager.bitmapFontInstance.bitmapFontRenderer = bitmapFontRenderer;
            this.fontDescriptor2 = super.buttonSetting5.getFontDescriptor2();
            this.protectedStrings3 = super.buttonSetting5.getProtectedStrings2();
          }

          if (this.fontDescriptor2 != super.buttonSetting5.getFontDescriptor2()
              && !super.buttonSetting5
                  .getFontDescriptor2()
                  .matchesFontDescriptor(this.fontDescriptor2)) {
            bitmapFontRenderer.applyFontDescriptor(super.buttonSetting5.getFontDescriptor2());
            this.fontDescriptor2 = super.buttonSetting5.getFontDescriptor2();
          }

          if (this.protectedStrings3 != super.buttonSetting5.getProtectedStrings2()) {
            bitmapFontRenderer.setProtectedStringArray(super.buttonSetting5.getProtectedStrings2());
            this.protectedStrings3 = super.buttonSetting5.getProtectedStrings2();
          }

          if (this.mcAA.MC_FIELDWA != this.size
              || this.mcAA.MC_FIELDVA != this.count
              || this.mcAA.MC_FIELDAA.MC_FIELDXA != this.length
              || this.value != value2
              || this.fontDescriptor != super.buttonSetting.getFontDescriptor2()
              || super.buttonSetting.getProtectedStrings2() != this.protectedStrings2) {
            bitmapFontRenderer.setDouble(this.ticks);
            this.setAbstractFontRender(abstractFontRender);
            this.count = this.mcAA.MC_FIELDVA;
            this.size = this.mcAA.MC_FIELDWA;
            this.length = this.mcAA.MC_FIELDAA.MC_FIELDXA;
            this.capacity = this.ticks;
            this.fontDescriptor = super.buttonSetting.getFontDescriptor2();
            this.protectedStrings2 = super.buttonSetting.getProtectedStrings2();
            this.value = value2;
            super.address = address2;
          }

          if (address2 - super.address > 1500L) {
            this.setAbstractFontRender(abstractFontRender);
            super.address = address2;
          }

          renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES5);
          renderHelper.execute6();
          renderHelper.reset3();
          renderHelper.applyFloat(1.0F / this.ticks, 1.0F / this.ticks, 1.0F);
          renderHelper.execute();
          if (super.booleanSetting28.isActive() && !super.moduleManager.terminal.initialized) {
            int intValue2;
            if ((intValue2 = this.ticks / 2) <= 0) {
              intValue2 = 1;
            }

            float floatValue;
            float floatValue2 = floatValue = intValue2 + 2;
            ProtectedStringBuilder protectedStringBuilder =
                super.moduleManager.doomsDay.protectedStringBuilder;
            bitmapFontRenderer.createFloat(
                renderHelper, protectedStringBuilder, floatValue2, floatValue, -16777216);
            float floatValue3 = 2.0F;
            float floatValue4 = 2.0F;
            ProtectedStringBuilder protectedStringBuilder2 =
                super.moduleManager.doomsDay.protectedStringBuilder;
            bitmapFontRenderer.createFloat(
                renderHelper, protectedStringBuilder2, floatValue4, floatValue3, -1);
          }

          int displayWidth = this.mcAA.MC_FIELDVA;
          int total = super.intSetting36.getIndex();
          int index2 = abstractFontRender.getInt();
          if (!super.intSetting5.isActive()) {
            index2 = super.intSetting5.getIndex();
          }

          float floatValue5;
          if ((floatValue5 = this.ticks / 3) <= 0.0F) {
            floatValue5 = 1.0F;
          }

          if (super.modeSetting31.getInt() == 0) {
            for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
              ModuleFactory moduleFactory3;
              if ((moduleFactory3 =
                          ((HudModuleHelper) this.fastArrayList2.getObject(index3)).moduleFactory)
                      .initialized
                  && moduleFactory3.booleanSetting != null
                  && moduleFactory3.booleanSetting.isActive()) {
                float index4 = ((HudModuleHelper) this.fastArrayList2.getObject(index3)).index;
                ProtectedCharSequence text;
                if ((text = moduleFactory3.getProtectedCharSeque()) != null) {
                  float floatValue6 = abstractFontRender.getInt(text);
                  ProtectedString protectedString4 = moduleFactory3.protectedString;
                  float sum = displayWidth - index4 - floatValue6 - 8.0F + floatValue5;
                  float sum2 = total + floatValue5;
                  int intValue3 =
                      ClickGuiTheme.createInt(
                          moduleFactory3.buildInt(), super.floatSetting12.getX());
                  float floatValue7 = sum2;
                  float floatValue8 = sum;
                  abstractFontRender.createFloat(
                      renderHelper, protectedString4, floatValue8, floatValue7, intValue3);
                  sum = displayWidth - floatValue6 - 6.0F;
                  sum2 = total;
                  int intValue4 =
                      ClickGuiTheme.createInt(
                          moduleFactory3.buildInt(), super.floatSetting12.getX());
                  abstractFontRender.createFloat(renderHelper, text, sum, sum2, intValue4);
                } else {
                  ProtectedString protectedString5 = moduleFactory3.protectedString;
                  float sum3 = displayWidth - index4 - 6.0F + floatValue5;
                  float sum4 = total + floatValue5;
                  int intValue5 =
                      ClickGuiTheme.createInt(
                          moduleFactory3.buildInt(), super.floatSetting12.getX());
                  abstractFontRender.createFloat(
                      renderHelper, protectedString5, sum3, sum4, intValue5);
                }

                total += index2;
              }
            }

            total = super.intSetting36.getIndex();

            for (int index5 = 0; index5 < this.fastArrayList2.getIndex(); index5++) {
              ModuleFactory moduleFactory4;
              if ((moduleFactory4 =
                          ((HudModuleHelper) this.fastArrayList2.getObject(index5)).moduleFactory)
                      .initialized
                  && moduleFactory4.booleanSetting != null
                  && moduleFactory4.booleanSetting.isActive()) {
                float index6 = ((HudModuleHelper) this.fastArrayList2.getObject(index5)).index;
                ProtectedCharSequence text2;
                if ((text2 = moduleFactory4.getProtectedCharSeque()) != null) {
                  float floatValue9 = abstractFontRender.getInt(text2);
                  ProtectedString protectedString6 = moduleFactory4.protectedString;
                  float difference = displayWidth - index6 - floatValue9 - 8.0F;
                  float floatValue10 = total;
                  int intValue6 = moduleFactory4.buildInt();
                  float floatValue11 = floatValue10;
                  float floatValue12 = difference;
                  abstractFontRender.createFloat(
                      renderHelper, protectedString6, floatValue12, floatValue11, intValue6);
                  difference = displayWidth - floatValue9 - 6.0F;
                  floatValue10 = total;
                  int intValue7 = moduleFactory4.buildInt();
                  abstractFontRender.createFloat(
                      renderHelper, text2, difference, floatValue10, intValue7);
                } else {
                  ProtectedString protectedString7 = moduleFactory4.protectedString;
                  float difference2 = displayWidth - index6 - 6.0F;
                  float floatValue13 = total;
                  int intValue8 = moduleFactory4.buildInt();
                  abstractFontRender.createFloat(
                      renderHelper, protectedString7, difference2, floatValue13, intValue8);
                }

                total += index2;
              }
            }
          } else if (!super.moduleManager.terminal.initialized) {
            if (super.booleanSetting28.isActive()) {
              total = bitmapFontRenderer.getInt();
            } else {
              total = 0;
            }

            total += super.intSetting36.getIndex();

            for (int index7 = 0; index7 < this.fastArrayList2.getIndex(); index7++) {
              ModuleFactory moduleFactory5;
              if ((moduleFactory5 =
                          ((HudModuleHelper) this.fastArrayList2.getObject(index7)).moduleFactory)
                      .initialized
                  && moduleFactory5.booleanSetting != null
                  && moduleFactory5.booleanSetting.isActive()) {
                ProtectedString protectedString8 = moduleFactory5.protectedString;
                float sum5 = floatValue5 + 2.0F;
                float sum6 = total + floatValue5;
                int intValue9 =
                    ClickGuiTheme.createInt(moduleFactory5.buildInt(), super.floatSetting12.getX());
                abstractFontRender.createFloat(
                    renderHelper, protectedString8, sum5, sum6, intValue9);
                total += index2;
              }
            }

            if (super.booleanSetting28.isActive()) {
              total = bitmapFontRenderer.getInt();
            } else {
              total = 0;
            }

            total += super.intSetting36.getIndex();

            for (int index8 = 0; index8 < this.fastArrayList2.getIndex(); index8++) {
              ModuleFactory moduleFactory6;
              if ((moduleFactory6 =
                          ((HudModuleHelper) this.fastArrayList2.getObject(index8)).moduleFactory)
                      .initialized
                  && moduleFactory6.booleanSetting != null
                  && moduleFactory6.booleanSetting.isActive()) {
                ProtectedString protectedString9 = moduleFactory6.protectedString;
                float floatValue14 = total;
                int intValue10 = moduleFactory6.buildInt();
                float floatValue15 = 2.0F;
                abstractFontRender.createFloat(
                    renderHelper, protectedString9, floatValue15, floatValue14, intValue10);
                total += index2;
              }
            }
          }

          renderHelper.dispatch();
          if (abstractFontRender.getGlyphAtlas().isReady()) {
            renderHelper.setInt(abstractFontRender.getGlyphAtlas().getLength());
            renderHelper.setBoolean(false);
          }

          renderHelper.execute8();
          super.moduleManager.minecraftBridge.hudOverlayHelper.execute();
        }
      }
    }
  }

  public void setMcAA(MC_CLASSAA mcAA2) {
    this.offset = mcAA2.MC_FIELDVA;
    this.delay = mcAA2.MC_FIELDWA;
    this.ticks = 1;
    boolean unicode = mcAA2.MC_METHODTA();
    int guiScale;
    if ((guiScale = mcAA2.MC_FIELDAA.MC_FIELDXA) == 0) {
      guiScale = 1000;
    }

    while (this.ticks < guiScale
        && this.offset / (this.ticks + 1) >= 320
        && this.delay / (this.ticks + 1) >= 240) {
      this.ticks++;
    }

    if (unicode && this.ticks % 2 != 0 && this.ticks != 1) {
      this.ticks--;
    }

    this.scale = (double) this.offset / this.ticks;
    this.factor = (double) this.delay / this.ticks;
    this.offset = MC_CLASSRA.MC_METHODlA(this.scale);
    this.delay = MC_CLASSRA.MC_METHODlA(this.factor);
  }
}
