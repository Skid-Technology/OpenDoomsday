package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.legitcrosshair.LegitCrosshairMode1_13;
import com.doomsdayclient.module.misc.legitcrosshair.LegitCrosshairMode1_14;
import com.doomsdayclient.module.misc.legitcrosshair.LegitCrosshairMode1_17;
import com.doomsdayclient.module.misc.legitcrosshair.LegitCrosshairMode1_9;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.StringTable;

public class LegitCrosshair extends ClientModule {
  public static LegitCrosshair getLegitCrosshair(ModuleManager moduleManager2) {
    return new LegitCrosshair(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9));
  }

  @Override
  public ModuleFactory getModuleFactory() {
    LegitCrosshair moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (LegitCrosshair) createObject(LegitCrosshairMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (LegitCrosshair) createObject(LegitCrosshairMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (LegitCrosshair) createObject(LegitCrosshairMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (LegitCrosshair) createObject(LegitCrosshairMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(LegitCrosshair.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private LegitCrosshair(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_LEGITCROSSHAIR, (byte) 5);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_REACH2;
    } else {
      super.protectedString3 = StringTable.STR_DISABLES_CROSSHAIR_INDICATOR_ON_EX;
    }
  }

  public LegitCrosshair(LegitCrosshair legitCrosshair) {
    super(legitCrosshair);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_REACH2;
    } else {
      super.protectedString3 = StringTable.STR_DISABLES_CROSSHAIR_INDICATOR_ON_EX;
    }
  }

  public LegitCrosshair append() {
    return (LegitCrosshair) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
