package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.gui.component.CheckboxComponentEntry;
import com.doomsdayclient.jvm.DoomsdayResourceUrlHelper;

public final class ClickGuiScreenActionComparator implements CheckboxComponentEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final DoomsdayResourceUrlHelper doomsdayResourceUrlHelper;

  public ClickGuiScreenActionComparator(
      ClickGuiScreen clickGuiScreen2, DoomsdayResourceUrlHelper doomsdayResourceUrlHelper2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.doomsdayResourceUrlHelper = doomsdayResourceUrlHelper2;
  }

  @Override
  public final void applyCheckboxComponent(
      CheckboxComponent checkboxComponent, boolean flag, boolean flag2) {
    this.doomsdayResourceUrlHelper.loaded = checkboxComponent.isInitialized();
  }
}
