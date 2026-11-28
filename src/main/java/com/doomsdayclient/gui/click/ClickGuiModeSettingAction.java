package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.CheckableToggleRow;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.visitor.ModeSettingVisitor;

public final class ClickGuiModeSettingAction implements ModeSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final CheckableToggleRow checkableToggleRow;

  public ClickGuiModeSettingAction(
      ClickGuiScreen clickGuiScreen2, CheckableToggleRow checkableToggleRow2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.checkableToggleRow = checkableToggleRow2;
  }

  @Override
  public final void setModeSetting(ModeSetting modeSetting) {
    this.checkableToggleRow.supportsInt(modeSetting.getInt());
  }
}
