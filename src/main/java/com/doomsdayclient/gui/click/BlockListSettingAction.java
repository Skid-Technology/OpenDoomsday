package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.setting.BlockListSetting;
import com.doomsdayclient.setting.visitor.BlockListSettingVisitor;

public final class BlockListSettingAction implements BlockListSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final TextFieldComponent textFieldComponent;

  public BlockListSettingAction(
      ClickGuiScreen clickGuiScreen2, TextFieldComponent textFieldComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.textFieldComponent = textFieldComponent2;
  }

  @Override
  public final void setBlockListSetting(BlockListSetting blockListSetting) {
    this.textFieldComponent.applyProtectedCharSeque(blockListSetting.getProtectedString());
  }
}
