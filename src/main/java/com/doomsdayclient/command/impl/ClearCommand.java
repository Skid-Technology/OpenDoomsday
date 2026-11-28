package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ClearCommand extends Command {
  public ClearCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_CLEAR2};
    super.protectedString = StringTable.STR_CLEAR_TERMINAL;
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    super.doomsDay.moduleManager.terminal.execute28();
    return true;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_CLEAR2;
  }
}
