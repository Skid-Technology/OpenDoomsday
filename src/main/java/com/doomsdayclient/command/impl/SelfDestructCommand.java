package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class SelfDestructCommand extends Command {
  public SelfDestructCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_SELFDESTRUCT2};
    super.protectedString = StringTable.STR_UNINJECT_FROM_MINECRAFT_PROCESS_TH;
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    super.doomsDay.moduleManager.terminal.setBoolean(false);
    super.doomsDay.setDoomsdayResourceUr(super.doomsDay.doomsdayResourceUrlHelper);
    return true;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_SELFDESTRUCT2;
  }

  @Override
  public final boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (!(constantTimeEquals == null) && (constantTimeEquals.isActive()));
  }
}
