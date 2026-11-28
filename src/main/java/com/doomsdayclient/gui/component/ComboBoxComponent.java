package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.ClickGuiScreenActionEntryAdapter;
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
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public final class ComboBoxComponent extends GuiContainer implements HoverableComponent {
  private AbstractFontRenderer abstractFontRenderer;
  private ProtectedCharSequence protectedCharSequence = StringTable.STR_EMPTY4;
  private int index17;
  private boolean ready;
  private ComboDropdownList comboDropdownList;
  private ClickGuiScreenActionEntryAdapter clickGuiScreenActionEntryA;
  private boolean cancelled;
  private ClickGuiTheme clickGuiTheme2;
  private ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME;
  private ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME5;
  private static ProtectedString protectedString2 = StringTable.STR_SYMBOL_25BC;
  public DialogModalOverlay dialogModalOverlay2;
  private float speed = 16.0F;
  private int index18;
  private AccountStatusHeader accountStatusHeader3;
  private boolean dirty;
  private int index19;
  private ComponentStyle componentStyle;
  private int index20;
  private final ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  private final ComponentStyleFactory componentStyleFactory = new ComponentStyleFactory();

  public ComboBoxComponent() {}

  public ComboBoxComponent(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
    this.index19 = (int) (floatValue4 / 2.0F);
  }

  public final AccountStatusHeader getAccountStatusHeader3() {
    return this.accountStatusHeader3;
  }

  @Override
  public final void setDialogModalOverlay(DialogModalOverlay dialogModalOverlay3) {
    super.setDialogModalOverlay(dialogModalOverlay3);
    if (this.comboDropdownList != null) {
      this.comboDropdownList.dispatch(
          this.comboDropdownList.getX() - dialogModalOverlay3.getX(),
          this.comboDropdownList.getY() - dialogModalOverlay3.getY());
      this.comboDropdownList.applyFloat2(
          this.comboDropdownList.getZ2() + dialogModalOverlay3.getX() + dialogModalOverlay3.getZ(),
          this.comboDropdownList.getWidth()
              + dialogModalOverlay3.getY()
              + dialogModalOverlay3.getWidth());
    }
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    try {
      uiRenderHelperEntry.update();
      this.setUiRenderHelperEntr(uiRenderHelperEntry);
      int index202 = MathHelper.getInt(uiRenderHelper.x);
      this.applyUiRenderHelperEntr(uiRenderHelperEntry);
      int port2 = super.guiContainer.index3;
      int timeout2 = super.guiContainer.index4;
      int version2 = super.guiContainer.index5;
      int index22 = super.guiContainer.index6;
      if (this.comboDropdownList != null && this.comboDropdownList.isActive()) {
        port2 = super.port;
        timeout2 = super.timeout;
        version2 = super.version;
        index22 = super.index2;
      }

      uiRenderHelper.applyInt(port2, timeout2, version2, index22);
      int index102 = super.index10;
      int index82 = super.index8;
      int index92 = super.index9;
      int index72 = super.index7;
      int intValue = MathHelper.getInt(this.index19 * uiRenderHelper.x);
      index92 = index92 - intValue - index202;
      int difference = super.guiActionListener.buildInt() - this.index18;
      float floatValue = 1.0F;
      if (this.comboDropdownList != null) {
        int intValue2 = super.guiActionListener.getInt(this.comboDropdownList.index15);
        if (difference < intValue2) {
          if (this.comboDropdownList.active) {
            floatValue = 1.0F - (float) difference / intValue2;
          } else {
            floatValue = (float) difference / intValue2;
          }
        }
      }

      if (super.clickGuiTheme != null) {
        int intValue3 = super.clickGuiTheme.getInt(uiRenderHelperEntry.sliderChangeListenerEntry);
        this.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry, intValue3);
        if (super.accountStatusHeader != null) {
          super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
        }

        if (super.accountStatusHeader2 != null) {
          if (super.accountStatusHeader2.clickGuiTheme != super.clickGuiTheme
              && super.accountStatusHeader2.clickGuiTheme != null) {
            super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
          } else {
            if (floatValue < 1.0F
                || this.comboDropdownList != null && this.comboDropdownList.active) {
              int button2 =
                  floatValue < 1.0F
                      ? (int)
                          (MathHelper.getInt(
                                  (this.dirty
                                          ? super.accountStatusHeader2.y
                                          : super.accountStatusHeader2.width)
                                      * uiRenderHelper.x)
                              * floatValue)
                      : 0;
              if (this.dirty) {
                uiRenderHelper.panelHeaderBar.button = button2;
                uiRenderHelper.panelHeaderBar.slot = button2;
              } else {
                uiRenderHelper.panelHeaderBar.mode = button2;
                uiRenderHelper.panelHeaderBar.state = button2;
              }
            }

            super.accountStatusHeader2.applyUiRenderHelper(
                uiRenderHelper, this, uiRenderHelper.panelHeaderBar.appendInt(intValue3));
          }
        }
      }

      difference = index102 - index82;
      index202 = index92 + index202;
      int sum = index82 + (difference - intValue) / 2;
      int intValue4 = 180;
      if (floatValue < 1.0F) {
        intValue4 = (int) (180.0F * (1.0F - floatValue));
      } else if (this.comboDropdownList != null && !this.comboDropdownList.active) {
        intValue4 = 0;
      }

      intValue4 = MathHelper.getInt(intValue4 / 15.0F) * 15;
      uiRenderHelper.updateInt(
          FontAsciiTable.button,
          index202,
          sum,
          intValue,
          intValue,
          intValue4,
          this.clickGuiTheme3.getInt(uiRenderHelper.uiRenderHelperEntry));
      if (this.abstractFontRenderer != null) {
        index202 = findInt(index92, super.index5) - super.index3;
        if (this.comboDropdownList != null && this.comboDropdownList.isActive()) {
          uiRenderHelper.applyInt(port2, timeout2, findInt(index92, version2), index22);
        } else {
          uiRenderHelper.applyInt(
              super.index3, super.index4, findInt(index92, super.index5), super.index6);
        }

        int intValue5 = index202;
        ComboBoxComponent comboBoxComponent = this;
        ComponentStyleFactory componentStyleFactory2;
        if (this.index20 == index202) {
          componentStyleFactory2 = this.componentStyleFactory;
        } else {
          this.componentStyleFactory.index =
              this.abstractFontRenderer.getInt(this.protectedCharSequence);
          this.componentStyleFactory.count = this.abstractFontRenderer.getInt();
          this.componentStyleFactory.protectedCharSequence = this.protectedCharSequence;
          this.index20 = index202;
          if (this.componentStyleFactory.index <= index202) {
            this.componentStyleFactory.protectedCharSequence = this.protectedCharSequence;
            componentStyleFactory2 = this.componentStyleFactory;
          } else {
            {
              for (int index21 = this.protectedCharSequence.getInt() - 1;
                  index21 >= 0;
                  index21 += -1) {
                comboBoxComponent.protectedStringBuilder.append2();
                comboBoxComponent.protectedStringBuilder.append(
                    comboBoxComponent.protectedCharSequence, index21);
                comboBoxComponent.protectedStringBuilder.appendProtectedCharSeque(
                    StringTable.STR_SYMBOL_B26E);
                int index23;
                if ((index23 =
                        comboBoxComponent.abstractFontRenderer.getInt(
                            comboBoxComponent.protectedStringBuilder))
                    < intValue5) {
                  comboBoxComponent.componentStyleFactory.protectedCharSequence =
                      comboBoxComponent.protectedStringBuilder;
                  comboBoxComponent.componentStyleFactory.index = index23;

                  break;
                }
              }

              componentStyleFactory2 = comboBoxComponent.componentStyleFactory;
            }
          }
        }

        float floatValue2 = index72;
        float sum2 = index82 + (difference - componentStyleFactory2.count) / 2;
        float floatValue3;
        if ((floatValue3 = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat()) == 1.0F) {
          floatValue2 = MathHelper.getInt(floatValue2);
          sum2 = MathHelper.getInt(sum2);
        }

        if (this.isActive3()) {
          AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
          int intValue6 = this.clickGuiTheme3.getInt(uiRenderHelperEntry);
          uiRenderHelper.applyAbstractFontRender(
              abstractFontRenderer2,
              componentStyleFactory2,
              floatValue2,
              sum2,
              intValue6,
              floatValue3);
        } else {
          AbstractFontRenderer abstractFontRenderer3 = this.abstractFontRenderer;
          int intValue7 = this.clickGuiTheme4.getInt(uiRenderHelperEntry);
          uiRenderHelper.applyAbstractFontRender(
              abstractFontRenderer3,
              componentStyleFactory2,
              floatValue2,
              sum2,
              intValue7,
              floatValue3);
        }
      }

      GuiComponent comboSelectionList;
      if ((comboSelectionList =
              (GuiComponent) this.comboDropdownList.getComboSelectionList(this.index17))
          instanceof ComboHeaderCheckbox) {
        ComboHeaderCheckbox comboHeaderCheckbox;
        (comboHeaderCheckbox = (ComboHeaderCheckbox) comboSelectionList)
            .applyUiRenderHelper(
                uiRenderHelper,
                uiRenderHelperEntry,
                index72,
                index82
                    + (difference
                            - MathHelper.getInt(comboHeaderCheckbox.getScale() * uiRenderHelper.x))
                        / 2,
                index102);
      }

      super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
    } finally {
      uiRenderHelperEntry.refresh();
    }
  }

  @Override
  public final float getZ() {
    int intValue = 0;
    if (super.guiActionListener != null) {
      intValue =
          (int)
              MathHelper.getLong(
                  this.index19 * super.guiActionListener.getGuiActionListenerEntry().getX());
    }

    return this.comboDropdownList.getFloat13() + intValue;
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    int intValue = this.computeInt();
    if (super.clickGuiTheme != null) {
      int intValue2;
      int intValue3;
      if (this.ready && this.cancelled) {
        intValue2 = super.clickGuiTheme.fromFloat(0.4F);
        intValue3 = super.clickGuiTheme.fromFloat(0.6F);
      } else {
        intValue2 = super.clickGuiTheme.getInt7();
        intValue3 = super.clickGuiTheme.fromFloat(0.2F);
      }

      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags - intValue, super.limit, intValue2);
      uiRenderHelper.applyInt(
          super.flags - intValue, super.state, super.flags, super.limit, intValue3);
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    boolean active = this.isActive3();
    int difference = super.slot - super.keyCode;
    if (this.abstractFontRenderer != null) {
      int sum = super.color + 2;
      int sum2 = super.keyCode + (difference - this.abstractFontRenderer.getInt()) / 2;
      if (active) {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.protectedCharSequence,
            sum,
            sum2,
            this.clickGuiTheme3.getInt7());
      } else {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.protectedCharSequence,
            sum,
            sum2,
            this.clickGuiTheme4.getInt7());
      }
    }

    if (this.abstractFontRenderer != null) {
      int intValue4 = MathHelper.getInt(intValue / 2.5F);
      int intValue5 = MathHelper.getInt(intValue / 2.5F);
      intValue = super.flags - intValue + (intValue - intValue4) / 2;
      int sum3 = super.keyCode + (difference - intValue5) / 2;
      AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
      ProtectedString protectedString22 = protectedString2;
      int intValue6 = this.clickGuiTheme3.getInt7();
      float floatValue = intValue4;
      float floatValue2 = intValue5;
      uiRenderHelper.applyAbstractFontRender(
          abstractFontRenderer2,
          protectedString22,
          intValue,
          sum3,
          intValue6,
          floatValue,
          floatValue2);
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  private void setProtectedCharSeque(ProtectedCharSequence protectedCharSequence2) {
    if (!this.protectedCharSequence.equals(protectedCharSequence2)) {
      this.protectedCharSequence = protectedCharSequence2;
      this.index20 = -1;
    }
  }

  @Override
  public final void refresh() {
    this.index20 = -1;
  }

  public final int getIndex17() {
    return this.index17;
  }

  public final ProtectedString getProtectedString() {
    if (this.index17 < 0) {
      return null;
    } else if (this.index17 > this.comboDropdownList.getInt()) {
      return null;
    } else {
      ProtectedCharSequence protectedCharSequence2;
      return (protectedCharSequence2 =
                  this.comboDropdownList
                      .getComboSelectionList(this.index17)
                      .getProtectedCharSequence())
              == null
          ? null
          : protectedCharSequence2.getProtectedString();
    }
  }

  public final void setProtectedString(ProtectedString protectedString3) {
    int index172 = 0;
    if (this.comboDropdownList != null) {
      ComboSelectionListener comboSelectionList = null;

      for (int index21 = 0; index21 < this.comboDropdownList.getInt(); index21++) {
        if (this.comboDropdownList
            .getComboSelectionList(index21)
            .getProtectedCharSequence()
            .matchesProtectedCharSeque(protectedString3)) {
          index172 = index21;
          comboSelectionList = this.comboDropdownList.getComboSelectionList(index21);
          break;
        }
      }

      if (comboSelectionList == null) {
        index172 = -1;
        this.setProtectedCharSeque(StringTable.STR_EMPTY4);
      } else {
        this.setProtectedCharSeque(comboSelectionList.getProtectedCharSequence());
      }
    }

    int index173 = this.index17;
    this.index17 = index172;
    if (this.clickGuiScreenActionEntryA != null) {
      this.clickGuiScreenActionEntryA.applyComboBoxComponent(this, index173, false);
    }
  }

  public final void applyInt(int index172) {
    if (this.comboDropdownList != null) {
      ComboSelectionListener comboSelectionList;
      if ((comboSelectionList = this.comboDropdownList.getComboSelectionList(index172)) == null) {
        index172 = -1;
        this.setProtectedCharSeque(StringTable.STR_EMPTY4);
      } else {
        this.setProtectedCharSeque(comboSelectionList.getProtectedCharSequence());
      }
    }

    int index173 = this.index17;
    this.index17 = index172;
    if (this.clickGuiScreenActionEntryA != null) {
      this.clickGuiScreenActionEntryA.applyComboBoxComponent(this, index173, false);
    }
  }

  public final void setComboSelectionList(ComboSelectionListener comboSelectionList) {
    int index172 = this.index17;
    this.index17 = this.comboDropdownList.getInt(comboSelectionList);
    this.setProtectedCharSeque(comboSelectionList.getProtectedCharSequence());
    if (this.comboDropdownList.active) {
      this.index18 = super.guiActionListener.buildInt();
    }

    this.comboDropdownList.applyBoolean(false);
    if (this.clickGuiScreenActionEntryA != null) {
      this.clickGuiScreenActionEntryA.applyComboBoxComponent(this, index172, true);
    }
  }

  @Override
  public final ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedCharSequence;
  }

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33 && this.comboDropdownList != null) {
      if (!this.comboDropdownList.active && super.guiActionListener != null) {
        Object guiContainer2 = this;

        while (((GuiComponent) guiContainer2).getGuiContainer() != null) {
          guiContainer2 = ((GuiComponent) guiContainer2).getGuiContainer();
        }

        float x2 = (float) super.guiActionListener.getGuiActionListenerEntry().getX();
        float product = this.comboDropdownList.getWidth() * x2;
        float floatValue3 =
            super.dialogModalOverlay != null ? super.dialogModalOverlay.getY() : 0.0F;
        int intValue;
        float floatValue4 =
            (intValue =
                        (super.length + product <= ((GuiComponent) guiContainer2).length ? 1 : 0)
                                    == 0
                                && super.count - ((GuiComponent) guiContainer2).count
                                    > ((GuiComponent) guiContainer2).length - super.length
                            ? 1
                            : 0)
                    != 0
                ? -floatValue3 - this.comboDropdownList.getWidth()
                : this.getWidth() - floatValue3;
        if (this.comboDropdownList.getY() != floatValue4) {
          this.comboDropdownList.dispatch(this.comboDropdownList.getX(), floatValue4);
        }

        if (this.dirty != (intValue != 0)) {
          this.dirty = (intValue != 0);
          if (this.comboDropdownList != null) {
            ;
          }
        }
      }

      this.comboDropdownList.applyBoolean(!(this.comboDropdownList.active));
      if (super.guiActionListener != null) {
        this.index18 = super.guiActionListener.buildInt();
      }
    }
  }

  @Override
  public final void setGuiComponent(GuiComponent guiComponent) {
    if (guiComponent == null || !guiComponent.checkGuiComponent(this)) {
      if (this.comboDropdownList != null) {
        if (this.comboDropdownList.active && super.guiActionListener != null) {
          this.index18 = super.guiActionListener.buildInt();
        }

        this.comboDropdownList.applyBoolean(false);
      }
    }
  }

  @Override
  public final void applyFloat(float floatValue, float floatValue2) {
    this.ready = true;
    super.applyFloat(floatValue, floatValue2);
  }

  @Override
  public final void execute() {
    this.ready = false;
    super.execute();
  }

  public final void setComboDropdownList(ComboDropdownList comboDropdownList2) {
    this.comboDropdownList = comboDropdownList2;
  }

  public final void reset6() {
    this.cancelled = true;
  }

  public final void setClickGuiScreenActionEntryA(
      ClickGuiScreenActionEntryAdapter clickGuiScreenActionEntryA2) {
    this.clickGuiScreenActionEntryA = clickGuiScreenActionEntryA2;
  }

  public final void applyClickGuiTheme(ClickGuiTheme clickGuiTheme32) {
    this.clickGuiTheme3 = clickGuiTheme32;
    this.clickGuiTheme4 = clickGuiTheme32.append();
    ClickGuiTheme clickGuiTheme5 = clickGuiTheme32;
    if (this.comboDropdownList != null) {
      FastArrayList fastArrayList2 = this.comboDropdownList.getFastArrayList();

      for (int index21 = 0; index21 < fastArrayList2.getIndex(); index21++) {
        GuiComponent comboOptionItem;
        if ((comboOptionItem = (GuiComponent) fastArrayList2.getObject(index21))
            instanceof ComboOptionItem) {
          ((ComboOptionItem) comboOptionItem).applyClickGuiTheme(clickGuiTheme5);
        }

        if (comboOptionItem instanceof ComboHeaderCheckbox) {
          ((ComboHeaderCheckbox) comboOptionItem).applyClickGuiTheme(clickGuiTheme5);
        }
      }
    }
  }

  @Override
  public final void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    if (this.comboDropdownList != null) {
      FastArrayList fastArrayList2 = this.comboDropdownList.getFastArrayList();

      for (int index21 = 0; index21 < fastArrayList2.getIndex(); index21++) {
        GuiComponent hoverableComponent;
        if ((hoverableComponent = (GuiComponent) fastArrayList2.getObject(index21))
                instanceof ComboOptionItem
            && hoverableComponent instanceof HoverableComponent) {
          ((HoverableComponent) hoverableComponent).setAbstractFontRender(abstractFontRenderer2);
        }

        if (hoverableComponent instanceof ComboHeaderCheckbox
            && hoverableComponent instanceof HoverableComponent) {
          ((HoverableComponent) hoverableComponent).setAbstractFontRender(abstractFontRenderer2);
        }
      }
    }

    this.refresh();
  }

  @Override
  public final boolean matchesFloat(float floatValue, float index21) {
    return ((this.comboDropdownList != null
            && this.comboDropdownList.active
            && floatValue >= super.index
            && floatValue <= super.size
            && index21 >= super.count
            && index21 <= super.length)
        || (super.matchesFloat(floatValue, index21)));
  }

  @Override
  public final AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }

  @Override
  public final ComponentStyle getComponentStyle() {
    return this.componentStyle;
  }

  @Override
  public final void tick() {
    this.componentStyle = null;
  }

  @Override
  public final float getFloat() {
    return super.getX();
  }

  @Override
  public final float readFloat() {
    return super.getY();
  }

  @Override
  public final float buildFloat() {
    return super.getZ2();
  }

  @Override
  public final float createFloat() {
    return super.getWidth();
  }

  @Override
  public final boolean isActive() {
    return (super.isActive());
  }
}
