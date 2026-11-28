package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.ComponentStyleFactory;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class BindInputField extends GuiComponent implements HoverableComponent {
  private KeybindSetting keybindSetting;
  private AbstractFontRenderer abstractFontRenderer;
  private ProtectedCharSequence protectedCharSequence = StringTable.STR_EMPTY4;
  public boolean initialized;
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME;
  private ClickGuiTheme clickGuiTheme3;
  private final ComponentStyleFactory componentStyleFactory = new ComponentStyleFactory();
  private boolean running;
  private boolean loaded;

  public BindInputField() {}

  public BindInputField(
      KeybindSetting keybindSetting2, float floatValue, float floatValue2, float floatValue3) {
    this.keybindSetting = keybindSetting2;
    this.updateFloat(floatValue, floatValue2, floatValue3, 12.0F);
    this.setProtectedCharSeque(keybindSetting2.protectedString);
  }

  @Override
  public final void setGuiComponent(GuiComponent guiComponent) {
    this.running = false;
    ProtectedString none;
    if (this.keybindSetting.getKeyNameRegistry() == null) {
      none = StringTable.STR_NONE;
    } else {
      none = this.keybindSetting.getKeyNameRegistry().protectedString2;
    }

    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder())
        .appendProtectedCharSeque(this.keybindSetting.protectedString2);
    builder.appendChar(':');
    builder.appendChar(' ');
    builder.appendProtectedCharSeque(none);
    this.setProtectedCharSeque(builder);
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int index102 = super.guiContainer.index3;
    int index82 = super.guiContainer.index4;
    int index92 = super.guiContainer.index5;
    int index72 = super.guiContainer.index6;
    uiRenderHelper.applyInt(index102, index82, index92, index72);
    index102 = super.index10;
    index82 = super.index8;
    index92 = super.index9;
    index72 = super.index7;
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
    } else if (this.loaded) {
      ;
    }

    uiRenderHelper.applyInt(super.index3, super.index4, super.index5, super.index6);
    if (this.abstractFontRenderer != null) {
      ComponentStyleFactory componentStyleFact = this.getComponentStyleFact();
      index92 -= index72;
      index102 -= index82;
      float floatValue = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
      index92 = (int) (index72 + (index92 - componentStyleFact.index * floatValue) / 2.0F);
      index102 = (int) (index82 + (index102 - componentStyleFact.count * floatValue) / 2.0F);
      AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
      float floatValue2 = index92;
      float floatValue3 = index102;
      int intValue2 = this.clickGuiTheme2.getInt(uiRenderHelperEntry);
      uiRenderHelper.applyAbstractFontRender(
          abstractFontRenderer2,
          componentStyleFact,
          floatValue2,
          floatValue3,
          intValue2,
          floatValue);
    }

    super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.clickGuiTheme != null || super.accountStatusHeader != null) {
      if (super.clickGuiTheme != null) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    if (this.abstractFontRenderer != null) {
      ComponentStyleFactory componentStyleFact = this.getComponentStyleFact();
      int difference = super.button - super.color;
      int difference2 = super.slot - super.keyCode;
      difference = super.color + (difference - componentStyleFact.index) / 2;
      difference2 = super.keyCode + (difference2 - componentStyleFact.count) / 2;
      uiRenderHelper.applyAbstractFontRender(
          this.abstractFontRenderer,
          componentStyleFact,
          difference,
          difference2,
          this.clickGuiTheme2.getInt7());
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  private ComponentStyleFactory getComponentStyleFact() {
    this.componentStyleFactory.protectedCharSequence = this.protectedCharSequence;
    this.componentStyleFactory.index = this.abstractFontRenderer.getInt(this.protectedCharSequence);
    this.componentStyleFactory.count = this.abstractFontRenderer.getInt();
    return this.componentStyleFactory;
  }

  public final void setProtectedCharSeque(ProtectedCharSequence protectedCharSequence2) {
    if (!this.protectedCharSequence.equals(protectedCharSequence2)) {
      this.protectedCharSequence = protectedCharSequence2;
    }
  }

  @Override
  public final void refresh() {}

  @Override
  public final ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedCharSequence;
  }

  @Override
  public final void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    this.refresh();
  }

  @Override
  public final void applyFloat(float floatValue, float floatValue2) {
    this.loaded = true;
  }

  @Override
  public final void execute() {
    this.loaded = false;
  }

  @Override
  public final void updateKeyNameRegistry(
      KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {
    if (keyNameRegistry == KeyCode.keyNameRegistry12) {
      this.running = false;
    }

    if (this.running) {
      if (keyNameRegistry != KeyCode.keyNameRegistry15
          && keyNameRegistry != KeyCode.keyNameRegistry16) {
        this.keybindSetting.setKeyNameRegistry(keyNameRegistry);
      } else {
        this.keybindSetting.setKeyNameRegistry(null);
      }

      this.running = false;
    }
  }

  @Override
  public final void applyChar(char character, int intValue) {
    KeyNameRegistry keyNameRegistry;
    if ((keyNameRegistry = KeyCode.findKeyNameRegistry(intValue)) == KeyCode.keyNameRegistry12) {
      this.running = false;
    }

    if (this.running) {
      if (keyNameRegistry != KeyCode.keyNameRegistry15
          && keyNameRegistry != KeyCode.keyNameRegistry16) {
        this.keybindSetting.setKeyNameRegistry(keyNameRegistry);
      } else {
        this.keybindSetting.setKeyNameRegistry(null);
      }

      this.running = false;
    }
  }

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.running = !(this.running);
      if (this.running) {
        this.setProtectedCharSeque(
            new ProtectedStringBuilder(this.keybindSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_9188));
      } else {
        ProtectedString none;
        if (this.keybindSetting.getKeyNameRegistry() == null) {
          none = StringTable.STR_NONE;
        } else {
          none = this.keybindSetting.getKeyNameRegistry().protectedString2;
        }

        ProtectedStringBuilder builder;
        (builder = new ProtectedStringBuilder())
            .appendProtectedCharSeque(this.keybindSetting.protectedString2);
        builder.appendChar(':');
        builder.appendChar(' ');
        builder.appendProtectedCharSeque(none);
        this.setProtectedCharSeque(builder);
      }
    } else {
      if (keyNameRegistry == KeyCode.keyNameRegistry34) {
        if (this.running) {
          this.keybindSetting.setKeyNameRegistry(null);
          this.running = false;
          return;
        }
      } else if (keyNameRegistry == KeyCode.keyNameRegistry35 && this.initialized && this.running) {
        this.keybindSetting.setKeyNameRegistry(KeyCode.keyNameRegistry35);
        this.running = false;
      }
    }
  }

  @Override
  public final void setClickGuiTheme(ClickGuiTheme clickGuiTheme4) {
    super.setClickGuiTheme(clickGuiTheme4);
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  @Override
  public final AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }
}
