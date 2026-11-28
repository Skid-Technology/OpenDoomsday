package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.exception.ClientTimeoutException;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.dialog.ExportConfigSubmitAction;
import com.doomsdayclient.gui.dialog.ExportConfigTask;
import com.doomsdayclient.gui.dialog.ExportSuccessDialog;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ExportConfigRequest extends CloudResponseHandler {
  private final ExportConfigTask exportConfigTask;
  private final ListItemComponent listItemComponent;
  private final ClickGuiScreen clickGuiScreen;
  private final ClickGuiRootPanel clickGuiRootPanel;

  public ExportConfigRequest(
      ExportConfigTask exportConfigTask2,
      ListItemComponent listItemComponent2,
      ClickGuiScreen clickGuiScreen2,
      ClickGuiRootPanel clickGuiRootPanel2) {
    super();
    this.exportConfigTask = exportConfigTask2;
    this.listItemComponent = listItemComponent2;
    this.clickGuiScreen = clickGuiScreen2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
  }

  @Override
  public final void applyCloudInboundPacket(
      CloudInboundPacket sessionChallengePacket, Object exception) {
    if (exception != null) {
      ClientLog.applyThrowable((Throwable) exception);
      if (exception instanceof ClientTimeoutException) {
        this.listItemComponent.setProtectedCharSeque(StringTable.STR_ERROR_TIMEOUT);
      } else if (exception instanceof ClientRuntimeException) {
        this.listItemComponent.setProtectedCharSeque(
            ((ClientRuntimeException) exception).protectedCharSequence);
      } else {
        this.listItemComponent.setProtectedCharSeque(
            new ProtectedString(((Throwable) exception).getMessage()));
      }
    } else {
      if (sessionChallengePacket instanceof SessionChallengePacket) {
        this.listItemComponent.setProtectedCharSeque(
            ((SessionChallengePacket) sessionChallengePacket).getProtectedString());
      } else {
        if (sessionChallengePacket instanceof UpdateNoticePacket) {
          UpdateNoticePacket updateNoticePacket = (UpdateNoticePacket) sessionChallengePacket;
          ExportSuccessDialog exportSuccessDialog =
              new ExportSuccessDialog(updateNoticePacket.protectedString, this.clickGuiScreen);
          this.clickGuiRootPanel.setGuiComponent(exportSuccessDialog);
          this.clickGuiRootPanel.applyGuiComponent(
              ExportConfigSubmitAction.getExportConfigDialog(
                  ExportConfigTask.getExportConfigSubmit(this.exportConfigTask)));
          exportSuccessDialog.dispatch(
              (this.clickGuiRootPanel.readFloat() - exportSuccessDialog.getZ2()) / 2.0F,
              (this.clickGuiRootPanel.buildFloat() - exportSuccessDialog.getWidth()) / 2.0F);
          this.clickGuiScreen.refresh();
          return;
        }

        ProtectedString text =
            new ProtectedStringBuilder(StringTable.STR_UNKNOWN_RESPONSE_ID)
                .appendInt(sessionChallengePacket.getInt())
                .getProtectedString();
        this.listItemComponent.setProtectedCharSeque(text);
      }

      this.clickGuiScreen.refresh();
      this.clickGuiScreen.flexPanelContainer =
          ExportConfigSubmitAction.getExportConfigDialog(
              ExportConfigTask.getExportConfigSubmit(this.exportConfigTask));
      ExportConfigSubmitAction.getExportConfigDialog(
              ExportConfigTask.getExportConfigSubmit(this.exportConfigTask))
          .applyBoolean(true);
    }
  }

  @Override
  public final int getInt() {
    return 6000;
  }
}
