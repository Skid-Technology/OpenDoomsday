package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.hitselect.HitSelectMode1_13;
import com.doomsdayclient.module.combat.hitselect.HitSelectMode1_14;
import com.doomsdayclient.module.combat.hitselect.HitSelectMode1_17;
import com.doomsdayclient.module.combat.hitselect.HitSelectMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class HitSelect extends ClientModule {
  public BooleanSetting hitSelect;
  public FloatSetting range2;
  public ModeSetting modeSetting;
  public IntSetting intSetting;
  public RangeIntSetting rangeIntSetting;

  private RangeIntSetting getRangeIntSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9)) {
      RangeIntSetting rangeIntSetting2;
      (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 0;
      rangeIntSetting2.offset = 1000;
      return rangeIntSetting2
          .append(500, 500)
          .appendProtectedString(StringTable.STR_MINIMUM_DELAY_BETWEEN_YOUR_HITS);
    } else {
      RangeIntSetting rangeIntSetting3;
      (rangeIntSetting3 = this.getRangeIntSetting(StringTable.STR_DELAY18)).capacity = 0;
      rangeIntSetting3.offset = 500;
      return rangeIntSetting3
          .append(400, 400)
          .appendProtectedString(StringTable.STR_MINIMUM_DELAY_BETWEEN_YOUR_HITS)
          .withProtectedString(StringTable.STR_DELAY);
    }
  }

  private ModeSetting getModeSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9)) {
      return null;
    } else {
      ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_PREFERENCE);
      ProtectedString[] protectedStrings2 =
          new ProtectedString[] {StringTable.STR_KNOCKBACK, StringTable.protectedString13};

      modeSetting3.protectedStrings = protectedStrings2;
      modeSetting3.visible = true;
      modeSetting3.initialized = true;
      return modeSetting3.append(this.hitSelect, true).appendByte((byte) 1);
    }
  }

  private IntSetting getIntSetting() {
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_HITTRADEDELAY).appendInt(0)).size = 0;
    intSetting2.length = 9;
    intSetting2 =
        intSetting2
            .withProtectedString(StringTable.STR_HIT_TRADE_DELAY)
            .appendByte((byte) 1)
            .append2(this.hitSelect, true)
            .appendProtectedString(StringTable.STR_DELAY_IN_TICKS_AFTER_OPPONENT_S_HI);
    if (this.modeSetting != null) {
      intSetting2 = intSetting2.append2(this.modeSetting, 0);
    }

    return intSetting2;
  }

  public ModeSetting readModeSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9)) {
      ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_MODE2);
      ProtectedString[] protectedStrings2 =
          new ProtectedString[] {StringTable.STR_DELAY, StringTable.STR_ON_GROUND};

      modeSetting3.protectedStrings = protectedStrings2;
      modeSetting3.visible = true;
      modeSetting3.initialized = true;
      return modeSetting3;
    } else {
      return null;
    }
  }

  public static HitSelect getHitSelect(ModuleManager moduleManager2) {
    return new HitSelect(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    HitSelect moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (HitSelect) createObject(HitSelectMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (HitSelect) createObject(HitSelectMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (HitSelect) createObject(HitSelectMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (HitSelect) createObject(HitSelectMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(HitSelect.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean isActive() {
    HitSelect hitSelect2;
    return (((hitSelect2 = this.append()) != null) && (hitSelect2.isActive()));
  }

  private HitSelect(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_HITSELECT, (byte) 3);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_HITTRADE);

    booleanSetting3.protectedString2 = StringTable.STR_HIT_TRADE;
    this.hitSelect =
        booleanSetting3
            .appendBoolean(true)
            .appendProtectedString(StringTable.STR_WAIT_UNTIL_THE_OPPONENT_STARTS_ATT);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_RANGE)).z = 4.5F;
    floatSetting.width = 7.0F;
    this.range2 =
        floatSetting
            .appendFloat(5.5F)
            .withFloat(4.5F)
            .appendProtectedString(StringTable.STR_IF_THE_OPPONENT_IS_FURTHER_AWAY_TH)
            .append2(this.hitSelect, true);
    this.modeSetting = this.getModeSetting();
    this.intSetting = this.getIntSetting();
    this.rangeIntSetting = this.getRangeIntSetting();
  }

  public HitSelect(HitSelect hitSelect2) {
    super(hitSelect2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_HITTRADE);

    booleanSetting3.protectedString2 = StringTable.STR_HIT_TRADE;
    this.hitSelect =
        booleanSetting3
            .appendBoolean(true)
            .appendProtectedString(StringTable.STR_WAIT_UNTIL_THE_OPPONENT_STARTS_ATT);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_RANGE)).z = 4.5F;
    floatSetting.width = 7.0F;
    this.range2 =
        floatSetting
            .appendFloat(5.5F)
            .withFloat(4.5F)
            .appendProtectedString(StringTable.STR_IF_THE_OPPONENT_IS_FURTHER_AWAY_TH)
            .append2(this.hitSelect, true);
    this.modeSetting = this.getModeSetting();
    this.intSetting = this.getIntSetting();
    this.rangeIntSetting = this.getRangeIntSetting();
  }

  public boolean isActive3() {
    HitSelect hitSelect2;
    return (((hitSelect2 = this.append()) != null) && (hitSelect2.isActive3()));
  }

  public HitSelect append() {
    return (HitSelect) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
