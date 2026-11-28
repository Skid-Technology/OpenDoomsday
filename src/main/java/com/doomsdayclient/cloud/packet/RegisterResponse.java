package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.dialog.RegisterDialog;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class RegisterResponse extends CloudResponseHandler {
  private RegisterDialog registerDialog;
  private ClickGuiScreen clickGuiScreen;

  public RegisterResponse(RegisterDialog registerDialog2) {
    this.clickGuiScreen = registerDialog2.clickGuiScreen;
    this.registerDialog = registerDialog2;
  }

  @Override
  public final void applyCloudInboundPacket(
      CloudInboundPacket sessionChallengePacket, Object exception) {
    if (exception != null) {
      ClientLog.applyThrowable((Throwable) exception);
      this.clickGuiScreen.setRegisterDialog(this.registerDialog);
      this.clickGuiScreen.refresh();
      if (exception instanceof ClientRuntimeException) {
        this.registerDialog.setProtectedCharSeque(
            ((ClientRuntimeException) exception).protectedCharSequence);
      } else {
        this.registerDialog.setProtectedCharSeque(
            new ProtectedString(((Throwable) exception).getMessage()));
      }
    } else if (sessionChallengePacket instanceof MessageBannerPacket) {
      this.clickGuiScreen.createConfirmRegistratio(
          this.registerDialog, this.registerDialog.textFieldComponent.getProtectedString());
      this.clickGuiScreen.refresh();
    } else if (sessionChallengePacket instanceof SessionChallengePacket) {
      SessionChallengePacket sessionChallengePacket2 =
          (SessionChallengePacket) sessionChallengePacket;
      this.clickGuiScreen.setRegisterDialog(this.registerDialog);
      this.clickGuiScreen.refresh();
      this.registerDialog.setProtectedCharSeque(sessionChallengePacket2.getProtectedString());
    } else {
      ProtectedStringBuilder builder =
          new ProtectedStringBuilder(StringTable.STR_UNKNOWN_RESPONSE_ID)
              .appendInt(sessionChallengePacket.getInt());
      this.clickGuiScreen.setRegisterDialog(this.registerDialog);
      this.clickGuiScreen.refresh();
      this.registerDialog.setProtectedCharSeque(builder);
    }
  }
}
