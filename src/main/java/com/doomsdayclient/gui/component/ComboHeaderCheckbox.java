package com.doomsdayclient.gui.component;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ComboHeaderCheckbox extends CheckboxComponent implements ComboSelectionListener {
  private ComboBoxComponent comboBoxComponent;

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33 && this.comboBoxComponent != null) {
      this.comboBoxComponent.setComboSelectionList(this);
    }
  }

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  @Override
  public final void applyFloat(float floatValue, float floatValue2) {
    super.applyFloat(floatValue, floatValue2);
  }

  @Override
  public final void execute() {
    super.execute();
  }

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {}

  @Override
  public final void setComboBoxComponent(ComboBoxComponent comboBoxComponent2) {
    this.comboBoxComponent = comboBoxComponent2;
  }
}
