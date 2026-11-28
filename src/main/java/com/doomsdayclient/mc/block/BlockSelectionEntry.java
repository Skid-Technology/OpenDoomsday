package com.doomsdayclient.mc.block;

import com.doomsdayclient.setting.ColorSetting;

public interface BlockSelectionEntry {
  ColorSetting getBindActionMapping();

  ColorSetting getBindActionMapping2();

  boolean isEnabled();
}
