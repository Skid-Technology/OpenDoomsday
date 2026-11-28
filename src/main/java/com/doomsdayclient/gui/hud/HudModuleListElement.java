package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.OverlayRenderMetrics;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.HudModuleHelper;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public class HudModuleListElement extends HudElement {
  private long address;
  private FontDescriptor fontDescriptor;
  private int count;
  private int color = 0;
  private FastArrayList fastArrayList2 = new FastArrayList();

  public HudModuleListElement(Hud hud2) {
    super(hud2);
  }

  public final void clearState() {
    super.modeSetting = super.hud.modeSetting4;
    super.modeSetting2 = super.hud.modeSetting5;
    super.intSetting = super.hud.intSetting3;
    super.intSetting2 = super.hud.intSetting4;
    super.booleanSetting = super.hud.booleanSetting2;
  }

  private void setFastArrayList(FastArrayList fastArrayList3) {
    if (super.hud.modeSetting.getInt() == 0) {
      if (this.isReady()) {
        this.applyFastArrayList(fastArrayList3);
      } else if (this.isSupported()) {
        this.onFastArrayList(fastArrayList3);
      } else {
        this.applyFastArrayList(fastArrayList3);
      }
    } else if (super.hud.modeSetting.getInt() == 1) {
      this.applyFastArrayList(fastArrayList3);
    } else {
      if (super.hud.modeSetting.getInt() == 2) {
        this.onFastArrayList(fastArrayList3);
      }
    }
  }

  private void applyFastArrayList(FastArrayList fastArrayList3) {
    int count2 = fastArrayList3.getIndex();

    for (int index2 = 1; index2 < count2; index2++) {
      HudModuleHelper hudModuleHelper = (HudModuleHelper) fastArrayList3.getObject(index2);

      int total;
      for (total = index2 - 1;
          total >= 0
              && ((HudModuleHelper) fastArrayList3.getObject(total)).index < hudModuleHelper.index;
          total += -1) {
        fastArrayList3.createObject(total + 1, (HudModuleHelper) fastArrayList3.getObject(total));
      }

      fastArrayList3.createObject(total + 1, hudModuleHelper);
    }
  }

  private void onFastArrayList(FastArrayList fastArrayList3) {
    int count2 = fastArrayList3.getIndex();

    for (int index2 = 1; index2 < count2; index2++) {
      HudModuleHelper hudModuleHelper = (HudModuleHelper) fastArrayList3.getObject(index2);

      int total;
      for (total = index2 - 1;
          total >= 0
              && ((HudModuleHelper) fastArrayList3.getObject(total)).index > hudModuleHelper.index;
          total += -1) {
        fastArrayList3.createObject(total + 1, (HudModuleHelper) fastArrayList3.getObject(total));
      }

      fastArrayList3.createObject(total + 1, hudModuleHelper);
    }
  }

  private void setAbstractFontRender(AbstractFontRenderer abstractFontRender) {
    byte byteValue = 0;
    if (super.fastArrayList.getIndex() == super.moduleManager.fastArrayList.getIndex()) {
      for (int index2 = 0; index2 < super.fastArrayList.getIndex(); index2++) {
        HudModuleHelper hudModuleHelper = (HudModuleHelper) super.fastArrayList.getObject(index2);
        int index3;
        if ((index3 = abstractFontRender.getInt(hudModuleHelper.moduleFactory.protectedString))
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
            abstractFontRender.getInt(moduleFactory.protectedString);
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
    int intValue =
        ModuleFactory.getInt(super.hud.buttonSetting.getFontDescriptor2().count * uiRenderHelper.x);
    AbstractFontRenderer abstractFontRender =
        super.moduleManager.bitmapFontInstance.createAbstractFontRender(
            super.hud.buttonSetting.getFontDescriptor2(),
            super.hud.buttonSetting.getProtectedStrings2(),
            intValue);
    if (this.fontDescriptor != abstractFontRender.getFontDescriptor()) {
      this.setAbstractFontRender(abstractFontRender);
      this.fontDescriptor = abstractFontRender.getFontDescriptor();
      this.address = address2;
    }

    if (address2 - this.address > 1500L) {
      this.setAbstractFontRender(abstractFontRender);
      this.address = address2;
    }

    if (this.count != super.hud.modeSetting.getInt() || this.color != super.length) {
      this.setFastArrayList(super.fastArrayList);
      this.count = super.hud.modeSetting.getInt();
      this.color = super.length;
    }

    int offset2 = 0;
    int count2 = 0;

    for (int index2 = 0; index2 < super.fastArrayList.getIndex(); index2++) {
      HudModuleHelper hudModuleHelper;
      ModuleFactory moduleFactory;
      if ((moduleFactory =
                  (hudModuleHelper = (HudModuleHelper) super.fastArrayList.getObject(index2))
                      .moduleFactory)
              .initialized
          && moduleFactory.booleanSetting != null
          && moduleFactory.booleanSetting.isActive()) {
        int total = hudModuleHelper.index;
        if (super.hud.modeSetting2.getInt() == 1 || super.hud.modeSetting2.getInt() == 2) {
          int index3 = super.hud.intSetting2.getIndex();
          total += index3;
        }

        if (total > offset2) {
          offset2 = total;
        }

        count2++;
      }
    }

    int index4 = abstractFontRender.getInt();
    if (!super.hud.intSetting5.isActive()) {
      index4 = super.hud.intSetting5.getIndex();
    }

    super.offset = offset2;
    super.delay = index4 * count2;
  }

  @Override
  public final void applyUiRenderHelper(UiRenderHelper uiRenderHelper) {
    if (!super.enabled) {
      super.enabled = true;
      if (super.hud.booleanSetting2.isActive()) {
        long longValue = super.hud.getLong();
        ModuleManager moduleManager2 = super.hud.moduleManager;
        int intValue =
            ModuleFactory.getInt(
                super.hud.buttonSetting.getFontDescriptor2().count * uiRenderHelper.x);
        AbstractFontRenderer abstractFontRender =
            moduleManager2.bitmapFontInstance.createAbstractFontRender(
                super.hud.buttonSetting.getFontDescriptor2(),
                super.hud.buttonSetting.getProtectedStrings2(),
                intValue);
        if (uiRenderHelper.x / 3.0F <= 0.0F) {
          intValue = 1;
        } else {
          intValue = ModuleFactory.getInt(uiRenderHelper.x / 3.0F);
        }

        int intValue2;
        int index2 = intValue2 = abstractFontRender.getInt();
        if (!super.hud.intSetting5.isActive()) {
          index2 = super.hud.intSetting5.getIndex();
        }

        int index3 = uiRenderHelper.getRenderHelper().index;
        int count2 = uiRenderHelper.getRenderHelper().count;
        HudModuleHelper hudModuleHelper = null;
        int count3 = 0;
        int size2 = this.createInt(index3, super.offset);
        int selector;
        float quotient =
            (selector = MathHelper.createInt(super.hud.intSetting.getIndex(), 30)) / 2.0F;

        for (int index4 = 0; index4 < super.fastArrayList.getIndex(); index4++) {
          HudModuleHelper hudModuleHelper2;
          ModuleFactory moduleFactory =
              (hudModuleHelper2 = (HudModuleHelper) super.fastArrayList.getObject(index4))
                  .moduleFactory;
          if (hudModuleHelper != null) {
            hudModuleHelper.hudModuleHelper = null;
          }

          if (moduleFactory.initialized
              && moduleFactory.booleanSetting != null
              && moduleFactory.booleanSetting.isActive()) {
            int index5 = hudModuleHelper2.index;
            int total = hudModuleHelper2.index;
            if (super.hud.modeSetting2.getInt() == 1 || super.hud.modeSetting2.getInt() == 2) {
              int index6 = super.hud.intSetting2.getIndex();
              total += index6;
            }

            if (this.isValid()) {
              hudModuleHelper2.size = size2;
              hudModuleHelper2.length = size2 + total;
            } else {
              hudModuleHelper2.size = size2 - total;
              hudModuleHelper2.length = size2;
            }

            hudModuleHelper2.count = hudModuleHelper2.size + (total - index5) / 2;
            if (hudModuleHelper != null) {
              hudModuleHelper.hudModuleHelper = hudModuleHelper2;
            }

            hudModuleHelper = hudModuleHelper2;
            count3++;
          }
        }

        int intValue3;
        if (this.isReady()) {
          intValue3 = this.computeInt(count2, super.delay);
        } else {
          intValue3 = this.computeInt(count2, super.delay) - super.delay;
        }

        int capacity2 = intValue3;
        byte byteValue = 1;

        for (int index7 = 0; index7 < super.fastArrayList.getIndex(); index7++) {
          HudModuleHelper hudModuleHelper3;
          ModuleFactory moduleFactory2;
          if ((moduleFactory2 =
                      (hudModuleHelper3 = (HudModuleHelper) super.fastArrayList.getObject(index7))
                          .moduleFactory)
                  .initialized
              && moduleFactory2.booleanSetting != null
              && moduleFactory2.booleanSetting.isActive()) {
            hudModuleHelper3.capacity = capacity2;
            int index8 = hudModuleHelper3.index;
            size2 =
                hudModuleHelper3.hudModuleHelper == null
                    ? 0
                    : hudModuleHelper3.hudModuleHelper.index;
            intValue3 = hudModuleHelper3.hudModuleHelper == null ? 1 : 0;
            if (super.hud.modeSetting2.getInt() == 1) {
              float size3 = hudModuleHelper3.size;
              float length2 = hudModuleHelper3.length;
              float difference = hudModuleHelper3.capacity + intValue - quotient;
              float floatValue;
              switch (selector) {
                case 0:
                  floatValue = difference + index2 + quotient * 2.0F;
                  break;
                case 1:
                  floatValue = difference + index2 + (quotient + 0.88F) * 2.0F;
                  break;
                case 2:
                  floatValue = difference + index2 + (quotient + 0.5F) * 2.0F;
                  break;
                case 3:
                  floatValue = difference + index2 + (quotient + 1.0F) * 2.0F;
                  break;
                case 4:
                  floatValue = difference + index2 + (quotient + 0.6F) * 2.0F;
                  break;
                case 5:
                  floatValue = difference + index2 + (quotient + 1.15F) * 2.0F;
                  break;
                case 6:
                  floatValue = difference + index2 + (quotient + 0.7F) * 2.0F;
                  break;
                case 7:
                  floatValue = difference + index2 + (quotient + 1.25F) * 2.0F;
                  break;
                case 8:
                  floatValue = difference + index2 + (quotient + 0.9F) * 2.0F;
                  break;
                case 9:
                  floatValue = difference + index2 + (quotient + 1.5F) * 2.0F;
                  break;
                case 10:
                  floatValue = difference + index2 + (quotient + 1.1F) * 2.0F;
                  break;
                case 11:
                  floatValue = difference + index2 + (quotient + 1.6F) * 2.0F;
                  break;
                case 12:
                  floatValue = difference + index2 + (quotient + 1.2F) * 2.0F;
                  break;
                case 13:
                  floatValue = difference + index2 + (quotient + 1.8F) * 2.0F;
                  break;
                case 14:
                  floatValue = difference + index2 + (quotient + 1.4F) * 2.0F;
                  break;
                case 15:
                  floatValue = difference + index2 + (quotient + 1.9F) * 2.0F;
                  break;
                default:
                  float sum = 0.076F * selector + 0.56F + (selector & 1) * 0.22F;
                  floatValue = difference + index2 + (quotient + sum) * 2.0F;
              }

              int intValue4 = HudModuleListEntry.createInt(selector, true, true);
              int height = super.hud.colorSetting2.height;
              uiRenderHelper.updateFloat(size3, difference, length2, floatValue, intValue4, height);
            } else if (super.hud.modeSetting2.getInt() == 2) {
              int intValue5 = ModuleFactory.computeInt(index8 - size2, selector);
              float size4 = hudModuleHelper3.size;
              float length3 = hudModuleHelper3.length;
              float capacity3;
              float sum2 = (capacity3 = hudModuleHelper3.capacity) + index2;
              int intValue6 = 0;
              int intValue7 = 0;
              int intValue8 = this.isValid() ? 0 : intValue5;
              int intValue9 = this.isValid() ? intValue5 : 0;
              if (byteValue != 0 && capacity3 > 0.0F) {
                if (size4 > 0.0F) {
                  intValue6 = selector;
                }

                if (length3 < index3) {
                  intValue7 = selector;
                }
              }

              if (intValue3 != 0) {
                if (sum2 >= count2) {
                  intValue9 = 0;
                  intValue8 = 0;
                } else {
                  if (size4 > 0.0F) {
                    intValue8 = selector;
                  }

                  if (length3 < index3) {
                    intValue9 = selector;
                  }
                }
              }

              int intValue10 =
                  OverlayRenderMetrics.createInt(intValue6, intValue7, intValue9, intValue8);
              int height2 = super.hud.colorSetting2.height;
              uiRenderHelper.writeFloat(size4, capacity3, length3, sum2, intValue10, height2);
            }

            byteValue = 0;
            capacity2 += index2;
          }
        }

        int count4 = 0;

        for (int index9 = 0; index9 < super.fastArrayList.getIndex(); index9++) {
          ModuleFactory moduleFactory3;
          HudModuleHelper hudModuleHelper4;
          if ((moduleFactory3 =
                      (hudModuleHelper4 = (HudModuleHelper) super.fastArrayList.getObject(index9))
                          .moduleFactory)
                  .initialized
              && moduleFactory3.booleanSetting != null
              && moduleFactory3.booleanSetting.isActive()) {
            if (super.hud.booleanSetting26.isActive()) {
              if (super.hud.modeSetting3.getInt() == 1) {
                size2 =
                    ClickGuiTheme.createInt(
                        super.hud.colorSetting3.height, super.hud.floatSetting12.getX());
              } else if (super.hud.modeSetting3.getInt() == 2) {
                size2 =
                    ClickGuiTheme.createInt(
                        this.createInt(longValue, count4, count3), super.hud.floatSetting12.getX());
              } else {
                size2 =
                    ClickGuiTheme.createInt(
                        moduleFactory3.buildInt(), super.hud.floatSetting12.getX());
              }

              uiRenderHelper.applyAbstractFontRender(
                  abstractFontRender,
                  moduleFactory3.protectedString,
                  hudModuleHelper4.count + intValue,
                  hudModuleHelper4.capacity + intValue + (index2 - intValue2) / 2,
                  size2);
            }

            if (super.hud.modeSetting3.getInt() == 1) {
              size2 = super.hud.colorSetting3.height;
            } else if (super.hud.modeSetting3.getInt() == 2) {
              size2 = this.createInt(longValue, count4, count3);
            } else {
              size2 = moduleFactory3.buildInt();
            }

            uiRenderHelper.applyAbstractFontRender(
                abstractFontRender,
                moduleFactory3.protectedString,
                hudModuleHelper4.count,
                hudModuleHelper4.capacity + (index2 - intValue2) / 2,
                size2);
            count4++;
          }
        }
      }
    }
  }

  private int createInt(long longValue, int intValue, int intValue2) {
    float quotient = super.hud.floatSetting.getX() / 1000.0F;
    float y = super.hud.floatSliderRangeSetting.y;
    float z = super.hud.floatSliderRangeSetting.z;
    if (y == z) {
      y = 0.0F;
      z = 1.0F;
    }

    if (y > z) {
      float floatValue = y;
      y = z;
      z = floatValue;
    }

    float height = super.hud.floatSliderRangeSetting.height;
    float width = super.hud.floatSliderRangeSetting.width;
    switch (super.hud.modeSetting6.getInt()) {
      case 0:
        double doubleValue = quotient;
        return HudModuleRowEntry.createInt(
            longValue, intValue, intValue2, doubleValue, width, height, y, z);
      case 1:
        double doubleValue2 = quotient;
        return HudModuleRowEntry.computeInt(
            longValue, intValue, intValue2, doubleValue2, width, height, y, z);
      case 2:
        double doubleValue3 = quotient;
        return HudModuleRowEntry.findInt(
            longValue, intValue, intValue2, doubleValue3, width, height, y, z);
      case 3:
        double doubleValue4 = quotient;
        return HudModuleRowEntry.createInt(longValue, intValue, doubleValue4, width, height, y, z);
      case 4:
        double doubleValue5 = quotient;
        return HudModuleRowEntry.readInt(
            longValue, intValue, intValue2, doubleValue5, width, height, y, z);
      case 5:
        double doubleValue6 = quotient;
        return HudModuleRowEntry.getInt(
            longValue, intValue, intValue2, doubleValue6, width, height, y, z);
      case 6:
        double doubleValue7 = quotient;
        return HudModuleRowEntry.buildInt(
            longValue, intValue, intValue2, doubleValue7, width, height, y, z);
      case 7:
        double doubleValue8 = quotient;
        return HudModuleRowEntry.createInt2(
            longValue, intValue, intValue2, doubleValue8, width, height, y, z);
      case 8:
        double doubleValue9 = quotient;
        return HudModuleRowEntry.createInt3(
            longValue, intValue, intValue2, doubleValue9, width, height, y, z);
      case 9:
        double doubleValue10 = quotient;
        return HudModuleRowEntry.createInt4(
            longValue, intValue, intValue2, doubleValue10, width, height, y, z);
      case 10:
        double doubleValue11 = quotient;
        return HudModuleRowEntry.createInt5(
            longValue, intValue, intValue2, doubleValue11, width, height, y, z);
      case 11:
        double doubleValue12 = quotient;
        return HudModuleRowEntry.createInt6(
            longValue, intValue, intValue2, doubleValue12, width, height, y, z);
      case 12:
        double doubleValue13 = quotient;
        return HudModuleRowEntry.createInt7(
            longValue, intValue, intValue2, doubleValue13, width, height, y, z);
      case 13:
        double doubleValue14 = quotient;
        return HudModuleRowEntry.createInt8(
            longValue, intValue, intValue2, doubleValue14, width, height, y, z);
      default:
        double doubleValue15 = quotient;
        return HudModuleRowEntry.createInt(
            longValue, intValue, intValue2, doubleValue15, width, height, y, z);
    }
  }
}
