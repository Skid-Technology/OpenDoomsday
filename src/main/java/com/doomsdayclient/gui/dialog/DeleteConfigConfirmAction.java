package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;

public final class DeleteConfigConfirmAction implements ButtonClickListener {
  private final DeleteConfigDialog deleteConfigDialog;
  private final ModuleManager moduleManager;
  private final ConfigListItem configListItem;
  private final ClickGuiRootPanel clickGuiRootPanel;

  public DeleteConfigConfirmAction(
      DeleteConfigDialog deleteConfigDialog2,
      ModuleManager moduleManager2,
      ConfigListItem configListItem2,
      ClickGuiRootPanel clickGuiRootPanel2) {
    super();
    this.deleteConfigDialog = deleteConfigDialog2;
    this.moduleManager = moduleManager2;
    this.configListItem = configListItem2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.moduleManager.profileManager.matchesProtectedString(
        new ProtectedString(this.configListItem.getProtectedCharSequence()));
    this.clickGuiRootPanel.isSupported();
  }
}
