package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.antikb.AntiKBMode1_13;
import com.doomsdayclient.module.combat.antikb.AntiKBMode1_14;
import com.doomsdayclient.module.combat.antikb.AntiKBMode1_17;
import com.doomsdayclient.module.combat.antikb.AntiKBMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class AntiKB extends ClientModule {
  public final ModeSetting antiKB;
  public final PrecisionFloatSetting horizontal;
  public final IntSetting tickDelay;
  public final BooleanSetting fovCheck;
  public final BooleanSetting onlyWhenClicking;
  public final BooleanSetting reduceKnockbackByAttack;
  public MultiSelectSetting lag;
  public final BooleanSetting lag2;
  public final IntSetting lagDelay;
  public final BooleanSetting lagFall;
  public final BooleanSetting lagFallWithPlayers;
  public final IntSetting lagFallDelay;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static AntiKB getAntiKB(ModuleManager moduleManager2) {
    return new AntiKB(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AntiKB moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AntiKB) createObject(AntiKBMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AntiKB) createObject(AntiKBMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AntiKB) createObject(AntiKBMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AntiKB) createObject(AntiKBMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AntiKB.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public static double findDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    return MathHelper.lookupDouble(
        MathHelper.getDouble10(
            (doubleValue * doubleValue3 + doubleValue2 * doubleValue4)
                / (MathHelper.getDouble7(doubleValue * doubleValue + doubleValue2 * doubleValue2)
                    * MathHelper.getDouble7(
                        doubleValue3 * doubleValue3 + doubleValue4 * doubleValue4))));
  }

  private AntiKB(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_ANTIKB, (byte) 3);
    ModeSetting antiKB2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_CUSTOM, StringTable.STR_MATRIX_7_10_1};

    antiKB2.protectedStrings = protectedStrings2;
    antiKB2.visible = true;
    antiKB2.initialized = true;
    this.antiKB = antiKB2;
    PrecisionFloatSetting precisionFloatSetting;
    (precisionFloatSetting =
                this.getPrecisionFloatSett(StringTable.STR_HORIZONTAL).append(60.0F, 60.0F))
            .height =
        0.0F;
    precisionFloatSetting.yaw = 100.0F;
    this.horizontal = precisionFloatSetting.build().build(this.antiKB, 0);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_TICKDELAY)
                    .withProtectedString(StringTable.STR_TICK_DELAY))
            .size =
        0;
    intSetting.length = 8;
    this.tickDelay = intSetting.appendInt(1).build(this.antiKB, 0);
    BooleanSetting fovCheck2 = this.getBooleanSetting(StringTable.STR_FOVCHECK);

    fovCheck2.protectedString2 = StringTable.STR_FOV_CHECK;
    this.fovCheck = fovCheck2;
    BooleanSetting onlyWhenClicking2 = this.getBooleanSetting(StringTable.STR_ONLYWHENCLICKING);

    onlyWhenClicking2.protectedString2 = StringTable.STR_ONLY_WHEN_CLICKING;
    this.onlyWhenClicking = onlyWhenClicking2;
    BooleanSetting booleanSetting5 =
        this.getBooleanSetting(StringTable.STR_REDUCEKNOCKBACKBYATTACK);

    booleanSetting5.protectedString2 = StringTable.STR_REDUCE_KNOCKBACK_BY_ATTACK;
    this.reduceKnockbackByAttack =
        booleanSetting5
            .appendByte((byte) 1)
            .appendProtectedString(StringTable.protectedString40)
            .build(this.antiKB, 0);
    this.lag =
        this.getMultiSelectSetting(StringTable.STR_LAG)
            .appendProtectedString2(StringTable.STR_LAG2)
            .appendByte((byte) 1)
            .build(this.antiKB, 0);
    this.lag2 =
        this.getBooleanSetting(StringTable.STR_LAG2).appendByte((byte) 1).build(this.antiKB, 0);
    IntSetting intSetting2;
    (intSetting2 =
                this.getIntSetting(StringTable.STR_LAGDELAY)
                    .withProtectedString(StringTable.STR_LAG_DELAY)
                    .appendInt(300))
            .size =
        50;
    intSetting2.length = 500;
    this.lagDelay = intSetting2.append2(this.lag2, true).appendByte((byte) 1).build(this.antiKB, 0);
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_LAGFALL);

    booleanSetting7.protectedString2 = StringTable.STR_LAG_FALL;
    this.lagFall = booleanSetting7.appendByte((byte) 1).build(this.antiKB, 0);
    BooleanSetting booleanSetting9 = this.getBooleanSetting(StringTable.STR_LAGFALLWITHPLAYERS);

    booleanSetting9.protectedString2 = StringTable.STR_ONLY_LAG_FALL_IF_PLAYERS_ARE_NEARB;
    this.lagFallWithPlayers =
        booleanSetting9
            .appendByte((byte) 1)
            .append2(this.lagFall, true)
            .appendByte((byte) 1)
            .build(this.antiKB, 0);
    IntSetting intSetting3;
    (intSetting3 =
                this.getIntSetting(StringTable.STR_LAGFALLDELAY)
                    .withProtectedString(StringTable.STR_MAX_LAG_FALL_DELAY)
                    .appendInt(300))
            .size =
        50;
    intSetting3.length = 500;
    this.lagFallDelay =
        intSetting3.append2(this.lagFall, true).appendByte((byte) 1).build(this.antiKB, 0);
  }

  public AntiKB(AntiKB antiKB2) {
    super(antiKB2);
    ModeSetting antiKB3 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_CUSTOM, StringTable.STR_MATRIX_7_10_1};

    antiKB3.protectedStrings = protectedStrings2;
    antiKB3.visible = true;
    antiKB3.initialized = true;
    this.antiKB = antiKB3;
    PrecisionFloatSetting precisionFloatSetting;
    (precisionFloatSetting =
                this.getPrecisionFloatSett(StringTable.STR_HORIZONTAL).append(60.0F, 60.0F))
            .height =
        0.0F;
    precisionFloatSetting.yaw = 100.0F;
    this.horizontal = precisionFloatSetting.build().build(this.antiKB, 0);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_TICKDELAY)
                    .withProtectedString(StringTable.STR_TICK_DELAY))
            .size =
        0;
    intSetting.length = 8;
    this.tickDelay = intSetting.appendInt(1).build(this.antiKB, 0);
    BooleanSetting fovCheck2 = this.getBooleanSetting(StringTable.STR_FOVCHECK);

    fovCheck2.protectedString2 = StringTable.STR_FOV_CHECK;
    this.fovCheck = fovCheck2;
    BooleanSetting onlyWhenClicking2 = this.getBooleanSetting(StringTable.STR_ONLYWHENCLICKING);

    onlyWhenClicking2.protectedString2 = StringTable.STR_ONLY_WHEN_CLICKING;
    this.onlyWhenClicking = onlyWhenClicking2;
    BooleanSetting booleanSetting5 =
        this.getBooleanSetting(StringTable.STR_REDUCEKNOCKBACKBYATTACK);

    booleanSetting5.protectedString2 = StringTable.STR_REDUCE_KNOCKBACK_BY_ATTACK;
    this.reduceKnockbackByAttack =
        booleanSetting5
            .appendByte((byte) 1)
            .appendProtectedString(StringTable.protectedString40)
            .build(this.antiKB, 0);
    this.lag =
        this.getMultiSelectSetting(StringTable.STR_LAG)
            .appendProtectedString2(StringTable.STR_LAG2)
            .appendByte((byte) 1)
            .build(this.antiKB, 0);
    this.lag2 =
        this.getBooleanSetting(StringTable.STR_LAG2).appendByte((byte) 1).build(this.antiKB, 0);
    IntSetting intSetting2;
    (intSetting2 =
                this.getIntSetting(StringTable.STR_LAGDELAY)
                    .withProtectedString(StringTable.STR_LAG_DELAY)
                    .appendInt(300))
            .size =
        50;
    intSetting2.length = 500;
    this.lagDelay = intSetting2.append2(this.lag2, true).appendByte((byte) 1).build(this.antiKB, 0);
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_LAGFALL);

    booleanSetting7.protectedString2 = StringTable.STR_LAG_FALL;
    this.lagFall = booleanSetting7.appendByte((byte) 1).build(this.antiKB, 0);
    BooleanSetting booleanSetting9 = this.getBooleanSetting(StringTable.STR_LAGFALLWITHPLAYERS);

    booleanSetting9.protectedString2 = StringTable.STR_ONLY_LAG_FALL_IF_PLAYERS_ARE_NEARB;
    this.lagFallWithPlayers =
        booleanSetting9
            .appendByte((byte) 1)
            .append2(this.lagFall, true)
            .appendByte((byte) 1)
            .build(this.antiKB, 0);
    IntSetting intSetting3;
    (intSetting3 =
                this.getIntSetting(StringTable.STR_LAGFALLDELAY)
                    .withProtectedString(StringTable.STR_MAX_LAG_FALL_DELAY)
                    .appendInt(300))
            .size =
        50;
    intSetting3.length = 500;
    this.lagFallDelay =
        intSetting3.append2(this.lagFall, true).appendByte((byte) 1).build(this.antiKB, 0);
  }
}
