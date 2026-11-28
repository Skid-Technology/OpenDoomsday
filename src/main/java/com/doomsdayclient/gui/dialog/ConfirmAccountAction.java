package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.packet.ConfirmRegResponse;
import com.doomsdayclient.cloud.packet.ConfirmRegistrationPacket;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ConfirmAccountAction implements ButtonClickListener {
  private RegisterDialog registerDialog;
  private ConfirmRegistrationDialog confirmRegistrationDialog;
  private ProtectedString protectedString;
  private ProtectedString protectedString2;
  private ProtectedString protectedString3;

  public ConfirmAccountAction(
      RegisterDialog registerDialog2, ConfirmRegistrationDialog confirmRegistrationDialog2) {
    this.registerDialog = registerDialog2;
    this.confirmRegistrationDialog = confirmRegistrationDialog2;
    this.protectedString = registerDialog2.textFieldComponent.getProtectedString();
    this.protectedString2 = registerDialog2.textFieldComponent3.getProtectedString();
    this.protectedString3 = registerDialog2.textFieldComponent2.getProtectedString();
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
    int intValue;
    try {
      intValue =
          NumberParser.getInt(
              this.confirmRegistrationDialog.textFieldComponent.getProtectedString());
    } catch (Throwable exception) {
      this.confirmRegistrationDialog.setProtectedCharSeque(StringTable.STR_INVALID_CODE);
      return;
    }

    this.registerDialog.clickGuiScreen.update();
    this.registerDialog.clickGuiScreen.getAuthDialogContaine();
    CloudClient cloudClient;
    (cloudClient = this.registerDialog.clickGuiScreen.moduleManager.doomsDay.cloudClient)
        .applyCloudPacketEncoder(
            new ConfirmRegistrationPacket(
                cloudClient,
                this.protectedString,
                this.protectedString3,
                this.protectedString2,
                intValue),
            new ConfirmRegResponse(this.registerDialog, this.confirmRegistrationDialog));
  }
}
