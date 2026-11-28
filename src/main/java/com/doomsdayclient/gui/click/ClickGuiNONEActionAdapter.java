package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.BindInputField;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.setting.visitor.KeybindSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ClickGuiNONEActionAdapter implements KeybindSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final BindInputField bindInputField;

  public ClickGuiNONEActionAdapter(ClickGuiScreen clickGuiScreen2, BindInputField bindInputField2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.bindInputField = bindInputField2;
  }

  @Override
  public final void setKeybindSetting(KeybindSetting keybindSetting) {
    ProtectedString none;
    if (keybindSetting.getKeyNameRegistry() == null) {
      none = StringTable.STR_NONE;
    } else {
      none = keybindSetting.getKeyNameRegistry().protectedString2;
    }

    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder())
        .appendProtectedCharSeque(keybindSetting.protectedString2);
    builder.appendProtectedCharSeque(StringTable.STR_COLON_SPACE);
    builder.appendProtectedCharSeque(none);
    this.bindInputField.setProtectedCharSeque(builder);
  }
}
