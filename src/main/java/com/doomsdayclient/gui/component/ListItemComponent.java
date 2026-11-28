package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.ComponentStyleFactory;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class ListItemComponent extends GuiComponent implements HoverableComponent {
  public byte kind;
  public byte tag = 1;
  public boolean initialized;
  public AbstractFontRenderer abstractFontRenderer;
  public ProtectedCharSequence protectedCharSequence = StringTable.STR_EMPTY4;
  @Deprecated public boolean running;
  public ButtonClickListener buttonClickListener;
  public ClickGuiTheme clickGuiTheme2;
  public ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME;
  public ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME5;
  public ClickGuiTheme clickGuiTheme5 = ClickGuiTheme.CLICK_GUI_THEME9;
  public ClickGuiTheme clickGuiTheme6;
  public boolean loaded;
  public boolean ready;
  public boolean cancelled;
  private boolean dirty;
  private boolean focused;
  private GuiComponent guiComponent;
  private float speed;
  private float range;
  public boolean pressed;
  private int index17;
  private final ComponentStyleFactory componentStyleFactory = new ComponentStyleFactory();
  private int index18;
  private final ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  public float distance;
  public float factor;
  public long address;

  public ListItemComponent() {}

  @Override
  public void applyFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      ;
    }
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.range =
          (float)
              (this.range
                  + MathHelper.getDouble7(floatValue3 * floatValue3 + floatValue4 * floatValue4));
    }
  }

  @Override
  public void processFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  @Override
  public void writeFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.range = 0.0F;
  }

  public ListItemComponent(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
    this.setDialogModalOverlay(super.dialogModalOverlay);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.buttonClickListener != null) {
      this.buttonClickListener.applyGuiComponent(this, floatValue, floatValue2, keyNameRegistry);
    }

    this.range = 0.0F;
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    if (uiRenderHelper.enabled || super.guiActionListener.getListItemComponent() != this) {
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
      } else if (this.initialized && this.clickGuiTheme2 != null) {
        this.applyUiRenderHelper(
            uiRenderHelper, uiRenderHelperEntry, this.clickGuiTheme2.getInt(uiRenderHelperEntry));
      }

      if (this.clickGuiTheme2 != null) {
        int floatValue = this.clickGuiTheme2.createInt();
        int intValue2 =
            (int) this.createFloat((float) floatValue, super.guiActionListener.getInt(1));
        boolean initialized2 = this.initialized;
        if (floatValue != intValue2) {
          floatValue = intValue2;
          initialized2 = true;
        }

        if (initialized2) {
          int intValue3 = this.clickGuiTheme2.findInt(floatValue);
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

      if (this.abstractFontRenderer != null) {
        int difference = index92 - index72;
        int difference2 = index102 - index82;
        float floatValue2 = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
        ComponentStyleFactory componentStyleFact =
            this.getComponentStyleFact((int) (difference + uiRenderHelper.x));
        float floatValue3;
        if (this.kind == 1) {
          float product = componentStyleFact.index * floatValue2;
          floatValue3 = index72 + (difference - product) / 2.0F;
        } else if (this.kind == 2) {
          float product2 = componentStyleFact.count * floatValue2;
          floatValue3 = index92 - product2;
        } else {
          floatValue3 = index72;
        }

        float product3 = componentStyleFact.count * floatValue2;
        if (this.tag == 1) {
          product3 = index82 + (difference2 - product3) / 2.0F;
        } else if (this.tag == 2) {
          product3 = index142 + product3;
        } else {
          product3 = index82 - product3;
        }

        if (floatValue2 == 1.0F) {
          floatValue3 = MathHelper.getInt(floatValue3);
          product3 = MathHelper.getInt(product3);
        }

        if (this.kind == 0 || this.kind == 2) {
          ;
        }

        if (this.ready) {
          AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
          float sum = floatValue3 + 1.0F;
          float sum2 = product3 + 1.0F;
          int intValue4 = this.clickGuiTheme5.getInt(uiRenderHelperEntry);
          uiRenderHelper.applyAbstractFontRender(
              abstractFontRenderer2, componentStyleFact, sum, sum2, intValue4, floatValue2);
        }

        if (this.isActive3()) {
          if (this.initialized && this.clickGuiTheme6 != null) {
            AbstractFontRenderer abstractFontRenderer3 = this.abstractFontRenderer;
            int intValue5 = this.clickGuiTheme6.getInt(uiRenderHelperEntry);
            uiRenderHelper.applyAbstractFontRender(
                abstractFontRenderer3,
                componentStyleFact,
                floatValue3,
                product3,
                intValue5,
                floatValue2);
          } else {
            AbstractFontRenderer abstractFontRenderer4 = this.abstractFontRenderer;
            int intValue6 = this.clickGuiTheme3.getInt(uiRenderHelperEntry);
            uiRenderHelper.applyAbstractFontRender(
                abstractFontRenderer4,
                componentStyleFact,
                floatValue3,
                product3,
                intValue6,
                floatValue2);
          }
        } else {
          AbstractFontRenderer abstractFontRenderer5 = this.abstractFontRenderer;
          int intValue7 = this.clickGuiTheme4.getInt(uiRenderHelperEntry);
          uiRenderHelper.applyAbstractFontRender(
              abstractFontRenderer5,
              componentStyleFact,
              floatValue3,
              product3,
              intValue7,
              floatValue2);
        }
      }

      long longValue;
      if (super.protectedString != null
          && this.initialized
          && (longValue = getLong()) - this.address > 250L
          && longValue - this.address < 7500L) {
        super.guiActionListener.applyProtectedString(
            super.protectedString, (int) this.distance, (int) this.factor);
      }

      super.setUiRenderHelper(uiRenderHelper);
    }
  }

  @Override
  public void setGuiComponent(GuiComponent guiComponent2) {
    this.pressed = false;
    if (super.guiActionListener != null) {
      super.guiActionListener.reset2();
    }
  }

  public final ComponentStyleFactory getComponentStyleFact(int index182) {
    if (this.index18 == index182) {
      return this.componentStyleFactory;
    } else {
      this.componentStyleFactory.index =
          this.abstractFontRenderer.getInt(this.protectedCharSequence);
      this.componentStyleFactory.count = this.abstractFontRenderer.getInt();
      this.componentStyleFactory.protectedCharSequence = this.protectedCharSequence;
      if (this.kind == 0 || this.kind == 2) {
        this.index18 = index182;
        if (this.componentStyleFactory.index <= index182) {
          this.componentStyleFactory.protectedCharSequence = this.protectedCharSequence;
          return this.componentStyleFactory;
        }

        for (int index19 = this.protectedCharSequence.getInt() - 1; index19 >= 0; index19 += -1) {
          this.protectedStringBuilder.append2();
          this.protectedStringBuilder.append(this.protectedCharSequence, index19);
          this.protectedStringBuilder.appendProtectedCharSeque(StringTable.STR_SYMBOL_B26E);
          int index20;
          if ((index20 = this.abstractFontRenderer.getInt(this.protectedStringBuilder))
              < index182) {
            this.componentStyleFactory.protectedCharSequence = this.protectedStringBuilder;
            this.componentStyleFactory.index = index20;
            return this.componentStyleFactory;
          }
        }
      }

      return this.componentStyleFactory;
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
      int intValue;
      if (!this.running || !this.initialized) {
        intValue = super.clickGuiTheme.getInt7();
      } else if (this.clickGuiTheme2 != null) {
        intValue = this.clickGuiTheme2.getInt7();
      } else {
        intValue = super.clickGuiTheme.fromFloat(0.4F);
      }

      uiRenderHelper.applyInt(super.mode, super.state, super.flags, super.limit, intValue);
    } else if (this.initialized && this.clickGuiTheme2 != null) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, super.limit, this.clickGuiTheme2.getInt7());
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    if (this.abstractFontRenderer != null) {
      int keyCode2 = super.button - super.color;
      int difference = super.slot - super.keyCode;
      int intValue2 = this.abstractFontRenderer.getInt(this.protectedCharSequence);
      int color2;
      if (this.kind == 1) {
        color2 = super.color + (keyCode2 - intValue2) / 2;
      } else if (this.kind == 2) {
        color2 = super.button - intValue2;
      } else {
        color2 = super.color;
      }

      if (this.loaded && this.initialized) {
        uiRenderHelper.applyInt(
            color2,
            super.limit - 1,
            color2 + intValue2,
            super.limit,
            this.clickGuiTheme3.getInt7());
      }

      if (this.tag == 1) {
        keyCode2 = super.keyCode + (difference - this.abstractFontRenderer.getInt()) / 2;
      } else if (this.tag == 2) {
        keyCode2 = super.slot + this.abstractFontRenderer.getInt();
      } else {
        keyCode2 = super.keyCode;
      }

      if (this.ready) {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.protectedCharSequence,
            color2 + 1,
            keyCode2 + 1,
            this.clickGuiTheme5.getInt7());
      }

      if (this.isActive3()) {
        if (this.initialized && this.clickGuiTheme6 != null) {
          uiRenderHelper.applyAbstractFontRender(
              this.abstractFontRenderer,
              this.protectedCharSequence,
              color2,
              keyCode2,
              this.clickGuiTheme6.getInt7());
        } else {
          uiRenderHelper.applyAbstractFontRender(
              this.abstractFontRenderer,
              this.protectedCharSequence,
              color2,
              keyCode2,
              this.clickGuiTheme3.getInt7());
        }
      } else {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.protectedCharSequence,
            color2,
            keyCode2,
            this.clickGuiTheme4.getInt7());
      }
    }

    long longValue;
    if (super.protectedString != null
        && this.initialized
        && (longValue = getLong()) - this.address > 250L
        && longValue - this.address < 7500L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, (int) this.distance, (int) this.factor);
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  public final void applyClickGuiTheme(ClickGuiTheme clickGuiTheme32) {
    this.clickGuiTheme3 = clickGuiTheme32;
    this.clickGuiTheme4 = clickGuiTheme32.append();
    this.clickGuiTheme5 = this.clickGuiTheme3.appendFloat(0.75F);
  }

  public final void reset5() {
    this.running = true;
  }

  @Override
  public void applyFloat(float distance2, float factor2, float floatValue, float floatValue2) {
    this.distance = distance2;
    this.factor = factor2;
  }

  @Override
  public void applyFloat(float distance2, float factor2) {
    this.address = GuiComponent.getLong();
    this.distance = distance2;
    this.factor = factor2;
    this.initialized = true;
    super.applyFloat(distance2, factor2);
  }

  @Override
  public void execute() {
    this.initialized = false;
    super.execute();
  }

  public void setProtectedCharSeque(ProtectedCharSequence protectedCharSequence2) {
    if (!this.protectedCharSequence.equals(protectedCharSequence2)) {
      this.protectedCharSequence = protectedCharSequence2;
      this.dispatch();
      this.index18 = -1;
    }
  }

  @Override
  public void refresh() {
    this.index18 = -1;
  }

  @Override
  public ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedCharSequence;
  }

  public final void applyInt(int kind2) {
    this.kind = (byte) kind2;
  }

  public final void reset6() {
    this.tag = 1;
  }

  public final void setClickGuiTheme6(ClickGuiTheme clickGuiTheme62) {
    this.clickGuiTheme6 = clickGuiTheme62;
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  @Override
  public boolean matchesFloat(float floatValue, float floatValue2) {
    return (!(this.cancelled) && (super.matchesFloat(floatValue, floatValue2)));
  }

  @Override
  public void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    this.refresh();
    this.dispatch();
  }

  @Override
  public void execute3() {
    this.dispatch();
  }

  private void dispatch() {
    if (super.guiActionListener != null) {
      ;
    }
  }

  @Override
  public float getZ() {
    if (super.guiActionListener != null) {
      ;
    }

    return super.getZ();
  }

  @Override
  public void onUpdate() {
    super.onUpdate();
    this.refresh();
    this.dispatch();
  }

  @Override
  public AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }
}
