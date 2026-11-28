package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.packet.RegisterAccountPacket;
import com.doomsdayclient.cloud.packet.RegisterResponse;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class DialogCloseAction implements ButtonClickListener {
  private RegisterDialog registerDialog;

  public DialogCloseAction(RegisterDialog registerDialog2) {
    this.registerDialog = registerDialog2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.registerDialog.setProtectedCharSeque(StringTable.STR_EMPTY4);
      ProtectedString text = this.registerDialog.textFieldComponent.getProtectedString();
      ProtectedString text2 = this.registerDialog.textFieldComponent2.getProtectedString();
      ProtectedString text3 = this.registerDialog.textFieldComponent3.getProtectedString();
      ProtectedString text4 = this.registerDialog.textFieldComponent4.getProtectedString();
      int intValue;
      if ((intValue = text.getProtectedString().getInt("@")) < 0
          || intValue == 0
          || intValue == text.getInt() - 1) {
        this.registerDialog.setProtectedCharSeque(StringTable.STR_INVALID_EMAIL);
        return;
      }

      int intValue2;
      if ((intValue2 = text.getProtectedString().parseInt(46)) < intValue
          || intValue2 == text.getInt() - 1) {
        this.registerDialog.setProtectedCharSeque(StringTable.STR_INVALID_EMAIL);
        return;
      }

      if (text2.getInt() < 3) {
        this.registerDialog.setProtectedCharSeque(StringTable.STR_TOO_SHORT_NAME);
        return;
      }

      if (text3.getInt() <= 0) {
        this.registerDialog.setProtectedCharSeque(StringTable.STR_TOO_SHORT_PASSWORD);
        return;
      }

      if (StringTable.STR_ROOT.checkProtectedString(text2)
          || StringTable.STR_ADMIN.checkProtectedString(text2)
          || StringTable.STR_ADMINISTRATOR.checkProtectedString(text2)
          || StringTable.STR_DOOMSDAY3.checkProtectedString(text2)
          || StringTable.STR_USER.checkProtectedString(text2)
          || StringTable.STR_USERNAME3.checkProtectedString(text2)
          || StringTable.STR_DEV.checkProtectedString(text2)
          || StringTable.STR_DEVELOPER.checkProtectedString(text2)
          || StringTable.STR_MODERATOR.checkProtectedString(text2)
          || StringTable.STR_PREMIUM.checkProtectedString(text2)
          || StringTable.STR_TEST.checkProtectedString(text2)
          || StringTable.STR_TESTER.checkProtectedString(text2)
          || StringTable.STR_ALL2.checkProtectedString(text2)) {
        this.registerDialog.setProtectedCharSeque(StringTable.STR_THIS_USERNAME_IS_NOT_ALLOWED);
        return;
      }

      if (!text3.getProtectedString().matchesProtectedCharSeque(text4.getProtectedString())) {
        this.registerDialog.setProtectedCharSeque(StringTable.STR_PASSWORDS_MISMATCH);
        return;
      }

      this.registerDialog.clickGuiScreen.readRegisterDialog();
      this.registerDialog.clickGuiScreen.getAuthDialogContaine();
      CloudClient cloudClient;
      (cloudClient = this.registerDialog.clickGuiScreen.moduleManager.doomsDay.cloudClient)
          .applyCloudPacketEncoder(
              new RegisterAccountPacket(
                  cloudClient,
                  text.getProtectedString(),
                  text2.getProtectedString(),
                  text3.getProtectedString()),
              new RegisterResponse(this.registerDialog));
    }
  }
}
