package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.OverlayRenderMetrics;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.module.render.NameTags;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public class HudArmorElement extends HudElement {
  private BitmapFontRenderer bitmapFontRenderer;
  private UiItemRenderer uiItemRenderer;
  private FastArrayList fastArrayList2 = new FastArrayList();
  private ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  private long address;

  public HudArmorElement(Hud hud2) {
    super(hud2);
  }

  public final void clearState() {
    super.modeSetting = super.hud.modeSetting17;
    super.modeSetting2 = super.hud.modeSetting18;
    super.intSetting = super.hud.intSetting15;
    super.intSetting2 = super.hud.intSetting16;
    super.booleanSetting = super.hud.booleanSetting15;
  }

  private void setObject(Object object) {
    MinecraftGameBridge minecraftGameBridge =
        super.hud.moduleManager.minecraftBridge.minecraftGameBridge;
    if (!super.hud.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject8(object)) {
      HudArmorRenderState hudArmorRenderState;
      (hudArmorRenderState = new HudArmorRenderState()).object = object;
      hudArmorRenderState.index = minecraftGameBridge.getInt10(object);
      hudArmorRenderState.count = minecraftGameBridge.getInt9(object);
      hudArmorRenderState.size = minecraftGameBridge.getInt4(object);
      if (super.hud.modeSetting15.getInt() == 1) {
        hudArmorRenderState.protectedStringBuilder.appendInt(this.getInt(hudArmorRenderState));
      } else if (super.hud.modeSetting15.getInt() == 2) {
        int doubleValue = this.getInt(hudArmorRenderState);
        hudArmorRenderState.protectedStringBuilder.withLong(
            MathHelper.getLong((double) doubleValue / hudArmorRenderState.count * 100.0));
      }

      if (hudArmorRenderState.size > 1) {
        hudArmorRenderState
            .protectedStringBuilder2
            .appendChar('x')
            .appendInt(hudArmorRenderState.size);
        hudArmorRenderState.delay++;
      }

      this.fastArrayList2.matchesObject(hudArmorRenderState);
    }
  }

  private int getInt(HudArmorRenderState hudArmorRenderState) {
    return hudArmorRenderState.count - hudArmorRenderState.index;
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.refresh();
    this.fastArrayList2.update();
    MinecraftGameBridge minecraftGameBridge =
        super.hud.moduleManager.minecraftBridge.minecraftGameBridge;
    Object value;
    if ((value = super.hud.moduleManager.minecraftBridge.minecraftClientAccess.readObject())
        == null) {
      minecraftGameBridge = super.hud.moduleManager.minecraftBridge.minecraftGameBridge;
      HudArmorRenderState renderState;
      (renderState = new HudArmorRenderState()).object = minecraftGameBridge.getObject2();
      renderState.index = 50;
      renderState.count = 100;
      renderState.size = 1;
      this.fastArrayList2.matchesObject(renderState);
      (renderState = new HudArmorRenderState()).object = minecraftGameBridge.getObject3();
      renderState.index = 25;
      renderState.count = 100;
      renderState.size = 1;
      this.fastArrayList2.matchesObject(renderState);
      (renderState = new HudArmorRenderState()).object = minecraftGameBridge.getObject4();
      renderState.index = 85;
      renderState.count = 100;
      renderState.size = 1;
      this.fastArrayList2.matchesObject(renderState);
      (renderState = new HudArmorRenderState()).object = minecraftGameBridge.getObject5();
      renderState.index = 90;
      renderState.count = 100;
      renderState.size = 1;
      this.fastArrayList2.matchesObject(renderState);
    } else {
      Object value2 = minecraftGameBridge.getObject(value);
      Object value3 = minecraftGameBridge.findObject(value);
      Object value4 = minecraftGameBridge.fromObject(value);
      value = minecraftGameBridge.parseObject(value);
      if (minecraftGameBridge.matchesObject8(value2)
          && minecraftGameBridge.matchesObject8(value3)
          && minecraftGameBridge.matchesObject8(value4)
          && minecraftGameBridge.matchesObject8(value)) {
        ;
      }

      this.setObject(value2);
      this.setObject(value3);
      this.setObject(value4);
      this.setObject(value);
    }

    if (this.uiItemRenderer == null) {
      this.uiItemRenderer = super.moduleManager.bitmapFontInstance.getUiItemRenderer(5.0F);
    }

    int intValue =
        ModuleFactory.getInt(
            super.hud.buttonSetting4.getFontDescriptor2().count * uiRenderHelper.x);
    if (this.bitmapFontRenderer == null) {
      this.bitmapFontRenderer =
          super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
              super.hud.buttonSetting4.getFontDescriptor2().appendFloat(intValue),
              super.hud.buttonSetting4.getProtectedStrings2());
    }

    if (!this.bitmapFontRenderer
        .getFontDescriptor()
        .matchesProtectedString(
            super.hud.buttonSetting4.getFontDescriptor2().protectedString,
            super.hud.buttonSetting4.getFontDescriptor2().index,
            intValue)) {
      this.bitmapFontRenderer.applyFontDescriptor(
          super.hud.buttonSetting4.getFontDescriptor2().appendFloat(intValue));
      this.bitmapFontRenderer.setProtectedStringArray(
          super.hud.buttonSetting4.getProtectedStrings2());
    }

    intValue = ModuleFactory.getInt(super.hud.floatSetting9.getX() * uiRenderHelper.x);
    int intValue2 = ModuleFactory.getInt(super.hud.floatSetting10.getX() * uiRenderHelper.x);
    int intValue3 = ModuleFactory.getInt(2.0F * uiRenderHelper.x);
    BitmapFontRenderer bitmapFontRenderer2 = this.bitmapFontRenderer;
    this.protectedStringBuilder.append2().appendChar('A');
    int intValue4 = bitmapFontRenderer2.getInt();
    int intValue5 = super.hud.modeSetting14.getInt() == 0 ? 1 : 0;
    int offset2 = 0;
    int delay2 = 0;

    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      HudArmorRenderState hudArmorRenderState =
          (HudArmorRenderState) this.fastArrayList2.getObject(index2);
      int offset3 = this.bitmapFontRenderer.getInt(hudArmorRenderState.protectedStringBuilder2);
      hudArmorRenderState.offset = offset3;
      int intValue6 = hudArmorRenderState.delay > 0 ? hudArmorRenderState.delay * intValue4 : 0;
      if (intValue5 != 0) {
        hudArmorRenderState.length =
            intValue + (hudArmorRenderState.delay > 0 ? intValue3 + offset3 : 0);
        hudArmorRenderState.capacity = MathHelper.computeInt(intValue, intValue6);
      } else {
        hudArmorRenderState.length = MathHelper.computeInt(intValue, offset3);
        hudArmorRenderState.capacity =
            intValue + (hudArmorRenderState.delay > 0 ? intValue3 + intValue6 : 0);
      }

      if (hudArmorRenderState.length > offset2) {
        offset2 = hudArmorRenderState.length;
      }

      if (hudArmorRenderState.capacity > delay2) {
        delay2 = hudArmorRenderState.capacity;
      }
    }

    if (this.fastArrayList2.getIndex() == 0) {
      super.offset = 0;
      super.delay = 0;
    } else if (intValue5 != 0) {
      super.offset = offset2;
      super.delay =
          delay2 * this.fastArrayList2.getIndex()
              + intValue2 * (this.fastArrayList2.getIndex() - 1);
    } else {
      super.offset =
          offset2 * this.fastArrayList2.getIndex()
              + intValue2 * (this.fastArrayList2.getIndex() - 1);
      super.delay = delay2;
    }
  }

  @Override
  public final void applyUiRenderHelper(UiRenderHelper uiRenderHelper) {
    if (!super.enabled) {
      super.enabled = true;
      if (super.hud.booleanSetting15.isActive() && this.fastArrayList2.getIndex() != 0) {
        int intValue = super.hud.modeSetting14.getInt() == 0 ? 1 : 0;
        int intValue2 = ModuleFactory.getInt(super.hud.floatSetting9.getX() * uiRenderHelper.x);
        int intValue3 = ModuleFactory.getInt(super.hud.floatSetting10.getX() * uiRenderHelper.x);
        int intValue4 = ModuleFactory.getInt(2.0F * uiRenderHelper.x);
        BitmapFontRenderer bitmapFontRenderer2 = this.bitmapFontRenderer;
        this.protectedStringBuilder.append2().appendChar('A');
        int intValue5 = bitmapFontRenderer2.getInt();
        int intValue6 = ModuleFactory.getInt(super.hud.floatSetting11.getX() * uiRenderHelper.x);
        int total = uiRenderHelper.getRenderHelper().index;
        int total2 = uiRenderHelper.getRenderHelper().count;
        int index2 = super.hud.intSetting14.getIndex();
        int intValue7 = MathHelper.computeInt(1, (int) (uiRenderHelper.x / 3.0F));
        long address2 = super.hud.getLong();
        total = this.createInt(total, super.offset);
        if (this.isReady()) {
          total2 = this.computeInt(total2, super.delay);
        } else if (super.length == 4) {
          total2 = this.computeInt(total2, super.delay) - super.delay / 2;
        } else {
          total2 = this.computeInt(total2, super.delay) - super.delay;
        }

        int intValue8 = intValue3 == 0 ? 1 : 0;
        int intValue9 = this.isValid() ? total : total - super.offset;
        if (intValue8 != 0) {
          float floatValue = intValue9;
          float floatValue2 = total2;
          float sum = intValue9 + super.offset;
          float sum2 = total2 + super.delay;
          int intValue10 =
              OverlayRenderMetrics.createInt(intValue6, intValue6, intValue6, intValue6);
          int height = super.hud.colorSetting8.height;
          uiRenderHelper.writeFloat(floatValue, floatValue2, sum, sum2, intValue10, height);
        }

        for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
          HudArmorRenderState hudArmorRenderState;
          if ((hudArmorRenderState = (HudArmorRenderState) this.fastArrayList2.getObject(index3))
                  .count
              > 0) {
            float quotient = (float) this.getInt(hudArmorRenderState) / hudArmorRenderState.count;
          }

          int intValue11 =
              super.hud.booleanSetting17.isActive()
                      && hudArmorRenderState.count > 0
                      && this.getInt(hudArmorRenderState) < index2
                  ? 1
                  : 0;
          int intValue12;
          int intValue13;
          if (this.isValid()) {
            intValue12 = total;
            intValue13 = total + hudArmorRenderState.length;
          } else {
            intValue13 = total;
            intValue12 = total - hudArmorRenderState.length;
          }

          int intValue14 = total2;
          int sum3 = total2 + hudArmorRenderState.capacity;
          if (intValue8 == 0) {
            float floatValue3 = intValue12;
            float floatValue4 = total2;
            float floatValue5 = intValue13;
            float floatValue6 = sum3;
            int intValue15 =
                OverlayRenderMetrics.createInt(intValue6, intValue6, intValue6, intValue6);
            int height2 = super.hud.colorSetting8.height;
            uiRenderHelper.writeFloat(
                floatValue3, floatValue4, floatValue5, floatValue6, intValue15, height2);
          }

          if (intValue11 != 0) {
            intValue11 = HudPotionEffectsElement.getInt();
            if (intValue8 != 0) {
              if (intValue != 0) {
                if (index3 == this.fastArrayList2.getIndex() - 1) {}
              } else {
                this.fastArrayList2.getIndex();
              }
            }

            float floatValue7 = intValue12;
            float floatValue8 = total2;
            int intValue16 = (int) (intValue2 / 1.75F);
            uiRenderHelper.applyFloat(floatValue7, floatValue8, intValue2, intValue16, intValue11);
            if (super.hud.booleanSetting18.isActive() && address2 - this.address >= 1000L) {
              MinecraftGameBridge.updateFloat(0.75F, 1.15F);
              this.address = address2;
            }
          }

          if (intValue != 0) {
            intValue11 = this.isValid() ? intValue12 : intValue13 - intValue2;
            sum3 = total2 + (hudArmorRenderState.capacity - intValue2) / 2;
          } else {
            intValue11 = intValue12 + (hudArmorRenderState.length - intValue2) / 2;
            sum3 = total2;
          }

          UiItemRenderer uiItemRenderer2 = this.uiItemRenderer;
          RenderHelper renderHelper = uiRenderHelper.getRenderHelper();
          float floatValue9 = intValue11;
          float floatValue10 = sum3;
          float floatValue11;
          float floatValue12 = floatValue11 = intValue2;
          float floatValue13 = floatValue9;
          Object object = hudArmorRenderState.object;
          uiItemRenderer2.applyRenderHelper(
              renderHelper, object, floatValue13, floatValue10, floatValue12, floatValue11);
          if (hudArmorRenderState.protectedStringBuilder.getInt() > 0) {
            int intValue17 =
                this.bitmapFontRenderer.getInt(hudArmorRenderState.protectedStringBuilder);
            int intValue18 = super.hud.modeSetting16.getInt();
            int intValue19;
            int intValue20;
            if (intValue == 0) {
              intValue19 = intValue11 + (intValue2 - intValue17) / 2;
              if (intValue18 == 0) {
                intValue20 = sum3 - intValue4 - intValue5;
              } else if (intValue18 == 1) {
                intValue20 = sum3 + intValue2 + intValue4;
              } else {
                intValue20 = sum3 + (intValue2 - intValue5) / 2;
              }
            } else {
              intValue20 = sum3 + (intValue2 - intValue5) / 2;
              if (intValue18 == 0) {
                intValue19 = intValue11 - intValue4 - intValue17;
              } else if (intValue18 == 1) {
                intValue19 = intValue11 + intValue2 + intValue4;
              } else {
                intValue19 = intValue11 + (intValue2 - intValue17) / 2;
              }
            }

            float index4 = hudArmorRenderState.index;
            float count = hudArmorRenderState.count;
            float floatValue14;
            float floatValue15;
            float floatValue16;
            float floatValue17;
            float floatValue18;
            float floatValue19;
            if (super.hud.booleanSetting16.isActive()) {
              int intValue21;
              floatValue14 =
                  ((intValue21 = NameTags.createInt(count, count - index4)) >> 16 & 0xFF) / 255.0F;
              floatValue17 = (intValue21 >> 8 & 0xFF) / 255.0F;
              floatValue18 = (intValue21 & 0xFF) / 255.0F;
              floatValue19 = MathHelper.computeFloat(0.0F, floatValue14 - 0.7F);
              floatValue15 = MathHelper.computeFloat(0.0F, floatValue17 - 0.7F);
              floatValue16 = MathHelper.computeFloat(0.0F, floatValue18 - 0.7F);
            } else {
              floatValue14 = 1.0F;
              floatValue17 = 1.0F;
              floatValue18 = 1.0F;
              floatValue19 = 0.3F;
              floatValue15 = 0.3F;
              floatValue16 = 0.3F;
            }

            int floatValue20 =
                0xFF000000
                    | (int) (floatValue16 * 255.0F) << 16
                    | (int) (floatValue15 * 255.0F) << 8
                    | (int) (floatValue19 * 255.0F);
            intValue17 =
                0xFF000000
                    | (int) (floatValue18 * 255.0F) << 16
                    | (int) (floatValue17 * 255.0F) << 8
                    | (int) (floatValue14 * 255.0F);
            if (super.hud.booleanSetting26.isActive()) {
              uiRenderHelper.applyAbstractFontRender(
                  this.bitmapFontRenderer,
                  hudArmorRenderState.protectedStringBuilder,
                  intValue19 + intValue7,
                  intValue20 + intValue7,
                  ClickGuiTheme.createInt(-1, (float) floatValue20));
            }

            uiRenderHelper.applyAbstractFontRender(
                this.bitmapFontRenderer,
                hudArmorRenderState.protectedStringBuilder,
                intValue19,
                intValue20,
                intValue17);
          }

          if (super.hud.modeSetting15.getInt() == 3) {
            float index5 = hudArmorRenderState.index;
            float count2 = hudArmorRenderState.count;
            if (index5 > 0.0F) {
              float floatValue21 = MathHelper.computeFloat(0.0F, (count2 - index5) / count2);
              float difference = 13.0F - index5 * 13.0F / count2;
              int intValue22 = ModuleFactory.createInt(floatValue21 / 3.0F, 1.0F, 1.0F);
              float sum4 = intValue11 + 0.125F * intValue2;
              float sum5 = sum3 + 0.8125F * intValue2;
              floatValue9 = intValue11 + 0.9375F * intValue2;
              float sum6 = sum3 + 0.9375F * intValue2;
              float floatValue22 = floatValue9;
              float floatValue23 = sum5;
              uiRenderHelper.updateFloat(sum4, floatValue23, floatValue22, sum6, -16777216);
              count2 = (intValue22 >> 16 & 0xFF) / 255.0F;
              float quotient2 = (intValue22 >> 8 & 0xFF) / 255.0F;
              index5 = (intValue22 & 0xFF) / 255.0F;
              int intValue23 =
                  0xFF000000
                      | (int) (index5 * 255.0F) << 16
                      | (int) (quotient2 * 255.0F) << 8
                      | (int) (count2 * 255.0F);
              float sum7 = intValue11 + 0.125F * intValue2;
              sum5 = sum3 + 0.8125F * intValue2;
              floatValue9 = intValue11 + (0.125F * intValue2 + difference / 16.0F * intValue2);
              float sum8 = sum3 + 0.875F * intValue2;
              float floatValue24 = floatValue9;
              uiRenderHelper.updateFloat(sum7, sum5, floatValue24, sum8, intValue23);
            }
          }

          for (int index6 = 0; index6 < hudArmorRenderState.delay; index6++) {
            int intValue24 =
                this.bitmapFontRenderer.getInt(hudArmorRenderState.protectedStringBuilder2);
            int intValue25;
            int intValue26;
            if (intValue != 0) {
              if (this.isValid()) {
                intValue25 = intValue12 + intValue2 + intValue4;
              } else {
                intValue25 = intValue13 - intValue2 - intValue4 - intValue24;
              }

              intValue26 =
                  intValue14
                      + (hudArmorRenderState.capacity - hudArmorRenderState.delay * intValue5) / 2
                      + index6 * intValue5;
            } else {
              intValue25 = intValue12 + (hudArmorRenderState.length - intValue24) / 2;
              intValue26 = intValue14 + intValue2 + intValue4 + index6 * intValue5;
            }

            if (super.hud.booleanSetting26.isActive()) {
              uiRenderHelper.applyAbstractFontRender(
                  this.bitmapFontRenderer,
                  hudArmorRenderState.protectedStringBuilder2,
                  intValue25 + intValue7,
                  intValue26 + intValue7,
                  ClickGuiTheme.createInt(-1, super.hud.floatSetting12.getX()));
            }

            uiRenderHelper.applyAbstractFontRender(
                this.bitmapFontRenderer,
                hudArmorRenderState.protectedStringBuilder2,
                intValue25,
                intValue26,
                -1);
          }

          if (intValue != 0) {
            total2 += hudArmorRenderState.capacity + intValue3;
          } else if (this.isValid()) {
            total += hudArmorRenderState.length + intValue3;
          } else {
            total -= hudArmorRenderState.length + intValue3;
          }
        }
      }
    }
  }
}
