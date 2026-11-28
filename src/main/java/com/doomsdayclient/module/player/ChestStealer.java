package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.cheststealer.ChestStealerMode1_13;
import com.doomsdayclient.module.player.cheststealer.ChestStealerMode1_14;
import com.doomsdayclient.module.player.cheststealer.ChestStealerMode1_17;
import com.doomsdayclient.module.player.cheststealer.ChestStealerMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class ChestStealer extends ClientModule {
  public final RangeIntSetting chestStealer;
  public final IntSetting openDelay;
  public final BooleanSetting autoClose;
  public final IntSetting closeDelay;
  public final BooleanSetting importantFirst;
  public final ModeSetting algorithm;

  public ChestStealer(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_CHESTSTEALER, (byte) 1);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 40;
    rangeIntSetting.offset = 300;
    this.chestStealer = rangeIntSetting.append(90, 110);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_OPENDELAY)).size = 0;
    intSetting.length = 500;
    this.openDelay = intSetting.appendInt(100).withProtectedString(StringTable.STR_OPEN_DELAY);
    BooleanSetting autoClose2 =
        this.getBooleanSetting(StringTable.STR_AUTOCLOSE).appendBoolean(false);

    autoClose2.protectedString2 = StringTable.STR_AUTO_CLOSE;
    this.autoClose = autoClose2;
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_CLOSEDELAY)).size = 0;
    intSetting2.length = 500;
    this.closeDelay =
        intSetting2
            .appendInt(100)
            .append2(this.autoClose, true)
            .withProtectedString(StringTable.STR_CLOSE_DELAY);
    BooleanSetting importantFirst2 =
        this.getBooleanSetting(StringTable.STR_IMPORTANTFIRST).appendBoolean(true);

    importantFirst2.protectedString2 = StringTable.protectedString20;
    this.importantFirst = importantFirst2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_ALGORITHM);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_CLOSEST,
          StringTable.STR_CIRCLE,
          StringTable.STR_RANDOM,
          StringTable.STR_CLOSEST_RANDOM
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.appendInt(0)).visible = true;
    modeSetting3.initialized = true;
    this.algorithm = modeSetting3.appendByte((byte) 1);
  }

  public ChestStealer(ChestStealer chestStealer2) {
    super(chestStealer2);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 40;
    rangeIntSetting.offset = 300;
    this.chestStealer = rangeIntSetting.append(90, 110);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_OPENDELAY)).size = 0;
    intSetting.length = 500;
    this.openDelay = intSetting.appendInt(100).withProtectedString(StringTable.STR_OPEN_DELAY);
    BooleanSetting autoClose2 =
        this.getBooleanSetting(StringTable.STR_AUTOCLOSE).appendBoolean(false);

    autoClose2.protectedString2 = StringTable.STR_AUTO_CLOSE;
    this.autoClose = autoClose2;
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_CLOSEDELAY)).size = 0;
    intSetting2.length = 500;
    this.closeDelay =
        intSetting2
            .appendInt(100)
            .append2(this.autoClose, true)
            .withProtectedString(StringTable.STR_CLOSE_DELAY);
    BooleanSetting importantFirst2 =
        this.getBooleanSetting(StringTable.STR_IMPORTANTFIRST).appendBoolean(true);

    importantFirst2.protectedString2 = StringTable.protectedString20;
    this.importantFirst = importantFirst2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_ALGORITHM);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_CLOSEST,
          StringTable.STR_CIRCLE,
          StringTable.STR_RANDOM,
          StringTable.STR_CLOSEST_RANDOM
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.appendInt(0)).visible = true;
    modeSetting3.initialized = true;
    this.algorithm = modeSetting3.appendByte((byte) 1);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static ChestStealer getChestStealer(ModuleManager moduleManager2) {
    return new ChestStealer(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    ChestStealer moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ChestStealer) createObject(ChestStealerMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ChestStealer) createObject(ChestStealerMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ChestStealer) createObject(ChestStealerMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ChestStealer) createObject(ChestStealerMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ChestStealer.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public double createDouble(int intValue, int intValue2) {
    int sum = intValue % 9 + 1;
    intValue = intValue / 9 + 1;
    int sum2 = intValue2 % 9 + 1;
    intValue2 = intValue2 / 9 + 1;
    sum -= sum2;
    intValue -= intValue2;
    return MathHelper.getDouble7(sum * sum + intValue * intValue);
  }
}
