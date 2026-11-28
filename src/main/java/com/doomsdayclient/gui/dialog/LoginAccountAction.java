package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.packet.GuestLoginResponse;
import com.doomsdayclient.cloud.packet.LoginCredentialsPacket;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.text.StringTable;

public final class LoginAccountAction implements ButtonClickListener {
  private LoginDialog loginDialog;

  public LoginAccountAction(LoginDialog loginDialog2) {
    this.loginDialog = loginDialog2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.loginDialog.clickGuiScreen.clickGuiRootPanel.applyGuiComponent(this.loginDialog);
      DoomsDay doomsDay = this.loginDialog.clickGuiScreen.moduleManager.doomsDay;
      if (ClientConfig.isValid()) {
        doomsDay.cloudClient.applyCloudPacketEncoder(
            new LoginCredentialsPacket(doomsDay.cloudClient),
            new GuestLoginResponse(doomsDay, this.loginDialog.clickGuiScreen));
        return;
      }

      ConstantTimeEquals constantTimeEquals =
          new ConstantTimeEquals(StringTable.STR_GUEST, StringTable.STR_GUEST);
      this.loginDialog.clickGuiScreen.moduleManager.doomsDay.constantTimeEquals =
          constantTimeEquals;
      this.loginDialog.clickGuiScreen.moduleManager.setConstantTimeEquals(constantTimeEquals);
      this.loginDialog.clickGuiScreen.configTagContainer.applyBoolean(true);
      this.loginDialog.clickGuiScreen.flexPanelContainer3.applyBoolean(true);
    }
  }
}
