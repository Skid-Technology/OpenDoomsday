package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class GuestLoginResponse extends CloudResponseHandler {
  private DoomsDay doomsDay;
  private ClickGuiScreen clickGuiScreen;

  public GuestLoginResponse(DoomsDay doomsDay2, ClickGuiScreen clickGuiScreen2) {
    this.doomsDay = doomsDay2;
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void applyCloudInboundPacket(
      CloudInboundPacket scriptPayloadPacket, Object exception) {
    ClientLog.setProtectedCharSeque(StringTable.STR_LOGIN_AS_GUEST2);
    ConstantTimeEquals constantTimeEquals =
        new ConstantTimeEquals(StringTable.STR_GUEST, StringTable.STR_GUEST);
    this.clickGuiScreen.moduleManager.doomsDay.constantTimeEquals = constantTimeEquals;
    this.clickGuiScreen.moduleManager.setConstantTimeEquals(constantTimeEquals);
    if (this.clickGuiScreen.configTagContainer != null) {
      this.clickGuiScreen.configTagContainer.applyBoolean(true);
    }

    if (this.clickGuiScreen.flexPanelContainer3 != null) {
      this.clickGuiScreen.flexPanelContainer3.applyBoolean(true);
    }

    if (exception != null) {
      ClientLog.applyThrowable((Throwable) exception);
    } else {
      if (scriptPayloadPacket instanceof ScriptPayloadPacket) {
        ScriptPayloadPacket scriptPayloadPacket2 = (ScriptPayloadPacket) scriptPayloadPacket;
        if (ClientConfig.isValid()) {
          this.doomsDay.moduleManager.profileManager.setProtectedString(
              scriptPayloadPacket2.protectedString);
          this.doomsDay.moduleManager.profileManager.refresh();
          return;
        }
      } else {
        if (scriptPayloadPacket instanceof SessionChallengePacket) {
          ClientLog.setProtectedCharSeque(
              ((SessionChallengePacket) scriptPayloadPacket).getProtectedString());
          return;
        }

        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_UNKNOWN_RESPONSE_ID)
                .appendInt(scriptPayloadPacket.getInt()));
      }
    }
  }
}
