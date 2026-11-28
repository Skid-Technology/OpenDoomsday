package com.doomsdayclient.command.impl;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.mc.player.MovementFixAdapter;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class IntaveFixCommand extends Command {
  public IntaveFixCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_INTAVEFIX};
    super.protectedString = StringTable.STR_MOVEMENT_FIX_FOR_INTAVE_ANTICHEAT;
  }

  @Override
  public final boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (constantTimeEquals != null
        && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17));
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    if ((MovementFixAdapter.enabled = !MovementFixAdapter.enabled)) {
      commandSender.setProtectedCharSeque(StringTable.STR_MOVEMENT_FIX_FOR_INTAVE_ENABLED);
    } else {
      commandSender.setProtectedCharSeque(StringTable.STR_MOVEMENT_FIX_FOR_INTAVE_DISABLED);
    }

    return true;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_INTAVEFIX;
  }
}
