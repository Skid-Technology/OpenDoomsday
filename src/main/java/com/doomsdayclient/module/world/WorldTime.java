package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.worldtime.WorldTimeMode1_13;
import com.doomsdayclient.module.world.worldtime.WorldTimeMode1_14;
import com.doomsdayclient.module.world.worldtime.WorldTimeMode1_17;
import com.doomsdayclient.module.world.worldtime.WorldTimeMode1_21_2;
import com.doomsdayclient.module.world.worldtime.WorldTimeMode1_8;
import com.doomsdayclient.module.world.worldtime.WorldTimeMode26_1;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class WorldTime extends ClientModule {
  public final IntSetting worldTime;

  public WorldTime(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_WORLDTIME, (byte) 7);
    IntSetting worldTime2;
    (worldTime2 = this.getIntSetting(StringTable.STR_TIME).appendInt(6000)).size = 0;
    worldTime2.length = 24000;
    this.worldTime = worldTime2;
  }

  public WorldTime(WorldTime worldTime2) {
    super(worldTime2);
    IntSetting worldTime3;
    (worldTime3 = this.getIntSetting(StringTable.STR_TIME).appendInt(6000)).size = 0;
    worldTime3.length = 24000;
    this.worldTime = worldTime3;
  }

  public static WorldTime getWorldTime(ModuleManager moduleManager2) {
    return new WorldTime(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    WorldTime moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (WorldTime) createObject(WorldTimeMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (WorldTime) createObject(WorldTimeMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (WorldTime) createObject(WorldTimeMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
        moduleFactory3 = (WorldTime) createObject(WorldTimeMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V26_3)) {
        moduleFactory3 = (WorldTime) createObject(WorldTimeMode1_21_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, MinecraftVersion.V26_3)) {
        moduleFactory3 = (WorldTime) createObject(WorldTimeMode26_1.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(WorldTime.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}
