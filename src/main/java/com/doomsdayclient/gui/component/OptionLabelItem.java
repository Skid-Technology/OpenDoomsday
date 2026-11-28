package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ComponentStyleFactory;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.util.math.MathHelper;

public final class OptionLabelItem extends ListItemComponent {
  private boolean dirty = true;

  public OptionLabelItem() {}

  public OptionLabelItem(float floatValue) {
    this.updateFloat(0.0F, 0.0F, floatValue, 12.0F);
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    if (uiRenderHelper.enabled || super.guiActionListener.getListItemComponent() != this) {
      this.applyUiRenderHelperEntr(uiRenderHelperEntry);
      int index112 = super.guiContainer.index3;
      int index132 = super.guiContainer.index4;
      int index142 = super.guiContainer.index5;
      int index102 = super.guiContainer.index6;
      uiRenderHelper.applyInt(index112, index132, index142, index102);
      index112 = super.index11;
      index132 = super.index13;
      index142 = super.index14;
      index102 = super.index10;
      int index17 = super.index8;
      int index92 = super.index9;
      int index72 = super.index7;
      if (super.clickGuiTheme != null) {
        int intValue = super.clickGuiTheme.getInt(uiRenderHelperEntry);
        this.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry, intValue);
        if (super.accountStatusHeader != null) {
          super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
        }

        if (super.accountStatusHeader2 != null) {
          if (super.accountStatusHeader2.clickGuiTheme != super.clickGuiTheme
              && super.accountStatusHeader2.clickGuiTheme != null) {
            super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
          } else {
            super.accountStatusHeader2.applyUiRenderHelper(
                uiRenderHelper, this, uiRenderHelper.panelHeaderBar.appendInt(intValue));
          }
        }
      } else if (super.initialized && super.clickGuiTheme2 != null) {
        this.applyUiRenderHelper(
            uiRenderHelper, uiRenderHelperEntry, super.clickGuiTheme2.getInt(uiRenderHelperEntry));
      }

      if (super.clickGuiTheme2 != null) {
        int floatValue = super.clickGuiTheme2.createInt();
        int intValue2 =
            (int) this.createFloat((float) floatValue, super.guiActionListener.getInt(1));
        boolean initialized2 = super.initialized;
        if (floatValue != intValue2) {
          floatValue = intValue2;
          initialized2 = true;
        }

        if (initialized2) {
          int intValue3 = super.clickGuiTheme2.findInt(floatValue);
          this.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry, intValue3);
          if (super.accountStatusHeader != null) {
            super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
          }

          if (super.accountStatusHeader2 != null) {
            if (super.accountStatusHeader2.clickGuiTheme != super.clickGuiTheme
                && super.accountStatusHeader2.clickGuiTheme != null) {
              super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
            } else {
              super.accountStatusHeader2.applyUiRenderHelper(
                  uiRenderHelper, this, uiRenderHelper.panelHeaderBar.appendInt(intValue3));
            }
          }
        }
      }

      if (super.abstractFontRenderer != null) {
        int difference = index92 - index72;
        int difference2 = index102 - index17;
        float floatValue2 = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
        ComponentStyleFactory componentStyleFact =
            this.getComponentStyleFact((int) (difference + uiRenderHelper.x));
        float floatValue3;
        if (super.kind == 1) {
          float product = componentStyleFact.index * floatValue2;
          floatValue3 = index72 + (difference - product) / 2.0F;
        } else if (super.kind == 2) {
          float product2 = componentStyleFact.index * floatValue2;
          floatValue3 = index92 - product2;
        } else {
          floatValue3 = index72;
        }

        float product3 = componentStyleFact.count * floatValue2;
        if (super.tag == 1) {
          product3 = index17 + (difference2 - product3) / 2.0F;
        } else if (super.tag == 2) {
          product3 = index142 + product3;
        } else {
          product3 = index17 - product3;
        }

        if (floatValue2 == 1.0F) {
          floatValue3 = MathHelper.getInt(floatValue3);
          product3 = MathHelper.getInt(product3);
        }

        if (super.loaded && super.initialized) {
          float difference3 = index142 - 1;
          float sum = floatValue3 + componentStyleFact.index;
          float floatValue4 = index142;
          int intValue4 = super.clickGuiTheme3.getInt7();
          uiRenderHelper.updateFloat(floatValue3, difference3, sum, floatValue4, intValue4);
        }

        if (super.kind == 0 || super.kind == 2) {
          ;
        }

        if (super.ready) {
          AbstractFontRenderer abstractFontRenderer2 = super.abstractFontRenderer;
          float sum2 = floatValue3 + 1.0F;
          float sum3 = product3 + 1.0F;
          int intValue5 = super.clickGuiTheme5.getInt(uiRenderHelperEntry);
          uiRenderHelper.applyAbstractFontRender(
              abstractFontRenderer2, componentStyleFact, sum2, sum3, intValue5, floatValue2);
        }

        if (this.isActive3()) {
          if (super.initialized && super.clickGuiTheme6 != null) {
            AbstractFontRenderer abstractFontRenderer3 = super.abstractFontRenderer;
            int intValue6 = super.clickGuiTheme6.getInt(uiRenderHelperEntry);
            uiRenderHelper.applyAbstractFontRender(
                abstractFontRenderer3,
                componentStyleFact,
                floatValue3,
                product3,
                intValue6,
                floatValue2);
          } else {
            AbstractFontRenderer abstractFontRenderer4 = super.abstractFontRenderer;
            int intValue7 = super.clickGuiTheme3.getInt(uiRenderHelperEntry);
            uiRenderHelper.applyAbstractFontRender(
                abstractFontRenderer4,
                componentStyleFact,
                floatValue3,
                product3,
                intValue7,
                floatValue2);
          }
        } else {
          AbstractFontRenderer abstractFontRenderer5 = super.abstractFontRenderer;
          int intValue8 = super.clickGuiTheme4.getInt(uiRenderHelperEntry);
          uiRenderHelper.applyAbstractFontRender(
              abstractFontRenderer5,
              componentStyleFact,
              floatValue3,
              product3,
              intValue8,
              floatValue2);
        }

        if (this.isActive3()) {
          index142 = super.clickGuiTheme3.getInt(uiRenderHelperEntry);
        } else {
          index142 = super.clickGuiTheme4.getInt(uiRenderHelperEntry);
        }

        if (this.dirty) {
          index17 = componentStyleFact.index;
          int count2 = componentStyleFact.count;
          if (super.kind == 1) {
            float floatValue5 = index112;
            float sum4 = product3 + count2 / 2 + 1.0F;
            float sum5 = product3 + count2 / 2;
            uiRenderHelper.updateFloat(floatValue5, sum5, floatValue3, sum4, index142);
          } else if (super.kind == 2) {
            float floatValue6 = index112;
            float sum6 = product3 + count2 / 2 + 1.0F;
            float sum7 = product3 + count2 / 2;
            uiRenderHelper.updateFloat(floatValue6, sum7, floatValue3, sum6, index142);
          }

          if (super.kind != 2) {
            float sum8 = floatValue3 + index17;
            float sum9 = product3 + count2 / 2;
            float floatValue7 = index132;
            float sum10 = product3 + count2 / 2 + 1.0F;
            uiRenderHelper.updateFloat(sum8, sum9, floatValue7, sum10, index142);
          }
        }
      }

      long longValue;
      if (super.protectedString != null
          && super.initialized
          && (longValue = getLong()) - super.address > 250L
          && longValue - super.address < 7500L) {
        super.guiActionListener.applyProtectedString(
            super.protectedString, (int) super.distance, (int) super.factor);
      }
    }
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.clickGuiTheme != null) {
      if (super.running && super.initialized) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.fromFloat(0.4F));
      } else {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
      }
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    if (super.abstractFontRenderer != null) {
      int color2 = super.button - super.color;
      int keyCode2 = super.slot - super.keyCode;
      int intValue = super.abstractFontRenderer.getInt(super.protectedCharSequence);
      int intValue2 = super.abstractFontRenderer.getInt();
      if (super.kind == 1) {
        color2 = super.color + (color2 - intValue) / 2;
      } else if (super.kind == 2) {
        color2 = super.button - intValue;
      } else {
        color2 = super.color;
      }

      if (super.loaded && super.initialized) {
        uiRenderHelper.applyInt(
            color2,
            super.limit - 1,
            color2 + intValue,
            super.limit,
            super.clickGuiTheme3.getInt7());
      }

      if (super.tag == 1) {
        keyCode2 = super.keyCode + (keyCode2 - intValue2) / 2;
      } else if (super.tag == 2) {
        keyCode2 = super.slot + intValue2;
      } else {
        keyCode2 = super.keyCode;
      }

      int intValue3;
      if (this.isActive3()) {
        intValue3 = super.clickGuiTheme3.getInt7();
      } else {
        intValue3 = super.clickGuiTheme4.getInt7();
      }

      uiRenderHelper.applyAbstractFontRender(
          super.abstractFontRenderer, super.protectedCharSequence, color2, keyCode2, intValue3);
      if (super.kind == 1) {
        uiRenderHelper.applyInt(
            super.mode, keyCode2 + intValue2 / 2, color2, keyCode2 + intValue2 / 2 + 1, intValue3);
      } else if (super.kind == 2) {
        uiRenderHelper.applyInt(
            super.mode, keyCode2 + intValue2 / 2, color2, keyCode2 + intValue2 / 2 + 1, intValue3);
        return;
      }

      uiRenderHelper.applyInt(
          color2 + intValue,
          keyCode2 + intValue2 / 2,
          super.flags,
          keyCode2 + intValue2 / 2 + 1,
          intValue3);
    }
  }
}
