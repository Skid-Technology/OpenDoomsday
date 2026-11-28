package com.doomsdayclient.command.impl;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.command.Command;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class CenterCommand extends Command {
  public CenterCommand() {
    this.setEnabled(false);
    super.protectedStrings = new ProtectedString[] {StringTable.STR_CENTER2};
  }

  public static CenterCommand getCenterCommand(DoomsDay doomsDay2) {
    CenterCommand centerCommand = null;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_12_2)) {
        centerCommand = (CenterCommand) Reflector.getObject(CenterCommandLegacy.class);
      } else if (!MinecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_13,
              doomsDay2.clientState.minecraftVersion,
              MinecraftVersion.V1_13_2)
          && !MinecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_14,
              doomsDay2.clientState.minecraftVersion,
              MinecraftVersion.V1_16_5)
          && MinecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17,
              doomsDay2.clientState.minecraftVersion,
              MinecraftVersion.V26_3)) {
        centerCommand = (CenterCommand) Reflector.getObject(CenterCommandModern.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(CenterCommand.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return centerCommand;
  }

  @Override
  public ProtectedString getProtectedString() {
    return StringTable.STR_CENTER2;
  }
}
