package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.faststop.FastStopMode1_13;
import com.doomsdayclient.module.movement.faststop.FastStopMode1_14;
import com.doomsdayclient.module.movement.faststop.FastStopMode1_17;
import com.doomsdayclient.module.movement.faststop.FastStopMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class FastStop extends ClientModule {
  public final BooleanSetting fastStop =
      this.getBooleanSetting(StringTable.STR_LEGIT).appendBoolean(true);
  public final BooleanSetting inAir;
  public final BooleanSetting whenShifting;

  public static FastStop getFastStop(ModuleManager moduleManager2) {
    return new FastStop(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public FastStop(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_FASTSTOP, (byte) 2);
    BooleanSetting inAir2 = this.getBooleanSetting(StringTable.STR_INAIR).appendBoolean(false);

    inAir2.protectedString2 = StringTable.STR_IN_AIR;
    this.inAir = inAir2;
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_WHENSHIFTING).appendBoolean(false);

    booleanSetting3.protectedString2 = StringTable.STR_WHEN_SHIFTING;
    this.whenShifting = booleanSetting3.appendByte((byte) 1);
  }

  public FastStop(FastStop fastStop2) {
    super(fastStop2);
    BooleanSetting inAir2 = this.getBooleanSetting(StringTable.STR_INAIR).appendBoolean(false);

    inAir2.protectedString2 = StringTable.STR_IN_AIR;
    this.inAir = inAir2;
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_WHENSHIFTING).appendBoolean(false);

    booleanSetting3.protectedString2 = StringTable.STR_WHEN_SHIFTING;
    this.whenShifting = booleanSetting3.appendByte((byte) 1);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    FastStop moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (FastStop) createObject(FastStopMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (FastStop) createObject(FastStopMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (FastStop) createObject(FastStopMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (FastStop) createObject(FastStopMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(FastStop.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public FastStop append() {
    return (FastStop) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
