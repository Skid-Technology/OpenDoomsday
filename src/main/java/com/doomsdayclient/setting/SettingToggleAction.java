package com.doomsdayclient.setting;

public final class SettingToggleAction extends SettingOption {
  private int[] ints;

  public SettingToggleAction(byte byteValue, ModeSetting modeSetting, int... ints2) {
    super(byteValue, modeSetting);
    this.ints = ints2;
  }

  @Override
  public final boolean isActive() {
    if (super.setting == null) {
      return false;
    } else {
      ModeSetting setting2 = (ModeSetting) super.setting;

      for (int intIndex = 0; intIndex < this.ints.length; intIndex++) {
        if (this.ints[intIndex] == setting2.getInt()) {
          return true;
        }
      }

      return false;
    }
  }
}
