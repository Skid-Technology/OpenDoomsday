package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.maceswap.MaceSwapMode1_20_5;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class MaceSwap extends ClientModule {
  public final BooleanSetting maceSwap =
      this.getBooleanSetting(StringTable.STR_BREACH).appendBoolean(true);
  public final BooleanSetting windBurst;
  public final FloatSetting windBurstFallDistance;
  public final BooleanSetting density;
  public final FloatSetting densityFallDistance;
  public final FloatSetting chance;
  public final BooleanSetting instant;
  public final IntSetting ticksDelay;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_20_5));
  }

  public static MaceSwap getMaceSwap(ModuleManager moduleManager2) {
    return new MaceSwap(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    MaceSwap moduleFactory3 = null;

    try {
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_5, MinecraftVersion.V26_3)) {
        moduleFactory3 = (MaceSwap) createObject(MaceSwapMode1_20_5.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(MaceSwap.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private MaceSwap(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_MACESWAP, (byte) 3);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_WINDBURST);

    booleanSetting3.protectedString2 = StringTable.STR_WIND_BURST2;
    this.windBurst = booleanSetting3.appendBoolean(false);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_WINDBURSTFALLDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_WIND_BURST_FALL_DISTANCE;
    FloatSetting floatSetting3;
    (floatSetting3 = floatSetting2.appendFloat(2.0F)).z = 2.0F;
    floatSetting3.width = 6.0F;
    this.windBurstFallDistance = floatSetting3.appendByte((byte) 1).build(this.windBurst, true);
    this.density = this.getBooleanSetting(StringTable.STR_DENSITY).appendBoolean(false);
    FloatSetting floatSetting5 = this.getFloatSetting(StringTable.STR_DENSITYFALLDISTANCE);

    floatSetting5.protectedString2 = StringTable.STR_DENSITY_FALL_DISTANCE;
    FloatSetting floatSetting6;
    (floatSetting6 = floatSetting5.appendFloat(5.0F)).z = 5.0F;
    floatSetting6.width = 15.0F;
    this.densityFallDistance = floatSetting6.appendByte((byte) 1).build(this.density, true);
    FloatSetting chance2;
    (chance2 = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(100.0F)).z = 0.0F;
    chance2.width = 100.0F;
    chance2.active = true;
    this.chance = chance2;
    this.instant = this.getBooleanSetting(StringTable.STR_INSTANT);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_TICKSDELAY)
                    .withProtectedString(StringTable.STR_TICKS_DELAY))
            .size =
        0;
    intSetting.length = 5;
    this.ticksDelay = intSetting.appendInt(0).build(this.instant, false);
  }

  public MaceSwap(MaceSwap maceSwap2) {
    super(maceSwap2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_WINDBURST);

    booleanSetting3.protectedString2 = StringTable.STR_WIND_BURST2;
    this.windBurst = booleanSetting3.appendBoolean(false);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_WINDBURSTFALLDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_WIND_BURST_FALL_DISTANCE;
    FloatSetting floatSetting3;
    (floatSetting3 = floatSetting2.appendFloat(2.0F)).z = 2.0F;
    floatSetting3.width = 6.0F;
    this.windBurstFallDistance = floatSetting3.appendByte((byte) 1).build(this.windBurst, true);
    this.density = this.getBooleanSetting(StringTable.STR_DENSITY).appendBoolean(false);
    FloatSetting floatSetting5 = this.getFloatSetting(StringTable.STR_DENSITYFALLDISTANCE);

    floatSetting5.protectedString2 = StringTable.STR_DENSITY_FALL_DISTANCE;
    FloatSetting floatSetting6;
    (floatSetting6 = floatSetting5.appendFloat(5.0F)).z = 5.0F;
    floatSetting6.width = 15.0F;
    this.densityFallDistance = floatSetting6.appendByte((byte) 1).build(this.density, true);
    FloatSetting chance2;
    (chance2 = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(100.0F)).z = 0.0F;
    chance2.width = 100.0F;
    chance2.active = true;
    this.chance = chance2;
    this.instant = this.getBooleanSetting(StringTable.STR_INSTANT);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_TICKSDELAY)
                    .withProtectedString(StringTable.STR_TICKS_DELAY))
            .size =
        0;
    intSetting.length = 5;
    this.ticksDelay = intSetting.appendInt(0).build(this.instant, false);
  }
}
