package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.IconToggleButton;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.setting.ColorPickerSetting;
import com.doomsdayclient.text.StringTable;

public final class ClickGuiShowAllAction implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;
  private final IconToggleButton iconToggleButton;
  private final BlockPickerComponent blockPickerComponent;
  private final TextFieldComponent textFieldComponent;
  private final ColorPickerSetting colorPickerSetting;

  public ClickGuiShowAllAction(
      ClickGuiScreen clickGuiScreen2,
      IconToggleButton iconToggleButton2,
      BlockPickerComponent blockPickerComponent2,
      TextFieldComponent textFieldComponent2,
      ColorPickerSetting colorPickerSetting2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.iconToggleButton = iconToggleButton2;
    this.blockPickerComponent = blockPickerComponent2;
    this.textFieldComponent = textFieldComponent2;
    this.colorPickerSetting = colorPickerSetting2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (this.iconToggleButton.isLoaded()) {
      this.blockPickerComponent.setProtectedCharSeque(
          this.textFieldComponent.getProtectedCharSequence());
      if (this.colorPickerSetting.getBlockSelectionGroup() != null) {
        this.colorPickerSetting.getBlockSelectionGroup().tick();
      }

      this.blockPickerComponent.dispatch();
      this.iconToggleButton.protectedString2 = StringTable.STR_SHOW_ALL;
    } else {
      this.blockPickerComponent.setProtectedCharSeque(
          this.textFieldComponent.getProtectedCharSequence());
      if (this.colorPickerSetting.getBlockSelectionGroup() != null) {
        this.colorPickerSetting.getBlockSelectionGroup().tick();
      }

      this.iconToggleButton.protectedString2 = StringTable.STR_SHOW_ONLY_SELECTED;
    }
  }
}
