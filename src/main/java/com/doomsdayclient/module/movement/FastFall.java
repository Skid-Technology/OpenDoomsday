package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.fastfall.FastFallMode1_13;
import com.doomsdayclient.module.movement.fastfall.FastFallMode1_14;
import com.doomsdayclient.module.movement.fastfall.FastFallMode1_17;
import com.doomsdayclient.module.movement.fastfall.FastFallMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class FastFall extends ClientModule {
  public final FloatSetting speed2;
  public final BooleanSetting inAir;
  public final BooleanSetting noKnockback;

  public static FastFall getFastFall(ModuleManager moduleManager2) {
    return new FastFall(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public FastFall(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.protectedString17, (byte) 2);
    FloatSetting speed22;
    (speed22 = this.getFloatSetting(StringTable.STR_SPEED).appendFloat(75.0F)).active = true;
    speed22.z = 0.0F;
    speed22.width = 100.0F;
    this.speed2 = speed22;
    BooleanSetting inAir2 = this.getBooleanSetting(StringTable.STR_INAIR).appendBoolean(true);

    inAir2.protectedString2 = StringTable.STR_IN_AIR;
    this.inAir = inAir2;
    BooleanSetting noKnockback2 =
        this.getBooleanSetting(StringTable.STR_NOKNOCKBACK).appendBoolean(true);

    noKnockback2.protectedString2 = StringTable.STR_NO_KNOCKBACK;
    this.noKnockback = noKnockback2;
  }

  public FastFall(FastFall fastFall) {
    super(fastFall);
    FloatSetting speed22;
    (speed22 = this.getFloatSetting(StringTable.STR_SPEED).appendFloat(75.0F)).active = true;
    speed22.z = 0.0F;
    speed22.width = 100.0F;
    this.speed2 = speed22;
    BooleanSetting inAir2 = this.getBooleanSetting(StringTable.STR_INAIR).appendBoolean(true);

    inAir2.protectedString2 = StringTable.STR_IN_AIR;
    this.inAir = inAir2;
    BooleanSetting noKnockback2 =
        this.getBooleanSetting(StringTable.STR_NOKNOCKBACK).appendBoolean(true);

    noKnockback2.protectedString2 = StringTable.STR_NO_KNOCKBACK;
    this.noKnockback = noKnockback2;
  }

  @Override
  public ModuleFactory getModuleFactory() {
    FastFall moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (FastFall) createObject(FastFallMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (FastFall) createObject(FastFallMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (FastFall) createObject(FastFallMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (FastFall) createObject(FastFallMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(FastFall.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public FastFall append() {
    return (FastFall) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
