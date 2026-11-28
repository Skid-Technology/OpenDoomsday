package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ModuleManager;

public final class ConfigBrowserShareAction implements ButtonClickListener {
  private final ConfigBrowserDialog configBrowserDialog;
  private final ClickGuiScreen clickGuiScreen;
  private final ConfigListItem configListItem;
  private final ModuleManager moduleManager;
  private final ClickGuiRootPanel clickGuiRootPanel;

  public ConfigBrowserShareAction(
      ConfigBrowserDialog configBrowserDialog2,
      ClickGuiScreen clickGuiScreen2,
      ConfigListItem configListItem2,
      ModuleManager moduleManager2,
      ClickGuiRootPanel clickGuiRootPanel2) {
    super();
    this.configBrowserDialog = configBrowserDialog2;
    this.clickGuiScreen = clickGuiScreen2;
    this.configListItem = configListItem2;
    this.moduleManager = moduleManager2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.clickGuiScreen.flexPanelContainer4.applyBoolean(false);
    this.clickGuiScreen.configTagContainer.applyBoolean(false);
    ExportConfigDialog flexPanelContainer =
        new ExportConfigDialog(
            this.configListItem.getProtectedCharSequence().getProtectedString(),
            this.moduleManager.clickGui);
    this.clickGuiRootPanel.setGuiComponent(flexPanelContainer);
    flexPanelContainer.dispatch(
        (this.clickGuiRootPanel.readFloat() - flexPanelContainer.getZ2()) / 2.0F,
        (this.clickGuiRootPanel.buildFloat() - flexPanelContainer.getWidth()) / 2.0F);
    this.clickGuiScreen.flexPanelContainer = flexPanelContainer;
  }
}
