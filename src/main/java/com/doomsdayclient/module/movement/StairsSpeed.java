package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.stairsspeed.StairsSpeedMode1_13;
import com.doomsdayclient.module.movement.stairsspeed.StairsSpeedMode1_14;
import com.doomsdayclient.module.movement.stairsspeed.StairsSpeedMode1_17;
import com.doomsdayclient.module.movement.stairsspeed.StairsSpeedMode1_8;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class StairsSpeed extends ClientModule {
  public DoubleSetting stairsSpeed;
  public IntSetting ticks;
  public IntSetting recoveryTicks;

  public static StairsSpeed getStairsSpeed(ModuleManager moduleManager2) {
    return new StairsSpeed(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    StairsSpeed moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (StairsSpeed) createObject(StairsSpeedMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (StairsSpeed) createObject(StairsSpeedMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (StairsSpeed) createObject(StairsSpeedMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (StairsSpeed) createObject(StairsSpeedMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(StairsSpeed.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public StairsSpeed(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_STAIRSSPEED, (byte) 2);
    DoubleSetting stairsSpeed2;
    (stairsSpeed2 = this.getDoubleSetting(StringTable.STR_SPEED).appendDouble(0.5)).minX = 0.3;
    stairsSpeed2.z = 0.5;
    this.stairsSpeed = stairsSpeed2;
    IntSetting ticks2;
    (ticks2 = this.getIntSetting(StringTable.STR_TICKS).appendInt(14)).size = 0;
    ticks2.length = 30;
    this.ticks = ticks2;
    IntSetting recoveryTicks2;
    (recoveryTicks2 = this.getIntSetting(StringTable.STR_RECOVERYTICKS).appendInt(4)).size = 0;
    recoveryTicks2.length = 6;
    this.recoveryTicks = recoveryTicks2;
  }

  public StairsSpeed(StairsSpeed stairsSpeed2) {
    super(stairsSpeed2);
    DoubleSetting stairsSpeed3;
    (stairsSpeed3 = this.getDoubleSetting(StringTable.STR_SPEED).appendDouble(0.5)).minX = 0.3;
    stairsSpeed3.z = 0.5;
    this.stairsSpeed = stairsSpeed3;
    IntSetting ticks2;
    (ticks2 = this.getIntSetting(StringTable.STR_TICKS).appendInt(14)).size = 0;
    ticks2.length = 30;
    this.ticks = ticks2;
    IntSetting recoveryTicks2;
    (recoveryTicks2 = this.getIntSetting(StringTable.STR_RECOVERYTICKS).appendInt(4)).size = 0;
    recoveryTicks2.length = 6;
    this.recoveryTicks = recoveryTicks2;
  }

  @Override
  public void setObject(Object object) {
    StairsSpeed stairsSpeed2;
    if ((stairsSpeed2 = this.append()) != null) {
      stairsSpeed2.setObject(object);
    }
  }

  @Override
  public void applyObject(Object value) {
    StairsSpeed stairsSpeed2;
    if ((stairsSpeed2 = this.append()) != null) {
      stairsSpeed2.applyObject(value);
    }
  }

  public void setObject7(Object object7) {
    StairsSpeed stairsSpeed2;
    if ((stairsSpeed2 = this.append()) != null) {
      stairsSpeed2.setObject7(object7);
    }
  }

  public StairsSpeed append() {
    return (StairsSpeed) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
