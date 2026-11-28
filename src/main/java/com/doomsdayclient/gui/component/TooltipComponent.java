package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.ClickGuiButtonClickActionProvider;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.ComponentStyleFactory;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public final class TooltipComponent extends GuiComponent implements HoverableComponent {
  private AbstractFontRenderer abstractFontRenderer;
  private ProtectedString protectedString2 = StringTable.STR_EMPTY4;
  private byte kind;
  private byte tag = 1;
  private boolean initialized;
  @Deprecated private boolean running;
  public ClickGuiButtonClickActionProvider clickGuiButtonClickActionP;
  private ClickGuiTheme clickGuiTheme2;
  private ClickGuiTheme clickGuiTheme3;
  public ClickGuiTheme clickGuiTheme4;
  private float speed = 2.0F;
  private ClickGuiTheme clickGuiTheme5 = ClickGuiTheme.CLICK_GUI_THEME;
  private ClickGuiTheme clickGuiTheme6 = ClickGuiTheme.CLICK_GUI_THEME5;
  public boolean loaded;
  private int index17;
  private final ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  private final ComponentStyleFactory componentStyleFactory = new ComponentStyleFactory();

  public TooltipComponent() {}

  public TooltipComponent(float floatValue, BitmapFontRenderer abstractFontRenderer2) {
    this.updateFloat(0.0F, 0.0F, floatValue, 14.0F);
    this.abstractFontRenderer = abstractFontRenderer2;
  }

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.getGuiContainer() instanceof ConfigTagContainer) {
      ((ConfigTagContainer) this.getGuiContainer()).setTooltipComponent(this);
    }

    if (this.clickGuiButtonClickActionP != null) {
      this.clickGuiButtonClickActionP.applyGuiComponent(
          this, floatValue, floatValue2, keyNameRegistry);
    }
  }

  @Override
  public final void execute5() {}

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    super.guiActionListener.setUiRenderHelper(uiRenderHelper);
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int index142 = super.index14;
    int index102 = super.index10;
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
    }

    if (this.clickGuiTheme2 != null) {
      int floatValue = this.clickGuiTheme2.createInt();
      int intValue2 = (int) this.createFloat((float) floatValue, super.guiActionListener.getInt(1));
      boolean initialized2 = this.initialized;
      if (floatValue != intValue2) {
        floatValue = intValue2;
        initialized2 = true;
      }

      if (initialized2) {
        floatValue = this.clickGuiTheme2.findInt(floatValue);
        this.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry, floatValue);
        if (super.accountStatusHeader != null) {
          super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
        }

        if (super.accountStatusHeader2 != null) {
          if (super.accountStatusHeader2.clickGuiTheme != this.clickGuiTheme2
              && super.accountStatusHeader2.clickGuiTheme != null) {
            super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
          } else {
            super.accountStatusHeader2.applyUiRenderHelper(
                uiRenderHelper, this, uiRenderHelper.panelHeaderBar.appendInt(floatValue));
          }
        }
      }
    }

    if (this.abstractFontRenderer != null) {
      int index172 = index92 - index72;
      int difference = index102 - index82;
      int intValue3 = index172;
      TooltipComponent tooltipComponent = this;
      ComponentStyleFactory componentStyleFactory2;
      if (this.index17 == index172) {
        componentStyleFactory2 = this.componentStyleFactory;
      } else {
        this.componentStyleFactory.index = this.abstractFontRenderer.getInt(this.protectedString2);
        this.componentStyleFactory.count = this.abstractFontRenderer.getInt();
        this.componentStyleFactory.protectedCharSequence = this.protectedString2;
        this.index17 = index172;
        if (this.componentStyleFactory.index <= index172) {
          componentStyleFactory2 = this.componentStyleFactory;
        } else {
          {
            for (int index18 = this.protectedString2.getInt() - 1; index18 >= 0; index18 += -1) {
              tooltipComponent.protectedStringBuilder.append2();
              tooltipComponent.protectedStringBuilder.append(
                  tooltipComponent.protectedString2, index18);
              tooltipComponent.protectedStringBuilder.appendProtectedCharSeque(
                  StringTable.STR_SYMBOL_B26E);
              int index19;
              if ((index19 =
                      tooltipComponent.abstractFontRenderer.getInt(
                          tooltipComponent.protectedStringBuilder))
                  < intValue3) {
                tooltipComponent.componentStyleFactory.protectedCharSequence =
                    tooltipComponent.protectedStringBuilder;
                tooltipComponent.componentStyleFactory.index = index19;

                break;
              }
            }

            componentStyleFactory2 = tooltipComponent.componentStyleFactory;
          }
        }
      }

      float floatValue2 = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
      float index20 = componentStyleFactory2.index;
      float count2 = componentStyleFactory2.count;
      float floatValue3;
      if (this.kind == 1) {
        floatValue3 = index72 + (index172 - index20) / 2.0F;
      } else if (this.kind == 2) {
        floatValue3 = index92 - index20;
      } else {
        floatValue3 = index72;
      }

      float floatValue4;
      if (this.tag == 1) {
        floatValue4 = index82 + (difference - count2) / 2.0F;
      } else if (this.tag == 2) {
        floatValue4 = index142 + count2;
      } else {
        floatValue4 = index82 - count2;
      }

      if (floatValue2 == 1.0F) {
        floatValue3 = MathHelper.getInt(floatValue3);
        floatValue4 = MathHelper.getInt(floatValue4);
      }

      if (this.isActive3()) {
        AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
        int intValue4 = this.clickGuiTheme5.getInt(uiRenderHelperEntry);
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer2,
            componentStyleFactory2,
            floatValue3,
            floatValue4,
            intValue4,
            floatValue2);
      } else {
        AbstractFontRenderer abstractFontRenderer3 = this.abstractFontRenderer;
        int intValue5 = this.clickGuiTheme6.getInt(uiRenderHelperEntry);
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer3,
            componentStyleFactory2,
            floatValue3,
            floatValue4,
            intValue5,
            floatValue2);
      }
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    super.guiActionListener.setUiRenderHelper(uiRenderHelper);
    int total = super.slot;
    if (this.clickGuiTheme4 != null) {
      total = (int) (total - this.speed);
    }

    if (this.clickGuiTheme2 != null && this.initialized) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, total, this.clickGuiTheme2.getInt7());
      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }

      if (super.accountStatusHeader2 != null) {
        super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    } else if (super.clickGuiTheme != null) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, total, super.clickGuiTheme.getInt7());
      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }

      if (super.accountStatusHeader2 != null) {
        super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    if (this.clickGuiTheme4 != null) {
      uiRenderHelper.applyInt(
          super.mode, total, super.flags, super.limit, this.clickGuiTheme4.getInt7());
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    if (this.abstractFontRenderer != null) {
      int color2 = super.button - super.color;
      int difference = super.slot - super.keyCode;
      if (this.kind == 1) {
        color2 =
            super.color + (color2 - this.abstractFontRenderer.getInt(this.protectedString2)) / 2;
      } else if (this.kind == 2) {
        color2 = super.button - this.abstractFontRenderer.getInt(this.protectedString2);
      } else {
        color2 = super.color;
      }

      if (this.tag == 1) {
        total = super.keyCode + (difference - this.abstractFontRenderer.getInt()) / 2;
      } else if (this.tag == 2) {
        total += this.abstractFontRenderer.getInt();
      } else {
        total = super.keyCode - this.abstractFontRenderer.getInt();
      }

      if (this.isActive3()) {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.protectedString2,
            color2,
            total,
            this.clickGuiTheme5.getInt7());
      } else {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.protectedString2,
            color2,
            total,
            this.clickGuiTheme6.getInt7());
      }
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  public final void reset5() {
    if (super.clickGuiTheme != null) {
      this.clickGuiTheme2 = super.clickGuiTheme.appendFloat2(0.4F);
    }

    this.running = true;
  }

  @Override
  public final void applyFloat(float floatValue, float floatValue2) {
    this.initialized = true;
  }

  @Override
  public final void execute() {
    this.initialized = false;
  }

  public final void setProtectedString(ProtectedString protectedString22) {
    if (!this.protectedString2.equals(protectedString22)) {
      this.protectedString2 = protectedString22;
      this.index17 = -1;
    }
  }

  @Override
  public final void refresh() {
    this.index17 = -1;
  }

  @Override
  public final ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedString2;
  }

  public final void reset6() {
    this.kind = 1;
  }

  public final void applyClickGuiTheme(ClickGuiTheme clickGuiTheme52) {
    this.clickGuiTheme5 = clickGuiTheme52;
    this.clickGuiTheme6 = clickGuiTheme52.append();
  }

  @Override
  public final void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    this.refresh();
  }

  @Override
  public final AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }
}
