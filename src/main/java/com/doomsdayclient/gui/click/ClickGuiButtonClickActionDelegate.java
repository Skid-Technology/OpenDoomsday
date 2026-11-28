package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.HueSaturationPanel;
import com.doomsdayclient.gui.component.ImageButtonComponent;
import com.doomsdayclient.gui.component.SettingRowPanel;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ClickGuiButtonClickActionDelegate implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;
  private final ImageButtonComponent imageButtonComponent;
  private final HueSaturationPanel hueSaturationPanel;
  private final float x;
  private final SettingRowPanel settingRowPanel;
  private final FlexPanelContainer flexPanelContainer;

  public ClickGuiButtonClickActionDelegate(
      ClickGuiScreen clickGuiScreen2,
      ImageButtonComponent imageButtonComponent2,
      HueSaturationPanel hueSaturationPanel2,
      float x2,
      SettingRowPanel settingRowPanel2,
      FlexPanelContainer flexPanelContainer2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.imageButtonComponent = imageButtonComponent2;
    this.hueSaturationPanel = hueSaturationPanel2;
    this.x = x2;
    this.settingRowPanel = settingRowPanel2;
    this.flexPanelContainer = flexPanelContainer2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (this.imageButtonComponent.index18 == 0) {
      if (this.hueSaturationPanel.getHueSpectrumBar().hasActive()) {
        this.clickGuiScreen.applyProtectedString(
            null,
            this.x - this.hueSaturationPanel.getHueSpectrumBar().getZ2(),
            this.settingRowPanel,
            this.hueSaturationPanel,
            this.x);
      } else {
        this.clickGuiScreen.applyProtectedString(
            null, this.x, this.settingRowPanel, this.hueSaturationPanel, this.x);
      }

      this.clickGuiScreen.x += 15.0F;
      this.imageButtonComponent.index18 = 1;
      this.hueSaturationPanel.execute17();
    } else {
      if (this.imageButtonComponent.index18 == 1) {
        this.settingRowPanel.containsGuiComponent(this.flexPanelContainer);
        this.clickGuiScreen.x -= 15.0F;
      }
    }
  }
}
