package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;

public final class LoginSubmitAction implements ButtonClickListener {
  private final LoginDialog loginDialog;

  public LoginSubmitAction(LoginDialog loginDialog2) {
    super();
    this.loginDialog = loginDialog2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.loginDialog.clickGuiScreen.clearState();
    this.loginDialog.clickGuiScreen.getRegisterDialog();
  }
}
