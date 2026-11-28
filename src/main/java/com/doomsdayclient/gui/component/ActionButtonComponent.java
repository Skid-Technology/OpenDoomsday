package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.ComponentStyleFactory;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class ActionButtonComponent extends GuiComponent implements HoverableComponent {
  public static final byte LEVEL = 0;
  public static final byte TYPE_CODE = 1;
  public static final byte KIND2 = 2;
  public static final byte KIND3 = 0;
  public static final byte KIND4 = 1;
  public static final byte KIND5 = 2;
  public byte kind;
  public byte tag = 1;
  public boolean initialized;
  public boolean running;
  public ClickGuiTheme clickGuiTheme2;
  public ButtonClickListener buttonClickListener;
  public ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME;
  public ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME5;
  public ClickGuiTheme clickGuiTheme5;
  public AbstractFontRenderer abstractFontRenderer;
  public ProtectedCharSequence protectedCharSequence = StringTable.STR_EMPTY4;
  private final ComponentStyleFactory componentStyleFactory = new ComponentStyleFactory();
  private int index17;
  private final ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();

  public ActionButtonComponent() {}

  public ActionButtonComponent(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.buttonClickListener != null) {
      this.buttonClickListener.applyGuiComponent(this, floatValue, floatValue2, keyNameRegistry);
    }
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int index142 = super.guiContainer.index3;
    int index102 = super.guiContainer.index4;
    int index82 = super.guiContainer.index5;
    int index92 = super.guiContainer.index6;
    uiRenderHelper.applyInt(index142, index102, index82, index92);
    index142 = super.index14;
    index102 = super.index10;
    index82 = super.index8;
    index92 = super.index9;
    int index72 = super.index7;
    boolean active3 = this.isActive3();
    if (super.clickGuiTheme != null) {
      int intValue;
      if (!active3 && this.clickGuiTheme5 != null) {
        intValue = super.clickGuiTheme.createInt(this.clickGuiTheme5, uiRenderHelperEntry);
      } else {
        intValue = super.clickGuiTheme.getInt(uiRenderHelperEntry);
      }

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

    if (this.clickGuiTheme2 != null && active3) {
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
          if (super.accountStatusHeader2.clickGuiTheme != super.clickGuiTheme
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
      int difference = index92 - index72;
      int difference2 = index102 - index82;
      ComponentStyleFactory componentStyleFact = this.getComponentStyleFact(difference);
      float floatValue2 = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
      float floatValue3;
      if (this.kind == 1) {
        float product = componentStyleFact.index * floatValue2;
        floatValue3 = index72 + (difference - product) / 2.0F;
      } else if (this.kind == 2) {
        float product2 = componentStyleFact.index * floatValue2;
        floatValue3 = index92 - product2;
      } else {
        floatValue3 = index72;
      }

      float count2;
      if (this.tag == 1) {
        float product3 = componentStyleFact.count * floatValue2;
        count2 = index82 + (difference2 - product3) / 2.0F;
      } else if (this.tag == 2) {
        float product4 = componentStyleFact.count * floatValue2;
        count2 = index142 + product4;
      } else {
        float product5 = componentStyleFact.count * floatValue2;
        count2 = index82 - product5;
      }

      count2--;
      if (floatValue2 == 1.0F) {
        floatValue3 = MathHelper.getInt(floatValue3);
        count2 = MathHelper.getInt(count2);
      }

      if (!active3 && this.clickGuiTheme4 != null) {
        AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
        int intValue3 = this.clickGuiTheme4.getInt(uiRenderHelperEntry);
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer2, componentStyleFact, floatValue3, count2, intValue3, floatValue2);
      } else {
        int intValue4;
        if (!active3 && this.clickGuiTheme5 != null) {
          intValue4 = this.clickGuiTheme3.createInt(this.clickGuiTheme5, uiRenderHelperEntry);
        } else {
          intValue4 = this.clickGuiTheme3.getInt(uiRenderHelperEntry);
        }

        AbstractFontRenderer abstractFontRenderer3 = this.abstractFontRenderer;
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer3, componentStyleFact, floatValue3, count2, intValue4, floatValue2);
      }
    }

    super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
  }

  public ComponentStyleFactory getComponentStyleFact(int index172) {
    if (this.index17 == index172) {
      return this.componentStyleFactory;
    } else {
      this.componentStyleFactory.index =
          this.abstractFontRenderer.getInt(this.protectedCharSequence);
      this.componentStyleFactory.count = this.abstractFontRenderer.getInt();
      this.componentStyleFactory.protectedCharSequence = this.protectedCharSequence;
      if (this.kind == 0 || this.kind == 2) {
        this.index17 = index172;
        if (this.componentStyleFactory.index <= index172) {
          this.componentStyleFactory.protectedCharSequence = this.protectedCharSequence;
          return this.componentStyleFactory;
        }

        for (int index18 = this.protectedCharSequence.getInt() - 1; index18 >= 0; index18 += -1) {
          this.protectedStringBuilder.append2();
          this.protectedStringBuilder.append(this.protectedCharSequence, index18);
          this.protectedStringBuilder.appendProtectedCharSeque(StringTable.STR_SYMBOL_B26E);
          int index19;
          if ((index19 = this.abstractFontRenderer.getInt(this.protectedStringBuilder))
              < index172) {
            this.componentStyleFactory.protectedCharSequence = this.protectedStringBuilder;
            this.componentStyleFactory.index = index19;
            return this.componentStyleFactory;
          }
        }
      }

      return this.componentStyleFactory;
    }
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    int total = super.slot;
    if (super.clickGuiTheme != null) {
      if (!this.running || !this.initialized) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, total, super.clickGuiTheme.getInt7());
      } else if (this.clickGuiTheme2 != null) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, total, this.clickGuiTheme2.getInt7());
      } else {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, total, super.clickGuiTheme.fromFloat(0.4F));
      }
    } else if (this.initialized && this.clickGuiTheme2 != null) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, total, this.clickGuiTheme2.getInt7());
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, this.initialized);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    if (this.abstractFontRenderer != null) {
      int color2 = super.button - super.color;
      int difference = super.slot - super.keyCode;
      if (this.kind == 1) {
        color2 =
            super.color
                + (color2 - this.abstractFontRenderer.getInt(this.protectedCharSequence)) / 2;
      } else if (this.kind == 2) {
        color2 = super.button - this.abstractFontRenderer.getInt(this.protectedCharSequence);
      } else {
        color2 = super.color;
      }

      if (this.tag == 1) {
        total = super.keyCode + (difference - this.abstractFontRenderer.getInt()) / 2;
      } else if (this.tag == 2) {
        total += this.abstractFontRenderer.getInt();
      } else {
        total = super.keyCode;
      }

      uiRenderHelper.applyAbstractFontRender(
          this.abstractFontRenderer,
          this.protectedCharSequence,
          color2,
          total,
          this.clickGuiTheme3.getInt7());
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  public boolean isRunning() {
    return this.running;
  }

  public void setRunning(boolean running2) {
    this.running = running2;
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.initialized = true;
  }

  @Override
  public void execute() {
    this.initialized = false;
  }

  public void setProtectedCharSeque(ProtectedCharSequence protectedCharSequence2) {
    if (!this.protectedCharSequence.equals(protectedCharSequence2)) {
      this.protectedCharSequence = protectedCharSequence2;
      this.index17 = -1;
    }
  }

  @Override
  public void refresh() {
    this.index17 = -1;
  }

  @Override
  public ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedCharSequence;
  }

  public byte getByte() {
    return this.kind;
  }

  public void setKind(byte kind2) {
    this.kind = kind2;
  }

  public byte getTag() {
    return this.tag;
  }

  public void setTag(byte tag2) {
    this.tag = tag2;
  }

  public ClickGuiTheme getClickGuiTheme2() {
    return this.clickGuiTheme2;
  }

  public void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  public void applyClickGuiTheme(ClickGuiTheme clickGuiTheme32) {
    this.clickGuiTheme3 = clickGuiTheme32;
    this.clickGuiTheme4 = clickGuiTheme32.append();
  }

  public ClickGuiTheme getClickGuiTheme3() {
    return this.clickGuiTheme3;
  }

  public void setClickGuiTheme4(ClickGuiTheme clickGuiTheme42) {
    this.clickGuiTheme4 = clickGuiTheme42;
  }

  public void setClickGuiTheme5(ClickGuiTheme clickGuiTheme52) {
    this.clickGuiTheme5 = clickGuiTheme52;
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
}
