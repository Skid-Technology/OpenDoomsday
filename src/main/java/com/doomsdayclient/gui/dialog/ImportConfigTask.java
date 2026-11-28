package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.packet.DownloadConfigPacket;
import com.doomsdayclient.cloud.packet.ImportConfigRequest;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.DialogStylePalette;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class ImportConfigTask extends BridgeWorkerTask {
  private final ImportConfigSubmitAction importConfigSubmitAction;
  private final ListItemComponent listItemComponent;
  private final TextFieldComponent textFieldComponent;
  private final ClickGuiRootPanel clickGuiRootPanel;
  private final ModuleManager moduleManager;
  private final ClickGuiScreen clickGuiScreen;

  public ImportConfigTask(
      ImportConfigSubmitAction importConfigSubmitAction2,
      ListItemComponent listItemComponent2,
      TextFieldComponent textFieldComponent2,
      ClickGuiRootPanel clickGuiRootPanel2,
      ModuleManager moduleManager2,
      ClickGuiScreen clickGuiScreen2) {
    super();
    this.importConfigSubmitAction = importConfigSubmitAction2;
    this.listItemComponent = listItemComponent2;
    this.textFieldComponent = textFieldComponent2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
    this.moduleManager = moduleManager2;
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void execute() {
    this.listItemComponent.setProtectedCharSeque(ProtectedString.PROTECTED_STRING2);
    ProtectedString text;
    if ((text = this.textFieldComponent.getProtectedString().build()).getInt() == 0) {
      this.clickGuiRootPanel.setDialogStylePalette(
          new DialogStylePalette(
              this.textFieldComponent,
              StringTable.STR_CONFIG_ID_IS_EMPTY,
              3200,
              ClickGuiTheme.CLICK_GUI_THEME2,
              new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.85F)));
    } else {
      CloudClient cloudClient;
      (cloudClient = this.moduleManager.doomsDay.cloudClient)
          .applyCloudPacketEncoder(
              new DownloadConfigPacket(cloudClient, text),
              new ImportConfigRequest(
                  this,
                  this.listItemComponent,
                  text,
                  this.moduleManager,
                  this.clickGuiRootPanel,
                  this.clickGuiScreen));
    }
  }

  public static ImportConfigSubmitAction getImportConfigSubmit(ImportConfigTask importConfigTask) {
    return importConfigTask.importConfigSubmitAction;
  }
}
