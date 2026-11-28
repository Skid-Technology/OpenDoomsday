package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.jumpreset.JumpResetMode1_13;
import com.doomsdayclient.module.combat.jumpreset.JumpResetMode1_14;
import com.doomsdayclient.module.combat.jumpreset.JumpResetMode1_15;
import com.doomsdayclient.module.combat.jumpreset.JumpResetMode1_17;
import com.doomsdayclient.module.combat.jumpreset.JumpResetMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class JumpReset extends ClientModule {
  public final ModeSetting jumpReset;
  public final FloatSetting chance;
  public final IntSetting counter;
  public final BooleanSetting explosions;
  public final BooleanSetting onlySprint;
  public final BooleanSetting simulatePress;
  public final BooleanSetting onlyPlayersNearby;
  public final BooleanSetting withJumpBoost;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static JumpReset getJumpReset(ModuleManager moduleManager2) {
    return new JumpReset(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    JumpReset moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (JumpReset) createObject(JumpResetMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (JumpReset) createObject(JumpResetMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (JumpReset) createObject(JumpResetMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (JumpReset) createObject(JumpResetMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (JumpReset) createObject(JumpResetMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(JumpReset.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private JumpReset(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_JUMPRESET, (byte) 3);
    ModeSetting jumpReset2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_RANDOM, StringTable.STR_COUNTER2};

    jumpReset2.protectedStrings = protectedStrings2;
    jumpReset2.visible = true;
    this.jumpReset = jumpReset2;
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(100.0F)).z = 0.0F;
    floatSetting.width = 100.0F;
    floatSetting.active = true;
    this.chance = floatSetting.build(this.jumpReset, 0);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_COUNTER2).appendInt(4)).size = 1;
    intSetting.length = 12;
    this.counter = intSetting.build(this.jumpReset, 1);
    this.explosions = this.getBooleanSetting(StringTable.STR_EXPLOSIONS).appendBoolean(false);
    BooleanSetting onlySprint2 =
        this.getBooleanSetting(StringTable.STR_ONLYSPRINT).appendBoolean(false);

    onlySprint2.protectedString2 = StringTable.STR_ONLY_SPRINTING;
    this.onlySprint = onlySprint2;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_SIMULATEPRESS);

    booleanSetting4.protectedString2 = StringTable.STR_SIMULATE_CLICKS;
    this.simulatePress =
        booleanSetting4
            .appendBoolean(true)
            .appendProtectedString(StringTable.STR_SHOW_CLICKS_IN_KEYSTROKE_MODS);
    BooleanSetting booleanSetting6 =
        this.getBooleanSetting(StringTable.STR_ONLYPLAYERSNEARBY).appendBoolean(false);

    booleanSetting6.protectedString2 = StringTable.STR_ONLY_WHEN_PLAYERS_NEARBY;
    this.onlyPlayersNearby = booleanSetting6.appendByte((byte) 1);
    BooleanSetting withJumpBoost2 =
        this.getBooleanSetting(StringTable.STR_WITHJUMPBOOST).appendBoolean(false);

    withJumpBoost2.protectedString2 = StringTable.STR_WITH_JUMP_BOOST_POTION;
    this.withJumpBoost = withJumpBoost2;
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

  public JumpReset(JumpReset jumpReset2) {
    super(jumpReset2);
    ModeSetting jumpReset3 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_RANDOM, StringTable.STR_COUNTER2};

    jumpReset3.protectedStrings = protectedStrings2;
    jumpReset3.visible = true;
    this.jumpReset = jumpReset3;
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(100.0F)).z = 0.0F;
    floatSetting.width = 100.0F;
    floatSetting.active = true;
    this.chance = floatSetting.build(this.jumpReset, 0);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_COUNTER2).appendInt(4)).size = 1;
    intSetting.length = 12;
    this.counter = intSetting.build(this.jumpReset, 1);
    this.explosions = this.getBooleanSetting(StringTable.STR_EXPLOSIONS).appendBoolean(false);
    BooleanSetting onlySprint2 =
        this.getBooleanSetting(StringTable.STR_ONLYSPRINT).appendBoolean(false);

    onlySprint2.protectedString2 = StringTable.STR_ONLY_SPRINTING;
    this.onlySprint = onlySprint2;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_SIMULATEPRESS);

    booleanSetting4.protectedString2 = StringTable.STR_SIMULATE_CLICKS;
    this.simulatePress =
        booleanSetting4
            .appendBoolean(true)
            .appendProtectedString(StringTable.STR_SHOW_CLICKS_IN_KEYSTROKE_MODS);
    BooleanSetting booleanSetting6 =
        this.getBooleanSetting(StringTable.STR_ONLYPLAYERSNEARBY).appendBoolean(false);

    booleanSetting6.protectedString2 = StringTable.STR_ONLY_WHEN_PLAYERS_NEARBY;
    this.onlyPlayersNearby = booleanSetting6.appendByte((byte) 1);
    BooleanSetting withJumpBoost2 =
        this.getBooleanSetting(StringTable.STR_WITHJUMPBOOST).appendBoolean(false);

    withJumpBoost2.protectedString2 = StringTable.STR_WITH_JUMP_BOOST_POTION;
    this.withJumpBoost = withJumpBoost2;
  }
}
