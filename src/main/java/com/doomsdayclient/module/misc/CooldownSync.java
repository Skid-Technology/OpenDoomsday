package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.cooldownsync.CooldownSyncMode1_13;
import com.doomsdayclient.module.misc.cooldownsync.CooldownSyncMode1_14;
import com.doomsdayclient.module.misc.cooldownsync.CooldownSyncMode1_15;
import com.doomsdayclient.module.misc.cooldownsync.CooldownSyncMode1_16;
import com.doomsdayclient.module.misc.cooldownsync.CooldownSyncMode1_17;
import com.doomsdayclient.module.misc.cooldownsync.CooldownSyncMode1_9;
import com.doomsdayclient.text.StringTable;

public class CooldownSync extends ClientModule {
  public static CooldownSync getCooldownSync(ModuleManager moduleManager2) {
    return new CooldownSync(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9));
  }

  @Override
  public ModuleFactory getModuleFactory() {
    try {
      CooldownSync moduleFactory3 = null;
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (CooldownSync) createObject(CooldownSyncMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (CooldownSync) createObject(CooldownSyncMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (CooldownSync) createObject(CooldownSyncMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_15_2)) {
        moduleFactory3 = (CooldownSync) createObject(CooldownSyncMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (CooldownSync) createObject(CooldownSyncMode1_16.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (CooldownSync) createObject(CooldownSyncMode1_17.class, this);
      }

      return moduleFactory3;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(CooldownSync.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  private CooldownSync(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_COOLDOWNSYNC, (byte) 5);
    super.protectedString3 = StringTable.STR_SYNCS_COOLDOWN_FOR_ITEM_WHEN_SWITC;
  }

  public CooldownSync(CooldownSync cooldownSync) {
    super(cooldownSync);
    super.protectedString3 = StringTable.STR_SYNCS_COOLDOWN_FOR_ITEM_WHEN_SWITC;
  }
}
