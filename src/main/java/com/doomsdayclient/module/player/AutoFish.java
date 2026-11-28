package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.autofish.AutoFishMode1_13;
import com.doomsdayclient.module.player.autofish.AutoFishMode1_16;
import com.doomsdayclient.module.player.autofish.AutoFishMode1_17;
import com.doomsdayclient.module.player.autofish.AutoFishMode1_8_9;
import com.doomsdayclient.module.player.autofish.AutoFishMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.StringTable;

public class AutoFish extends ClientModule {
  public static final byte KIND = 0;
  public static final byte TAG = 1;
  public static final byte OPCODE = 2;
  public final RangeIntSetting autoFish;
  public final RangeIntSetting throwDelay;
  public final BooleanSetting antiBreak;
  public final BooleanSetting splashLocationCheck;
  public final BooleanSetting inGui;
  public final IntSetting intSetting;
  public final BooleanSetting booleanSetting2;

  public AutoFish(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTOFISH, (byte) 1);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_CATCHDELAY).append(4, 7)).capacity =
        0;
    rangeIntSetting.offset = 40;
    this.autoFish = rangeIntSetting.withProtectedString(StringTable.STR_CATCH_DELAY);
    RangeIntSetting rangeIntSetting2;
    (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_THROWDELAY).append(18, 22))
            .capacity =
        0;
    rangeIntSetting2.offset = 60;
    this.throwDelay = rangeIntSetting2.withProtectedString(StringTable.protectedString36);
    BooleanSetting antiBreak2 =
        this.getBooleanSetting(StringTable.STR_ANTIBREAK).appendBoolean(true);

    antiBreak2.protectedString2 = StringTable.STR_ANTI_BREAK;
    this.antiBreak = antiBreak2;
    BooleanSetting splashLocationCheck2 =
        this.getBooleanSetting(StringTable.STR_SPLASHLOCATIONCHECK).appendBoolean(true);

    splashLocationCheck2.protectedString2 = StringTable.STR_SPLASH_LOCATION_CHECK;
    this.splashLocationCheck = splashLocationCheck2;
    BooleanSetting booleanSetting4 =
        this.getBooleanSetting(StringTable.STR_INGUI).appendBoolean(true);

    booleanSetting4.protectedString2 = StringTable.STR_IN_GUI;
    this.inGui =
        booleanSetting4.appendProtectedString(StringTable.STR_AUTO_FISHING_WHEN_YOU_INVENTORY_OR);
    this.intSetting = this.getIntSetting();
    this.booleanSetting2 = this.readBooleanSetting();
  }

  public AutoFish(AutoFish autoFish2) {
    super(autoFish2);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_CATCHDELAY).append(4, 7)).capacity =
        0;
    rangeIntSetting.offset = 40;
    this.autoFish = rangeIntSetting.withProtectedString(StringTable.STR_CATCH_DELAY);
    RangeIntSetting rangeIntSetting2;
    (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_THROWDELAY).append(18, 22))
            .capacity =
        0;
    rangeIntSetting2.offset = 60;
    this.throwDelay = rangeIntSetting2.withProtectedString(StringTable.protectedString36);
    BooleanSetting antiBreak2 =
        this.getBooleanSetting(StringTable.STR_ANTIBREAK).appendBoolean(true);

    antiBreak2.protectedString2 = StringTable.STR_ANTI_BREAK;
    this.antiBreak = antiBreak2;
    BooleanSetting splashLocationCheck2 =
        this.getBooleanSetting(StringTable.STR_SPLASHLOCATIONCHECK).appendBoolean(true);

    splashLocationCheck2.protectedString2 = StringTable.STR_SPLASH_LOCATION_CHECK;
    this.splashLocationCheck = splashLocationCheck2;
    BooleanSetting booleanSetting4 =
        this.getBooleanSetting(StringTable.STR_INGUI).appendBoolean(true);

    booleanSetting4.protectedString2 = StringTable.STR_IN_GUI;
    this.inGui =
        booleanSetting4.appendProtectedString(StringTable.STR_AUTO_FISHING_WHEN_YOU_INVENTORY_OR);
    this.intSetting = this.getIntSetting();
    this.booleanSetting2 = this.readBooleanSetting();
  }

  private IntSetting getIntSetting() {
    return null;
  }

  private BooleanSetting readBooleanSetting() {
    return null;
  }

  public static AutoFish getAutoFish(ModuleManager moduleManager2) {
    return new AutoFish(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoFish moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (AutoFish) createObject(AutoFishMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoFish) createObject(AutoFishMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoFish) createObject(AutoFishMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)) {
          ;
        }

        moduleFactory3 = (AutoFish) createObject(AutoFishMode1_16.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoFish) createObject(AutoFishMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoFish.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}
