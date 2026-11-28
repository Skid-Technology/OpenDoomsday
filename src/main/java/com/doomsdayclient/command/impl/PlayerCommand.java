package com.doomsdayclient.command.impl;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.command.Command;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class PlayerCommand extends Command {
  public PlayerCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_PLAYER2};
    super.protectedString = StringTable.STR_CHANGE_DISPLAY_NAME_OF_PLAYER_YOU;
  }

  public static PlayerCommand getPlayerCommand(DoomsDay doomsDay2) {
    PlayerCommand playerCommand = null;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_12_2)) {
        playerCommand = (PlayerCommand) Reflector.getObject(PlayerCommand1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_13_2)) {
        playerCommand = (PlayerCommand) Reflector.getObject(PlayerCommand1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_16_5)) {
        playerCommand = (PlayerCommand) Reflector.getObject(PlayerCommand1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, doomsDay2.clientState.minecraftVersion, MinecraftVersion.V26_3)) {
        playerCommand = (PlayerCommand) Reflector.getObject(PlayerCommand1_21.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(PlayerCommand.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return playerCommand;
  }

  @Override
  public ProtectedString getProtectedString() {
    return StringTable.STR_PLAYER_SETNAME_RESET_RESETALL;
  }
}
