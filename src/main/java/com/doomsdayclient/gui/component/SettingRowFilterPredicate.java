package com.doomsdayclient.gui.component;

import com.doomsdayclient.util.collections.IndexPredicate;

public final class SettingRowFilterPredicate implements IndexPredicate {
  private final SettingRowPanel settingRowPanel;

  public SettingRowFilterPredicate(SettingRowPanel settingRowPanel2) {
    super();
    this.settingRowPanel = settingRowPanel2;
  }

  @Override
  public final int createInt(Object first, Object second) {
    GuiComponent left = (GuiComponent) first;
    GuiComponent right = (GuiComponent) second;
    int order = Float.compare(SettingRowPanel.getFloat(left), SettingRowPanel.getFloat(right));
    return order != 0 ? order : Float.compare(left.getY(), right.getY());
  }
}
