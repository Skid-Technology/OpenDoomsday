package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.setting.ChatColorSetting;
import com.doomsdayclient.setting.visitor.ChatColorSettingVisitor;
import com.doomsdayclient.util.collections.FastArrayList;

public final class ChatColorSettingAction implements ChatColorSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final FastArrayList fastArrayList;

  public ChatColorSettingAction(ClickGuiScreen clickGuiScreen2, FastArrayList fastArrayList2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.fastArrayList = fastArrayList2;
  }

  @Override
  public final void setChatColorSetting(ChatColorSetting chatColorSetting) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ((CheckboxComponent) this.fastArrayList.getObject(index))
          .setBoolean(chatColorSetting.matchesInt(index));
    }
  }
}
