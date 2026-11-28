package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ToggleCommand extends Command {
  public ToggleCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_T6, StringTable.STR_TOGGLE};
    super.protectedString = StringTable.STR_TOGGLE_A_MODULE;
  }

  @Override
  public final boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (constantTimeEquals != null);
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    if (texts.length < 2) {
      commandSender.setProtectedCharSeque(StringTable.STR_T_MODULE_NAME);
      return true;
    } else {
      if (super.doomsDay.moduleManager != null) {
        for (int index = 0;
            index < super.doomsDay.moduleManager.fastArrayList.getIndex();
            index++) {
          ModuleFactory moduleFactory;
          if ((moduleFactory =
                  (ModuleFactory) super.doomsDay.moduleManager.fastArrayList.getObject(index))
              .protectedString.checkProtectedString(texts[1])) {
            moduleFactory.refresh();
            ProtectedStringBuilder builder;
            (builder = new ProtectedStringBuilder())
                .appendProtectedCharSeque(StringTable.STR_MODULE2);
            builder.appendProtectedCharSeque(moduleFactory.protectedString);
            if (moduleFactory.isSupported()) {
              builder.appendProtectedCharSeque(StringTable.protectedString);
            } else {
              builder.appendProtectedCharSeque(StringTable.STR_DISABLED);
            }

            commandSender.setProtectedCharSeque(builder);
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
    return StringTable.STR_TOGGLE_MODULE_NAME;
  }
}
