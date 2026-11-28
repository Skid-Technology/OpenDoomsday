package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.dialog.ConfirmRegistrationDialog;
import com.doomsdayclient.gui.dialog.RegisterDialog;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ConfirmRegResponse extends CloudResponseHandler {
  private ConfirmRegistrationDialog confirmRegistrationDialog;
  private RegisterDialog registerDialog;
  private ClickGuiScreen clickGuiScreen;
  private ProtectedString protectedString;
  private ProtectedString protectedString2;

  public ConfirmRegResponse(
      RegisterDialog registerDialog2, ConfirmRegistrationDialog confirmRegistrationDialog2) {
    this.registerDialog = registerDialog2;
    this.confirmRegistrationDialog = confirmRegistrationDialog2;
    this.clickGuiScreen = registerDialog2.clickGuiScreen;
    this.protectedString = registerDialog2.textFieldComponent.getProtectedString();
    this.protectedString2 = registerDialog2.textFieldComponent3.getProtectedString();
  }

  @Override
  public final void applyCloudInboundPacket(
      CloudInboundPacket errorNoticePacket, Object exception) {
    if (exception != null) {
      ClientLog.applyThrowable((Throwable) exception);
      this.clickGuiScreen.refresh();
      ConfirmRegistrationDialog confirmRegistratio =
          this.clickGuiScreen.createConfirmRegistratio(this.registerDialog, this.protectedString);
      if (exception instanceof ClientRuntimeException) {
        confirmRegistratio.setProtectedCharSeque(
            ((ClientRuntimeException) exception).protectedCharSequence);
      } else {
        confirmRegistratio.setProtectedCharSeque(
            new ProtectedString(((Throwable) exception).getMessage()));
      }
    } else if (errorNoticePacket instanceof ErrorNoticePacket) {
      this.clickGuiScreen.refresh();
      ErrorNoticePacket errorNoticePacket2 = (ErrorNoticePacket) errorNoticePacket;
      ConstantTimeEquals sessionState =
          new ConstantTimeEquals(this.protectedString, errorNoticePacket2.protectedString);
      sessionState.protectedString3 = this.protectedString2;
      sessionState.address = errorNoticePacket2.address;
      sessionState.handle = errorNoticePacket2.handle;
      sessionState.timestamp = errorNoticePacket2.timestamp;
      this.clickGuiScreen.moduleManager.doomsDay.constantTimeEquals = sessionState;
      this.execute();
      this.clickGuiScreen.moduleManager.setConstantTimeEquals(sessionState);
      ClientLog.setProtectedCharSeque(StringTable.STR_REGCONFIRM_LOGINOK);
    } else if (errorNoticePacket instanceof KeyExchangeInitPacket) {
      this.clickGuiScreen.refresh();
      KeyExchangeInitPacket keyExchangeInitPacket = (KeyExchangeInitPacket) errorNoticePacket;
      ConstantTimeEquals sessionState =
          new ConstantTimeEquals(this.protectedString, keyExchangeInitPacket.protectedString);
      sessionState.protectedString3 = this.protectedString2;
      sessionState.address = keyExchangeInitPacket.address;
      sessionState.handle = keyExchangeInitPacket.handle;
      sessionState.timestamp = keyExchangeInitPacket.timestamp;
      this.clickGuiScreen.moduleManager.doomsDay.constantTimeEquals = sessionState;
      this.execute();
      this.clickGuiScreen.moduleManager.setConstantTimeEquals(sessionState);
      ClientLog.setProtectedCharSeque(StringTable.STR_REGCONFIRM_DONWLOAD);
    } else if (errorNoticePacket instanceof KeyExchangeConfirmPacket) {
      this.clickGuiScreen.refresh();
      KeyExchangeConfirmPacket keyExchangeConfirmPacket =
          (KeyExchangeConfirmPacket) errorNoticePacket;
      ConstantTimeEquals sessionState =
          new ConstantTimeEquals(this.protectedString, keyExchangeConfirmPacket.protectedString);
      sessionState.protectedString3 = this.protectedString2;
      sessionState.address = keyExchangeConfirmPacket.address;
      sessionState.handle = keyExchangeConfirmPacket.handle;
      sessionState.timestamp = keyExchangeConfirmPacket.timestamp;
      if (ClientConfig.isValid()) {
        this.clickGuiScreen.moduleManager.profileManager.setProtectedString(
            keyExchangeConfirmPacket.protectedString2);
      }

      this.clickGuiScreen.moduleManager.doomsDay.constantTimeEquals = sessionState;
      this.execute();
      this.clickGuiScreen.moduleManager.setConstantTimeEquals(sessionState);
      ClientLog.setProtectedCharSeque(StringTable.STR_REGCONFIRM_DONWLOAD_WITH_CONFIG);
    } else if (errorNoticePacket instanceof SessionChallengePacket) {
      SessionChallengePacket sessionChallengePacket = (SessionChallengePacket) errorNoticePacket;
      this.clickGuiScreen
          .createConfirmRegistratio(this.registerDialog, this.protectedString)
          .setProtectedCharSeque(sessionChallengePacket.getProtectedString());
      this.clickGuiScreen.refresh();
      ClientLog.setProtectedCharSeque(StringTable.STR_REGCONFIRM_ERROR);
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_REGCONFIRM)
              .appendProtectedCharSeque(sessionChallengePacket.getProtectedString()));
    } else {
      ProtectedString text =
          new ProtectedStringBuilder(StringTable.STR_UNKNOWN_RESPONSE_ID)
              .appendInt(errorNoticePacket.getInt())
              .getProtectedString();
      this.clickGuiScreen
          .createConfirmRegistratio(this.registerDialog, this.protectedString)
          .setProtectedCharSeque(text);
      this.clickGuiScreen.refresh();
    }
  }

  private void execute() {
    if (this.clickGuiScreen.configTagContainer != null) {
      this.clickGuiScreen.configTagContainer.applyBoolean(true);
    }

    if (this.clickGuiScreen.flexPanelContainer3 != null) {
      this.clickGuiScreen.flexPanelContainer3.applyBoolean(true);
    }
  }
}
