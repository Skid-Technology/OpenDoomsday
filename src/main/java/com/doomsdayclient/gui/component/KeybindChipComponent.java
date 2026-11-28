package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.ComponentStyleFactory;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.setting.BindSetting;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public final class KeybindChipComponent extends GuiComponent implements HoverableComponent {
  private BindSetting bindSetting;
  private AbstractFontRenderer abstractFontRenderer;
  private ProtectedCharSequence protectedCharSequence = StringTable.STR_EMPTY4;
  private FastArrayList fastArrayList = new FastArrayList();
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME;
  private ClickGuiTheme clickGuiTheme3;
  private final ComponentStyleFactory componentStyleFactory = new ComponentStyleFactory();
  private boolean initialized;
  private boolean running;

  public KeybindChipComponent() {}

  public KeybindChipComponent(BindSetting bindSetting2) {
    this.bindSetting = bindSetting2;
    this.updateFloat(0.0F, 0.0F, 420.0F, 16.0F);
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder())
        .appendProtectedCharSeque(this.bindSetting.protectedString2);
    builder.appendChar(':');
    builder.appendChar(' ');
    builder.appendProtectedCharSeque(this.bindSetting.getProtectedString());
    this.setProtectedStringBui(builder);
  }

  @Override
  public final void setGuiComponent(GuiComponent guiComponent) {
    this.initialized = false;
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder())
        .appendProtectedCharSeque(this.bindSetting.protectedString2);
    builder.appendChar(':');
    builder.appendChar(' ');
    builder.appendProtectedCharSeque(this.bindSetting.getProtectedString());
    this.setProtectedStringBui(builder);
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
    } else if (this.running) {
      ;
    }

    uiRenderHelper.applyInt(index72, index82, index92, index102);
    if (this.abstractFontRenderer != null) {
      this.componentStyleFactory.protectedCharSequence = this.protectedCharSequence;
      this.componentStyleFactory.index =
          this.abstractFontRenderer.getInt(this.protectedCharSequence);
      this.componentStyleFactory.count = this.abstractFontRenderer.getInt();
      ComponentStyleFactory componentStyleFactory2 = this.componentStyleFactory;
      index92 -= index72;
      index102 -= index82;
      float floatValue = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
      index92 = (int) (index72 + (index92 - componentStyleFactory2.index * floatValue) / 2.0F);
      index102 = (int) (index82 + (index102 - componentStyleFactory2.count * floatValue) / 2.0F);
      AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
      float floatValue2 = index92;
      float floatValue3 = index102;
      int intValue2 = this.clickGuiTheme2.getInt(uiRenderHelperEntry);
      uiRenderHelper.applyAbstractFontRender(
          abstractFontRenderer2,
          componentStyleFactory2,
          floatValue2,
          floatValue3,
          intValue2,
          floatValue);
    }

    if (this.initialized) {
      for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
        if (!super.guiActionListener.matchesKeyNameRegistry(
            (KeyNameRegistry) this.fastArrayList.getObject(index17))) {
          this.bindSetting.setKeyNameRegistryArray(
              (KeyNameRegistry[])
                  this.fastArrayList.getObjectArray(
                      new KeyNameRegistry[this.fastArrayList.getIndex()]));
          this.fastArrayList.update();
          ProtectedStringBuilder builder;
          (builder = new ProtectedStringBuilder())
              .appendProtectedCharSeque(this.bindSetting.protectedString2);
          builder.appendChar(':');
          builder.appendChar(' ');
          builder.appendProtectedCharSeque(this.bindSetting.getProtectedString());
          this.setProtectedStringBui(builder);
          this.initialized = false;
          break;
        }
      }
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
    if (super.clickGuiTheme != null && super.z >= 0.0F && super.width >= 0.0F) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    if (this.abstractFontRenderer != null) {
      int difference = super.button - super.color;
      int difference2 = super.slot - super.keyCode;
      difference =
          super.color
              + (difference - this.abstractFontRenderer.getInt(this.protectedCharSequence)) / 2;
      difference2 = super.keyCode + (difference2 - this.abstractFontRenderer.getInt()) / 2;
      uiRenderHelper.applyAbstractFontRender(
          this.abstractFontRenderer,
          this.protectedCharSequence,
          difference,
          difference2,
          this.clickGuiTheme2.getInt7());
    }

    if (this.initialized) {
      for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
        if (!super.guiActionListener.matchesKeyNameRegistry(
            (KeyNameRegistry) this.fastArrayList.getObject(index17))) {
          this.bindSetting.setKeyNameRegistryArray(
              (KeyNameRegistry[])
                  this.fastArrayList.getObjectArray(
                      new KeyNameRegistry[this.fastArrayList.getIndex()]));
          this.fastArrayList.update();
          ProtectedStringBuilder builder;
          (builder = new ProtectedStringBuilder())
              .appendProtectedCharSeque(this.bindSetting.protectedString2);
          builder.appendChar(':');
          builder.appendChar(' ');
          builder.appendProtectedCharSeque(this.bindSetting.getProtectedString());
          this.setProtectedStringBui(builder);
          this.initialized = false;
          break;
        }
      }
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  private void setProtectedStringBui(ProtectedStringBuilder protectedCharSequence2) {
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
  public final void applyFloat(float floatValue, float floatValue2) {
    this.running = true;
  }

  @Override
  public final void execute() {
    this.running = false;
  }

  @Override
  public final void applyKeyNameRegistry(
      KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {
    if (keyNameRegistry == KeyCode.keyNameRegistry12) {
      this.fastArrayList.update();
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder())
          .appendProtectedCharSeque(this.bindSetting.protectedString2);
      builder.appendChar(':');
      builder.appendChar(' ');
      builder.appendProtectedCharSeque(this.bindSetting.getProtectedString());
      this.setProtectedStringBui(builder);
      this.initialized = false;
    }

    if (this.initialized) {
      byte byteValue = 0;
      if (!this.fastArrayList.supportsObject(keyNameRegistry)) {
        this.fastArrayList.matchesObject(keyNameRegistry);
        byteValue = 1;
      }

      if (byteValue != 0) {
        ProtectedStringBuilder builder2;
        (builder2 = new ProtectedStringBuilder())
            .appendProtectedCharSeque(this.bindSetting.protectedString2);
        builder2.appendChar(':');
        builder2.appendChar(' ');

        for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
          builder2.appendProtectedCharSeque(
              ((KeyNameRegistry) this.fastArrayList.getObject(index17)).protectedString);
          builder2.appendChar('+');
        }

        builder2.appendChar('.');
        builder2.appendChar('.');
        builder2.appendChar('.');
        this.setProtectedStringBui(builder2.build());
      }
    }
  }

  @Override
  public final void updateKeyNameRegistry(
      KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {}

  @Override
  public final void applyChar(char character, int intValue) {
    KeyNameRegistry keyNameRegistry;
    if ((keyNameRegistry = KeyCode.findKeyNameRegistry(intValue)) == KeyCode.keyNameRegistry12) {
      this.fastArrayList.update();
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder())
          .appendProtectedCharSeque(this.bindSetting.protectedString2);
      builder.appendChar(':');
      builder.appendChar(' ');
      builder.appendProtectedCharSeque(this.bindSetting.getProtectedString());
      this.setProtectedStringBui(builder);
      this.initialized = false;
    }

    if (this.initialized) {
      byte byteValue = 0;
      if (!this.fastArrayList.supportsObject(keyNameRegistry)) {
        this.fastArrayList.matchesObject(keyNameRegistry);
        byteValue = 1;
      }

      if (byteValue != 0) {
        ProtectedStringBuilder builder2;
        (builder2 = new ProtectedStringBuilder())
            .appendProtectedCharSeque(this.bindSetting.protectedString2);
        builder2.appendChar(':');
        builder2.appendChar(' ');

        for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
          builder2.appendProtectedCharSeque(
              ((KeyNameRegistry) this.fastArrayList.getObject(index17)).protectedString);
          builder2.appendChar('+');
        }

        builder2.appendChar('.');
        builder2.appendChar('.');
        builder2.appendChar('.');
        this.setProtectedStringBui(builder2.build());
      }
    }
  }

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.initialized = !(this.initialized);
      if (this.initialized) {
        this.setProtectedStringBui(
            new ProtectedStringBuilder(this.bindSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_9188));
      } else {
        ProtectedString none;
        if (this.bindSetting.getKeyNameRegistries() == null) {
          none = StringTable.STR_NONE;
        } else {
          none = this.bindSetting.getProtectedString();
        }

        ProtectedStringBuilder builder;
        (builder = new ProtectedStringBuilder())
            .appendProtectedCharSeque(this.bindSetting.protectedString2);
        builder.appendChar(':');
        builder.appendChar(' ');
        builder.appendProtectedCharSeque(none);
        this.setProtectedStringBui(builder);
      }
    } else {
      if (keyNameRegistry == KeyCode.keyNameRegistry34 && this.initialized) {
        this.bindSetting.setKeyNameRegistryArray(null);
        this.fastArrayList.update();
        ProtectedStringBuilder builder2;
        (builder2 = new ProtectedStringBuilder())
            .appendProtectedCharSeque(this.bindSetting.protectedString2);
        builder2.appendChar(':');
        builder2.appendChar(' ');
        builder2.appendProtectedCharSeque(this.bindSetting.getProtectedString());
        this.setProtectedStringBui(builder2);
        this.initialized = false;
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
  public final void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    this.refresh();
  }

  @Override
  public final AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }
}
