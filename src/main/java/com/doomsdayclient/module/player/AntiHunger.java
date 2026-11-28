package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.antihunger.AntiHungerMode1_13;
import com.doomsdayclient.module.player.antihunger.AntiHungerMode1_14;
import com.doomsdayclient.module.player.antihunger.AntiHungerMode1_17;
import com.doomsdayclient.module.player.antihunger.AntiHungerMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class AntiHunger extends ClientModule {
  public final BooleanSetting antiHunger = this.getBooleanSetting(StringTable.STR_SPRINT);
  public final BooleanSetting onGround;

  public AntiHunger(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_ANTIHUNGER, (byte) 1);
    BooleanSetting onGround2 = this.getBooleanSetting(StringTable.STR_ONGROUND);

    onGround2.protectedString2 = StringTable.STR_ON_GROUND;
    this.onGround = onGround2;
  }

  public AntiHunger(AntiHunger antiHunger2) {
    super(antiHunger2);
    BooleanSetting onGround2 = this.getBooleanSetting(StringTable.STR_ONGROUND);

    onGround2.protectedString2 = StringTable.STR_ON_GROUND;
    this.onGround = onGround2;
  }

  public static AntiHunger getAntiHunger(ModuleManager moduleManager2) {
    return new AntiHunger(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AntiHunger moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AntiHunger) createObject(AntiHungerMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AntiHunger) createObject(AntiHungerMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AntiHunger) createObject(AntiHungerMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AntiHunger) createObject(AntiHungerMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AntiHunger.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}
