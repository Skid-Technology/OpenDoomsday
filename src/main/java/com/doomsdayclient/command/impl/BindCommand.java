package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class BindCommand extends Command {
  public BindCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_B4, StringTable.STR_BIND2};
    super.protectedString = StringTable.STR_BIND_KEY_FOR_TOGGLE_MODULE;
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    if (texts.length < 3) {
      commandSender.setProtectedCharSeque(StringTable.STR_USAGE_BIND_MODULE_NAME_KEY);
      return true;
    } else {
      if (super.doomsDay.moduleManager != null) {
        for (int index = 0;
            index < super.doomsDay.moduleManager.fastArrayList.getIndex();
            index++) {
          ModuleFactory moduleFactory;
          if ((moduleFactory =
                          (ModuleFactory)
                              super.doomsDay.moduleManager.fastArrayList.getObject(index))
                      .keybindSetting
                  != null
              && moduleFactory.protectedString.checkProtectedString(texts[1])) {
            KeyNameRegistry keyNameRegistry;
            if ((keyNameRegistry = KeyCode.getKeyNameRegistry(texts[2].configure())) == null) {
              commandSender.setProtectedCharSeque(StringTable.STR_KEY_NOT_FOUND);
            } else {
              moduleFactory.keybindSetting.setKeyNameRegistry(keyNameRegistry);
              ProtectedStringBuilder builder;
              (builder = new ProtectedStringBuilder())
                  .appendProtectedCharSeque(StringTable.STR_MODULE_WAS_BINDED_TO);
              builder.appendProtectedCharSeque(keyNameRegistry.protectedString);
              commandSender.setProtectedCharSeque(builder);
            }

            return true;
          }
        }

        ProtectedStringBuilder builder2;
        (builder2 = new ProtectedStringBuilder()).appendProtectedCharSeque(StringTable.STR_MODULE2);
        builder2.appendProtectedCharSeque(texts[1]);
        builder2.appendProtectedCharSeque(StringTable.STR_NOT_FOUND2);
        commandSender.setProtectedCharSeque(builder2);
      } else {
        commandSender.setProtectedCharSeque(StringTable.STR_MOD_IS_NOT_LOADED);
      }

      return true;
    }
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_BIND_MODULE_NAME_KEY;
  }
}
