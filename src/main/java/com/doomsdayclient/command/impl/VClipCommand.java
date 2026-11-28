package com.doomsdayclient.command.impl;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.command.Command;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class VClipCommand extends Command {
  public VClipCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_VCLIP2, StringTable.STR_VC};
    super.protectedString = StringTable.STR_VERTICAL_TELEPORT;
  }

  public static VClipCommand getVClipCommand(DoomsDay doomsDay2) {
    VClipCommand vClipCommand = null;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, doomsDay2.clientState.minecraftVersion, MinecraftVersion.V1_8_9)) {
        vClipCommand = (VClipCommand) Reflector.getObject(VClipCommand1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_12_2)) {
        vClipCommand = (VClipCommand) Reflector.getObject(VClipCommand1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_13_2)) {
        vClipCommand = (VClipCommand) Reflector.getObject(VClipCommand1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_16_5)) {
        vClipCommand = (VClipCommand) Reflector.getObject(VClipCommand1_12.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_21_1)) {
        vClipCommand = (VClipCommand) Reflector.getObject(VClipCommand1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V26_3)) {
        vClipCommand = (VClipCommand) Reflector.getObject(VClipCommand1_21.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(VClipCommand.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return vClipCommand;
  }

  @Override
  public ProtectedString getProtectedString() {
    return StringTable.STR_VCLIP_DISTANCE;
  }
}
