package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.wtap.WTapMode1_13;
import com.doomsdayclient.module.combat.wtap.WTapMode1_14;
import com.doomsdayclient.module.combat.wtap.WTapMode1_17;
import com.doomsdayclient.module.combat.wtap.WTapMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class WTap extends ClientModule {
  public static final int COUNT = 0;
  public static final int SIZE = 1;
  public static final int LENGTH = 2;
  public final FloatSetting wTap;
  public final DoubleSetting distance2;
  public final IntSetting startDelay;
  public final IntSetting tapDelay;
  public final BooleanSetting onlySword;
  public final BooleanSetting onlyOnGround;
  public final RangeIntSetting tapEvery;
  public final BooleanSetting simulatePress;
  public final ModeSetting event;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static WTap getWTap(ModuleManager moduleManager2) {
    return new WTap(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    WTap moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (WTap) createObject(WTapMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (WTap) createObject(WTapMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (WTap) createObject(WTapMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (WTap) createObject(WTapMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(WTap.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private WTap(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_WTAP, (byte) 3);
    FloatSetting wTap2;
    (wTap2 = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(100.0F)).z = 0.0F;
    wTap2.width = 100.0F;
    wTap2.active = true;
    this.wTap = wTap2;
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
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_SIMULATEPRESS);

    booleanSetting4.protectedString2 = StringTable.STR_SIMULATE_CLICKS;
    this.simulatePress =
        booleanSetting4
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_SHOW_CLICKS_IN_KEYSTROKE_MODS);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_EVENT);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_ATTACK, StringTable.STR_DAMAGE};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.appendInt(0)).visible = true;
    modeSetting3.initialized = true;
    this.event = modeSetting3.appendByte((byte) 1);
  }

  public WTap(WTap wTap2) {
    super(wTap2);
    FloatSetting wTap3;
    (wTap3 = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(100.0F)).z = 0.0F;
    wTap3.width = 100.0F;
    wTap3.active = true;
    this.wTap = wTap3;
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
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_SIMULATEPRESS);

    booleanSetting4.protectedString2 = StringTable.STR_SIMULATE_CLICKS;
    this.simulatePress =
        booleanSetting4
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_SHOW_CLICKS_IN_KEYSTROKE_MODS);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_EVENT);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_ATTACK, StringTable.STR_DAMAGE};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.appendInt(0)).visible = true;
    modeSetting3.initialized = true;
    this.event = modeSetting3.appendByte((byte) 1);
  }
}
