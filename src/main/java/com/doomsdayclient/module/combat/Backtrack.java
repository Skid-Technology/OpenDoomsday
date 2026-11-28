package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_13;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_14;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_15;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_16_2;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_17;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_18;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_19;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_21_2;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_21_4;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_21_5;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_8_9;
import com.doomsdayclient.module.combat.backtrack.BacktrackMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Backtrack extends ClientModule {
  public static int index = -99887766;
  public RangeIntSetting backtrack;
  public PrecisionFloatSetting range2;
  public ModeSetting targetMode;
  public BooleanSetting whenEnemyMovesAway;
  public BooleanSetting disactivateWhenKnockback;
  public ModeSetting renderMode;
  public ModeSetting lag;
  public IntSetting stopOnTargetHurtTime;
  public IntSetting stopOnSelfHurtTime;
  public IntSetting maxLagTime;
  public IntSetting cooldown;
  public BooleanSetting pingTrick;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && !MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_16, MinecraftVersion.V1_16_1));
  }

  public static Backtrack getBacktrack(ModuleManager moduleManager2) {
    return new Backtrack(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Backtrack moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_15_2)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16_2, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_16_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, MinecraftVersion.V1_18_2)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_18.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, MinecraftVersion.V1_21_1)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_19.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_21_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_21_4.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Backtrack) createObject(BacktrackMode1_21_5.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Backtrack.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private Backtrack(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_BACKTRACK, (byte) 3);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_LATENCY)).capacity = 0;
    rangeIntSetting.offset = 600;
    this.backtrack = rangeIntSetting.append(100, 100);
    PrecisionFloatSetting precisionFloatSett;
    (precisionFloatSett = this.getPrecisionFloatSett(StringTable.STR_RANGE)).height = 0.0F;
    precisionFloatSett.yaw = 10.0F;
    this.range2 = precisionFloatSett.append(0.0F, 6.0F).appendFloat(0.75F);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_TARGETMODE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_AUTO, StringTable.STR_LAST_ATTACKED};

    modeSetting2.protectedStrings = protectedStrings2;
    modeSetting2.visible = true;
    modeSetting2.initialized = true;
    ModeSetting targetMode2 = modeSetting2.appendInt(1);

    targetMode2.protectedString2 = StringTable.STR_TARGET_MODE;
    this.targetMode = targetMode2;
    BooleanSetting whenEnemyMovesAway2 =
        this.getBooleanSetting(StringTable.STR_WHENENEMYMOVESAWAY)
            .appendByte((byte) 1)
            .appendBoolean(true);

    whenEnemyMovesAway2.protectedString2 = StringTable.STR_ONLY_WHEN_OPPONENT_MOVES_AWAY;
    this.whenEnemyMovesAway = whenEnemyMovesAway2;
    BooleanSetting disactivateWhenKnockback2 =
        this.getBooleanSetting(StringTable.STR_DISACTIVATEWHENKNOCKBACK)
            .appendByte((byte) 1)
            .appendBoolean(true);

    disactivateWhenKnockback2.protectedString2 = StringTable.STR_DISACTIVATE_WHEN_KNOCKBACK;
    this.disactivateWhenKnockback = disactivateWhenKnockback2;
    ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_RENDERMODE2);
    protectedStrings2 =
        new ProtectedString[] {StringTable.STR_BOX, StringTable.STR_PLAYER, StringTable.STR_NONE2};

    modeSetting3.protectedStrings = protectedStrings2;
    modeSetting3.visible = true;
    modeSetting3.initialized = true;
    ModeSetting renderMode2 = modeSetting3.appendInt(1).appendByte((byte) 1);

    renderMode2.protectedString2 = StringTable.STR_RENDER_REAL_TARGET;
    this.renderMode = renderMode2;
    ModeSetting modeSetting4 = this.getModeSetting(StringTable.STR_LAG2);
    protectedStrings2 = new ProtectedString[] {StringTable.STR_ALL, StringTable.STR_ONLY_TARGET};

    modeSetting4.protectedStrings = protectedStrings2;
    modeSetting4.visible = true;
    modeSetting4.initialized = true;
    this.lag = modeSetting4.appendInt(1).appendByte((byte) 1);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_STOPONTARGETHURTTIME).appendInt(10)).size = 0;
    intSetting.length = 10;
    this.stopOnTargetHurtTime =
        intSetting.withInt(0).withProtectedString(StringTable.STR_STOP_ON_TARGET_HURT_TIME);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_STOPONSELFHURTTIME).appendInt(10)).size = 0;
    intSetting2.length = 10;
    this.stopOnSelfHurtTime =
        intSetting2.withInt(0).withProtectedString(StringTable.STR_STOP_ON_SELF_HURT_TIME);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_MAXLAGTIME)).size = 0;
    intSetting3.length = 2000;
    this.maxLagTime =
        intSetting3.appendInt(0).withInt(0).withProtectedString(StringTable.STR_MAX_LAG_TIME);
    IntSetting intSetting4;
    (intSetting4 = this.getIntSetting(StringTable.STR_COOLDOWN)).size = 0;
    intSetting4.length = 2000;
    this.cooldown = intSetting4.appendInt(0).withInt(0);
    BooleanSetting pingTrick2 =
        this.getBooleanSetting(StringTable.STR_PINGTRICK)
            .appendByte((byte) 1)
            .build(this.renderMode, 1)
            .appendBoolean(false);

    pingTrick2.protectedString2 = StringTable.STR_PING_TRICK;
    this.pingTrick = pingTrick2;
  }

  public Backtrack(Backtrack backtrack2) {
    super(backtrack2);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_LATENCY)).capacity = 0;
    rangeIntSetting.offset = 600;
    this.backtrack = rangeIntSetting.append(100, 100);
    PrecisionFloatSetting precisionFloatSett;
    (precisionFloatSett = this.getPrecisionFloatSett(StringTable.STR_RANGE)).height = 0.0F;
    precisionFloatSett.yaw = 10.0F;
    this.range2 = precisionFloatSett.append(0.0F, 6.0F).appendFloat(0.75F);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_TARGETMODE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_AUTO, StringTable.STR_LAST_ATTACKED};

    modeSetting2.protectedStrings = protectedStrings2;
    modeSetting2.visible = true;
    modeSetting2.initialized = true;
    ModeSetting targetMode2 = modeSetting2.appendInt(1);

    targetMode2.protectedString2 = StringTable.STR_TARGET_MODE;
    this.targetMode = targetMode2;
    BooleanSetting whenEnemyMovesAway2 =
        this.getBooleanSetting(StringTable.STR_WHENENEMYMOVESAWAY)
            .appendByte((byte) 1)
            .appendBoolean(true);

    whenEnemyMovesAway2.protectedString2 = StringTable.STR_ONLY_WHEN_OPPONENT_MOVES_AWAY;
    this.whenEnemyMovesAway = whenEnemyMovesAway2;
    BooleanSetting disactivateWhenKnockback2 =
        this.getBooleanSetting(StringTable.STR_DISACTIVATEWHENKNOCKBACK)
            .appendByte((byte) 1)
            .appendBoolean(true);

    disactivateWhenKnockback2.protectedString2 = StringTable.STR_DISACTIVATE_WHEN_KNOCKBACK;
    this.disactivateWhenKnockback = disactivateWhenKnockback2;
    ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_RENDERMODE2);
    protectedStrings2 =
        new ProtectedString[] {StringTable.STR_BOX, StringTable.STR_PLAYER, StringTable.STR_NONE2};

    modeSetting3.protectedStrings = protectedStrings2;
    modeSetting3.visible = true;
    modeSetting3.initialized = true;
    ModeSetting renderMode2 = modeSetting3.appendInt(1).appendByte((byte) 1);

    renderMode2.protectedString2 = StringTable.STR_RENDER_REAL_TARGET;
    this.renderMode = renderMode2;
    ModeSetting modeSetting4 = this.getModeSetting(StringTable.STR_LAG2);
    protectedStrings2 = new ProtectedString[] {StringTable.STR_ALL, StringTable.STR_ONLY_TARGET};

    modeSetting4.protectedStrings = protectedStrings2;
    modeSetting4.visible = true;
    modeSetting4.initialized = true;
    this.lag = modeSetting4.appendInt(1).appendByte((byte) 1);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_STOPONTARGETHURTTIME).appendInt(10)).size = 0;
    intSetting.length = 10;
    this.stopOnTargetHurtTime =
        intSetting.withInt(0).withProtectedString(StringTable.STR_STOP_ON_TARGET_HURT_TIME);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_STOPONSELFHURTTIME).appendInt(10)).size = 0;
    intSetting2.length = 10;
    this.stopOnSelfHurtTime =
        intSetting2.withInt(0).withProtectedString(StringTable.STR_STOP_ON_SELF_HURT_TIME);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_MAXLAGTIME)).size = 0;
    intSetting3.length = 2000;
    this.maxLagTime =
        intSetting3.appendInt(0).withInt(0).withProtectedString(StringTable.STR_MAX_LAG_TIME);
    IntSetting intSetting4;
    (intSetting4 = this.getIntSetting(StringTable.STR_COOLDOWN)).size = 0;
    intSetting4.length = 2000;
    this.cooldown = intSetting4.appendInt(0).withInt(0);
    BooleanSetting pingTrick2 =
        this.getBooleanSetting(StringTable.STR_PINGTRICK)
            .appendByte((byte) 1)
            .build(this.renderMode, 1)
            .appendBoolean(false);

    pingTrick2.protectedString2 = StringTable.STR_PING_TRICK;
    this.pingTrick = pingTrick2;
  }

  public boolean matchesObject5(Object value) {
    return ((this.append() != null) && (this.append().matchesObject5(value)));
  }

  public void applyObject(Object value, Object value2, Object value3) {
    if (this.append() != null) {
      this.append().applyObject(value, value2, value3);
    }
  }

  public Object getObject() {
    return this.append() != null ? this.append().getObject() : null;
  }

  public Object computeObject() {
    return this.append() != null ? this.append().computeObject() : null;
  }

  public Backtrack append() {
    return (Backtrack) super.append();
  }
}
