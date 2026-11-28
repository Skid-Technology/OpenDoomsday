package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorHexInputActionEntryAdapter;
import com.doomsdayclient.gui.component.IconToggleButton;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.setting.KeybindListSetting;

public final class ClickGuiScreenActionWorker implements ColorHexInputActionEntryAdapter {
  private final ClickGuiScreen clickGuiScreen;
  private final BlockPickerComponent blockPickerComponent;
  private final KeybindListSetting keybindListSetting;
  private final IconToggleButton iconToggleButton;

  public ClickGuiScreenActionWorker(
      ClickGuiScreen clickGuiScreen2,
      BlockPickerComponent blockPickerComponent2,
      KeybindListSetting keybindListSetting2,
      IconToggleButton iconToggleButton2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.blockPickerComponent = blockPickerComponent2;
    this.keybindListSetting = keybindListSetting2;
    this.iconToggleButton = iconToggleButton2;
  }

  @Override
  public final boolean matchesTextFieldComponent(
      TextFieldComponent textFieldComponent, boolean flag) {
    this.blockPickerComponent.setProtectedCharSeque(textFieldComponent.getProtectedCharSequence());
    if (this.keybindListSetting.getBlockPropertyInfo() != null) {
      this.keybindListSetting.getBlockPropertyInfo().tick();
    }

    if (this.iconToggleButton.isLoaded()) {
      this.blockPickerComponent.dispatch();
    }

    return false;
  }
}
