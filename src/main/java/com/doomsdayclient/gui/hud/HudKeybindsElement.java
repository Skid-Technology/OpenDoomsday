package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.OverlayRenderMetrics;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.module.ModuleCategory;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.helper.HudModuleHelper;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.render.font.FontAsciiTable;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public class HudKeybindsElement extends HudElement {
  private long address;
  private int count = 0;
  private FastArrayList fastArrayList2 = new FastArrayList();
  private int color;
  private int width;
  private BitmapFontRenderer bitmapFontRenderer;
  private BitmapFontRenderer bitmapFontRenderer2;

  public HudKeybindsElement(Hud hud2) {
    super(hud2);
  }

  public final void clearState() {
    super.modeSetting = super.hud.modeSetting9;
    super.modeSetting2 = super.hud.modeSetting10;
    super.intSetting = super.hud.intSetting10;
    super.intSetting2 = super.hud.intSetting11;
    super.booleanSetting = super.hud.booleanSetting3;
  }

  private void setFastArrayList(FastArrayList fastArrayList3) {
    if (!this.isReady() && this.isSupported()) {
      FastArrayList fastArrayList4 = fastArrayList3;
      int count2 = fastArrayList3.getIndex();

      for (int index2 = 1; index2 < count2; index2++) {
        HudModuleHelper hudModuleHelper = (HudModuleHelper) fastArrayList4.getObject(index2);

        int total;
        for (total = index2 - 1;
            total >= 0
                && ((HudModuleHelper) fastArrayList4.getObject(total)).index
                    > hudModuleHelper.index;
            total += -1) {
          fastArrayList4.createObject(total + 1, (HudModuleHelper) fastArrayList4.getObject(total));
        }

        fastArrayList4.createObject(total + 1, hudModuleHelper);
      }
    } else {
      FastArrayList fastArrayList5 = fastArrayList3;
      int count3 = fastArrayList3.getIndex();

      for (int index3 = 1; index3 < count3; index3++) {
        HudModuleHelper hudModuleHelper2 = (HudModuleHelper) fastArrayList5.getObject(index3);

        int total2;
        for (total2 = index3 - 1;
            total2 >= 0
                && ((HudModuleHelper) fastArrayList5.getObject(total2)).index
                    < hudModuleHelper2.index;
            total2 += -1) {
          fastArrayList5.createObject(
              total2 + 1, (HudModuleHelper) fastArrayList5.getObject(total2));
        }

        fastArrayList5.createObject(total2 + 1, hudModuleHelper2);
      }
    }
  }

  private void setBitmapFontRenderer(BitmapFontRenderer bitmapFontRenderer3) {
    byte byteValue = 0;
    if (super.fastArrayList.getIndex() == super.moduleManager.fastArrayList.getIndex()) {
      for (int index2 = 0; index2 < super.fastArrayList.getIndex(); index2++) {
        HudModuleHelper hudModuleHelper = (HudModuleHelper) super.fastArrayList.getObject(index2);
        int index3;
        if ((index3 = bitmapFontRenderer3.getInt(hudModuleHelper.moduleFactory.protectedString))
            != hudModuleHelper.index) {
          hudModuleHelper.index = index3;
          byteValue = 1;
        }
      }
    } else {
      super.fastArrayList.update();
      byteValue = 1;

      for (int index4 = 0; index4 < super.moduleManager.fastArrayList.getIndex(); index4++) {
        ModuleFactory moduleFactory =
            (ModuleFactory) super.moduleManager.fastArrayList.getObject(index4);
        HudModuleHelper hudModuleHelper2;
        (hudModuleHelper2 = new HudModuleHelper(moduleFactory)).index =
            bitmapFontRenderer3.getInt(moduleFactory.protectedString);
        super.fastArrayList.matchesObject(hudModuleHelper2);
      }
    }

    if (byteValue != 0) {
      this.setFastArrayList(super.fastArrayList);
    }
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.refresh();
    long address2 = super.hud.getLong();
    int color2 =
        ModuleFactory.getInt(
            super.hud.buttonSetting2.getFontDescriptor2().count * uiRenderHelper.x);
    if (this.bitmapFontRenderer == null) {
      this.bitmapFontRenderer =
          super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
              super.hud.buttonSetting2.getFontDescriptor2().appendFloat(color2),
              super.hud.buttonSetting2.getProtectedStrings2());
      this.bitmapFontRenderer2 =
          super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
              super.hud.buttonSetting2.getFontDescriptor2().appendFloat(color2 - 4),
              super.hud.buttonSetting2.getProtectedStrings2());
    }

    if (!this.bitmapFontRenderer
        .getFontDescriptor()
        .matchesProtectedString(
            super.hud.buttonSetting2.getFontDescriptor2().protectedString,
            super.hud.buttonSetting2.getFontDescriptor2().index,
            color2)) {
      this.bitmapFontRenderer.applyFontDescriptor(
          super.hud.buttonSetting2.getFontDescriptor2().appendFloat(color2));
      this.bitmapFontRenderer.setProtectedStringArray(
          super.hud.buttonSetting2.getProtectedStrings2());
      this.bitmapFontRenderer2.applyFontDescriptor(
          super.hud.buttonSetting2.getFontDescriptor2().appendFloat(color2 - 4));
      this.bitmapFontRenderer2.setProtectedStringArray(
          super.hud.buttonSetting2.getProtectedStrings2());
      this.setBitmapFontRenderer(this.bitmapFontRenderer);
      this.address = address2;
    }

    if (address2 - this.address > 1500L) {
      this.setBitmapFontRenderer(this.bitmapFontRenderer);
      this.address = address2;
    }

    int intValue = ModuleFactory.getInt(super.hud.intSetting8.getIndex() * uiRenderHelper.x);
    int intValue2 = ModuleFactory.getInt(super.hud.intSetting9.getIndex());
    if (this.count != super.length) {
      this.setFastArrayList(super.fastArrayList);
      this.count = super.length;
    }

    color2 = 0;
    int width2 = 0;
    int count2 = 0;

    for (int index2 = 0; index2 < super.fastArrayList.getIndex(); index2++) {
      HudModuleHelper hudModuleHelper;
      ModuleFactory moduleFactory;
      if ((moduleFactory =
                      (hudModuleHelper = (HudModuleHelper) super.fastArrayList.getObject(index2))
                          .moduleFactory)
                  .booleanSetting
              != null
          && moduleFactory.booleanSetting.isActive()) {
        int intValue3 = !moduleFactory.initialized && super.hud.booleanSetting4.isActive() ? 0 : 1;
        int intValue4 =
            moduleFactory.keybindSetting != null
                    && moduleFactory.keybindSetting.getKeyNameRegistry() != null
                    && moduleFactory.keybindSetting.getKeyNameRegistry() != KeyCode.keyNameRegistry
                ? 1
                : 0;
        if (intValue3 != 0 && intValue4 != 0) {
          int intValue5;
          if (intValue4 != 0
              && (intValue5 =
                      this.bitmapFontRenderer.getInt(
                          moduleFactory.keybindSetting.getKeyNameRegistry().protectedString2))
                  > width2) {
            width2 = intValue5;
          }

          int index3 = hudModuleHelper.index;
          if (hudModuleHelper.index > color2) {
            color2 = index3;
          }

          count2++;
        }
      }
    }

    int intValue6 = this.bitmapFontRenderer.getInt();
    int intValue7 = ModuleFactory.getInt(super.hud.intSetting6.getIndex() * uiRenderHelper.x);
    int intValue8 = ModuleFactory.getInt(super.hud.intSetting7.getIndex() * uiRenderHelper.x);
    this.color = color2;
    this.width = width2;
    super.offset = color2 + width2 + 10 + (intValue7 << 1) + intValue;
    if (super.hud.booleanSetting7.isActive()) {
      super.offset += intValue6 - 2 + intValue7;
    }

    if (super.hud.booleanSetting5.isActive()) {
      int offset2 = this.bitmapFontRenderer.getInt(StringTable.STR_KEYBINDS) + (intValue7 << 1);
      if (super.hud.booleanSetting6.isActive()) {
        offset2 += intValue7 + intValue6 + 2;
      }

      if (super.offset < offset2) {
        super.offset = offset2;
      }
    }

    if (count2 == 0) {
      super.delay = 0;
      super.offset = 0;
    }

    super.delay = intValue6 * count2 + (intValue8 << 1);
    if (count2 > 0 && intValue2 > 0) {
      super.delay += (count2 - 1) * intValue2;
    }

    if (super.hud.booleanSetting5.isActive() || super.hud.booleanSetting6.isActive()) {
      super.delay += intValue6 + intValue8;
    }
  }

  @Override
  public final void applyUiRenderHelper(UiRenderHelper uiRenderHelper) {
    if (!super.enabled) {
      super.enabled = true;
      if (super.hud.booleanSetting3.isActive() && super.delay != 0 && super.offset != 0) {
        super.hud.getLong();
        if (!(uiRenderHelper.x / 3.0F <= 0.0F)) {
          ModuleFactory.getInt(uiRenderHelper.x / 3.0F);
        }

        ModuleFactory.getInt(super.hud.intSetting8.getIndex() * uiRenderHelper.x);
        int intValue = ModuleFactory.getInt(super.hud.intSetting9.getIndex());
        int intValue2 = this.bitmapFontRenderer.getInt();
        int intValue3 = ModuleFactory.getInt(super.hud.intSetting6.getIndex() * uiRenderHelper.x);
        int intValue4 = ModuleFactory.getInt(super.hud.intSetting7.getIndex() * uiRenderHelper.x);
        int index2 = uiRenderHelper.getRenderHelper().index;
        int total = uiRenderHelper.getRenderHelper().count;
        index2 = this.findInt(index2);
        int intValue5 = this.fromInt(total);
        int intValue6 =
            MathHelper.createInt(
                ModuleFactory.getInt(super.hud.floatSetting2.getX() * uiRenderHelper.x), 30);
        if (!super.hud.booleanSetting5.isActive() && !super.hud.booleanSetting6.isActive()) {
          if (super.hud.modeSetting7.getInt() == 0) {
            uiRenderHelper.applyInt(
                index2,
                intValue5,
                index2 + super.offset,
                intValue5 + super.delay,
                intValue6,
                super.hud.colorSetting4.height);
          } else {
            float floatValue = index2;
            float floatValue2 = intValue5;
            float sum = index2 + super.offset;
            float sum2 = intValue5 + super.delay;
            int intValue7 = HudModuleListEntry.createInt(intValue6, true, true);
            int height = super.hud.colorSetting4.height;
            uiRenderHelper.updateFloat(floatValue, floatValue2, sum, sum2, intValue7, height);
          }
        } else if (super.hud.modeSetting7.getInt() == 0) {
          float floatValue3 = index2;
          float floatValue4 = intValue5;
          float sum3 = index2 + super.offset;
          float sum4 = intValue5 + intValue2 + intValue4 * 1.5F;
          int intValue8 = OverlayRenderMetrics.createInt(intValue6, intValue6, 0, 0);
          int height2 = super.hud.colorSetting5.height;
          int intValue9 = intValue8;
          float floatValue5 = sum4;
          float floatValue6 = sum3;
          float floatValue7 = floatValue4;
          float floatValue8 = floatValue3;
          uiRenderHelper.writeFloat(
              floatValue8, floatValue7, floatValue6, floatValue5, intValue9, height2);
          floatValue3 = index2;
          floatValue4 = intValue5 + intValue2 + intValue4 * 1.5F;
          sum3 = index2 + super.offset;
          sum4 = intValue5 + super.delay;
          intValue8 = OverlayRenderMetrics.createInt(0, 0, intValue6, intValue6);
          int height3 = super.hud.colorSetting4.height;
          uiRenderHelper.writeFloat(floatValue3, floatValue4, sum3, sum4, intValue8, height3);
        } else {
          float floatValue9 = index2;
          float floatValue10 = intValue5;
          float sum5 = index2 + super.offset;
          float sum6 = intValue5 + intValue2 + intValue4 * 1.5F;
          int intValue10 = HudModuleListEntry.createInt(intValue6, true, false);
          int height4 = super.hud.colorSetting5.height;
          int intValue11 = intValue10;
          float floatValue11 = sum6;
          float floatValue12 = sum5;
          float floatValue13 = floatValue10;
          float floatValue14 = floatValue9;
          uiRenderHelper.updateFloat(
              floatValue14, floatValue13, floatValue12, floatValue11, intValue11, height4);
          floatValue9 = index2;
          floatValue10 = intValue5 + intValue2 + intValue4 * 1.5F;
          sum5 = index2 + super.offset;
          sum6 = intValue5 + super.delay;
          intValue10 = HudModuleListEntry.createInt(intValue6, false, true);
          int height5 = super.hud.colorSetting4.height;
          uiRenderHelper.updateFloat(floatValue9, floatValue10, sum5, sum6, intValue10, height5);
        }

        int sum7 = index2 + intValue3;
        int difference = index2 + super.offset - intValue3;
        float quotient = intValue6 / 2.0F;
        if (this.isReady()) {
          total = this.computeInt(total, super.delay) + intValue4;
        } else {
          total = this.computeInt(total, super.delay) - super.delay + intValue4;
        }

        if (super.hud.booleanSetting5.isActive()) {
          if (super.hud.booleanSetting6.isActive()) {
            int intValue12 = this.bitmapFontRenderer.getInt(StringTable.STR_KEYBINDS);
            if (super.hud.modeSetting8.getInt() == 0) {
              uiRenderHelper.applyAbstractFontRender(
                  this.bitmapFontRenderer,
                  StringTable.STR_KEYBINDS,
                  difference - intValue12,
                  total,
                  -1);
            } else if (super.hud.modeSetting8.getInt() == 1) {
              uiRenderHelper.applyAbstractFontRender(
                  this.bitmapFontRenderer,
                  StringTable.STR_KEYBINDS,
                  index2 + (super.offset - intValue12) / 2,
                  total,
                  -1);
            } else {
              uiRenderHelper.applyAbstractFontRender(
                  this.bitmapFontRenderer, StringTable.STR_KEYBINDS, sum7, total, -1);
            }
          } else {
            uiRenderHelper.applyAbstractFontRender(
                this.bitmapFontRenderer, StringTable.STR_KEYBINDS, sum7, total, -1);
          }
        }

        if (super.hud.booleanSetting6.isActive()) {
          if (super.hud.modeSetting8.getInt() == 0) {
            uiRenderHelper.processInt(
                FontAsciiTable.index8, sum7, total, intValue2, intValue2, -855638017);
          } else if (super.hud.modeSetting8.getInt() == 1) {
            if (super.hud.booleanSetting5.isActive()) {
              uiRenderHelper.processInt(
                  FontAsciiTable.index8, sum7, total, intValue2, intValue2, -855638017);
            } else {
              uiRenderHelper.processInt(
                  FontAsciiTable.index8,
                  index2 + (super.offset - intValue2) / 2,
                  total,
                  intValue2,
                  intValue2,
                  -855638017);
            }
          } else {
            uiRenderHelper.processInt(
                FontAsciiTable.index8,
                difference - intValue2,
                total,
                intValue2,
                intValue2,
                -855638017);
          }
        }

        if (super.hud.booleanSetting6.isActive() || super.hud.booleanSetting5.isActive()) {
          total += intValue2 + intValue4;
        }

        for (int index3 = 0; index3 < super.fastArrayList.getIndex(); index3++) {
          ModuleFactory moduleFactory;
          if ((moduleFactory =
                          ((HudModuleHelper) super.fastArrayList.getObject(index3)).moduleFactory)
                      .booleanSetting
                  != null
              && moduleFactory.booleanSetting.isActive()) {
            int intValue13 =
                !moduleFactory.initialized && super.hud.booleanSetting4.isActive() ? 0 : 1;
            int intValue14 =
                moduleFactory.keybindSetting != null
                        && moduleFactory.keybindSetting.getKeyNameRegistry() != null
                        && moduleFactory.keybindSetting.getKeyNameRegistry()
                            != KeyCode.keyNameRegistry
                    ? 1
                    : 0;
            if (intValue13 != 0 && intValue14 != 0) {
              intValue13 = ModuleCategory.getInt(moduleFactory.kind);
              if (super.hud.booleanSetting7.isActive()) {
                uiRenderHelper.processInt(
                    intValue13, sum7 + 2, total + 1, intValue2 - 4, intValue2 - 4, -1);
                uiRenderHelper.applyAbstractFontRender(
                    this.bitmapFontRenderer,
                    moduleFactory.protectedString,
                    sum7 + intValue2 - 2 + intValue3,
                    total - 1,
                    -1);
              } else {
                uiRenderHelper.applyAbstractFontRender(
                    this.bitmapFontRenderer, moduleFactory.protectedString, sum7, total - 1, -1);
              }

              if (intValue14 != 0) {
                intValue13 =
                    this.bitmapFontRenderer2.getInt(
                        moduleFactory.keybindSetting.getKeyNameRegistry().protectedString2);
                intValue14 = this.bitmapFontRenderer2.getInt();
                int total2 = MathHelper.computeInt(intValue13, intValue14);
                if (intValue13 > intValue2) {
                  total2 += 4;
                }

                if (super.hud.modeSetting7.getInt() == 0) {
                  uiRenderHelper.applyInt(
                      difference - total2,
                      total + 1,
                      difference,
                      total + intValue2 - 2,
                      6,
                      super.hud.colorSetting6.height);
                  uiRenderHelper.applyAbstractFontRender(
                      this.bitmapFontRenderer2,
                      moduleFactory.keybindSetting.getKeyNameRegistry().protectedString2,
                      difference - (total2 + intValue13) / 2,
                      total + (intValue2 - intValue14) / 2,
                      -1);
                } else {
                  int difference2 = intValue6 - 2;
                  float difference3 = difference - total2 - difference2 / 2;
                  float floatValue15 = total;
                  float sum8 = difference + difference2 / 2;
                  float sum9 = total + intValue2;
                  int intValue15 = HudModuleListEntry.createInt(difference2, true, true);
                  int height6 = super.hud.colorSetting6.height;
                  uiRenderHelper.updateFloat(
                      difference3, floatValue15, sum8, sum9, intValue15, height6);
                  uiRenderHelper.applyAbstractFontRender(
                      this.bitmapFontRenderer2,
                      moduleFactory.keybindSetting.getKeyNameRegistry().protectedString2,
                      difference - (total2 + intValue13) / 2,
                      total + (intValue2 - intValue14) / 2,
                      -1);
                }
              }

              int intValue16;
              intValue13 = (intValue16 = total + intValue2 + intValue / 2) - 1;
              total = intValue16 + intValue / 2;
              if (intValue % 2 == 1) {
                total++;
              }

              if (super.hud.booleanSetting8.isActive() && total < intValue5 + super.delay) {
                uiRenderHelper.applyInt(
                    index2 + 3,
                    intValue13,
                    index2 + super.offset - 6,
                    intValue16,
                    super.hud.colorSetting4.height);
              }
            }
          }
        }
      }
    }
  }
}
