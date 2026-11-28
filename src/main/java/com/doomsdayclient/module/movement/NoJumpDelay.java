package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.nojumpdelay.NoJumpDelayMode1_13;
import com.doomsdayclient.module.movement.nojumpdelay.NoJumpDelayMode1_14;
import com.doomsdayclient.module.movement.nojumpdelay.NoJumpDelayMode1_15;
import com.doomsdayclient.module.movement.nojumpdelay.NoJumpDelayMode1_17;
import com.doomsdayclient.module.movement.nojumpdelay.NoJumpDelayMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class NoJumpDelay extends ClientModule {
  public final BooleanSetting noJumpDelay;

  public static NoJumpDelay getNoJumpDelay(ModuleManager moduleManager2) {
    return new NoJumpDelay(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoJumpDelay moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoJumpDelay) createObject(NoJumpDelayMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoJumpDelay) createObject(NoJumpDelayMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (NoJumpDelay) createObject(NoJumpDelayMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoJumpDelay) createObject(NoJumpDelayMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoJumpDelay) createObject(NoJumpDelayMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoJumpDelay.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public NoJumpDelay(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOJUMPDELAY, (byte) 2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SIMULATEPRESS);

    booleanSetting3.protectedString2 = StringTable.STR_SIMULATE_CLICKS;
    this.noJumpDelay =
        booleanSetting3
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_SHOW_CLICKS_IN_KEYSTROKE_MODS);
  }

  public NoJumpDelay(NoJumpDelay noJumpDelay2) {
    super(noJumpDelay2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SIMULATEPRESS);

    booleanSetting3.protectedString2 = StringTable.STR_SIMULATE_CLICKS;
    this.noJumpDelay =
        booleanSetting3
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_SHOW_CLICKS_IN_KEYSTROKE_MODS);
  }
}
