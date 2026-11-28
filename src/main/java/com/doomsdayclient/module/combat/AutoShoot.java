package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.autoshoot.AutoShootMode1_13;
import com.doomsdayclient.module.combat.autoshoot.AutoShootMode1_14;
import com.doomsdayclient.module.combat.autoshoot.AutoShootMode1_17;
import com.doomsdayclient.module.combat.autoshoot.AutoShootMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.StringTable;

public class AutoShoot extends ClientModule {
  public final BooleanSetting autoShoot =
      this.getBooleanSetting(StringTable.STR_BOW).appendBoolean(true);
  public final RangeIntSetting bowCharge;
  public final RangeIntSetting delayBetweenShoots;
  public final IntSetting jumpTicks;
  public final BooleanSetting booleanSetting2;
  public final RangeIntSetting rangeIntSetting;

  private BooleanSetting readBooleanSetting() {
    return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_14)
        ? this.getBooleanSetting(StringTable.STR_CROSSBOW).appendBoolean(true)
        : null;
  }

  private RangeIntSetting getRangeIntSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_14)) {
      RangeIntSetting rangeIntSetting2;
      (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_CROSSBOWCHARGE)).capacity = 25;
      rangeIntSetting2.offset = 35;
      return rangeIntSetting2
          .append(25, 25)
          .withProtectedString(StringTable.STR_CROSSBOW_CHARGE)
          .build(this.booleanSetting2, true);
    } else {
      return null;
    }
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static AutoShoot getAutoShoot(ModuleManager moduleManager2) {
    return new AutoShoot(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoShoot moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoShoot) createObject(AutoShootMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoShoot) createObject(AutoShootMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoShoot) createObject(AutoShootMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoShoot) createObject(AutoShootMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoShoot.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AutoShoot(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTOSHOOT, (byte) 3);
    RangeIntSetting rangeIntSetting2;
    (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_BOWCHARGE)).capacity = 5;
    rangeIntSetting2.offset = 30;
    this.bowCharge =
        rangeIntSetting2
            .append(20, 20)
            .withProtectedString(StringTable.STR_BOW_CHARGE)
            .build(this.autoShoot, true);
    RangeIntSetting rangeIntSetting3;
    (rangeIntSetting3 = this.getRangeIntSetting(StringTable.STR_DELAYBETWEENSHOOTS)).capacity = 0;
    rangeIntSetting3.offset = 6;
    this.delayBetweenShoots =
        rangeIntSetting3.append(0, 0).withProtectedString(StringTable.STR_DELAY_BETWEEN_SHOOTS);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_JUMPTICKS)).size = 0;
    intSetting.length = 3;
    this.jumpTicks =
        intSetting
            .appendInt(0)
            .withProtectedString(StringTable.STR_JUMP_TICKS)
            .withInt(0)
            .build(this.autoShoot, true);
    this.booleanSetting2 = this.readBooleanSetting();
    this.rangeIntSetting = this.getRangeIntSetting();
  }

  public AutoShoot(AutoShoot autoShoot2) {
    super(autoShoot2);
    RangeIntSetting rangeIntSetting2;
    (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_BOWCHARGE)).capacity = 5;
    rangeIntSetting2.offset = 30;
    this.bowCharge =
        rangeIntSetting2
            .append(20, 20)
            .withProtectedString(StringTable.STR_BOW_CHARGE)
            .build(this.autoShoot, true);
    RangeIntSetting rangeIntSetting3;
    (rangeIntSetting3 = this.getRangeIntSetting(StringTable.STR_DELAYBETWEENSHOOTS)).capacity = 0;
    rangeIntSetting3.offset = 6;
    this.delayBetweenShoots =
        rangeIntSetting3.append(0, 0).withProtectedString(StringTable.STR_DELAY_BETWEEN_SHOOTS);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_JUMPTICKS)).size = 0;
    intSetting.length = 3;
    this.jumpTicks =
        intSetting
            .appendInt(0)
            .withProtectedString(StringTable.STR_JUMP_TICKS)
            .withInt(0)
            .build(this.autoShoot, true);
    this.booleanSetting2 = this.readBooleanSetting();
    this.rangeIntSetting = this.getRangeIntSetting();
  }

  public double getDouble() {
    AutoShoot autoShoot2;
    return (autoShoot2 = (AutoShoot) this.append()) != null ? autoShoot2.getDouble() : 0.0;
  }

  public int getInt() {
    AutoShoot autoShoot2;
    return (autoShoot2 = (AutoShoot) this.append()) != null ? autoShoot2.getInt() : -1;
  }

  public int readInt() {
    AutoShoot autoShoot2;
    return (autoShoot2 = (AutoShoot) this.append()) != null ? autoShoot2.readInt() : -1;
  }

  public double readDouble() {
    AutoShoot autoShoot2;
    return (autoShoot2 = (AutoShoot) this.append()) != null ? autoShoot2.readDouble() : 0.0;
  }
}
