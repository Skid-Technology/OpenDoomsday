package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.ComponentStyleFactory;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.FontAsciiTable;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class ExpandableModulePanel extends GuiContainer implements HoverableComponent {
  private AbstractFontRenderer abstractFontRenderer;
  private ProtectedString protectedString2 = StringTable.STR_EMPTY4;
  private float speed;
  private float range;
  private boolean ready = true;
  private GuiComponent guiComponent;
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME;
  private int index17;
  private int index18;
  private int index19;
  private int index20 = 4;
  private int index21;
  private boolean cancelled;
  private int index22;
  private int index23;
  private ClickGuiTheme clickGuiTheme3;
  private int index24;
  private boolean dirty;
  private int index25;
  private int index26;
  private int index27;
  private final ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  private final ComponentStyleFactory componentStyleFactory = new ComponentStyleFactory();

  public ExpandableModulePanel(float floatValue, float floatValue2) {
    this.updateFloat(20.0F, floatValue, floatValue2, 20.0F);
    this.setInt(7);
    this.index21 = 20;
    this.index24 = 20;
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    if (super.guiActionListener != null) {
      try {
        uiRenderHelperEntry.update();
        this.setUiRenderHelperEntr(uiRenderHelperEntry);
        this.applyUiRenderHelperEntr(uiRenderHelperEntry);
        int index32 = super.guiContainer.index3;
        int index42 = super.guiContainer.index4;
        int index52 = super.guiContainer.index5;
        int index62 = super.guiContainer.index6;
        int index102 = super.index10;
        int index82 = super.index8;
        int index92 = super.index9;
        int index72 = super.index7;
        uiRenderHelper.applyInt(index32, index42, index52, index62);
        float floatValue = 1.0F;
        if (this.guiComponent != null) {
          int intValue = super.guiActionListener.getInt(9);
          int floatValue2;
          if ((floatValue2 = super.guiActionListener.buildInt() - this.index26) < intValue) {
            if (this.guiComponent.active) {
              floatValue = 1.0F - (float) floatValue2 / intValue;
            } else {
              floatValue = (float) floatValue2 / intValue;
            }
          }
        }

        if (super.z >= 0.0F && super.width >= 0.0F) {
          int intValue2 = super.clickGuiTheme.getInt(uiRenderHelperEntry.sliderChangeListenerEntry);
          if (super.clickGuiTheme != null) {
            this.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry, intValue2);
          }

          if (super.accountStatusHeader != null) {
            super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
          }

          if (super.accountStatusHeader2 != null) {
            if (super.accountStatusHeader2.clickGuiTheme != super.clickGuiTheme
                && super.accountStatusHeader2.clickGuiTheme != null) {
              super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
            } else {
              if (this.guiComponent != null
                  && super.z == this.guiComponent.z
                  && super.accountStatusHeader2.matchesInt(12)) {
                if (floatValue < 1.0F) {
                  int intValue3 =
                      MathHelper.getInt(super.accountStatusHeader2.width * uiRenderHelper.x);
                  uiRenderHelper.panelHeaderBar.mode = (int) (intValue3 * floatValue);
                  uiRenderHelper.panelHeaderBar.state = (int) (intValue3 * floatValue);
                } else if (this.guiComponent != null && this.guiComponent.active) {
                  uiRenderHelper.panelHeaderBar.mode = 0;
                  uiRenderHelper.panelHeaderBar.state = 0;
                }
              }

              super.accountStatusHeader2.applyUiRenderHelper(
                  uiRenderHelper, this, uiRenderHelper.panelHeaderBar.appendInt(intValue2));
            }
          }

          int intValue4;
          if ((intValue4 = this.getInt4()) >= 0) {
            intValue2 = this.getInt();
            int intValue5 = MathHelper.getInt(uiRenderHelper.x);
            int intValue6 = this.getInt5();
            intValue2 -= intValue5 << 1;
            int intValue7 = 180;
            if (floatValue < 1.0F) {
              intValue7 = (int) (180.0F * (1.0F - floatValue));
            } else if (!this.guiComponent.active) {
              intValue7 = 0;
            }

            intValue7 = MathHelper.getInt(intValue7 / 15.0F) * 15;
            uiRenderHelper.updateInt(
                FontAsciiTable.button,
                intValue4 + intValue5,
                intValue6 + intValue5,
                intValue2,
                intValue2,
                intValue7,
                this.clickGuiTheme2.getInt(uiRenderHelper.uiRenderHelperEntry));
          }
        }

        float floatValue3 = 0.0F;
        float floatValue4 = 0.0F;
        int index272 = index92 - index72;
        index102 -= index82;
        ComponentStyleFactory componentStyleFactory2 = null;
        floatValue = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
        if (this.abstractFontRenderer != null) {
          int intValue8 = index272;
          ExpandableModulePanel expandableModulePanel2 = this;
          ComponentStyleFactory componentStyleFactory3;
          if (this.index27 == index272) {
            componentStyleFactory3 = this.componentStyleFactory;
          } else {
            this.componentStyleFactory.index =
                this.abstractFontRenderer.getInt(this.protectedString2);
            this.componentStyleFactory.count = this.abstractFontRenderer.getInt();
            this.componentStyleFactory.protectedCharSequence = this.protectedString2;
            this.index27 = index272;
            if (this.componentStyleFactory.index <= index272) {
              componentStyleFactory3 = this.componentStyleFactory;
            } else {
              {
                for (int index28 = this.protectedString2.getInt() - 1;
                    index28 >= 0;
                    index28 += -1) {
                  expandableModulePanel2.protectedStringBuilder.append2();
                  expandableModulePanel2.protectedStringBuilder.append(
                      expandableModulePanel2.protectedString2, index28);
                  expandableModulePanel2.protectedStringBuilder.appendProtectedCharSeque(
                      StringTable.STR_SYMBOL_B26E);
                  int index29;
                  if ((index29 =
                          expandableModulePanel2.abstractFontRenderer.getInt(
                              expandableModulePanel2.protectedStringBuilder))
                      < intValue8) {
                    expandableModulePanel2.componentStyleFactory.protectedCharSequence =
                        expandableModulePanel2.protectedStringBuilder;
                    expandableModulePanel2.componentStyleFactory.index = index29;

                    break;
                  }
                }

                componentStyleFactory3 = expandableModulePanel2.componentStyleFactory;
              }
            }
          }

          componentStyleFactory2 = componentStyleFactory3;
          float product = componentStyleFactory2.count * floatValue;
          floatValue3 = index72;
          floatValue4 = index82 + (index102 - product) / 2.0F;
          if (floatValue == 1.0F) {
            floatValue3 = MathHelper.getInt(floatValue3);
            floatValue4 = MathHelper.getInt(floatValue4);
          }
        }

        uiRenderHelper.applyInt(index32, index42, index52, index62);
        if (this.abstractFontRenderer != null) {
          AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
          int intValue9 = this.clickGuiTheme2.getInt(uiRenderHelperEntry);
          uiRenderHelper.applyAbstractFontRender(
              abstractFontRenderer2,
              componentStyleFactory2,
              floatValue3,
              floatValue4,
              intValue9,
              floatValue);
        }

        super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
      } finally {
        uiRenderHelperEntry.refresh();
      }
    }
  }

  private final int getInt() {
    if (this.index21 == 0) {
      return 0;
    } else {
      int intValue;
      return (intValue =
                      (int)
                          MathHelper.getLong(
                              this.index21
                                  * super.guiActionListener.getGuiActionListenerEntry().getX()))
                  % 2
              == 1
          ? intValue + 1
          : intValue;
    }
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    if (super.guiActionListener != null) {
      uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }

      if (this.abstractFontRenderer != null) {
        int difference = super.button - super.color;
        int difference2 = super.slot - super.keyCode;
        difference =
            super.color
                + (difference - this.abstractFontRenderer.getInt(this.protectedString2)) / 2;
        difference2 = super.keyCode + (difference2 - this.abstractFontRenderer.getInt()) / 2 - 1;
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer, this.protectedString2, difference, difference2, -1);
      }

      super.setUiRenderHelper(uiRenderHelper);
    }
  }

  public final void setProtectedString(ProtectedString protectedString22) {
    if (!this.protectedString2.equals(protectedString22)) {
      this.protectedString2 = protectedString22;
      this.index27 = -1;
    }
  }

  @Override
  public void refresh() {
    this.index27 = -1;
  }

  @Override
  public ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedString2;
  }

  public final void processFloat(float total, float total2, float floatValue, float floatValue2) {
    total = super.x + total;
    total2 = super.y + total2;
    float total3 = super.z;
    float total4 = super.width;
    if (this.matchesInt(10)) {
      total4 += floatValue2;
    } else if (this.matchesInt(8)) {
      total2 += floatValue2;
    } else if (!this.matchesInt(2)) {
      total2 += floatValue2 / 2.0F;
    }

    if (this.matchesInt(5)) {
      total3 += floatValue;
    } else if (this.matchesInt(4)) {
      total += floatValue;
    } else if (!this.matchesInt(1)) {
      total += floatValue / 2.0F;
    }

    if (total != super.x || total2 != super.y) {
      this.dispatch(total, total2);
    }

    if (total3 != super.z && total4 != super.width) {
      this.applyFloat2(total3, total4);
    } else if (total3 != super.z) {
      this.setFloat4(total3);
    } else {
      if (total4 != super.width) {
        this.setFloat2(total4);
      }
    }
  }

  public final void setFloat9(float float9) {
    if (this.matchesInt(5)) {
      this.updateFloat(super.z + float9);
    } else {
      if (!this.matchesInt(4)) {
        if (this.matchesInt(1)) {
          this.dispatch(super.x - float9, super.y);
          return;
        }

        this.dispatch(super.x - float9 / 2.0F, super.y);
      }
    }
  }

  public final void setFloat10(float float10) {
    if (this.matchesInt(10)) {
      this.applyFloat(super.width + float10);
    } else {
      if (!this.matchesInt(8)) {
        if (this.matchesInt(2)) {
          this.dispatch(super.x, super.y - float10);
          return;
        }

        this.dispatch(super.x, super.y - float10 / 2.0F);
      }
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    if (super.guiActionListener != null) {
      if (this.containsFloat(floatValue, floatValue2)) {
        if (!this.cancelled) {
          this.index22 = super.guiActionListener.buildInt();
        }

        this.cancelled = true;
      } else {
        if (this.cancelled) {
          this.index23 = super.guiActionListener.buildInt();
        }

        this.cancelled = false;
      }
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    if (this.containsFloat(floatValue, floatValue2)) {
      if (!this.cancelled) {
        this.index22 = super.guiActionListener.buildInt();
      }

      this.cancelled = true;
    } else {
      if (this.cancelled) {
        this.index23 = super.guiActionListener.buildInt();
      }

      this.cancelled = false;
    }
  }

  private int getInt4() {
    if (this.index21 > 0) {
      int intValue = this.getInt();
      return super.index9 - intValue;
    } else {
      return -1;
    }
  }

  private int getInt5() {
    if (this.index21 > 0) {
      int intValue = this.getInt();
      return super.keyCode + (super.slot - super.keyCode - intValue) / 2;
    } else {
      return -1;
    }
  }

  @Override
  public void execute() {
    if (this.cancelled && super.guiActionListener != null) {
      this.index23 = super.guiActionListener.buildInt();
    }

    this.cancelled = false;
  }

  private boolean containsFloat(float floatValue, float floatValue2) {
    int intValue;
    if ((intValue = this.getInt4()) == -1) {
      return false;
    } else {
      int intValue2 = this.getInt5();
      int intValue3 = this.getInt();
      return (floatValue >= intValue
          && floatValue <= intValue + intValue3
          && floatValue2 >= intValue2
          && floatValue2 <= intValue2 + intValue3);
    }
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry34) {
      this.guiComponent.applyBoolean(!(this.guiComponent.active));
      if (super.guiActionListener != null) {
        this.index26 = super.guiActionListener.buildInt();
        return;
      }
    } else if (keyNameRegistry == KeyCode.keyNameRegistry33
        && this.index21 > 0
        && this.containsFloat(floatValue, floatValue2)) {
      this.guiComponent.applyBoolean(!(this.guiComponent.active));
      if (super.guiActionListener != null) {
        this.index26 = super.guiActionListener.buildInt();
      }
    }
  }

  @Override
  public void writeFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  @Override
  public void applyFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (super.guiActionListener != null) {
      floatValue /= super.guiActionListener.getFloat();
      floatValue2 /= super.guiActionListener.getFloat();
    }

    this.speed = this.guiComponent.x - floatValue;
    this.range = this.guiComponent.y - floatValue2;
  }

  @Override
  public void processFloat(float floatValue, float floatValue2) {}

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      super.applyFloat(floatValue, floatValue2, floatValue3, floatValue4, keyNameRegistry);
      if (this.ready) {
        if (super.guiActionListener != null) {
          floatValue /= super.guiActionListener.getFloat();
          floatValue2 /= super.guiActionListener.getFloat();
        }

        floatValue = this.speed + floatValue;
        floatValue2 = this.range + floatValue2;
        floatValue3 = super.y - this.guiComponent.y;
        floatValue4 = super.x - this.guiComponent.x;
        if (floatValue2 + floatValue3 < 0.0F) {
          floatValue2 = -floatValue3;
        }

        if (floatValue + floatValue4 < 0.0F) {
          floatValue = -floatValue4;
        }

        this.guiComponent.dispatch(floatValue, floatValue2);
      }
    }
  }

  public final void applyGuiComponent(GuiComponent guiComponent2) {
    this.guiComponent = guiComponent2;
    if (this.guiComponent != null) {
      this.onGuiContainer(this.guiComponent.guiContainer);
    } else {
      this.onGuiContainer(null);
    }
  }

  public final GuiComponent getGuiComponent() {
    return this.guiComponent;
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  @Override
  public void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    this.refresh();
  }

  @Override
  public void onUpdate() {
    this.refresh();
  }

  @Override
  public AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }
}
