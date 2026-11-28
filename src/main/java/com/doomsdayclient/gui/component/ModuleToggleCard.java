package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.ComponentStyleFactory;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class ModuleToggleCard extends GuiContainer implements HoverableComponent {
  public final ModuleFactory moduleFactory;
  private AbstractFontRenderer abstractFontRenderer;
  private ProtectedString protectedString2 = StringTable.STR_EMPTY4;
  private ClickGuiTheme clickGuiTheme2;
  private ClickGuiTheme clickGuiTheme3;
  private ClickGuiTheme clickGuiTheme4;
  private ClickGuiTheme clickGuiTheme5 = ClickGuiTheme.CLICK_GUI_THEME;
  public ScrollableListContainer scrollableListContainer;
  public ScrollableListContainer scrollableListContainer2;
  private ButtonClickListener buttonClickListener;
  private ClickGuiTheme clickGuiTheme6;
  private byte kind;
  private byte tag = 1;
  private int index17;
  private boolean ready;
  private int index18;
  public int index19;
  private int index20;
  private boolean cancelled;
  private int index21;
  private final ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  private final ComponentStyleFactory componentStyleFactory = new ComponentStyleFactory();
  private float speed;
  private float range;
  private float distance;
  public boolean dirty;
  private long address;
  private float factor;
  private float progress;

  public ModuleToggleCard(
      ModuleFactory moduleFactory2, float floatValue, float floatValue2, float floatValue3) {
    this.moduleFactory = moduleFactory2;
    this.updateFloat(0.0F, floatValue, floatValue2, floatValue3);
    ProtectedString protectedString22 = moduleFactory2.protectedString;
    if (!this.protectedString2.equals(protectedString22)) {
      this.protectedString2 = protectedString22;
      this.index21 = -1;
    }
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    try {
      uiRenderHelperEntry.update();
      super.guiActionListener.setUiRenderHelper(uiRenderHelper);
      this.setUiRenderHelperEntr(uiRenderHelperEntry);
      this.applyUiRenderHelperEntr(uiRenderHelperEntry);
      int index212 = super.guiContainer.index3;
      int index42 = super.guiContainer.index4;
      int index52 = super.guiContainer.index5;
      int index62 = super.guiContainer.index6;
      int index112 = super.index11;
      int index122 = super.index12;
      int index132 = super.index13;
      int index142 = super.index14;
      int index22 = super.index10;
      int index82 = super.index8;
      int index92 = super.index9;
      int index72 = super.index7;
      this.isActive3();
      uiRenderHelper.applyInt(index212, index42, index52, index62);
      if (super.z >= 0.0F && super.width >= 0.0F) {
        if (this.moduleFactory.initialized) {
          if (this.clickGuiTheme4 != null) {
            this.applyUiRenderHelper(
                uiRenderHelper, uiRenderHelperEntry, this.clickGuiTheme4.getInt7());
          }
        } else if (super.clickGuiTheme != null) {
          this.applyUiRenderHelper(
              uiRenderHelper, uiRenderHelperEntry, super.clickGuiTheme.getInt(uiRenderHelperEntry));
        }

        if (super.accountStatusHeader != null) {
          super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
        }

        if (super.accountStatusHeader2 != null) {
          if (super.accountStatusHeader2.clickGuiTheme == super.clickGuiTheme) {
            if (this.moduleFactory.initialized) {
              if (this.clickGuiTheme4 != null) {
                super.accountStatusHeader2.applyUiRenderHelper(
                    uiRenderHelper,
                    this,
                    uiRenderHelper.panelHeaderBar.appendInt(this.clickGuiTheme4.getInt7()));
              }
            } else if (super.clickGuiTheme != null) {
              super.accountStatusHeader2.applyUiRenderHelper(
                  uiRenderHelper,
                  this,
                  uiRenderHelper.panelHeaderBar.appendInt(super.clickGuiTheme.getInt7()));
            }
          } else {
            super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
          }
        }
      }

      index212 = index92 - index72;
      index42 = index22 - index82;
      index52 = index212;
      ModuleToggleCard moduleToggleCard = this;
      ComponentStyleFactory componentStyleFactory2;
      if (this.index21 == index212) {
        componentStyleFactory2 = this.componentStyleFactory;
      } else {
        if (!this.moduleFactory.isActive5()) {
          this.protectedString2 = StringTable.STR_MODE2;
        }

        this.componentStyleFactory.index = this.abstractFontRenderer.getInt(this.protectedString2);
        this.componentStyleFactory.count = this.abstractFontRenderer.getInt();
        this.componentStyleFactory.protectedCharSequence = this.protectedString2;
        this.index21 = index212;
        if (this.componentStyleFactory.index <= index212) {
          componentStyleFactory2 = this.componentStyleFactory;
        } else {
          {
            for (int index23 = this.protectedString2.getInt() - 1; index23 >= 0; index23 += -1) {
              moduleToggleCard.protectedStringBuilder.append2();
              moduleToggleCard.protectedStringBuilder.append(
                  moduleToggleCard.protectedString2, index23);
              moduleToggleCard.protectedStringBuilder.appendProtectedCharSeque(
                  StringTable.STR_SYMBOL_B26E);
              if ((index22 =
                      moduleToggleCard.abstractFontRenderer.getInt(
                          moduleToggleCard.protectedStringBuilder))
                  < index52) {
                moduleToggleCard.componentStyleFactory.protectedCharSequence =
                    moduleToggleCard.protectedStringBuilder;
                moduleToggleCard.componentStyleFactory.index = index22;

                break;
              }
            }

            componentStyleFactory2 = moduleToggleCard.componentStyleFactory;
          }
        }
      }

      if (!this.moduleFactory.isActive5()) {
        uiRenderHelper.applyInt(index112, index122, index132, index122 + 1, -1);
        uiRenderHelper.applyInt(index112, index142 - 1, index132, index142, -1);
      }

      if (this.abstractFontRenderer != null) {
        float floatValue = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
        float floatValue2 = index72;
        float product = componentStyleFactory2.count * floatValue;
        float floatValue3;
        if (this.tag == 1) {
          floatValue3 = index82 + (index42 - product) / 2.0F;
        } else if (this.tag == 2) {
          floatValue3 = index142 + product;
        } else {
          floatValue3 = index82 - product;
        }

        if (floatValue == 1.0F) {
          floatValue2 = MathHelper.getInt(floatValue2);
          floatValue3 = MathHelper.getInt(floatValue3);
        }

        AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
        int intValue = this.clickGuiTheme5.getInt(uiRenderHelperEntry);
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer2,
            componentStyleFactory2,
            floatValue2,
            floatValue3,
            intValue,
            floatValue);
      }

      long longValue;
      if (super.protectedString != null
          && this.cancelled
          && (longValue = getLong()) - this.address > 250L
          && longValue - this.address < 7500L) {
        super.guiActionListener.applyProtectedString(
            super.protectedString, (int) this.factor, (int) this.progress);
      }

      super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
    } finally {
      uiRenderHelperEntry.refresh();
    }
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.clickGuiTheme != null && super.z >= 0.0F && super.width >= 0.0F) {
      if (this.cancelled) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, this.clickGuiTheme2.getInt7());
      } else {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
      }
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    if (this.moduleFactory.initialized && this.clickGuiTheme4 != null) {
      if (this.cancelled) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, this.clickGuiTheme3.getInt7());
      } else {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, this.clickGuiTheme4.getInt7());
      }
    }

    ProtectedString mode2 = this.protectedString2;
    if (!this.moduleFactory.isActive5()) {
      uiRenderHelper.applyInt(super.mode, super.state, super.flags, super.state + 1, -1);
      uiRenderHelper.applyInt(super.mode, super.limit - 1, super.flags, super.limit, -1);
      mode2 = StringTable.STR_MODE2;
    }

    if (this.abstractFontRenderer != null) {
      int difference = super.button - super.color;
      int difference2 = super.slot - super.keyCode;
      difference =
          MathHelper.getInt(
              (float) (super.color + (difference - this.abstractFontRenderer.getInt(mode2)) / 2));
      difference2 =
          MathHelper.getInt(
              (float) (super.keyCode + (difference2 - this.abstractFontRenderer.getInt()) / 2 - 1));
      uiRenderHelper.applyAbstractFontRender(
          this.abstractFontRenderer, mode2, difference, difference2, -1);
    }

    long longValue;
    if (super.protectedString != null
        && this.cancelled
        && (longValue = getLong()) - this.address > 250L
        && longValue - this.address < 7500L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, (int) this.factor, (int) this.progress);
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public void writeFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.isValid()) {
      if (super.guiActionListener != null) {
        floatValue2 /= super.guiActionListener.getFloat();
      }

      this.speed = super.y - floatValue2;
      this.range = super.y;
      if (super.guiContainer instanceof NumberSliderComponent) {
        ((NumberSliderComponent) super.guiContainer).writeGuiContainer(this);
      }
    }
  }

  @Override
  public void applyFloat(
      float distance2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33 && this.isValid()) {
      if (super.guiActionListener != null) {
        floatValue /= super.guiActionListener.getFloat();
      }

      distance2 = this.speed + floatValue;
      if ((distance2 = MathHelper.parseFloat(this.range - distance2)) > this.distance) {
        this.distance = distance2;
      }

      this.dispatch(this.getX(), this.speed + floatValue);
      if (super.guiContainer instanceof SliderTrackComponent) {
        ((SliderTrackComponent) super.guiContainer).applyGuiContainer(this);
      }
    }
  }

  @Override
  public void processFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.isValid()) {
      this.dirty = (this.distance > super.width / 4.0F);
      this.distance = 0.0F;
      super.processFloat(floatValue, floatValue2, keyNameRegistry);
      if (super.guiContainer instanceof NumberSliderComponent) {
        ((NumberSliderComponent) super.guiContainer).setGuiContainer(this);
      }
    }
  }

  @Override
  public void refresh() {
    this.index21 = -1;
  }

  @Override
  public ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedString2;
  }

  public final boolean hasReady() {
    return this.ready;
  }

  @Override
  public void applyFloat(float factor2, float progress2, float floatValue, float floatValue2) {
    if (super.guiActionListener != null) {
      this.ready = false;
      if (!this.cancelled) {
        this.cancelled = true;
        super.step = super.guiActionListener.buildInt();
      }

      this.factor = factor2;
      this.progress = progress2;
    }
  }

  public final int getIndex19() {
    return this.index19;
  }

  @Override
  public void applyFloat(float factor2, float progress2) {
    this.factor = factor2;
    this.progress = progress2;
    this.ready = false;
    this.address = GuiComponent.getLong();
    this.cancelled = true;
  }

  @Override
  public void execute() {
    this.ready = false;
    this.cancelled = false;
    this.dirty = false;
  }

  public final void reset6() {
    if (!this.scrollableListContainer.active) {
      this.index18 = super.guiActionListener.buildInt();
      this.scrollableListContainer.applyBoolean(true);
      this.scrollableListContainer.index15 = this.index20;
      if (this.scrollableListContainer.index15 == 10) {
        this.scrollableListContainer.index16 = 11;
      } else if (this.scrollableListContainer.index15 == 11) {
        this.scrollableListContainer.index16 = 10;
      } else {
        this.scrollableListContainer.index16 = this.scrollableListContainer.index15;
      }

      if (super.guiContainer instanceof NumberSliderComponent) {
        ((NumberSliderComponent) super.guiContainer).execute2();
      }
    }
  }

  public final void reset7() {
    if (this.scrollableListContainer.active) {
      this.index18 = super.guiActionListener.buildInt();
      this.scrollableListContainer.applyBoolean(false);
      if (super.guiContainer instanceof NumberSliderComponent) {
        ((NumberSliderComponent) super.guiContainer).execute2();
      }

      this.scrollableListContainer.index15 = this.index20;
      if (this.scrollableListContainer.index15 == 10) {
        this.scrollableListContainer.index16 = 11;
      } else if (this.scrollableListContainer.index15 == 11) {
        this.scrollableListContainer.index16 = 10;
      } else {
        this.scrollableListContainer.index16 = this.scrollableListContainer.index15;
      }
    }
  }

  public final int getIndex17() {
    return this.index17;
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.dirty) {
      this.dirty = false;
    }
  }

  public final void applyClickGuiTheme(ClickGuiTheme clickGuiTheme42) {
    this.clickGuiTheme4 = clickGuiTheme42;
    this.clickGuiTheme3 = this.clickGuiTheme4.appendFloat2(0.15F);
  }

  @Override
  public boolean matchesFloat(float floatValue, float floatValue2) {
    return super.matchesFloat(floatValue, floatValue2);
  }

  @Override
  public void setClickGuiTheme(ClickGuiTheme clickGuiTheme7) {
    super.setClickGuiTheme(clickGuiTheme7);
    this.clickGuiTheme2 = super.clickGuiTheme.appendFloat2(0.15F);
  }

  public final void setScrollableListCont(ScrollableListContainer scrollableListContainer3) {
    if (this.scrollableListContainer != null) {
      this.scrollableListContainer.setGuiContainer2(null);
    }

    this.scrollableListContainer = scrollableListContainer3;
    if (this.scrollableListContainer != null) {
      this.scrollableListContainer.setGuiContainer2(this);
    }
  }

  @Override
  public void d_() {
    super.d_();
  }

  @Override
  public boolean isActive() {
    if (super.isActive()) {
      float mode2 = super.mode;
      float state2 = super.state;
      float flags2 = super.flags;
      float limit2 = super.limit;
      float capacity2 = super.guiContainer.capacity;
      float offset2 = super.guiContainer.offset;
      float delay2 = super.guiContainer.delay;
      float ticks2 = super.guiContainer.ticks;
      if (matchesFloat(mode2, state2, flags2, limit2, capacity2, offset2, delay2, ticks2)) {
        return true;
      }

      if (this.scrollableListContainer != null) {
        ;
      }
    }

    return false;
  }

  public final ScrollableListContainer getScrollableListContainer() {
    return this.scrollableListContainer;
  }

  @Override
  public final boolean isValid() {
    if (super.guiContainer == null) {
      return false;
    } else {
      return ((super.guiContainer instanceof SliderTrackComponent)
          && (((SliderTrackComponent) super.guiContainer).isFocused()));
    }
  }

  public final void setClickGuiTheme5(ClickGuiTheme clickGuiTheme52) {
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

  @Override
  public final void applyGuiComponent(GuiComponent guiComponent, float floatValue) {
    if (guiComponent == this.scrollableListContainer && super.guiContainer != null) {
      super.guiContainer.applyGuiComponent(guiComponent, floatValue);
    }
  }

  @Override
  public final void updateGuiComponent(GuiComponent guiComponent, float floatValue) {
    if (guiComponent == this.scrollableListContainer && super.guiContainer != null) {
      super.guiContainer.updateGuiComponent(guiComponent, floatValue);
    }
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent, float floatValue, float floatValue2) {
    if (guiComponent == this.scrollableListContainer && super.guiContainer != null) {
      super.guiContainer.applyGuiComponent(guiComponent, floatValue, floatValue2);
    }
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    if (guiComponent == this.scrollableListContainer && super.guiContainer != null) {
      super.guiContainer.applyGuiComponent(
          guiComponent, floatValue, floatValue2, floatValue3, floatValue4);
    }
  }
}
