package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.fly.FlyMode1_13;
import com.doomsdayclient.module.movement.fly.FlyMode1_14;
import com.doomsdayclient.module.movement.fly.FlyMode1_17;
import com.doomsdayclient.module.movement.fly.FlyMode1_8;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.text.StringTable;

public class Fly extends ClientModule {
  public DoubleSetting fly;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Fly getFly(ModuleManager moduleManager2) {
    return new Fly(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Fly moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Fly) createObject(FlyMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Fly) createObject(FlyMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Fly) createObject(FlyMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Fly) createObject(FlyMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Fly.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private Fly(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_FLY, (byte) 2);
    DoubleSetting fly2;
    (fly2 = this.getDoubleSetting(StringTable.STR_SPEED).appendDouble(0.5)).minX = 0.25;
    fly2.z = 10.0;
    this.fly = fly2;
  }

  public Fly(Fly fly2) {
    super(fly2);
    DoubleSetting fly3;
    (fly3 = this.getDoubleSetting(StringTable.STR_SPEED).appendDouble(0.5)).minX = 0.25;
    fly3.z = 10.0;
    this.fly = fly3;
  }
}
