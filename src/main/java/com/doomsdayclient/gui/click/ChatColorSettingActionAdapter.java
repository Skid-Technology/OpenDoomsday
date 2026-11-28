package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.gui.component.CheckboxComponentEntry;
import com.doomsdayclient.setting.ChatColorSetting;

public final class ChatColorSettingActionAdapter implements CheckboxComponentEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final ChatColorSetting chatColorSetting;
  private final int index;
  private final ChatColorSettingAction chatColorSettingAction;

  public ChatColorSettingActionAdapter(
      ClickGuiScreen clickGuiScreen2,
      ChatColorSetting chatColorSetting2,
      int index2,
      ChatColorSettingAction chatColorSettingAction2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.chatColorSetting = chatColorSetting2;
    this.index = index2;
    this.chatColorSettingAction = chatColorSettingAction2;
  }

  @Override
  public final void applyCheckboxComponent(
      CheckboxComponent checkboxComponent, boolean flag, boolean flag2) {
    if (flag2) {
      this.chatColorSetting.applyInt(
          this.index, checkboxComponent.isInitialized(), this.chatColorSettingAction);
    }
  }
}
