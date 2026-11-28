package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public final class DialogOptionRow extends ListItemComponent {
  private FastArrayList fastArrayList = new FastArrayList();
  private float speed;

  public DialogOptionRow() {}

  public DialogOptionRow(float floatValue, float floatValue2) {
    super(0.0F, 0.0F, floatValue, floatValue2);
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    int total = super.guiContainer.index3;
    int index122 = super.guiContainer.index4;
    int index132 = super.guiContainer.index5;
    int index142 = super.guiContainer.index6;
    uiRenderHelper.applyInt(total, index122, index132, index142);
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    total = super.index11;
    index122 = super.index12;
    index132 = super.index13;
    index142 = super.index14;
    int index82 = super.index8;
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
      uiRenderHelper.applyInt(
          total, index122, index132, index142, super.clickGuiTheme2.getInt(uiRenderHelperEntry));
    }

    if (super.clickGuiTheme2 != null) {
      int floatValue = super.clickGuiTheme2.createInt();
      int intValue2 = (int) this.createFloat((float) floatValue, super.guiActionListener.getInt(1));
      boolean initialized2 = super.initialized;
      if (floatValue != intValue2) {
        floatValue = intValue2;
        initialized2 = true;
      }

      if (initialized2) {
        int intValue3 = super.clickGuiTheme2.findInt(floatValue);
        uiRenderHelper.applyInt(total, index122, index132, index142, intValue3);
        if (super.accountStatusHeader != null) {
          super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
        }

        if (super.accountStatusHeader2 != null) {
          if (super.accountStatusHeader2.clickGuiTheme != super.clickGuiTheme2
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
      if (super.abstractFontRenderer != null) {
        total = 0;

        for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
          ProtectedCharSequence text =
              (ProtectedCharSequence) this.fastArrayList.getObject(index17);
          float floatValue2 = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
          float product = super.abstractFontRenderer.getInt(text) * floatValue2;
          super.abstractFontRenderer.getInt();
          float floatValue3;
          if (super.kind == 1) {
            floatValue3 = index72 + (difference - product) / 2.0F;
          } else if (super.kind == 2) {
            floatValue3 = index92 - product;
          } else {
            floatValue3 = index72;
          }

          float floatValue4 = index82;
          if (floatValue2 == 1.0F) {
            floatValue3 = MathHelper.getInt(floatValue3);
            floatValue4 = MathHelper.getInt(floatValue4);
          }

          if (super.ready) {
            AbstractFontRenderer abstractFontRenderer2 = super.abstractFontRenderer;
            float sum = floatValue3 + 1.0F;
            float sum2 = total + floatValue4 + 1.0F;
            int intValue4 = super.clickGuiTheme5.getInt(uiRenderHelperEntry);
            uiRenderHelper.updateAbstractFontRender(
                abstractFontRenderer2, text, sum, sum2, intValue4, product);
          }

          if (this.isActive3()) {
            if (super.initialized && super.clickGuiTheme6 != null) {
              AbstractFontRenderer abstractFontRenderer3 = super.abstractFontRenderer;
              float sum3 = total + floatValue4;
              int intValue5 = super.clickGuiTheme6.getInt(uiRenderHelperEntry);
              uiRenderHelper.updateAbstractFontRender(
                  abstractFontRenderer3, text, floatValue3, sum3, intValue5, product);
            } else {
              AbstractFontRenderer abstractFontRenderer4 = super.abstractFontRenderer;
              float sum4 = total + floatValue4;
              int intValue6 = super.clickGuiTheme3.getInt(uiRenderHelperEntry);
              uiRenderHelper.updateAbstractFontRender(
                  abstractFontRenderer4, text, floatValue3, sum4, intValue6, product);
            }
          } else {
            AbstractFontRenderer abstractFontRenderer5 = super.abstractFontRenderer;
            float sum5 = total + floatValue4;
            int intValue7 = super.clickGuiTheme4.getInt(uiRenderHelperEntry);
            uiRenderHelper.updateAbstractFontRender(
                abstractFontRenderer5, text, floatValue3, sum5, intValue7, product);
          }

          total += super.abstractFontRenderer.getInt();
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

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    super.guiActionListener.setUiRenderHelper(uiRenderHelper);
    if (super.clickGuiTheme != null) {
      int intValue;
      if (!super.running || !super.initialized) {
        intValue = super.clickGuiTheme.getInt7();
      } else if (super.clickGuiTheme2 != null) {
        intValue = super.clickGuiTheme2.getInt7();
      } else {
        intValue = super.clickGuiTheme.fromFloat(0.4F);
      }

      uiRenderHelper.applyInt(super.mode, super.state, super.flags, super.limit, intValue);
    } else if (super.initialized && super.clickGuiTheme2 != null) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, super.limit, super.clickGuiTheme2.getInt7());
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    if (super.abstractFontRenderer != null) {
      int total = 0;

      for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
        ProtectedCharSequence text = (ProtectedCharSequence) this.fastArrayList.getObject(index17);
        int color2 = super.button - super.color;
        if (super.kind == 1) {
          color2 = super.color + (color2 - super.abstractFontRenderer.getInt(text)) / 2;
        } else if (super.kind == 2) {
          color2 = super.button - super.abstractFontRenderer.getInt(text);
        } else {
          color2 = super.color;
        }

        int keyCode2 = super.keyCode;
        int intValue2 =
            this.isActive3()
                ? ClickGuiTheme.CLICK_GUI_THEME.getInt7()
                : ClickGuiTheme.CLICK_GUI_THEME5.getInt7();
        uiRenderHelper.applyAbstractFontRender(
            super.abstractFontRenderer, text, color2, total + keyCode2, intValue2);
        total += super.abstractFontRenderer.getInt();
      }
    }
  }

  @Override
  public final void update() {
    super.update();
    if (super.pitch != this.speed) {
      this.speed = super.pitch;
      this.reset7();
    }
  }

  @Override
  public final void setProtectedCharSeque(ProtectedCharSequence protectedCharSeque) {
    super.setProtectedCharSeque(protectedCharSeque);
    this.reset7();
  }

  @Override
  public final void setAbstractFontRender(AbstractFontRenderer abstractFontRender) {
    super.setAbstractFontRender(abstractFontRender);
    this.reset7();
  }

  @Override
  public final void execute3() {
    super.execute3();
    this.reset7();
  }

  @Override
  public final void onUpdate() {
    super.onUpdate();
    this.reset7();
  }

  private void reset7() {
    float total = 0.0F;
    int intValue = 0;
    ProtectedCharSequence protectedCharSequence2 = this.getProtectedCharSequence();
    if (this.fastArrayList == null) {
      this.fastArrayList = new FastArrayList();
    }

    this.fastArrayList.update();
    if (protectedCharSequence2 != null && super.abstractFontRenderer != null) {
      int difference = super.button - super.color;

      for (int index17 = 0; index17 < protectedCharSequence2.getInt(); index17++) {
        float floatValue =
            super.abstractFontRenderer.getInt(protectedCharSequence2.getChar(index17));
        if (total + floatValue > difference) {
          this.fastArrayList.matchesObject(
              protectedCharSequence2.createProtectedCharSeque(intValue, index17));
          total = 0.0F;
          intValue = index17;
        }

        total += floatValue;
      }

      this.fastArrayList.matchesObject(
          protectedCharSequence2.createProtectedCharSeque(
              intValue, protectedCharSequence2.getInt()));
      int intValue2 =
          (int)
              MathHelper.getDouble5(
                  (float) super.abstractFontRenderer.getInt(this.getProtectedCharSequence())
                      / difference);
      this.setFloat2(
          (float)
              (intValue2
                  * super.abstractFontRenderer.getInt()
                  / super.abstractFontRenderer.getX()));
    }
  }
}
