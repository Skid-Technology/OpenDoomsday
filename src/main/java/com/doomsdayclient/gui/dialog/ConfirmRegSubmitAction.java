package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ConfirmRegSubmitAction implements ButtonClickListener {
  private final ConfirmRegistrationDialog confirmRegistrationDialog;
  private final RegisterDialog registerDialog;

  public ConfirmRegSubmitAction(
      ConfirmRegistrationDialog confirmRegistrationDialog2, RegisterDialog registerDialog2) {
    super();
    this.confirmRegistrationDialog = confirmRegistrationDialog2;
    this.registerDialog = registerDialog2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.confirmRegistrationDialog.clickGuiScreen.update();
    this.confirmRegistrationDialog.clickGuiScreen.setRegisterDialog(this.registerDialog);
  }
}
