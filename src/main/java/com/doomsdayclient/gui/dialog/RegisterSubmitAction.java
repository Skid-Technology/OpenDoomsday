package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;

public final class RegisterSubmitAction implements ButtonClickListener {
  private final RegisterDialog registerDialog;

  public RegisterSubmitAction(RegisterDialog registerDialog2) {
    super();
    this.registerDialog = registerDialog2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.registerDialog.clickGuiScreen.readRegisterDialog();
    this.registerDialog.clickGuiScreen.getLoginDialog();
  }
}
