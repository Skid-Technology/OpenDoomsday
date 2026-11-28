package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorHexInputActionEntryAdapter;
import com.doomsdayclient.gui.component.IconToggleButton;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.setting.ColorPickerSetting;

public final class ClickGuiScreenActionCallback implements ColorHexInputActionEntryAdapter {
  private final ClickGuiScreen clickGuiScreen;
  private final BlockPickerComponent blockPickerComponent;
  private final ColorPickerSetting colorPickerSetting;
  private final IconToggleButton iconToggleButton;

  public ClickGuiScreenActionCallback(
      ClickGuiScreen clickGuiScreen2,
      BlockPickerComponent blockPickerComponent2,
      ColorPickerSetting colorPickerSetting2,
      IconToggleButton iconToggleButton2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.blockPickerComponent = blockPickerComponent2;
    this.colorPickerSetting = colorPickerSetting2;
    this.iconToggleButton = iconToggleButton2;
  }

  @Override
  public final boolean matchesTextFieldComponent(
      TextFieldComponent textFieldComponent, boolean flag) {
    this.blockPickerComponent.setProtectedCharSeque(textFieldComponent.getProtectedCharSequence());
    if (this.colorPickerSetting.getBlockSelectionGroup() != null) {
      this.colorPickerSetting.getBlockSelectionGroup().tick();
    }

    if (this.iconToggleButton.isLoaded()) {
      this.blockPickerComponent.dispatch();
    }

    return false;
  }
}
