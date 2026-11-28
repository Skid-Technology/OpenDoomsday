package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ExportCopyIdAction implements ButtonClickListener {
  private final ExportSuccessDialog exportSuccessDialog;
  private final ClickGuiScreen clickGuiScreen;

  public ExportCopyIdAction(
      ExportSuccessDialog exportSuccessDialog2, ClickGuiScreen clickGuiScreen2) {
    super();
    this.exportSuccessDialog = exportSuccessDialog2;
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.clickGuiScreen.clickGuiRootPanel.applyGuiComponent(this.exportSuccessDialog);
    this.clickGuiScreen.flexPanelContainer = null;
    this.clickGuiScreen.flexPanelContainer4.applyBoolean(true);
    this.clickGuiScreen.configTagContainer.applyBoolean(true);
  }
}
