package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.blinkreach.BlinkReachMode1_8_9;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class BlinkReach extends ClientModule {
  public final IntSetting blinkReach;

  public static BlinkReach getBlinkReach(ModuleManager moduleManager2) {
    return new BlinkReach(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_8, MinecraftVersion.V1_8_9));
  }

  @Override
  public ModuleFactory getModuleFactory() {
    BlinkReach moduleFactory3 = null;

    try {
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (BlinkReach) createObject(BlinkReachMode1_8_9.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlinkReach.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private BlinkReach(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_BLINKREACH, (byte) 3);
    IntSetting blinkReach2;
    (blinkReach2 = this.getIntSetting(StringTable.STR_CHARGE).appendInt(20)).size = 1;
    blinkReach2.length = 60;
    this.blinkReach = blinkReach2;
  }

  public BlinkReach(BlinkReach blinkReach2) {
    super(blinkReach2);
    IntSetting blinkReach3;
    (blinkReach3 = this.getIntSetting(StringTable.STR_CHARGE).appendInt(20)).size = 1;
    blinkReach3.length = 60;
    this.blinkReach = blinkReach3;
  }

  @Override
  public float createFloat() {
    return 115.0F;
  }

  @Override
  public float getFloat() {
    return 115.0F;
  }
}
