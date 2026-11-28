package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ComboBoxComponent;
import com.doomsdayclient.jvm.DoomsdayResourceUrlHelper;

public final class ClickGuiScreenActionTask implements ClickGuiScreenActionEntryAdapter {
  private final ClickGuiScreen clickGuiScreen;
  private final DoomsdayResourceUrlHelper doomsdayResourceUrlHelper;

  public ClickGuiScreenActionTask(
      ClickGuiScreen clickGuiScreen2, DoomsdayResourceUrlHelper doomsdayResourceUrlHelper2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.doomsdayResourceUrlHelper = doomsdayResourceUrlHelper2;
  }

  @Override
  public final void applyComboBoxComponent(
      ComboBoxComponent comboBoxComponent, int intValue, boolean flag) {
    if (flag) {
      this.doomsdayResourceUrlHelper.index = comboBoxComponent.getIndex17();
    }
  }
}
