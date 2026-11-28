package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.lagtap.LagTapMode1_14;
import com.doomsdayclient.module.combat.lagtap.LagTapMode1_17;
import com.doomsdayclient.module.combat.lagtap.LagTapMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class LagTap extends ClientModule {
  public static final int COUNT = 0;
  public static final int SIZE = 1;
  public static final int LENGTH = 2;
  public final FloatSetting lagTap;
  public final DoubleSetting distance2;
  public final IntSetting startDelay;
  public final IntSetting tapDelay;
  public final BooleanSetting onlySword;
  public final BooleanSetting onlyOnGround;
  public final RangeIntSetting tapEvery;
  public final ModeSetting event;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static LagTap getLagTap(ModuleManager moduleManager2) {
    return new LagTap(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    LagTap moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (LagTap) createObject(LagTapMode1_8.class, this);
      } else if (!minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
          moduleFactory3 = (LagTap) createObject(LagTapMode1_14.class, this);
        } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
          moduleFactory3 = (LagTap) createObject(LagTapMode1_17.class, this);
        }
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(LagTap.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private LagTap(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_LAGTAP, (byte) 3);
    FloatSetting lagTap2;
    (lagTap2 = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(100.0F)).z = 0.0F;
    lagTap2.width = 100.0F;
    lagTap2.active = true;
    this.lagTap = lagTap2;
    DoubleSetting distance22;
    (distance22 = this.getDoubleSetting(StringTable.STR_DISTANCE).appendDouble(3.5)).minX = 1.0;
    distance22.z = 6.0;
    this.distance2 = distance22;
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_STARTDELAY)
                    .withProtectedString(StringTable.STR_START_TAP_DELAY))
            .size =
        0;
    intSetting.length = 300;
    this.startDelay = intSetting.appendInt(40);
    IntSetting intSetting2;
    (intSetting2 =
                this.getIntSetting(StringTable.STR_TAPDELAY)
                    .withProtectedString(StringTable.STR_TAP_DELAY))
            .size =
        30;
    intSetting2.length = 300;
    this.tapDelay = intSetting2.appendInt(60);
    BooleanSetting onlySword2 =
        this.getBooleanSetting(StringTable.STR_ONLYSWORD).appendBoolean(false);

    onlySword2.protectedString2 = StringTable.STR_ONLY_SWORD;
    this.onlySword = onlySword2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_ONLYONGROUND);

    booleanSetting3.protectedString2 = StringTable.STR_ONLY_ON_GROUND;
    this.onlyOnGround = booleanSetting3.appendBoolean(false);
    RangeIntSetting tapEvery2;
    (tapEvery2 =
                this.getRangeIntSetting(StringTable.STR_TAPEVERY)
                    .withProtectedString(StringTable.STR_TAP_EVERY_HITS)
                    .append(1, 1))
            .capacity =
        1;
    tapEvery2.offset = 6;
    this.tapEvery = tapEvery2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_EVENT);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_ATTACK, StringTable.STR_DAMAGE};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.appendInt(0)).visible = true;
    modeSetting3.initialized = true;
    this.event = modeSetting3.appendByte((byte) 1);
  }

  public LagTap(LagTap lagTap2) {
    super(lagTap2);
    FloatSetting lagTap3;
    (lagTap3 = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(100.0F)).z = 0.0F;
    lagTap3.width = 100.0F;
    lagTap3.active = true;
    this.lagTap = lagTap3;
    DoubleSetting distance22;
    (distance22 = this.getDoubleSetting(StringTable.STR_DISTANCE).appendDouble(3.5)).minX = 1.0;
    distance22.z = 6.0;
    this.distance2 = distance22;
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_STARTDELAY)
                    .withProtectedString(StringTable.STR_START_TAP_DELAY))
            .size =
        0;
    intSetting.length = 300;
    this.startDelay = intSetting.appendInt(40);
    IntSetting intSetting2;
    (intSetting2 =
                this.getIntSetting(StringTable.STR_TAPDELAY)
                    .withProtectedString(StringTable.STR_TAP_DELAY))
            .size =
        30;
    intSetting2.length = 300;
    this.tapDelay = intSetting2.appendInt(60);
    BooleanSetting onlySword2 =
        this.getBooleanSetting(StringTable.STR_ONLYSWORD).appendBoolean(false);

    onlySword2.protectedString2 = StringTable.STR_ONLY_SWORD;
    this.onlySword = onlySword2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_ONLYONGROUND);

    booleanSetting3.protectedString2 = StringTable.STR_ONLY_ON_GROUND;
    this.onlyOnGround = booleanSetting3.appendBoolean(false);
    RangeIntSetting tapEvery2;
    (tapEvery2 =
                this.getRangeIntSetting(StringTable.STR_TAPEVERY)
                    .withProtectedString(StringTable.STR_TAP_EVERY_HITS)
                    .append(1, 1))
            .capacity =
        1;
    tapEvery2.offset = 6;
    this.tapEvery = tapEvery2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_EVENT);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_ATTACK, StringTable.STR_DAMAGE};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.appendInt(0)).visible = true;
    modeSetting3.initialized = true;
    this.event = modeSetting3.appendByte((byte) 1);
  }

  public boolean matchesObject5(Object value) {
    LagTap lagTap2;
    return (((lagTap2 = (LagTap) this.append()) != null) && (lagTap2.matchesObject5(value)));
  }
}
