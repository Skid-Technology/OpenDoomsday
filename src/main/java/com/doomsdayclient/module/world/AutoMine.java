package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.automine.AutoMineMode1_13;
import com.doomsdayclient.module.world.automine.AutoMineMode1_14;
import com.doomsdayclient.module.world.automine.AutoMineMode1_17;
import com.doomsdayclient.module.world.automine.AutoMineMode1_8_9;
import com.doomsdayclient.module.world.automine.AutoMineMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class AutoMine extends ClientModule {
  public final BooleanSetting autoMine;

  public AutoMine(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTOMINE, (byte) 7);
    BooleanSetting autoMine2 =
        this.getBooleanSetting(StringTable.STR_ANTIBREAK).appendBoolean(true);

    autoMine2.protectedString2 = StringTable.STR_ANTI_BREAK;
    this.autoMine = autoMine2;
  }

  public AutoMine(AutoMine autoMine2) {
    super(autoMine2);
    BooleanSetting autoMine3 =
        this.getBooleanSetting(StringTable.STR_ANTIBREAK).appendBoolean(true);

    autoMine3.protectedString2 = StringTable.STR_ANTI_BREAK;
    this.autoMine = autoMine3;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static AutoMine getAutoMine(ModuleManager moduleManager2) {
    return new AutoMine(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoMine moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (AutoMine) createObject(AutoMineMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoMine) createObject(AutoMineMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoMine) createObject(AutoMineMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoMine) createObject(AutoMineMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoMine) createObject(AutoMineMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoMine.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean isActive() {
    AutoMine autoMine2;
    return (((autoMine2 = (AutoMine) this.append()) != null) && (autoMine2.isActive()));
  }
}
