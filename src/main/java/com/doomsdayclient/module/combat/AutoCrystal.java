package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.autocrystal.AutoCrystalMode1_13_1;
import com.doomsdayclient.module.combat.autocrystal.AutoCrystalMode1_14;
import com.doomsdayclient.module.combat.autocrystal.AutoCrystalMode1_17_1;
import com.doomsdayclient.module.combat.autocrystal.AutoCrystalMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.StringTable;

public class AutoCrystal extends ClientModule {
  public final RangeIntSetting autoCrystal;
  public final RangeIntSetting breakDelay;
  public final BooleanSetting whenPressRMB;
  public final DoubleSetting playersRange;
  public final BooleanSetting blockAttack;
  public final BooleanSetting whenJump;
  public final BooleanSetting inGui;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_9));
  }

  public static AutoCrystal getAutoCrystal(ModuleManager moduleManager2) {
    return new AutoCrystal(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoCrystal moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoCrystal) createObject(AutoCrystalMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoCrystal) createObject(AutoCrystalMode1_13_1.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoCrystal) createObject(AutoCrystalMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17_1, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoCrystal) createObject(AutoCrystalMode1_17_1.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoCrystal.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AutoCrystal(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTOCRYSTAL, (byte) 3);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_PLACEDELAY).append(2, 2)).capacity =
        0;
    rangeIntSetting.offset = 10;
    this.autoCrystal = rangeIntSetting.withProtectedString(StringTable.STR_PLACE_DELAY);
    RangeIntSetting rangeIntSetting2;
    (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_BREAKDELAY).append(2, 2)).capacity =
        0;
    rangeIntSetting2.offset = 10;
    this.breakDelay = rangeIntSetting2.withProtectedString(StringTable.STR_BREAK_DELAY);
    BooleanSetting whenPressRMB2 =
        this.getBooleanSetting(StringTable.STR_WHENPRESSRMB).appendBoolean(false);

    whenPressRMB2.protectedString2 = StringTable.STR_WHEN_PRESS_RMB;
    this.whenPressRMB = whenPressRMB2;
    DoubleSetting doubleSetting2 = this.getDoubleSetting(StringTable.protectedString31);

    doubleSetting2.protectedString2 = StringTable.STR_PLAYERS_RANGE;
    DoubleSetting doubleSetting3;
    (doubleSetting3 = doubleSetting2.appendDouble(3.0)).minX = 3.0;
    doubleSetting3.z = 11.0;
    DoubleSetting playersRange2 = doubleSetting3.withDouble(3.0);

    playersRange2.protectedString4 = StringTable.STR_OFF2;
    this.playersRange = playersRange2;
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_BLOCKATTACK).appendBoolean(true);

    booleanSetting3.protectedString2 = StringTable.STR_ATTACK_BLOCK;
    this.blockAttack = booleanSetting3.appendByte((byte) 1);
    BooleanSetting whenJump2 =
        this.getBooleanSetting(StringTable.STR_WHENJUMP).appendBoolean(false);

    whenJump2.protectedString2 = StringTable.STR_WHEN_JUMPING;
    this.whenJump = whenJump2;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_INGUI);

    booleanSetting4.protectedString2 = StringTable.STR_IN_GUI;
    this.inGui = booleanSetting4.appendBoolean(false).appendByte((byte) 1);
  }

  public AutoCrystal(AutoCrystal autoCrystal2) {
    super(autoCrystal2);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_PLACEDELAY).append(2, 2)).capacity =
        0;
    rangeIntSetting.offset = 10;
    this.autoCrystal = rangeIntSetting.withProtectedString(StringTable.STR_PLACE_DELAY);
    RangeIntSetting rangeIntSetting2;
    (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_BREAKDELAY).append(2, 2)).capacity =
        0;
    rangeIntSetting2.offset = 10;
    this.breakDelay = rangeIntSetting2.withProtectedString(StringTable.STR_BREAK_DELAY);
    BooleanSetting whenPressRMB2 =
        this.getBooleanSetting(StringTable.STR_WHENPRESSRMB).appendBoolean(false);

    whenPressRMB2.protectedString2 = StringTable.STR_WHEN_PRESS_RMB;
    this.whenPressRMB = whenPressRMB2;
    DoubleSetting doubleSetting2 = this.getDoubleSetting(StringTable.protectedString31);

    doubleSetting2.protectedString2 = StringTable.STR_PLAYERS_RANGE;
    DoubleSetting doubleSetting3;
    (doubleSetting3 = doubleSetting2.appendDouble(3.0)).minX = 3.0;
    doubleSetting3.z = 11.0;
    DoubleSetting playersRange2 = doubleSetting3.withDouble(3.0);

    playersRange2.protectedString4 = StringTable.STR_OFF2;
    this.playersRange = playersRange2;
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_BLOCKATTACK).appendBoolean(true);

    booleanSetting3.protectedString2 = StringTable.STR_ATTACK_BLOCK;
    this.blockAttack = booleanSetting3.appendByte((byte) 1);
    BooleanSetting whenJump2 =
        this.getBooleanSetting(StringTable.STR_WHENJUMP).appendBoolean(false);

    whenJump2.protectedString2 = StringTable.STR_WHEN_JUMPING;
    this.whenJump = whenJump2;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_INGUI);

    booleanSetting4.protectedString2 = StringTable.STR_IN_GUI;
    this.inGui = booleanSetting4.appendBoolean(false).appendByte((byte) 1);
  }
}
