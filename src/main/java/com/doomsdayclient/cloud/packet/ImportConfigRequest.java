package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.exception.ClientTimeoutException;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.dialog.ImportConfigSubmitAction;
import com.doomsdayclient.gui.dialog.ImportConfigTask;
import com.doomsdayclient.gui.dialog.ModuleColorsDialog;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.json.JsonParser;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ImportConfigRequest extends CloudResponseHandler {
  private final ImportConfigTask importConfigTask;
  private final ListItemComponent listItemComponent;
  private final ProtectedString protectedString;
  private final ModuleManager moduleManager;
  private final ClickGuiRootPanel clickGuiRootPanel;
  private final ClickGuiScreen clickGuiScreen;

  public ImportConfigRequest(
      ImportConfigTask importConfigTask2,
      ListItemComponent listItemComponent2,
      ProtectedString protectedString2,
      ModuleManager moduleManager2,
      ClickGuiRootPanel clickGuiRootPanel2,
      ClickGuiScreen clickGuiScreen2) {
    super();
    this.importConfigTask = importConfigTask2;
    this.listItemComponent = listItemComponent2;
    this.protectedString = protectedString2;
    this.moduleManager = moduleManager2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
    this.clickGuiScreen = clickGuiScreen2;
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
        if (sessionChallengePacket instanceof ConfigUploadReplyPacket) {
          ConfigUploadReplyPacket configUploadReplyPacket =
              (ConfigUploadReplyPacket) sessionChallengePacket;
          ModuleColorsDialog flexPanelContainer =
              new ModuleColorsDialog(
                  this.protectedString,
                  (JsonObject) new JsonParser().getObject(configUploadReplyPacket.protectedString),
                  this.moduleManager.clickGui);
          this.clickGuiRootPanel.setGuiComponent(flexPanelContainer);
          this.clickGuiRootPanel.applyGuiComponent(
              ImportConfigSubmitAction.getImportConfigDialog(
                  ImportConfigTask.getImportConfigSubmit(this.importConfigTask)));
          flexPanelContainer.dispatch(
              (this.clickGuiRootPanel.readFloat() - flexPanelContainer.getZ2()) / 2.0F,
              (this.clickGuiRootPanel.buildFloat() - flexPanelContainer.getWidth()) / 2.0F);
          this.clickGuiScreen.flexPanelContainer = flexPanelContainer;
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
          ImportConfigSubmitAction.getImportConfigDialog(
              ImportConfigTask.getImportConfigSubmit(this.importConfigTask));
      ImportConfigSubmitAction.getImportConfigDialog(
              ImportConfigTask.getImportConfigSubmit(this.importConfigTask))
          .applyBoolean(true);
    }
  }

  @Override
  public final int getInt() {
    return 6000;
  }
}
