package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ExpandableModulePanel;
import com.doomsdayclient.gui.component.HueSaturationPanel;
import com.doomsdayclient.gui.component.NumberSliderComponent;
import com.doomsdayclient.gui.component.SettingsColumnContainer;

public final class ClickGuiScreenActionConsumer {
  public final SettingsColumnContainer settingsColumnContainer;
  private HueSaturationPanel hueSaturationPanel;
  public final NumberSliderComponent numberSliderComponent;
  public final ExpandableModulePanel expandableModulePanel;

  public ClickGuiScreenActionConsumer(
      SettingsColumnContainer settingsColumnContainer2,
      HueSaturationPanel hueSaturationPanel2,
      NumberSliderComponent numberSliderComponent2,
      ExpandableModulePanel expandableModulePanel2) {
    this.settingsColumnContainer = settingsColumnContainer2;
    this.hueSaturationPanel = hueSaturationPanel2;
    this.numberSliderComponent = numberSliderComponent2;
    this.expandableModulePanel = expandableModulePanel2;
  }
}
