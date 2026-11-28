package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;

public final class DeleteConfigCancelAction implements ButtonClickListener {
  private final DeleteConfigDialog deleteConfigDialog;
  private final ClickGuiRootPanel clickGuiRootPanel;

  public DeleteConfigCancelAction(
      DeleteConfigDialog deleteConfigDialog2, ClickGuiRootPanel clickGuiRootPanel2) {
    super();
    this.deleteConfigDialog = deleteConfigDialog2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.clickGuiRootPanel.isSupported();
  }
}
