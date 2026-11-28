package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.jvm.DoomsdayResourceUrlHelper;

public final class ClickGuiButtonClickAction implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiButtonClickAction(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    DoomsdayResourceUrlHelper doomsdayResourceUrlHelper = new DoomsdayResourceUrlHelper();
    if (this.clickGuiScreen.checkboxComponent != null) {
      doomsdayResourceUrlHelper.running = this.clickGuiScreen.checkboxComponent.isInitialized();
    } else {
      doomsdayResourceUrlHelper.running = false;
    }

    if (this.clickGuiScreen.checkboxComponent2 != null) {
      doomsdayResourceUrlHelper.active = this.clickGuiScreen.checkboxComponent2.isInitialized();
    } else {
      doomsdayResourceUrlHelper.active = false;
    }

    if (this.clickGuiScreen.checkboxComponent3 != null) {
      doomsdayResourceUrlHelper.enabled = this.clickGuiScreen.checkboxComponent3.isInitialized();
    } else {
      doomsdayResourceUrlHelper.enabled = false;
    }

    if (this.clickGuiScreen.checkboxComponent5 != null) {
      doomsdayResourceUrlHelper.visible = this.clickGuiScreen.checkboxComponent5.isInitialized();
    } else {
      doomsdayResourceUrlHelper.visible = false;
    }

    if (this.clickGuiScreen.checkboxComponent4 != null) {
      doomsdayResourceUrlHelper.initialized =
          this.clickGuiScreen.checkboxComponent4.isInitialized();
    } else {
      doomsdayResourceUrlHelper.initialized = false;
    }

    if (this.clickGuiScreen.checkboxComponent6 != null) {
      doomsdayResourceUrlHelper.loaded = this.clickGuiScreen.checkboxComponent6.isInitialized();
    } else {
      doomsdayResourceUrlHelper.loaded = false;
    }

    if (this.clickGuiScreen.checkboxComponent7 != null) {
      doomsdayResourceUrlHelper.ready = this.clickGuiScreen.checkboxComponent7.isInitialized();
    } else {
      doomsdayResourceUrlHelper.ready = false;
    }

    if (this.clickGuiScreen.checkboxComponent8 != null) {
      doomsdayResourceUrlHelper.cancelled = this.clickGuiScreen.checkboxComponent8.isInitialized();
    } else {
      doomsdayResourceUrlHelper.cancelled = false;
    }

    if (this.clickGuiScreen.checkboxComponent10 != null) {
      doomsdayResourceUrlHelper.focused = this.clickGuiScreen.checkboxComponent10.isInitialized();
    } else {
      doomsdayResourceUrlHelper.focused = false;
    }

    if (this.clickGuiScreen.checkboxComponent9 != null) {
      doomsdayResourceUrlHelper.dirty = this.clickGuiScreen.checkboxComponent9.isInitialized();
    } else {
      doomsdayResourceUrlHelper.dirty = false;
    }

    if (this.clickGuiScreen.checkboxComponent11 != null) {
      doomsdayResourceUrlHelper.pressed = this.clickGuiScreen.checkboxComponent11.isInitialized();
    } else {
      doomsdayResourceUrlHelper.pressed = false;
    }

    if (this.clickGuiScreen.comboBoxComponent != null) {
      doomsdayResourceUrlHelper.index = this.clickGuiScreen.comboBoxComponent.getIndex17();
    } else {
      doomsdayResourceUrlHelper.index = 0;
    }

    this.clickGuiScreen.moduleManager.doomsDay.setDoomsdayResourceUr(doomsdayResourceUrlHelper);
    this.clickGuiScreen.moduleManager.clickGui.setBoolean(false);
  }
}
