package com.doomsdayclient.module.render.terminal;

import com.doomsdayclient.gui.component.BindInputField;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.setting.visitor.KeybindSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class TerminalBindAction implements KeybindSettingVisitor {
  private final Terminal terminal;
  private final BindInputField bindInputField;

  public TerminalBindAction(Terminal terminal2, BindInputField bindInputField2) {
    super();
    this.terminal = terminal2;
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
