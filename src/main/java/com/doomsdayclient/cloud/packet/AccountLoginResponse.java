package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.dialog.LoginDialog;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class AccountLoginResponse extends CloudResponseHandler {
  private boolean active;
  private ClickGui clickGui;
  private ProtectedString protectedString;
  private ProtectedString protectedString2;
  private int index;
  private ClickGuiScreen clickGuiScreen;

  public AccountLoginResponse(
      ClickGui clickGui2,
      boolean active2,
      ProtectedString protectedString3,
      ProtectedString protectedString22,
      int index2) {
    this.clickGui = clickGui2;
    this.clickGuiScreen = clickGui2.clickGuiScreen;
    this.active = active2;
    this.protectedString = protectedString3;
    this.protectedString2 = protectedString22;
    this.index = index2;
  }

  @Override
  public final void applyCloudInboundPacket(
      CloudInboundPacket errorNoticePacket, Object exception) {
    DoomsDay doomsDay = this.clickGui.moduleManager.doomsDay;
    if (exception != null) {
      if (this.index > 0) {
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_NEW_LOGIN_ATTEMPT).appendInt(this.index));
        ClientLog.applyThrowable((Throwable) exception);
        this.clickGui.moduleManager.doomsDay.applyProtectedString(
            this.protectedString, this.protectedString2, this.active, this.index - 1);
      } else {
        if (this.clickGuiScreen != null) {
          this.clickGuiScreen.refresh();
        }

        if (this.active) {
          if (this.clickGuiScreen != null) {
            LoginDialog loginDialog = this.clickGuiScreen.getLoginDialog();
            if (exception instanceof ClientRuntimeException) {
              loginDialog.setProtectedCharSeque(
                  ((ClientRuntimeException) exception).protectedCharSequence);
              return;
            }

            loginDialog.setProtectedCharSeque(
                new ProtectedString(((Throwable) exception).getMessage()));
            return;
          }
        } else if (this.clickGui.moduleManager.doomsDay.constantTimeEquals == null
            && this.index == 0) {
          ClientLog.setProtectedCharSeque(StringTable.STR_LOGIN_AS_GUEST_EXC);
          ClientLog.applyThrowable((Throwable) exception);
          ConstantTimeEquals constantTimeEquals =
              new ConstantTimeEquals(StringTable.STR_GUEST, StringTable.STR_GUEST);
          this.clickGui.moduleManager.doomsDay.constantTimeEquals = constantTimeEquals;
          this.clickGui.moduleManager.setConstantTimeEquals(constantTimeEquals);
          this.execute();
          if (!doomsDay.guiFontResourceCoordinator.isSupported()) {
            LoginSuccessModuleGuard sessionState = new LoginSuccessModuleGuard(doomsDay);
            sessionState.address = doomsDay.readLong();
            doomsDay.guiFontResourceCoordinator.setLifecycleBarrier(sessionState);
            ClientLog.setProtectedCharSeque(StringTable.STR_LOGINREPEATTASK_STARTED);
          }
        }
      }
    } else {
      ClientLog.setProtectedCharSeque(StringTable.STR_REMOVEALLLOGINTASKS);
      doomsDay.guiFontResourceCoordinator.execute4();
      if (errorNoticePacket instanceof ErrorNoticePacket) {
        if (this.clickGuiScreen != null) {
          this.clickGuiScreen.refresh();
        }

        ErrorNoticePacket errorNoticePacket2 = (ErrorNoticePacket) errorNoticePacket;
        ConstantTimeEquals constantTimeEquals2;
        (constantTimeEquals2 =
                    new ConstantTimeEquals(
                        this.protectedString, errorNoticePacket2.protectedString))
                .protectedString3 =
            this.protectedString2;
        constantTimeEquals2.address = errorNoticePacket2.address;
        constantTimeEquals2.handle = errorNoticePacket2.handle;
        constantTimeEquals2.timestamp = errorNoticePacket2.timestamp;
        this.clickGui.moduleManager.doomsDay.constantTimeEquals = constantTimeEquals2;
        this.execute();
        this.clickGui.moduleManager.setConstantTimeEquals(constantTimeEquals2);
        this.setDoomsDay(doomsDay);
      } else if (errorNoticePacket instanceof KeyExchangeInitPacket) {
        if (this.clickGuiScreen != null) {
          this.clickGuiScreen.refresh();
        }

        KeyExchangeInitPacket keyExchangeInitPacket = (KeyExchangeInitPacket) errorNoticePacket;
        ConstantTimeEquals constantTimeEquals3;
        (constantTimeEquals3 =
                    new ConstantTimeEquals(
                        this.protectedString, keyExchangeInitPacket.protectedString))
                .protectedString3 =
            this.protectedString2;
        constantTimeEquals3.address = keyExchangeInitPacket.address;
        constantTimeEquals3.handle = keyExchangeInitPacket.handle;
        constantTimeEquals3.timestamp = keyExchangeInitPacket.timestamp;
        this.clickGui.moduleManager.doomsDay.constantTimeEquals = constantTimeEquals3;
        this.execute();
        this.clickGui.moduleManager.setConstantTimeEquals(constantTimeEquals3);
        this.setDoomsDay(doomsDay);
      } else {
        if (errorNoticePacket instanceof KeyExchangeConfirmPacket) {
          if (this.clickGuiScreen != null) {
            this.clickGuiScreen.refresh();
          }

          KeyExchangeConfirmPacket keyExchangeConfirmPacket =
              (KeyExchangeConfirmPacket) errorNoticePacket;
          ConstantTimeEquals constantTimeEquals4;
          (constantTimeEquals4 =
                      new ConstantTimeEquals(
                          this.protectedString, keyExchangeConfirmPacket.protectedString))
                  .protectedString3 =
              this.protectedString2;
          constantTimeEquals4.address = keyExchangeConfirmPacket.address;
          constantTimeEquals4.handle = keyExchangeConfirmPacket.handle;
          constantTimeEquals4.timestamp = keyExchangeConfirmPacket.timestamp;
          if (ClientConfig.isValid()) {
            this.clickGui.moduleManager.profileManager.setProtectedString(
                keyExchangeConfirmPacket.protectedString2);
          }

          this.clickGui.moduleManager.doomsDay.constantTimeEquals = constantTimeEquals4;
          this.execute();
          this.clickGui.moduleManager.setConstantTimeEquals(constantTimeEquals4);
          if (keyExchangeConfirmPacket.protectedString2.getInt() < 10) {
            this.setDoomsDay(doomsDay);
            return;
          }
        } else {
          if (errorNoticePacket instanceof SessionChallengePacket) {
            if (this.clickGuiScreen != null) {
              this.clickGuiScreen.refresh();
            }

            SessionChallengePacket sessionChallengePacket =
                (SessionChallengePacket) errorNoticePacket;
            if (this.active) {
              if (this.clickGuiScreen != null) {
                this.clickGuiScreen
                    .getLoginDialog()
                    .setProtectedCharSeque(sessionChallengePacket.getProtectedString());
                this.clickGuiScreen.refresh();
              }
            } else {
              ClientLog.setProtectedCharSeque(StringTable.STR_LOGIN_AS_GUEST);
              ConstantTimeEquals constantTimeEquals5 =
                  new ConstantTimeEquals(StringTable.STR_GUEST, StringTable.STR_GUEST);
              this.clickGui.moduleManager.doomsDay.constantTimeEquals = constantTimeEquals5;
              this.clickGui.moduleManager.setConstantTimeEquals(constantTimeEquals5);
              ClientLog.setProtectedCharSeque(sessionChallengePacket.getProtectedString());
              this.execute();
            }

            this.setDoomsDay(doomsDay);
            return;
          }

          ProtectedString text =
              new ProtectedStringBuilder(StringTable.STR_UNKNOWN_RESPONSE_ID)
                  .appendInt(errorNoticePacket.getInt())
                  .getProtectedString();
          if (this.clickGuiScreen != null) {
            this.clickGuiScreen.getLoginDialog().setProtectedCharSeque(text);
            this.clickGuiScreen.refresh();
          }
        }
      }
    }
  }

  @Override
  public final int getInt() {
    return 12500;
  }

  private void execute() {
    if (this.clickGuiScreen != null) {
      if (this.clickGuiScreen.configTagContainer != null) {
        this.clickGuiScreen.configTagContainer.applyBoolean(true);
      }

      if (this.clickGuiScreen.flexPanelContainer3 != null) {
        this.clickGuiScreen.flexPanelContainer3.applyBoolean(true);
      }
    }
  }
}
