package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.packetbreak.PacketBreakMode1_13;
import com.doomsdayclient.module.world.packetbreak.PacketBreakMode1_14;
import com.doomsdayclient.module.world.packetbreak.PacketBreakMode1_17;
import com.doomsdayclient.module.world.packetbreak.PacketBreakMode1_8;
import com.doomsdayclient.text.StringTable;

public class PacketBreak extends ClientModule {
  public PacketBreak(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_PACKETBREAK, (byte) 7);
  }

  public PacketBreak(PacketBreak packetBreak) {
    super(packetBreak);
  }

  public static PacketBreak getPacketBreak(ModuleManager moduleManager2) {
    return new PacketBreak(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    PacketBreak moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (PacketBreak) createObject(PacketBreakMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (PacketBreak) createObject(PacketBreakMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (PacketBreak) createObject(PacketBreakMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (PacketBreak) createObject(PacketBreakMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(PacketBreak.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}
