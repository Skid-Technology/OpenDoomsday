package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ClickGuiRootPanel;

public final class GuiActionListenerAction implements GuiActionListenerAction1_20 {
  private final ClickGuiScreen clickGuiScreen;
  private final ClickGuiRootPanel clickGuiRootPanel;

  public GuiActionListenerAction(
      ClickGuiScreen clickGuiScreen2, ClickGuiRootPanel clickGuiRootPanel2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
  }

  @Override
  public final void execute() {
    ClickGuiScreen.applyClickGuiScreen(this.clickGuiScreen, this.clickGuiRootPanel);
  }
}
