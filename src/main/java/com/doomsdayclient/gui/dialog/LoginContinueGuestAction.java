package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.text.ProtectedString;

public final class LoginContinueGuestAction implements ButtonClickListener {
  private LoginDialog loginDialog;

  public LoginContinueGuestAction(LoginDialog loginDialog2) {
    this.loginDialog = loginDialog2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.execute();
    }
  }

  public final void execute() {
    this.loginDialog.clickGuiScreen.clearState();
    this.loginDialog.clickGuiScreen.getAuthDialogContaine();
    DoomsDay doomsDay = this.loginDialog.clickGuiScreen.moduleManager.doomsDay;
    ProtectedString text =
        new ProtectedString(this.loginDialog.textFieldComponent.getProtectedCharSequence());
    ProtectedString text2 =
        new ProtectedString(this.loginDialog.textFieldComponent2.getProtectedCharSequence());
    doomsDay.updateProtectedString(text, text2, true, 0);
  }
}
