package com.doomsdayclient.gui.click;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ClickGuiButtonClickActionProvider implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;

  private int index;
  private long address;

  public ClickGuiButtonClickActionProvider(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      if (this.address > 0L && DoomsDay.getLong() - this.address > 350L) {
        this.index = 0;
      }

      this.address = DoomsDay.getLong();
      this.index++;
    }

    if (this.index == 5) {
      this.clickGuiScreen.moduleManager.clickGui.colorSetting7.update();
      this.clickGuiScreen.moduleManager.clickGui.colorSetting6.update();
      this.clickGuiScreen.moduleManager.clickGui.colorSetting5.update();
      this.clickGuiScreen.moduleManager.clickGui.colorSetting3.update();
      this.clickGuiScreen.moduleManager.clickGui.colorSetting2.update();
      this.clickGuiScreen.moduleManager.clickGui.colorSetting4.update();
      this.index = 0;
    }
  }
}
