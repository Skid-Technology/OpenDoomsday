package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class BindListCommand extends Command {
  public BindListCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_BINDLIST};
    super.protectedString = StringTable.STR_PRINT_MODULES_KEYBINDS;
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    for (int index = 0; index < super.doomsDay.moduleManager.fastArrayList.getIndex(); index++) {
      ModuleFactory moduleFactory;
      if ((moduleFactory =
                      (ModuleFactory) super.doomsDay.moduleManager.fastArrayList.getObject(index))
                  .keybindSetting
              != null
          && moduleFactory.keybindSetting.getKeyNameRegistry() != null
          && moduleFactory.keybindSetting.getKeyNameRegistry() != KeyCode.keyNameRegistry) {
        ProtectedStringBuilder builder;
        (builder = new ProtectedStringBuilder(moduleFactory.protectedString))
            .appendProtectedCharSeque(StringTable.STR_COLON_SPACE);
        builder.appendProtectedCharSeque(
            moduleFactory.keybindSetting.getKeyNameRegistry().protectedString);
        commandSender.setProtectedCharSeque(builder);
      }
    }

    return true;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_BINDLIST;
  }
}
