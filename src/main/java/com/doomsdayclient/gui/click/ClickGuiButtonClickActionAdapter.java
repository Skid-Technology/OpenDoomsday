package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ClickGuiButtonClickActionAdapter implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiButtonClickActionAdapter(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.clickGuiScreen.flexPanelContainer4.applyBoolean(false);
    this.clickGuiScreen.configTagContainer.applyBoolean(false);
    FlexPanelContainer flexPanelContainer = this.clickGuiScreen.getFlexPanelContainer(null);
    this.clickGuiScreen.clickGuiRootPanel.setGuiComponent(flexPanelContainer);
    flexPanelContainer.dispatch(
        (this.clickGuiScreen.clickGuiRootPanel.readFloat() - flexPanelContainer.getZ2()) / 2.0F,
        (this.clickGuiScreen.clickGuiRootPanel.buildFloat() - flexPanelContainer.getWidth())
            / 2.0F);
    this.clickGuiScreen.flexPanelContainer = flexPanelContainer;
  }
}
