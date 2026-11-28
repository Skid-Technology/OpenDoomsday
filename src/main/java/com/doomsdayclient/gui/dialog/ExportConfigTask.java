package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.packet.ExportConfigRequest;
import com.doomsdayclient.cloud.packet.UploadConfigPacket;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class ExportConfigTask extends BridgeWorkerTask {
  private final ExportConfigSubmitAction exportConfigSubmitAction;
  private final ClickGuiScreen clickGuiScreen;
  private final ProtectedString protectedString;
  private final TextFieldComponent textFieldComponent;
  private final boolean enabled;
  private final boolean active;
  private final boolean visible;
  private final ListItemComponent listItemComponent;
  private final ClickGuiRootPanel clickGuiRootPanel;

  public ExportConfigTask(
      ExportConfigSubmitAction exportConfigSubmitAction2,
      ClickGuiScreen clickGuiScreen2,
      ProtectedString protectedString2,
      TextFieldComponent textFieldComponent2,
      boolean enabled2,
      boolean active2,
      boolean visible2,
      ListItemComponent listItemComponent2,
      ClickGuiRootPanel clickGuiRootPanel2) {
    super();
    this.exportConfigSubmitAction = exportConfigSubmitAction2;
    this.clickGuiScreen = clickGuiScreen2;
    this.protectedString = protectedString2;
    this.textFieldComponent = textFieldComponent2;
    this.enabled = enabled2;
    this.active = active2;
    this.visible = visible2;
    this.listItemComponent = listItemComponent2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
  }

  @Override
  public final void execute() {
    CloudClient cloudClient = this.clickGuiScreen.moduleManager.doomsDay.cloudClient;
    ProtectedString text =
        this.clickGuiScreen
            .moduleManager
            .profileManager
            .createJsonObject(
                this.protectedString,
                this.textFieldComponent.getProtectedString(),
                this.enabled,
                this.active,
                this.visible)
            .getProtectedString();
    cloudClient.applyCloudPacketEncoder(
        new UploadConfigPacket(cloudClient, text),
        new ExportConfigRequest(
            this, this.listItemComponent, this.clickGuiScreen, this.clickGuiRootPanel));
  }

  public static ExportConfigSubmitAction getExportConfigSubmit(ExportConfigTask exportConfigTask) {
    return exportConfigTask.exportConfigSubmitAction;
  }
}
