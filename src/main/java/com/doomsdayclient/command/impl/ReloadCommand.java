package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ReloadCommand extends Command {
  public ReloadCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_RELOAD};
    super.protectedString = StringTable.STR_RELOAD_DOOMSDAY;
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    super.doomsDay.moduleManager.terminal.setBoolean(false);
    super.doomsDay.reset4();
    return true;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_RELOAD;
  }
}
