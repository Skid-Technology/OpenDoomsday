package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ConfigListItem extends ListItemComponent {
  private final ConfigBrowserDialog configBrowserDialog;

  public ConfigListItem(ConfigBrowserDialog configBrowserDialog2) {
    super(16.0F, 0.0F, 70.0F, 15.0F);
    this.configBrowserDialog = configBrowserDialog2;
  }

  @Override
  public final void writeFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.configBrowserDialog.writeFloat(floatValue, floatValue2, keyNameRegistry);
  }

  @Override
  public final void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    this.configBrowserDialog.applyFloat(
        floatValue, floatValue2, floatValue3, floatValue4, keyNameRegistry);
  }

  @Override
  public final void processFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.configBrowserDialog.processFloat(floatValue, floatValue2, keyNameRegistry);
  }
}
