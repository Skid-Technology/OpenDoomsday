package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.nohitdelay.NoHitDelayMode1_13;
import com.doomsdayclient.module.combat.nohitdelay.NoHitDelayMode1_14;
import com.doomsdayclient.module.combat.nohitdelay.NoHitDelayMode1_17;
import com.doomsdayclient.module.combat.nohitdelay.NoHitDelayMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class NoHitDelay extends ClientModule {
  public final BooleanSetting noHitDelay;

  public static NoHitDelay getNoHitDelay(ModuleManager moduleManager2) {
    return new NoHitDelay(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoHitDelay moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoHitDelay) createObject(NoHitDelayMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoHitDelay) createObject(NoHitDelayMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoHitDelay) createObject(NoHitDelayMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoHitDelay) createObject(NoHitDelayMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoHitDelay.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private NoHitDelay(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOHITDELAY, (byte) 3);
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_EXPERIMENT).appendBoolean(false);

    booleanSetting3.protectedString2 = StringTable.STR_EXPERIMENT_DISABLE_DEFAULT_NOHITDE;
    this.noHitDelay = booleanSetting3.appendByte((byte) 1);
  }

  public NoHitDelay(NoHitDelay noHitDelay2) {
    super(noHitDelay2);
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_EXPERIMENT).appendBoolean(false);

    booleanSetting3.protectedString2 = StringTable.STR_EXPERIMENT_DISABLE_DEFAULT_NOHITDE;
    this.noHitDelay = booleanSetting3.appendByte((byte) 1);
  }

  public NoHitDelay append() {
    return (NoHitDelay) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
