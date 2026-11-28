package com.doomsdayclient.gui.click;

import com.doomsdayclient.setting.visitor.SettingVisitor;
import com.doomsdayclient.util.collections.FastArrayList;

public final class ClickGuiScreenActionPredicate {
  private SettingVisitor settingVisitor;
  private FastArrayList fastArrayList;

  public ClickGuiScreenActionPredicate(
      SettingVisitor settingVisitor2, FastArrayList fastArrayList2) {
    this.settingVisitor = settingVisitor2;
    this.fastArrayList = fastArrayList2;
  }
}
