package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponentAdapter1_8;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ModuleFactory;

public final class ClickGuiButtonClickActionAccessor implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;
  private final ModuleFactory moduleFactory;

  public ClickGuiButtonClickActionAccessor(
      ClickGuiScreen clickGuiScreen2, ModuleFactory moduleFactory2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.moduleFactory = moduleFactory2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.moduleFactory.execute11();
      if (this.moduleFactory instanceof BlockPickerComponentAdapter1_8) {
        ((BlockPickerComponentAdapter1_8) this.moduleFactory).applyBlockPickerCompone(null, null);
      }
    }
  }
}
