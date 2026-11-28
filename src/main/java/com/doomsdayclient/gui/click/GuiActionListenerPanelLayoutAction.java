package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.PanelLayoutListener;

public final class GuiActionListenerPanelLayoutAction implements PanelLayoutListener {
  private final ClickGuiScreen clickGuiScreen;
  private final ClickGuiRootPanel clickGuiRootPanel;

  public GuiActionListenerPanelLayoutAction(
      ClickGuiScreen clickGuiScreen2, ClickGuiRootPanel clickGuiRootPanel2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
  }

  @Override
  public final boolean isActive() {
    if (this.clickGuiScreen.scrollableListContainer == null
        && this.clickGuiScreen.flexPanelContainer == null) {
      return false;
    } else {
      ClickGuiScreen.applyClickGuiScreen(this.clickGuiScreen, this.clickGuiRootPanel);
      return true;
    }
  }
}
