package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CollectionPredicate;
import java.util.Iterator;

public final class HelpCommand extends Command {
  public HelpCommand() {
    this.setEnabled(false);
    super.protectedStrings = new ProtectedString[] {StringTable.STR_HELP};
    super.protectedString = StringTable.STR_SHOW_HELP;
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    Iterator iterator = super.doomsDay.commandManager.caseInsensitiveMap.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if (((Command) (item = (CollectionPredicate) iterator.next()).object2).enabled
          && ((Command) item.object2)
              .matchesConstantTimeEquals(super.doomsDay.constantTimeEquals)) {
        commandSender.setProtectedCharSeque(((Command) item.object2).getProtectedString());
        ProtectedStringBuilder builder;
        (builder = new ProtectedStringBuilder(StringTable.STR_SYMBOL_800))
            .appendProtectedCharSeque(((Command) item.object2).readProtectedString());
        commandSender.setProtectedCharSeque(builder);
      }
    }

    return true;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_HELP;
  }
}
