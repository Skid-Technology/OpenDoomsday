package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.render.font.FontAsciiTable;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public class HudNotificationElement extends HudElement {
  private BitmapFontRenderer bitmapFontRenderer;
  private final FastArrayList fastArrayList2 = new FastArrayList();
  private final FastArrayList fastArrayList3 = new FastArrayList();
  private long address;

  public HudNotificationElement(Hud hud2) {
    super(hud2);
  }

  public final void clearState() {
    super.modeSetting = super.hud.modeSetting29;
    super.modeSetting2 = super.hud.modeSetting30;
    super.intSetting = super.hud.intSetting33;
    super.intSetting2 = super.hud.intSetting34;
    super.booleanSetting = super.hud.booleanSetting27;
  }

  public final void applyModuleFactory(ModuleFactory moduleFactory, ProtectedString text) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder())
        .appendProtectedCharSeque(moduleFactory.protectedString);
    builder.appendProtectedCharSeque(StringTable.protectedString);
    if (text != null) {
      builder.appendProtectedCharSeque(text);
    }

    this.applyInt(FontAsciiTable.index9, -16733696, builder.getProtectedString());
  }

  public final void updateModuleFactory(ModuleFactory moduleFactory, ProtectedString text) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder())
        .appendProtectedCharSeque(moduleFactory.protectedString);
    builder.appendProtectedCharSeque(StringTable.STR_DISABLED);
    if (text != null) {
      builder.appendProtectedCharSeque(text);
    }

    this.applyInt(FontAsciiTable.index10, -16777046, builder.getProtectedString());
  }

  public final void writeModuleFactory(ModuleFactory moduleFactory, ProtectedString text) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder())
        .appendProtectedCharSeque(moduleFactory.protectedString);
    builder.appendProtectedCharSeque(StringTable.STR_DISABLED_DUE_TO_AN_ERROR);
    if (text != null) {
      builder.appendProtectedCharSeque(text);
    }

    this.applyInt(FontAsciiTable.index11, -16733696, builder.getProtectedString());
  }

  public final void applyInt(int intValue, int intValue2, ProtectedString text) {
    long longValue = super.hud.getLong();
    this.fastArrayList3.update();

    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      if (this.fastArrayList3.getIndex() < 49) {
        this.fastArrayList3.matchesObject(
            (HudNotificationEntry) this.fastArrayList2.getObject(index2));
      }
    }

    this.fastArrayList3.matchesObject(
        new HudNotificationEntry(text, intValue, intValue2, longValue));
    this.fastArrayList2.update();
    this.fastArrayList2.matchesFastArrayList(this.fastArrayList3);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.refresh();
    long address2 = super.hud.getLong();
    int index2 =
        ModuleFactory.getInt(
            super.hud.buttonSetting6.getFontDescriptor2().count * uiRenderHelper.x);
    if (this.bitmapFontRenderer == null) {
      this.bitmapFontRenderer =
          super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
              super.hud.buttonSetting6.getFontDescriptor2().appendFloat(index2),
              super.hud.buttonSetting6.getProtectedStrings2());
    }

    if (!this.bitmapFontRenderer
        .getFontDescriptor()
        .matchesProtectedString(
            super.hud.buttonSetting6.getFontDescriptor2().protectedString,
            super.hud.buttonSetting6.getFontDescriptor2().index,
            index2)) {
      this.bitmapFontRenderer.applyFontDescriptor(
          super.hud.buttonSetting6.getFontDescriptor2().appendFloat(index2));
      this.bitmapFontRenderer.setProtectedStringArray(
          super.hud.buttonSetting6.getProtectedStrings2());
    }

    long product = super.hud.intSetting30.getIndex() * 1000L;
    index2 = super.hud.intSetting31.getIndex();
    int intValue = super.hud.modeSetting28.getInt();
    int length2 = index2;
    long longValue = product;
    long longValue2 = address2;
    HudNotificationElement hudNotificationElement = this;
    this.fastArrayList3.update();

    for (int index3 = 0; index3 < hudNotificationElement.fastArrayList2.getIndex(); index3++) {
      HudNotificationEntry hudNotificationEntry =
          (HudNotificationEntry) hudNotificationElement.fastArrayList2.getObject(index3);
      if (longValue2 - hudNotificationEntry.address <= longValue + length2) {
        hudNotificationElement.fastArrayList3.matchesObject(hudNotificationEntry);
      }
    }

    hudNotificationElement.fastArrayList2.update();
    hudNotificationElement.fastArrayList2.matchesFastArrayList(
        hudNotificationElement.fastArrayList3);
    hudNotificationElement = this;
    this.fastArrayList3.update();

    for (int index4 = 0; index4 < hudNotificationElement.fastArrayList2.getIndex(); index4++) {
      HudNotificationEntry hudNotificationEntry2 =
          (HudNotificationEntry) hudNotificationElement.fastArrayList2.getObject(index4);
      hudNotificationElement.fastArrayList3.matchesObject(hudNotificationEntry2);
    }

    hudNotificationElement.fastArrayList2.update();
    hudNotificationElement.fastArrayList2.matchesFastArrayList(
        hudNotificationElement.fastArrayList3);
    int intValue2;
    length2 =
        (intValue2 = this.bitmapFontRenderer.getInt())
            + ModuleFactory.getInt(2.0F * uiRenderHelper.x);
    int intValue3 = ModuleFactory.getInt(super.hud.intSetting29.getIndex() * uiRenderHelper.x);
    int intValue4 = ModuleFactory.getInt(super.hud.intSetting32.getIndex() * uiRenderHelper.x);
    int offset2 = 0;
    int intValue5 = ModuleFactory.getInt(2.0F * uiRenderHelper.x);
    int count = ModuleFactory.getInt(100.0F * uiRenderHelper.x);

    for (int index5 = 0; index5 < this.fastArrayList2.getIndex(); index5++) {
      HudNotificationEntry hudNotificationEntry3 =
          (HudNotificationEntry) this.fastArrayList2.getObject(index5);
      int size2 =
          this.bitmapFontRenderer.getInt(hudNotificationEntry3.protectedString) + (intValue3 << 1);
      if (hudNotificationEntry3.index != 0) {
        size2 += intValue2 + intValue5;
      }

      size2 = MathHelper.computeInt(count, size2);
      hudNotificationEntry3.size = size2;
      hudNotificationEntry3.length = length2;
      if (size2 > offset2) {
        offset2 = size2;
      }
    }

    if (this.fastArrayList2.getIndex() == 0) {
      super.offset = 0;
      super.delay = 0;
      this.address = 0L;
    } else {
      super.offset = offset2;
      super.delay =
          length2 * this.fastArrayList2.getIndex()
              + (intValue3 << 1)
              + intValue4 * (this.fastArrayList2.getIndex() - 1);
      float floatValue = (float) (address2 - this.address);
      float floatValue2;
      if (this.address == 0L) {
        floatValue = 0.0F;
        floatValue2 = 0.0F;
      } else if (index2 <= 0) {
        floatValue2 = 1.0F;
      } else {
        float floatValue3 = MathHelper.createFloat(floatValue / 1000.0F, 0.5F);
        floatValue2 = 1.0F - (float) MathHelper.getDouble11(-floatValue3 * 1000.0F / index2);
      }

      this.address = address2;
      boolean ready = this.isReady();
      boolean valid = this.isValid();
      float x = this.findInt(uiRenderHelper.getRenderHelper().index);
      float floatValue4 = this.fromInt(uiRenderHelper.getRenderHelper().count);
      count = 0;

      for (int index6 = this.fastArrayList2.getIndex() - 1; index6 >= 0; index6 += -1) {
        HudNotificationEntry hudNotificationEntry4 =
            (HudNotificationEntry) this.fastArrayList2.getObject(index6);
        float y;
        if (ready) {
          y = floatValue4 + intValue3 + count * (length2 + intValue4);
        } else {
          y = floatValue4 + super.delay - intValue3 - intValue2 - count * (length2 + intValue4);
        }

        if (intValue == 1) {
          int intValue6 = address2 - hudNotificationEntry4.address > product ? 1 : 0;
          if (!hudNotificationEntry4.active) {
            hudNotificationEntry4.y = y;
            hudNotificationEntry4.x = valid ? x - super.offset : x + super.offset;
            hudNotificationEntry4.active = true;
          }

          if (intValue6 != 0) {
            float quotient = (float) super.delay / MathHelper.computeInt(index2, 1);
            hudNotificationEntry4.y -= quotient * floatValue;
          } else {
            hudNotificationEntry4.y =
                hudNotificationEntry4.y + (y - hudNotificationEntry4.y) * floatValue2;
          }

          hudNotificationEntry4.x =
              hudNotificationEntry4.x + (x - hudNotificationEntry4.x) * floatValue2;
          if (MathHelper.parseFloat(y - hudNotificationEntry4.y) < 0.5F && intValue6 == 0) {
            hudNotificationEntry4.y = y;
          }

          if (MathHelper.parseFloat(x - hudNotificationEntry4.x) < 0.5F) {
            hudNotificationEntry4.x = x;
          }
        } else {
          hudNotificationEntry4.x = x;
          if (!hudNotificationEntry4.active) {
            hudNotificationEntry4.y = y;
            hudNotificationEntry4.active = true;
          }

          hudNotificationEntry4.y =
              hudNotificationEntry4.y + (y - hudNotificationEntry4.y) * floatValue2;
          if (MathHelper.parseFloat(y - hudNotificationEntry4.y) < 0.5F) {
            hudNotificationEntry4.y = y;
          }
        }

        count++;
      }
    }
  }

  @Override
  public final void applyUiRenderHelper(UiRenderHelper uiRenderHelper) {
    if (!super.enabled) {
      super.enabled = true;
      if (super.hud.booleanSetting27.isActive()) {
        long longValue = super.hud.getLong();
        long product = super.hud.intSetting30.getIndex() * 1000L;
        int index2 = super.hud.intSetting31.getIndex();
        int intValue = super.hud.modeSetting28.getInt();
        int intValue2 =
            ModuleFactory.getInt(
                super.hud.buttonSetting6.getFontDescriptor2().count * uiRenderHelper.x);
        AbstractFontRenderer abstractFontRender =
            super.moduleManager.bitmapFontInstance.createAbstractFontRender(
                super.hud.buttonSetting6.getFontDescriptor2(),
                super.hud.buttonSetting6.getProtectedStrings2(),
                intValue2);
        int intValue3 = ModuleFactory.getInt(super.hud.intSetting29.getIndex() * uiRenderHelper.x);
        int intValue4 = this.findInt(uiRenderHelper.getRenderHelper().index);

        for (int index3 = this.fastArrayList2.getIndex() - 1; index3 >= 0; index3 += -1) {
          HudNotificationEntry hudNotificationEntry;
          HudNotificationEntry hudNotificationEntry2 =
              hudNotificationEntry = (HudNotificationEntry) this.fastArrayList2.getObject(index3);
          long difference = longValue - hudNotificationEntry2.address;
          float floatValue;
          if (!((floatValue =
                  index2 <= 0
                      ? (difference < product ? 1 : 0)
                      : (difference < index2
                          ? (float) difference / index2
                          : (difference > product
                              ? MathHelper.computeFloat(
                                  0.0F, (float) (product + index2 - difference) / index2)
                              : 1.0F)))
              <= 0.0F)) {
            int intValue5 = MathHelper.getInt(floatValue * 255.0F) << 24 | 16777215;
            int intValue6 = abstractFontRender.getInt();
            int intValue7 = ModuleFactory.getInt(2.0F * uiRenderHelper.x);
            int intValue8 = intValue == 1 ? MathHelper.getInt(hudNotificationEntry.x) : intValue4;
            int intValue9 = MathHelper.getInt(hudNotificationEntry.y);
            if (hudNotificationEntry.size > 0) {
              int height = super.hud.colorSetting10.height;
              int intValue10 =
                  MathHelper.getInt((super.hud.colorSetting10.height >>> 24) * floatValue);
              int intValue11 = height & 16777215 | intValue10 << 24;
              uiRenderHelper.applyInt(
                  intValue8,
                  intValue9,
                  intValue8 + hudNotificationEntry.size,
                  intValue9 + hudNotificationEntry.length,
                  super.hud.intSetting28.getIndex(),
                  intValue11);
            }

            int total = intValue8 + intValue3;
            if (hudNotificationEntry.index != 0) {
              total += intValue6 + intValue7;
              int intValue12 =
                  MathHelper.getInt(floatValue * 255.0F) << 24
                      | hudNotificationEntry.count & 16777215;
              int intValue13 = MathHelper.getInt(intValue6 - 4.0F * uiRenderHelper.x);
              uiRenderHelper.processInt(
                  hudNotificationEntry.index,
                  intValue8 + intValue3,
                  intValue9 + (hudNotificationEntry.length - intValue13) / 2,
                  intValue13,
                  intValue13,
                  intValue12);
            }

            uiRenderHelper.applyAbstractFontRender(
                abstractFontRender,
                hudNotificationEntry.protectedString,
                total,
                intValue9 + (hudNotificationEntry.length - intValue6) / 2,
                intValue5);
          }
        }
      }
    }
  }
}
