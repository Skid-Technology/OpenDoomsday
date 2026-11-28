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
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class CheckboxComponent extends GuiComponent implements HoverableComponent {
  private AbstractFontRenderer abstractFontRenderer;
  private ProtectedCharSequence protectedCharSequence = StringTable.STR_EMPTY4;
  public boolean initialized;
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME9;
  private ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME3;
  private ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME;
  private ClickGuiTheme clickGuiTheme5;
  private boolean running;
  private byte kind;
  private int index17;
  private DialogModalOverlay dialogModalOverlay2;
  private int index18;
  private int index19 = 3;
  private CheckboxComponentEntry checkboxComponentEntry;
  public CheckableToggleRow checkableToggleRow;
  private ClickGuiTheme clickGuiTheme6 = ClickGuiTheme.CLICK_GUI_THEME;
  private ClickGuiTheme clickGuiTheme7 = ClickGuiTheme.CLICK_GUI_THEME5;
  private ClickGuiTheme clickGuiTheme8;
  private int index20;
  private ComponentStyle componentStyle;
  private final ComponentStyleFactory componentStyleFactory = new ComponentStyleFactory();
  private int index21;
  private final ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  private long address;
  private float speed;
  private float range;

  public CheckboxComponent() {}

  public CheckboxComponent(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    super.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public ComponentStyle getComponentStyle() {
    return this.componentStyle;
  }

  @Override
  public void tick() {
    this.componentStyle = null;
  }

  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper,
      UiRenderHelperEntry uiRenderHelperEntry,
      int intValue,
      int intValue2,
      int intValue3) {
    int index32 = super.guiContainer.index3;
    int index42 = super.guiContainer.index4;
    int index52 = super.guiContainer.index5;
    int index62 = super.guiContainer.index6;
    if (this instanceof ComboHeaderCheckbox) {
      if (super.clickGuiTheme != null) {
        int intValue4 = super.clickGuiTheme.getInt(uiRenderHelperEntry);
        this.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry, intValue4);
        if (super.accountStatusHeader != null) {
          super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
        }

        if (super.accountStatusHeader2 != null) {
          if (super.accountStatusHeader2.clickGuiTheme != super.clickGuiTheme
              && super.accountStatusHeader2.clickGuiTheme != null) {
            super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
          } else {
            super.accountStatusHeader2.applyUiRenderHelper(
                uiRenderHelper, this, uiRenderHelper.panelHeaderBar.appendInt(intValue4));
          }
        }
      } else if (this.running) {
        ;
      }
    }

    if (this.initialized) {
      this.clickGuiTheme3.getInt7();
    } else {
      this.clickGuiTheme2.getInt7();
    }

    int intValue5 = this.clickGuiTheme4.getInt7();
    float total = intValue;
    float total2 = intValue2;
    float floatValue;
    float floatValue2 =
        floatValue =
            MathHelper.getInt(
                super.scale
                    * uiRenderHelper.x
                    * uiRenderHelperEntry.sliderChangeListenerEntry.getFloat());
    int intValue6 =
        this.isActive3() ? this.clickGuiTheme6.getInt7() : this.clickGuiTheme7.getInt7();
    intValue3 -= intValue2;
    int intValue7 = (int) (this.index19 * uiRenderHelper.x);
    int intValue8 = super.guiActionListener.getInt(9);
    int intValue9;
    float quotient =
        (float) (intValue9 = super.guiActionListener.buildInt() - this.index20) / intValue8;
    int index212;
    if (intValue9 < intValue8) {
      if (this.initialized) {
        index212 = createInt(this.clickGuiTheme2, this.clickGuiTheme3, quotient);
        float floatValue3;
        if (quotient < 0.5F) {
          floatValue3 = quotient;
        } else {
          floatValue3 = 1.0F - quotient;
        }

        float quotient2 = floatValue / 5.0F;
        float quotient3 = floatValue2 / 5.0F;
        total += quotient2 * floatValue3;
        total2 += quotient3 * floatValue3;
        floatValue -= quotient2 * 2.0F * floatValue3;
        floatValue2 -= quotient3 * 2.0F * floatValue3;
      } else {
        index212 = createInt(this.clickGuiTheme3, this.clickGuiTheme2, quotient);
      }
    } else if (this.initialized) {
      index212 = this.clickGuiTheme3.getInt7();
    } else {
      index212 = this.clickGuiTheme2.getInt7();
    }

    index212 = uiRenderHelperEntry.getInt(index212);
    intValue5 = uiRenderHelperEntry.getInt(intValue5);
    int intValue10 = MathHelper.getInt(total);
    int intValue11 = MathHelper.getInt(total2);
    int intValue12 = MathHelper.getInt(floatValue);
    int intValue13 = MathHelper.getInt(floatValue2);
    intValue5 = this.createInt(intValue5, intValue8, intValue9);
    uiRenderHelper.applyInt(
        intValue10,
        intValue11,
        intValue10 + intValue12,
        intValue11 + intValue13,
        intValue7,
        index212);
    if (this.initialized) {
      if (quotient < 1.0F) {
        uiRenderHelper.applyInt(
            intValue10, intValue11, (int) (total + floatValue * quotient), intValue11 + intValue13);
      }

      uiRenderHelper.processInt(
          FontAsciiTable.slot, intValue10, intValue11, intValue12, intValue13, intValue5);
      if (quotient < 1.0F) {
        uiRenderHelper.applyInt(index32, index42, index52, index62);
      }
    }

    if (this.abstractFontRenderer != null) {
      index32 = super.index3;
      index42 = super.index4;
      index52 = super.index5;
      index62 = super.index6;
      intValue8 = intValue10 + intValue12 + (int) (2.0F * uiRenderHelper.x);
      index212 = intValue10 - intValue8;
      CheckboxComponent checkboxComponent = this;
      ComponentStyleFactory componentStyleFactory2;
      if (this.index21 == index212) {
        componentStyleFactory2 = this.componentStyleFactory;
      } else {
        this.componentStyleFactory.index =
            this.abstractFontRenderer.getInt(this.protectedCharSequence);
        this.componentStyleFactory.count = this.abstractFontRenderer.getInt();
        this.componentStyleFactory.protectedCharSequence = this.protectedCharSequence;
        this.index21 = index212;
        if (this.componentStyleFactory.index <= index212) {
          componentStyleFactory2 = this.componentStyleFactory;
        } else {
          {
            for (int index22 = this.protectedCharSequence.getInt() - 1;
                index22 >= 0;
                index22 += -1) {
              checkboxComponent.protectedStringBuilder.append2();
              checkboxComponent.protectedStringBuilder.append(
                  checkboxComponent.protectedCharSequence, index22);
              checkboxComponent.protectedStringBuilder.appendProtectedCharSeque(
                  StringTable.STR_SYMBOL_B26E);
              int index23 =
                  checkboxComponent.abstractFontRenderer.getInt(
                      checkboxComponent.protectedStringBuilder);
              checkboxComponent.componentStyleFactory.protectedCharSequence =
                  checkboxComponent.protectedStringBuilder;
              checkboxComponent.componentStyleFactory.index = index23;
              if (index23 < index212) {

                break;
              }
            }

            componentStyleFactory2 = checkboxComponent.componentStyleFactory;
          }
        }
      }

      int sum = intValue2 + (intValue3 - componentStyleFactory2.count) / 2;
      float floatValue4 = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
      if (componentStyleFactory2.protectedCharSequence != this.protectedCharSequence
          && this.running
          && super.guiActionListener.buildInt() - this.address < 2000L) {
        super.guiActionListener.setUiRenderHelper(uiRenderHelper);
        int sum2 = intValue8 + 2;
        int sum3 = sum + 2;
        ProtectedCharSequence protectedCharSequence2 = this.protectedCharSequence;
        AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer2, protectedCharSequence2, sum2, sum3, -16777216, floatValue4);
        ProtectedCharSequence protectedCharSequence3 = this.protectedCharSequence;
        AbstractFontRenderer abstractFontRenderer3 = this.abstractFontRenderer;
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer3, protectedCharSequence3, intValue8, sum, intValue6, floatValue4);
      } else {
        intValue10 = MathHelper.createInt(intValue10, index52);
        uiRenderHelper.applyInt(index32, index42, intValue10, index62);
        float floatValue5 = intValue8;
        float floatValue6 = sum;
        AbstractFontRenderer abstractFontRenderer4 = this.abstractFontRenderer;
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer4,
            componentStyleFactory2,
            floatValue5,
            floatValue6,
            intValue6,
            floatValue4);
      }
    }

    long intValue14;
    if (super.protectedString != null
        && this.running
        && (intValue14 = super.guiActionListener.buildInt()) - this.address > 250L
        && intValue14 - this.address < 7500L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, (int) this.speed, (int) this.range);
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    if (!(super.z <= 0.0F) && !(super.width <= 0.0F)) {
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
        int index72 = super.index7;
        uiRenderHelper.applyInt(index32, index42, index52, index62);
        this.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry, index72, index82, index102);
      } finally {
        uiRenderHelperEntry.refresh();
      }
    }
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.clickGuiTheme != null) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    ClickGuiTheme clickGuiTheme32;
    if (this.initialized) {
      clickGuiTheme32 = this.clickGuiTheme3;
    } else {
      clickGuiTheme32 = this.clickGuiTheme2;
    }

    int intValue;
    if (this.isActive3()) {
      if (this.running) {
        if (this.clickGuiTheme8 != null && this.initialized) {
          intValue = clickGuiTheme32.getInt7();
        } else {
          intValue = clickGuiTheme32.fromFloat(0.15F);
        }
      } else {
        intValue = clickGuiTheme32.getInt7();
      }
    } else if (this.running) {
      intValue = clickGuiTheme32.createInt(0.3F, 0.15F);
    } else {
      intValue = clickGuiTheme32.findInt(0.3F);
    }

    int difference = super.slot - super.keyCode;
    int difference2 = super.button - super.color;
    if (this.kind == 1) {
      uiRenderHelper.updateInt(super.color, super.keyCode, difference, intValue);
    } else {
      uiRenderHelper.applyInt(
          super.color,
          super.keyCode,
          super.color + difference,
          super.keyCode + difference,
          intValue);
      if (this.clickGuiTheme8 != null && !this.initialized) {
        int quotient = difference2 / 4;
        uiRenderHelper.applyInt(
            super.color + quotient,
            super.keyCode + quotient,
            super.color + difference - quotient,
            super.keyCode + difference - quotient,
            intValue);
      }
    }

    if (this.abstractFontRenderer != null) {
      int sum = super.color + difference + 2;
      int sum2 = super.keyCode + (difference - this.abstractFontRenderer.getInt()) / 2;
      if (this.isActive3()) {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.protectedCharSequence,
            sum,
            sum2,
            this.clickGuiTheme6.getInt7());
      } else {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.protectedCharSequence,
            sum,
            sum2,
            this.clickGuiTheme7.getInt7());
      }
    }

    long intValue2;
    if (super.protectedString != null
        && this.running
        && (intValue2 = super.guiActionListener.buildInt()) - this.address > 250L
        && intValue2 - this.address < 7500L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, (int) this.speed, (int) this.range);
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  public final void setProtectedCharSeque(ProtectedCharSequence protectedCharSequence2) {
    if (!this.protectedCharSequence.equals(protectedCharSequence2)) {
      this.protectedCharSequence = protectedCharSequence2;
      this.index21 = -1;
    }
  }

  @Override
  public void refresh() {
    this.index21 = -1;
  }

  @Override
  public ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedCharSequence;
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      boolean initialized2 = this.initialized;
      this.initialized =
          this.checkableToggleRow != null
              ? this.checkableToggleRow.matchesCheckboxComponent(this, !this.initialized)
              : !this.initialized;
      if (initialized2 != this.initialized && super.guiActionListener != null) {
        this.index20 = super.guiActionListener.buildInt();
      }

      this.applyBoolean(initialized2, true);
    }
  }

  @Override
  public void applyFloat(float speed2, float range2, float floatValue, float floatValue2) {
    this.speed = speed2;
    this.range = range2;
  }

  @Override
  public void applyFloat(float speed2, float range2) {
    this.address = super.guiActionListener.buildInt();
    this.speed = speed2;
    this.range = range2;
    this.running = true;
    super.applyFloat(speed2, range2);
  }

  @Override
  public void execute() {
    this.running = false;
    super.execute();
  }

  public final void setBoolean(boolean initialized2) {
    boolean initialized3 = this.initialized;
    if (this.checkableToggleRow != null) {
      this.initialized = this.checkableToggleRow.matchesCheckboxComponent(this, initialized2);
    } else {
      this.initialized = initialized2;
    }

    if (initialized3 != initialized2 && super.guiActionListener != null) {
      this.index20 = super.guiActionListener.buildInt();
    }

    this.applyBoolean(initialized3, false);
  }

  public final boolean isInitialized() {
    return this.initialized;
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  public final void setClickGuiTheme3(ClickGuiTheme clickGuiTheme32) {
    this.clickGuiTheme3 = clickGuiTheme32;
  }

  public final void reset5() {
    this.kind = 1;
  }

  public final void setCheckboxComponentEntry(CheckboxComponentEntry checkboxComponentEntry2) {
    this.checkboxComponentEntry = checkboxComponentEntry2;
  }

  private void applyBoolean(boolean flag, boolean flag2) {
    if (this.checkboxComponentEntry != null) {
      this.checkboxComponentEntry.applyCheckboxComponent(this, flag, flag2);
    }
  }

  public final void setClickGuiTheme8(ClickGuiTheme clickGuiTheme82) {
    this.clickGuiTheme8 = clickGuiTheme82;
  }

  public final void applyClickGuiTheme(ClickGuiTheme clickGuiTheme62) {
    this.clickGuiTheme6 = clickGuiTheme62;
    this.clickGuiTheme7 = clickGuiTheme62.append();
  }

  @Override
  public void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    this.refresh();
  }

  @Override
  public AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }

  @Override
  public float getFloat() {
    return super.getX();
  }

  @Override
  public float readFloat() {
    return super.getY();
  }

  @Override
  public float buildFloat() {
    return super.getZ2();
  }

  @Override
  public float createFloat() {
    return super.getWidth();
  }

  @Override
  public float computeFloat() {
    return super.computeFloat();
  }

  @Override
  public float getFloat2() {
    return super.getFloat2();
  }

  @Override
  public boolean isActive() {
    return (super.isActive());
  }
}
