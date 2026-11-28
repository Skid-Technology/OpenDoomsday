package com.doomsdayclient.command.impl;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.command.Command;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class HClipCommand extends Command {
  public HClipCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_HCLIP2, StringTable.STR_HC};
    super.protectedString = StringTable.STR_HORIZONTAL_TELEPORT;
  }

  public static HClipCommand getHClipCommand(DoomsDay doomsDay2) {
    HClipCommand hClipCommand = null;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, doomsDay2.clientState.minecraftVersion, MinecraftVersion.V1_8_9)) {
        hClipCommand = (HClipCommand) Reflector.getObject(HClipCommand1_19.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_12_2)) {
        hClipCommand = (HClipCommand) Reflector.getObject(HClipCommand1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_13_2)) {
        hClipCommand = (HClipCommand) Reflector.getObject(HClipCommand1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_16_5)) {
        hClipCommand = (HClipCommand) Reflector.getObject(HClipCommand1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, doomsDay2.clientState.minecraftVersion, MinecraftVersion.V26_3)) {
        hClipCommand = (HClipCommand) Reflector.getObject(HClipCommand1_21.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(HClipCommand.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return hClipCommand;
  }

  @Override
  public ProtectedString getProtectedString() {
    return StringTable.STR_HCLIP_DISTANCE;
  }
}
