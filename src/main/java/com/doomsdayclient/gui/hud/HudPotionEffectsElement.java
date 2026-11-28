package com.doomsdayclient.gui.hud;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.OverlayRenderMetrics;
import com.doomsdayclient.mc.effect.PotionEffectAccess;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.registry.BuiltinRegistries;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.module.render.NameTags;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public class HudPotionEffectsElement extends HudElement {
  private UiItemRenderer uiItemRenderer;
  private BitmapFontRenderer bitmapFontRenderer;
  private PotionEffectAccess potionEffectAccess = PotionEffectAccess.getPotionEffectAccess();
  private FastArrayList fastArrayList2 = new FastArrayList();
  private ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  private int count = 0;
  private long address;
  private long handle;
  private static double x = 0.0;
  private static long timestamp = DoomsDay.getLong();

  public HudPotionEffectsElement(Hud hud2) {
    super(hud2);
  }

  public final void clearState() {
    super.modeSetting = super.hud.modeSetting11;
    super.modeSetting2 = super.hud.modeSetting12;
    super.intSetting = super.hud.intSetting12;
    super.intSetting2 = super.hud.intSetting13;
    super.booleanSetting = super.hud.booleanSetting9;
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.refresh();
    this.fastArrayList2.update();
    int offset2 = 0;
    int intValue =
        ModuleFactory.getInt(
            super.hud.buttonSetting3.getFontDescriptor2().count * uiRenderHelper.x);
    RegistryAccessor.processObject(
        super.hud.moduleManager.minecraftBridge.minecraftClientAccess.readObject(),
        this.fastArrayList2);
    if (this.fastArrayList2.getIndex() == 0) {
      ;
    }

    if (this.uiItemRenderer == null) {
      this.uiItemRenderer = super.moduleManager.bitmapFontInstance.getUiItemRenderer(5.0F);
    }

    if (this.bitmapFontRenderer == null) {
      this.bitmapFontRenderer =
          super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
              super.hud.buttonSetting3.getFontDescriptor2().appendFloat(intValue),
              super.hud.buttonSetting3.getProtectedStrings2());
    }

    if (!this.bitmapFontRenderer
        .getFontDescriptor()
        .matchesProtectedString(
            super.hud.buttonSetting3.getFontDescriptor2().protectedString,
            super.hud.buttonSetting3.getFontDescriptor2().index,
            intValue)) {
      this.bitmapFontRenderer.applyFontDescriptor(
          super.hud.buttonSetting3.getFontDescriptor2().appendFloat(intValue));
      this.bitmapFontRenderer.setProtectedStringArray(
          super.hud.buttonSetting3.getProtectedStrings2());
    }

    if (this.fastArrayList2.getIndex() != 0) {
      intValue = ModuleFactory.getInt(super.hud.floatSetting3.getX() * uiRenderHelper.x);
      int intValue2 = ModuleFactory.getInt(super.hud.floatSetting8.getX() * uiRenderHelper.x);
      int intValue3 =
          MathHelper.createInt(
              intValue, ModuleFactory.getInt(super.hud.floatSetting4.getX() * uiRenderHelper.x));
      int quotient = (intValue - intValue3) / 2;
      int intValue4 = this.bitmapFontRenderer.getInt();
      int quotient2 = (intValue - (intValue4 << 1)) / 2;

      for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
        BuiltinRegistries builtinRegistries =
            (BuiltinRegistries) this.fastArrayList2.getObject(index2);
        if (super.hud.booleanSetting13.isActive() && super.hud.booleanSetting14.isActive()) {
          builtinRegistries
              .protectedStringBuilder
              .appendProtectedCharSeque(builtinRegistries.protectedString)
              .appendChar(' ')
              .appendInt(builtinRegistries.width + 1);
        } else if (super.hud.booleanSetting13.isActive()) {
          builtinRegistries.protectedStringBuilder.appendProtectedCharSeque(
              builtinRegistries.protectedString);
        } else if (super.hud.booleanSetting14.isActive()) {
          builtinRegistries.protectedStringBuilder.appendInt(builtinRegistries.width + 1);
        }

        if (super.hud.booleanSetting12.isActive()) {
          if (super.hud.modeSetting13.getInt() == 0) {
            if (builtinRegistries.protectedStringBuilder.getInt() > 0) {
              builtinRegistries.protectedStringBuilder.appendChar(' ');
            }

            NameTags.createProtectedCharSeque(
                builtinRegistries.height, builtinRegistries.protectedStringBuilder);
          } else {
            NameTags.createProtectedCharSeque(
                builtinRegistries.height, builtinRegistries.protectedStringBuilder2);
          }
        }

        builtinRegistries.index =
            MathHelper.computeInt(
                this.bitmapFontRenderer.getInt(builtinRegistries.protectedStringBuilder),
                this.bitmapFontRenderer.getInt(builtinRegistries.protectedStringBuilder2));
        if (super.hud.booleanSetting13.isActive() && super.hud.booleanSetting14.isActive()) {
          builtinRegistries.count = builtinRegistries.index;
        } else {
          builtinRegistries.count =
              this.bitmapFontRenderer.getInt(
                  this.protectedStringBuilder
                      .append2()
                      .appendProtectedCharSeque(builtinRegistries.protectedString)
                      .appendChar(' ')
                      .appendInt(builtinRegistries.width + 1));
        }

        int x2 = 0;
        if (builtinRegistries.protectedStringBuilder.getInt() > 0
            && builtinRegistries.protectedStringBuilder2.getInt() > 0) {
          x2 = (intValue - (intValue4 << 1)) / 2;
        } else if (builtinRegistries.protectedStringBuilder.getInt() > 0
            || builtinRegistries.protectedStringBuilder2.getInt() > 0) {
          x2 = (intValue - intValue4) / 2;
        }

        builtinRegistries.x = x2;
        builtinRegistries.color =
            intValue2 + quotient + intValue3 + quotient + builtinRegistries.index + quotient2;
        if (builtinRegistries.color > offset2) {
          offset2 = builtinRegistries.color;
        }
      }

      super.offset = offset2;
      int intValue5 = ModuleFactory.getInt(super.hud.floatSetting6.getX() * uiRenderHelper.x);
      super.delay =
          intValue * this.fastArrayList2.getIndex()
              + intValue5 * (this.fastArrayList2.getIndex() - 1);
    }
  }

  @Override
  public final void applyUiRenderHelper(UiRenderHelper uiRenderHelper) {
    if (!super.enabled) {
      super.enabled = true;
      if (super.hud.booleanSetting9.isActive()) {
        int intValue = ModuleFactory.getInt(super.hud.floatSetting3.getX() * uiRenderHelper.x);
        int intValue2 = ModuleFactory.getInt(super.hud.floatSetting6.getX() * uiRenderHelper.x);
        int intValue3 = ModuleFactory.getInt(super.hud.floatSetting8.getX() * uiRenderHelper.x);
        int intValue4 = ModuleFactory.getInt(super.hud.floatSetting5.getX() * uiRenderHelper.x);
        int count2 =
            MathHelper.createInt(
                intValue, ModuleFactory.getInt(super.hud.floatSetting4.getX() * uiRenderHelper.x));
        int quotient = (intValue - count2) / 2;
        int quotient2 = (intValue - count2) / 2;
        int intValue5 = ModuleFactory.getInt(super.hud.floatSetting7.getX() * uiRenderHelper.x);
        int intValue6 = this.bitmapFontRenderer.getInt();
        int quotient3 = (intValue - (intValue6 << 1)) / 2;
        long address2 = super.hud.getLong();
        if (count2 != this.count) {
          this.address = address2;
          this.count = count2;
        }

        int index2 = uiRenderHelper.getRenderHelper().index;
        int count3 = uiRenderHelper.getRenderHelper().count;
        int total = this.createInt(index2, super.offset);
        int height;
        if (this.isReady()) {
          height = this.computeInt(count3, intValue * this.fastArrayList2.getIndex());
        } else if (super.length == 4) {
          int intValue7 =
              MathHelper.computeInt(0, intValue2 * (this.fastArrayList2.getIndex() - 1));
          height =
              this.computeInt(count3, intValue * this.fastArrayList2.getIndex())
                  - intValue * this.fastArrayList2.getIndex()
                  - intValue7 / 2;
        } else {
          int intValue8 =
              MathHelper.computeInt(0, intValue2 * (this.fastArrayList2.getIndex() - 1));
          height =
              this.computeInt(count3, intValue * this.fastArrayList2.getIndex())
                  - intValue * this.fastArrayList2.getIndex()
                  - intValue8;
        }

        this.fastArrayList2.setIndexPredicate(new PotionEffectSortPredicate(this));
        int offset2 = total;
        total = height;

        for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
          BuiltinRegistries builtinRegistries =
              (BuiltinRegistries) this.fastArrayList2.getObject(index3);
          if (!this.isValid()) {
            builtinRegistries.capacity = offset2 - intValue3;
            builtinRegistries.offset = offset2;
            builtinRegistries.size = offset2 - builtinRegistries.color;
            builtinRegistries.delay = builtinRegistries.size + quotient;
            builtinRegistries.ticks = builtinRegistries.delay + count2 + quotient;
            if (super.hud.booleanSetting11.isActive()) {
              builtinRegistries.length =
                  builtinRegistries.ticks + builtinRegistries.index + quotient3;
              builtinRegistries.size = offset2 - super.offset;
            } else {
              builtinRegistries.length =
                  builtinRegistries.ticks + builtinRegistries.index + quotient3;
            }
          } else {
            builtinRegistries.capacity = offset2;
            builtinRegistries.offset = offset2 + intValue3;
            builtinRegistries.size = builtinRegistries.offset;
            builtinRegistries.delay = builtinRegistries.size + quotient;
            builtinRegistries.ticks = builtinRegistries.delay + count2 + quotient;
            if (super.hud.booleanSetting11.isActive()) {
              builtinRegistries.length = builtinRegistries.size + super.offset - intValue3;
            } else {
              builtinRegistries.length =
                  builtinRegistries.ticks + builtinRegistries.index + quotient3;
            }
          }
        }

        height = super.hud.argbColorSetting.colorSetting.height;
        int height2 = super.hud.argbColorSetting.colorSetting2.height;

        for (int index4 = 0; index4 < this.fastArrayList2.getIndex(); index4++) {
          BuiltinRegistries builtinRegistries2 =
              (BuiltinRegistries) this.fastArrayList2.getObject(index4);
          int height3 = total + intValue;
          int sum = total + quotient2;
          int intValue9;
          int intValue10;
          if (builtinRegistries2.protectedStringBuilder.getInt() > 0
              && builtinRegistries2.protectedStringBuilder2.getInt() > 0) {
            intValue10 = (intValue9 = total + builtinRegistries2.x) + intValue6;
          } else if (builtinRegistries2.protectedStringBuilder.getInt() > 0) {
            intValue9 = total + builtinRegistries2.x;
            intValue10 = 0;
          } else if (builtinRegistries2.protectedStringBuilder2.getInt() > 0) {
            intValue10 = total + builtinRegistries2.x;
            intValue9 = 0;
          } else {
            intValue9 = 0;
            intValue10 = 0;
          }

          int length2 = 0;
          int length3 = 0;
          int size2 = 0;
          int size3 = 0;
          if (index4 < this.fastArrayList2.getIndex() - 1) {
            length2 = ((BuiltinRegistries) this.fastArrayList2.getObject(index4 + 1)).length;
            size2 = ((BuiltinRegistries) this.fastArrayList2.getObject(index4 + 1)).size;
          }

          if (index4 > 0) {
            length3 = ((BuiltinRegistries) this.fastArrayList2.getObject(index4 - 1)).length;
            size3 = ((BuiltinRegistries) this.fastArrayList2.getObject(index4 - 1)).size;
          }

          int intValue11 = intValue5;
          int intValue12 = intValue5;
          int intValue13 = intValue5;
          int intValue14 = intValue5;
          if (intValue2 == 0) {
            if (!this.isValid()) {
              length2 = ModuleFactory.computeInt(intValue5, size2 - builtinRegistries2.size);
              length3 = ModuleFactory.computeInt(intValue5, size3 - builtinRegistries2.size);
              length2 = ModuleFactory.createInt(length2, 0);
              length3 = ModuleFactory.createInt(length3, 0);
              if (index4 == 0) {
                length3 = intValue5;
              }

              if (index4 == this.fastArrayList2.getIndex() - 1) {
                length2 = intValue5;
              }

              if (total == 0) {
                length3 = 0;
              }

              intValue11 = length3;
              intValue13 = length2;
              intValue14 = 0;
              intValue12 = 0;
              if (index4 == 0) {
                intValue12 = intValue5;
              }

              if (index4 == this.fastArrayList2.getIndex() - 1) {
                intValue14 = intValue5;
              }
            } else {
              length2 = ModuleFactory.computeInt(intValue5, builtinRegistries2.length - length2);
              length3 = ModuleFactory.computeInt(intValue5, builtinRegistries2.length - length3);
              length2 = ModuleFactory.createInt(length2, 0);
              length3 = ModuleFactory.createInt(length3, 0);
              if (total == 0) {
                length3 = 0;
              }

              intValue12 = length3;
              intValue14 = length2;
              intValue13 = 0;
              intValue11 = 0;
              if (index4 == 0) {
                intValue11 = intValue5;
              }

              if (index4 == this.fastArrayList2.getIndex() - 1) {
                intValue13 = intValue5;
              }
            }
          }

          if (builtinRegistries2.size == 0) {
            intValue11 = 0;
            intValue13 = 0;
          }

          if (builtinRegistries2.length == index2) {
            intValue12 = 0;
            intValue14 = 0;
          }

          if (total == 0) {
            intValue12 = 0;
            intValue11 = 0;
          }

          if (height3 == count3) {
            intValue14 = 0;
            intValue13 = 0;
          }

          length2 = intValue11;
          length3 = intValue12;
          size2 = intValue13;
          size3 = intValue14;
          if (intValue3 > 0) {
            if (this.isValid()) {
              length2 = 0;
              size2 = 0;
            } else {
              length3 = 0;
              size3 = 0;
            }
          }

          length2 = OverlayRenderMetrics.createInt(length2, length3, size3, size2);
          float floatValue6 = builtinRegistries2.size;
          float floatValue5 = total;
          float floatValue4 = builtinRegistries2.length;
          float floatValue3 = height3;
          int height4 = super.hud.colorSetting7.height;
          uiRenderHelper.writeFloat(
              floatValue6, floatValue5, floatValue4, floatValue3, length2, height4);
          offset2 = MathHelper.createInt(intValue11, intValue3 / 2);
          height3 = MathHelper.createInt(intValue12, intValue3 / 2);
          length2 = MathHelper.createInt(intValue13, intValue3 / 2);
          length3 = MathHelper.createInt(intValue14, intValue3 / 2);
          if (intValue3 > 0) {
            if (!this.isValid()) {
              offset2 = 0;
              length2 = 0;
            } else {
              height3 = 0;
              length3 = 0;
            }

            if (builtinRegistries2.offset == index2) {
              height3 = 0;
              length3 = 0;
            }

            if (builtinRegistries2.capacity == 0) {
              offset2 = 0;
              length2 = 0;
            }
          }

          length2 = OverlayRenderMetrics.createInt(offset2, height3, length3, length2);
          if (index4 % 2 == 0) {
            float floatValue9 = builtinRegistries2.capacity;
            float floatValue8 = total;
            float floatValue7 = builtinRegistries2.offset;
            float sum2 = total + intValue;
            uiRenderHelper.createFloat(
                floatValue9, floatValue8, floatValue7, sum2, length2, height, height2);
          } else {
            float floatValue12 = builtinRegistries2.capacity;
            float floatValue11 = total;
            float floatValue10 = builtinRegistries2.offset;
            float sum3 = total + intValue;
            uiRenderHelper.createFloat(
                floatValue12, floatValue11, floatValue10, sum3, length2, height2, height);
          }

          if (address2 - this.address > 200L) {
            uiRenderHelper.updateInt(builtinRegistries2.delay, sum, count2, 4, 1996488704);
          }

          if (address2 - this.address > 500L) {
            offset2 = 0;
            if (builtinRegistries2.height < 1200) {
              offset2 =
                  MathHelper.createInt(
                      360, 360 - MathHelper.getInt(360.0F * (builtinRegistries2.height / 1200.0F)));
            }

            if (builtinRegistries2.height < 200) {
              height3 = builtinRegistries2.height;
              length2 = 10 - height3 / 20;
              height3 =
                  (int)
                      (ModuleFactory.computeFloat(
                              (float)
                                  (ModuleFactory.computeFloat(
                                          height3 / 10.0F / 5.0F * 0.5F, 0.0F, 0.5F)
                                      + MathHelper.getDouble14(height3 * (float) Math.PI / 5.0F)
                                          * ModuleFactory.computeFloat(
                                              length2 / 10.0F * 0.25F, 0.0F, 0.25F)),
                              0.0F,
                              1.0F)
                          * 255.0F);
              height3 = 0xFF | height3 << 24;
              float floatValue14 = builtinRegistries2.delay;
              float floatValue13 = sum;
              int intValue15 = (int) (count2 / 1.75F);
              uiRenderHelper.applyFloat(floatValue14, floatValue13, count2, intValue15, height3);
            }

            uiRenderHelper.applyFloat(builtinRegistries2.delay, sum, count2, offset2);
            if (super.hud.booleanSetting10.isActive()) {
              height3 = builtinRegistries2.y;
              if (super.hud.longSetting.matchesInt(height3)
                  && builtinRegistries2.height < 60
                  && address2 - this.handle >= 1000L) {
                MinecraftGameBridge.updateFloat(0.75F, 1.8F);
                this.handle = address2;
              }
            }
          }

          if (intValue4 > 0) {
            UiItemRenderer uiItemRenderer2 = this.uiItemRenderer;
            RenderHelper renderHelper = uiRenderHelper.getRenderHelper();
            float floatValue18 = builtinRegistries2.delay + (count2 - intValue4) / 2;
            float floatValue17 = sum + (count2 - intValue4) / 2;
            float floatValue15;
            float floatValue16 = floatValue15 = intValue4;
            Object object = builtinRegistries2.object;
            uiItemRenderer2.updateRenderHelper(
                renderHelper, object, floatValue18, floatValue17, floatValue16, floatValue15);
          }

          if (builtinRegistries2.protectedStringBuilder.getInt() > 0) {
            uiRenderHelper.applyAbstractFontRender(
                this.bitmapFontRenderer,
                builtinRegistries2.protectedStringBuilder,
                builtinRegistries2.ticks,
                intValue9,
                -1);
          }

          if (builtinRegistries2.protectedStringBuilder2.getInt() > 0) {
            uiRenderHelper.applyAbstractFontRender(
                this.bitmapFontRenderer,
                builtinRegistries2.protectedStringBuilder2,
                builtinRegistries2.ticks,
                intValue10,
                -1);
          }

          total += intValue + intValue2;
        }
      }
    }
  }

  public static int getInt() {
    float doubleValue;
    if ((doubleValue = MathHelper.computeFloat(0.0F, MathHelper.createFloat(1.0F, 0.15F)))
        == 0.0F) {
      timestamp = DoomsDay.getLong();
      return 255;
    } else {
      long timestamp2;
      long difference = (timestamp2 = DoomsDay.getLong()) - timestamp;
      timestamp = timestamp2;
      double quotient = MathHelper.getDouble9(6.0) / MathHelper.getDouble9(10.0);
      double product = 3000.0 * MathHelper.createDouble((double) doubleValue, quotient);
      double quotient2 = 1.0 / product;
      x += difference * quotient2;

      while (x >= 1.0) {
        x--;
      }

      double doubleValue2;
      if (x < 0.4) {
        doubleValue2 = MathHelper.getDouble13(x / 0.4 * Math.PI / 2.0);
      } else {
        doubleValue2 = MathHelper.getDouble14((x - 0.4) / 0.6 * Math.PI / 2.0);
      }

      int intValue = (int) (doubleValue2 * 255.0);
      return 0xFF | intValue << 24;
    }
  }
}
