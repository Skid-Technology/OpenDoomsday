package com.doomsdayclient.command.impl;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.command.Command;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class XrayCommand extends Command {
  public XrayCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_XRAY3, StringTable.STR_X2};
    super.protectedString = StringTable.STR_ADD_REMOVE_BLOCKS_FOR_XRAY;
  }

  public static XrayCommand getXrayCommand(DoomsDay doomsDay2) {
    XrayCommand xrayCommand = null;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_12_2)) {
        xrayCommand = (XrayCommand) Reflector.getObject(XrayCommand1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_13_2)) {
        xrayCommand = (XrayCommand) Reflector.getObject(XrayCommand1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_16_5)) {
        xrayCommand = (XrayCommand) Reflector.getObject(XrayCommand1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, doomsDay2.clientState.minecraftVersion, MinecraftVersion.V26_3)) {
        xrayCommand = (XrayCommand) Reflector.getObject(XrayCommand1_20.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(XrayCommand.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return xrayCommand;
  }

  @Override
  public ProtectedString getProtectedString() {
    return StringTable.STR_XRAY_ADD_DEL_LIST_BLOCK_NAME_OR_ID;
  }
}
