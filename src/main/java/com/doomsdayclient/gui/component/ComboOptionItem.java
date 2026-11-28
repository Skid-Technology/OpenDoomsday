package com.doomsdayclient.gui.component;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ComboOptionItem extends ListItemComponent implements ComboSelectionListener {
  private ComboBoxComponent comboBoxComponent;

  public ComboOptionItem() {}

  public ComboOptionItem(float floatValue, float floatValue2) {
    this.updateFloat(0.0F, floatValue, floatValue2, 16.0F);
    this.reset5();
  }

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33 && this.comboBoxComponent != null) {
      this.comboBoxComponent.setComboSelectionList(this);
    }
  }

  @Override
  public final void setComboBoxComponent(ComboBoxComponent comboBoxComponent2) {
    this.comboBoxComponent = comboBoxComponent2;
  }
}
