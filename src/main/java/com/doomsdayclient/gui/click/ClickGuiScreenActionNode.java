package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorHexInputActionEntryAdapter;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.setting.BlockListSetting;

public final class ClickGuiScreenActionNode implements ColorHexInputActionEntryAdapter {
  private final ClickGuiScreen clickGuiScreen;
  private final BlockListSetting blockListSetting;
  private final BlockListSettingAction blockListSettingAction;

  public ClickGuiScreenActionNode(
      ClickGuiScreen clickGuiScreen2,
      BlockListSetting blockListSetting2,
      BlockListSettingAction blockListSettingAction2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.blockListSetting = blockListSetting2;
    this.blockListSettingAction = blockListSettingAction2;
  }

  @Override
  public final boolean matchesTextFieldComponent(
      TextFieldComponent textFieldComponent, boolean flag) {
    if (!flag) {
      return false;
    } else {
      this.blockListSetting.applyProtectedString(
          textFieldComponent.getProtectedCharSequence().getProtectedString(),
          this.blockListSettingAction);
      return false;
    }
  }
}
