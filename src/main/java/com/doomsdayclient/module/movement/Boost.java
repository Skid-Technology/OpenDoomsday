package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.boost.BoostMode1_13;
import com.doomsdayclient.module.movement.boost.BoostMode1_14;
import com.doomsdayclient.module.movement.boost.BoostMode1_17;
import com.doomsdayclient.module.movement.boost.BoostMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class Boost extends ClientModule {
  public final IntSetting boost;
  public final BooleanSetting stopAfter;
  public final IntSetting stopDelayTicks;

  public static Boost getBoost(ModuleManager moduleManager2) {
    return new Boost(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public Boost(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_BOOST, (byte) 2);
    IntSetting boost2;
    (boost2 = this.getIntSetting(StringTable.STR_TICKS).appendInt(4)).size = 1;
    boost2.length = 16;
    this.boost = boost2;
    this.stopAfter = this.getBooleanSetting(StringTable.STR_STOP_AFTER).appendBoolean(true);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_STOPDELAYTICKS).appendInt(0)).size = 0;
    intSetting.length = 6;
    this.stopDelayTicks =
        intSetting
            .append2(this.stopAfter, true)
            .withProtectedString(StringTable.STR_STOP_DELAY_TICKS);
  }

  public Boost(Boost boost2) {
    super(boost2);
    IntSetting boost3;
    (boost3 = this.getIntSetting(StringTable.STR_TICKS).appendInt(4)).size = 1;
    boost3.length = 16;
    this.boost = boost3;
    this.stopAfter = this.getBooleanSetting(StringTable.STR_STOP_AFTER).appendBoolean(true);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_STOPDELAYTICKS).appendInt(0)).size = 0;
    intSetting.length = 6;
    this.stopDelayTicks =
        intSetting
            .append2(this.stopAfter, true)
            .withProtectedString(StringTable.STR_STOP_DELAY_TICKS);
  }

  public boolean matchesObject5(Object value) {
    Boost boost2;
    return (((boost2 = this.append()) != null) && (boost2.matchesObject5(value)));
  }

  public boolean isActive() {
    Boost boost2;
    return (((boost2 = this.append()) != null) && (boost2.isActive()));
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Boost moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Boost) createObject(BoostMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Boost) createObject(BoostMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Boost) createObject(BoostMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Boost) createObject(BoostMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Boost.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public Boost append() {
    return (Boost) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
