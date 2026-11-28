package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.triggerbot.ClickIntervalTimer;
import com.doomsdayclient.module.combat.triggerbot.TriggerBotMode1_13;
import com.doomsdayclient.module.combat.triggerbot.TriggerBotMode1_14;
import com.doomsdayclient.module.combat.triggerbot.TriggerBotMode1_17;
import com.doomsdayclient.module.combat.triggerbot.TriggerBotMode1_8_9;
import com.doomsdayclient.module.combat.triggerbot.TriggerBotMode1_9;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class TriggerBot extends ClientModule {
  public final BooleanSetting triggerBot =
      this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
  public final BooleanSetting mobs =
      this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(true);
  public final BooleanSetting animals =
      this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false);
  public final BooleanSetting crystal =
      this.getBooleanSetting(StringTable.STR_CRYSTAL).appendBoolean(false);
  public final BooleanSetting villagers =
      this.getBooleanSetting(StringTable.STR_VILLAGERS).appendBoolean(false).appendByte((byte) 1);
  public final BooleanSetting armorStands;
  public final BooleanSetting others;
  public final ModeSetting modeSetting;
  public final RangeIntSetting rangeIntSetting;
  public final BooleanSetting booleanSetting2;
  public final BooleanSetting booleanSetting3;
  public final BooleanSetting booleanSetting4;
  public final DoubleSetting reachDist;
  public final FloatSetting missChance;
  public final DoubleSetting treach;
  public final BooleanSetting whenUseHand;
  public final BooleanSetting simulatePress;
  public final BooleanSetting onlySwordOrAxe;
  public final BooleanSetting antiZombieBot;
  public final BooleanSetting ignoreShield;
  public final BooleanSetting focusMode;
  public final FloatSetting maxFocusDistance;
  public final BooleanSetting attackInGui;
  public final FloatSetting floatSetting;
  public final IntSetting intSetting;
  public final BooleanSetting booleanSetting5;
  public final IntSetting intSetting2;
  public final DoubleSetting doubleSetting;
  public final BooleanSetting rightClickSync;
  public final ModeSetting mode;
  public final RangeIntSetting delay18;
  public final PrecisionFloatSetting cPS18;
  public final PrecisionFloatSetting cooldown;
  public final FloatSetting doubleClickChance;
  public ProbeUtil probeUtil2;
  public ClickIntervalTimer clickIntervalTimer;
  public long address;
  public long handle;

  private ModeSetting getModeSetting() {
    ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_HITSMODE);

    modeSetting3.protectedString2 = StringTable.STR_HIT_MODE;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_ALWAYS,
          StringTable.STR_ONLY_CRITS,
          StringTable.STR_PRIORITIZE_CRITS,
          StringTable.STR_CRITS_SPRINT
        };
    modeSetting3.protectedStrings = protectedStrings2;
    modeSetting3.visible = true;
    modeSetting3.initialized = true;
    return modeSetting3;
  }

  private RangeIntSetting getRangeIntSetting() {
    RangeIntSetting rangeIntSetting2;
    (rangeIntSetting2 =
                this.getRangeIntSetting(StringTable.STR_CRITFALLTICKS)
                    .withProtectedString(StringTable.STR_CRIT_FALL_TICKS))
            .capacity =
        0;
    rangeIntSetting2.offset = 6;
    return rangeIntSetting2.append(0, 0).build(this.modeSetting, 1, 2, 3);
  }

  private BooleanSetting readBooleanSetting() {
    return null;
  }

  private BooleanSetting buildBooleanSetting() {
    return null;
  }

  private BooleanSetting createBooleanSetting() {
    return null;
  }

  private BooleanSetting computeBooleanSetting() {
    return null;
  }

  private IntSetting getIntSetting() {
    return null;
  }

  private DoubleSetting getDoubleSetting() {
    return null;
  }

  private IntSetting readIntSetting() {
    return null;
  }

  private FloatSetting getFloatSetting() {
    return null;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static TriggerBot getTriggerBot(ModuleManager moduleManager2) {
    return new TriggerBot(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    TriggerBot moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (TriggerBot) createObject(TriggerBotMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (TriggerBot) createObject(TriggerBotMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (TriggerBot) createObject(TriggerBotMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (TriggerBot) createObject(TriggerBotMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (TriggerBot) createObject(TriggerBotMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(TriggerBot.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public Object getObject() {
    TriggerBot triggerBot2;
    return (triggerBot2 = (TriggerBot) this.append()) != null ? triggerBot2.getObject() : null;
  }

  private TriggerBot(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_TRIGGERBOT, (byte) 3);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_ARMORSTANDS);
    ProtectedString protectedString22 = StringTable.STR_ARMOR_STANDS;
    BooleanSetting booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.armorStands = booleanSetting7.appendBoolean(false).appendByte((byte) 1);
    this.others =
        this.getBooleanSetting(StringTable.STR_OTHERS).appendBoolean(false).appendByte((byte) 1);
    this.modeSetting = this.getModeSetting();
    this.rangeIntSetting = this.getRangeIntSetting();
    this.booleanSetting2 = this.readBooleanSetting();
    this.booleanSetting3 = this.buildBooleanSetting();
    this.booleanSetting4 = this.createBooleanSetting();
    DoubleSetting doubleSetting2;
    (doubleSetting2 = this.getDoubleSetting(StringTable.STR_REACHDIST).appendDouble(2.0)).minX =
        2.0;
    doubleSetting2.z = 8.0;
    DoubleSetting reachDist2 = doubleSetting2.withDouble(2.0);
    protectedString22 = StringTable.STR_DEFAULT2;

    reachDist2.protectedString4 = protectedString22;
    protectedString22 = StringTable.STR_REACH;
    reachDist2.protectedString2 = protectedString22;
    this.reachDist = reachDist2;
    FloatSetting missChance2;
    (missChance2 = this.getFloatSetting(StringTable.STR_MISSCHANCE).appendFloat(0.0F)).z = 0.0F;
    missChance2.width = 100.0F;
    protectedString22 = StringTable.STR_MISS_CHANCE;
    missChance2.protectedString2 = protectedString22;
    missChance2.active = true;
    this.missChance = missChance2;
    DoubleSetting doubleSetting4;
    (doubleSetting4 = this.getDoubleSetting(StringTable.STR_TREACH).appendDouble(2.0)).minX = 2.0;
    doubleSetting4.z = 8.0;
    DoubleSetting doubleSetting6 = doubleSetting4.withDouble(2.0);
    protectedString22 = StringTable.STR_OFF2;

    doubleSetting6.protectedString4 = protectedString22;
    protectedString22 = StringTable.STR_TRIGGER_REACH;
    doubleSetting6.protectedString2 = protectedString22;
    this.treach = doubleSetting6.appendByte((byte) 2);
    this.whenUseHand =
        this.getBooleanSetting(StringTable.STR_WHEN_USE_HAND)
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_ATTACK_WHEN_EATING_DRINKING_BLOCKI);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_SIMULATEPRESS);
    protectedString22 = StringTable.STR_SIMULATE_CLICKS;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.simulatePress =
        booleanSetting7
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_SHOW_CLICKS_IN_KEYSTROKE_MODS);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_ONLYSWORDORAXE);
    protectedString22 = StringTable.STR_ONLY_WEAPON;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.onlySwordOrAxe = booleanSetting7.appendBoolean(false);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_ANTIZOMBIEBOT);
    protectedString22 = StringTable.STR_ANTI_ZOMBIE_BOT;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.antiZombieBot = booleanSetting7.appendBoolean(true).appendByte((byte) 1);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_IGNORESHIELD);
    protectedString22 = StringTable.STR_IGNORE_SHIELD;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.ignoreShield = booleanSetting7.appendByte((byte) 1);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_FOCUSMODE2);
    protectedString22 = StringTable.STR_FOCUS_MODE;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.focusMode =
        booleanSetting7
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_REMEMBER_THE_FIRST_PLAYER_ATTACKED)
            .appendByte((byte) 1);
    FloatSetting floatSetting3 = this.getFloatSetting(StringTable.STR_MAXFOCUSDISTANCE);
    protectedString22 = StringTable.STR_MAX_FOCUS_DISTANCE;

    floatSetting3.protectedString2 = protectedString22;
    FloatSetting floatSetting4;
    (floatSetting4 = floatSetting3.appendFloat(10.0F)).z = 2.0F;
    floatSetting4.width = 80.0F;
    this.maxFocusDistance = floatSetting4.appendByte((byte) 1).build(this.focusMode, true);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_ATTACKINGUI);
    protectedString22 = StringTable.STR_ATTACK_IN_GUI;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.attackInGui = booleanSetting7.appendBoolean(false).appendByte((byte) 1);
    this.floatSetting = this.getFloatSetting();
    this.intSetting = this.readIntSetting();
    this.booleanSetting5 = this.computeBooleanSetting();
    this.intSetting2 = this.getIntSetting();
    this.doubleSetting = this.getDoubleSetting();
    this.probeUtil2 = new ProbeUtil();
    this.clickIntervalTimer = new ClickIntervalTimer();
    if (moduleManager2.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
      ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_MODE2);
      ProtectedString[] protectedStrings2 =
          new ProtectedString[] {StringTable.STR_CPS, StringTable.STR_DELAY};

      modeSetting3.protectedStrings = protectedStrings2;
      ModeSetting mode2;
      (mode2 = modeSetting3.appendInt(0)).visible = true;
      mode2.initialized = true;
      this.mode = mode2;
      PrecisionFloatSetting precisionFloatSetting;
      (precisionFloatSetting =
                  this.getPrecisionFloatSett(StringTable.STR_CPS1_8)
                      .appendProtectedString2(StringTable.STR_CPS)
                      .append(11.0F, 11.0F))
              .height =
          1.0F;
      precisionFloatSetting.yaw = 30.0F;
      this.cPS18 = precisionFloatSetting.append().configure().build(this.mode, 0);
      RangeIntSetting rangeIntSetting2;
      (rangeIntSetting2 =
                  this.getRangeIntSetting(StringTable.STR_DELAY1_8)
                      .withProtectedString(StringTable.STR_DELAY)
                      .append(70, 100))
              .capacity =
          50;
      rangeIntSetting2.offset = 1000;
      this.delay18 = rangeIntSetting2.build(this.mode, 1);
      FloatSetting floatSetting6 = this.getFloatSetting(StringTable.STR_DOUBLECLICKCHANCE);
      protectedString22 = StringTable.STR_DOUBLE_CLICK_CHANCE;

      floatSetting6.protectedString2 = protectedString22;
      FloatSetting floatSetting7;
      (floatSetting7 = floatSetting6.appendFloat(0.0F)).z = 0.0F;
      floatSetting7.width = 100.0F;
      floatSetting7.active = true;
      this.doubleClickChance = floatSetting7.build(this.mode, 0);
      booleanSetting6 = this.getBooleanSetting(StringTable.STR_RIGHTCLICKSYNC);
      protectedString22 = StringTable.STR_RIGHT_CLICK_SYNC;
      booleanSetting7 = booleanSetting6;
      booleanSetting6.protectedString2 = protectedString22;
      this.rightClickSync =
          booleanSetting7
              .appendBoolean(true)
              .appendByte((byte) 1)
              .appendProtectedString(StringTable.STR_EXPERIMENT_MAYBE_FIXES_ANTICHEAT_F);
      this.cooldown = null;
    } else {
      ModeSetting modeSetting5 = this.getModeSetting(StringTable.STR_MODE2);
      ProtectedString[] protectedStrings3 =
          new ProtectedString[] {
            StringTable.STR_COOLDOWN,
            StringTable.STR_CPS,
            StringTable.STR_DELAY,
            StringTable.protectedString33
          };

      modeSetting5.protectedStrings = protectedStrings3;
      ModeSetting mode3;
      (mode3 = modeSetting5.appendInt(0)).visible = true;
      mode3.initialized = true;
      this.mode = mode3;
      PrecisionFloatSetting precisionFloatSetting2;
      (precisionFloatSetting2 =
                  this.getPrecisionFloatSett(StringTable.STR_COOLDOWN)
                      .appendProtectedString2(StringTable.STR_COOLDOWN)
                      .append(90.0F, 120.0F))
              .height =
          75.0F;
      precisionFloatSetting2.yaw = 200.0F;
      this.cooldown = precisionFloatSetting2.build().build(this.mode, 0, 3);
      PrecisionFloatSetting precisionFloatSetting3;
      (precisionFloatSetting3 =
                  this.getPrecisionFloatSett(StringTable.STR_CPS)
                      .appendProtectedString2(StringTable.STR_CPS)
                      .append(8.0F, 8.0F))
              .height =
          1.0F;
      precisionFloatSetting3.yaw = 30.0F;
      this.cPS18 = precisionFloatSetting3.append().build(this.mode, 1).configure();
      RangeIntSetting rangeIntSetting3;
      (rangeIntSetting3 = this.getRangeIntSetting(StringTable.STR_DELAY).append(150, 200))
              .capacity =
          50;
      rangeIntSetting3.offset = 1000;
      this.delay18 = rangeIntSetting3.build(this.mode, 2);
      FloatSetting floatSetting9 = this.getFloatSetting(StringTable.STR_DOUBLECLICKCHANCE);
      protectedString22 = StringTable.STR_DOUBLE_CLICK_CHANCE;

      floatSetting9.protectedString2 = protectedString22;
      FloatSetting floatSetting10;
      (floatSetting10 = floatSetting9.appendFloat(0.0F)).z = 0.0F;
      floatSetting10.width = 100.0F;
      floatSetting10.active = true;
      this.doubleClickChance = floatSetting10.build(this.mode, 1);
      this.rightClickSync = null;
    }
  }

  public TriggerBot(TriggerBot triggerBot2) {
    super(triggerBot2);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_ARMORSTANDS);
    ProtectedString protectedString22 = StringTable.STR_ARMOR_STANDS;
    BooleanSetting booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.armorStands = booleanSetting7.appendBoolean(false).appendByte((byte) 1);
    this.others =
        this.getBooleanSetting(StringTable.STR_OTHERS).appendBoolean(false).appendByte((byte) 1);
    this.modeSetting = this.getModeSetting();
    this.rangeIntSetting = this.getRangeIntSetting();
    this.booleanSetting2 = this.readBooleanSetting();
    this.booleanSetting3 = this.buildBooleanSetting();
    this.booleanSetting4 = this.createBooleanSetting();
    DoubleSetting doubleSetting2;
    (doubleSetting2 = this.getDoubleSetting(StringTable.STR_REACHDIST).appendDouble(2.0)).minX =
        2.0;
    doubleSetting2.z = 8.0;
    DoubleSetting reachDist2 = doubleSetting2.withDouble(2.0);
    protectedString22 = StringTable.STR_DEFAULT2;

    reachDist2.protectedString4 = protectedString22;
    protectedString22 = StringTable.STR_REACH;
    reachDist2.protectedString2 = protectedString22;
    this.reachDist = reachDist2;
    FloatSetting missChance2;
    (missChance2 = this.getFloatSetting(StringTable.STR_MISSCHANCE).appendFloat(0.0F)).z = 0.0F;
    missChance2.width = 100.0F;
    protectedString22 = StringTable.STR_MISS_CHANCE;
    missChance2.protectedString2 = protectedString22;
    missChance2.active = true;
    this.missChance = missChance2;
    DoubleSetting doubleSetting4;
    (doubleSetting4 = this.getDoubleSetting(StringTable.STR_TREACH).appendDouble(2.0)).minX = 2.0;
    doubleSetting4.z = 8.0;
    DoubleSetting doubleSetting6 = doubleSetting4.withDouble(2.0);
    protectedString22 = StringTable.STR_OFF2;

    doubleSetting6.protectedString4 = protectedString22;
    protectedString22 = StringTable.STR_TRIGGER_REACH;
    doubleSetting6.protectedString2 = protectedString22;
    this.treach = doubleSetting6.appendByte((byte) 2);
    this.whenUseHand =
        this.getBooleanSetting(StringTable.STR_WHEN_USE_HAND)
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_ATTACK_WHEN_EATING_DRINKING_BLOCKI);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_SIMULATEPRESS);
    protectedString22 = StringTable.STR_SIMULATE_CLICKS;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.simulatePress =
        booleanSetting7
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_SHOW_CLICKS_IN_KEYSTROKE_MODS);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_ONLYSWORDORAXE);
    protectedString22 = StringTable.STR_ONLY_WEAPON;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.onlySwordOrAxe = booleanSetting7.appendBoolean(false);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_ANTIZOMBIEBOT);
    protectedString22 = StringTable.STR_ANTI_ZOMBIE_BOT;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.antiZombieBot = booleanSetting7.appendBoolean(true).appendByte((byte) 1);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_IGNORESHIELD);
    protectedString22 = StringTable.STR_IGNORE_SHIELD;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.ignoreShield = booleanSetting7.appendByte((byte) 1);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_FOCUSMODE2);
    protectedString22 = StringTable.STR_FOCUS_MODE;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.focusMode =
        booleanSetting7
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_REMEMBER_THE_FIRST_PLAYER_ATTACKED)
            .appendByte((byte) 1);
    FloatSetting floatSetting3 = this.getFloatSetting(StringTable.STR_MAXFOCUSDISTANCE);
    protectedString22 = StringTable.STR_MAX_FOCUS_DISTANCE;

    floatSetting3.protectedString2 = protectedString22;
    FloatSetting floatSetting4;
    (floatSetting4 = floatSetting3.appendFloat(10.0F)).z = 2.0F;
    floatSetting4.width = 80.0F;
    this.maxFocusDistance = floatSetting4.appendByte((byte) 1).build(this.focusMode, true);
    booleanSetting6 = this.getBooleanSetting(StringTable.STR_ATTACKINGUI);
    protectedString22 = StringTable.STR_ATTACK_IN_GUI;
    booleanSetting7 = booleanSetting6;
    booleanSetting6.protectedString2 = protectedString22;
    this.attackInGui = booleanSetting7.appendBoolean(false).appendByte((byte) 1);
    this.floatSetting = this.getFloatSetting();
    this.intSetting = this.readIntSetting();
    this.booleanSetting5 = this.computeBooleanSetting();
    this.intSetting2 = this.getIntSetting();
    this.doubleSetting = this.getDoubleSetting();
    this.probeUtil2 = new ProbeUtil();
    this.clickIntervalTimer = new ClickIntervalTimer();
    this.delay18 = triggerBot2.delay18;
    this.cPS18 = triggerBot2.cPS18;
    this.cooldown = triggerBot2.cooldown;
    this.mode = triggerBot2.mode;
    this.doubleClickChance = triggerBot2.doubleClickChance;
    this.rightClickSync = triggerBot2.rightClickSync;
  }

  public Object computeObject() {
    TriggerBot triggerBot2;
    return (triggerBot2 = (TriggerBot) this.append()) != null ? triggerBot2.computeObject() : null;
  }

  public boolean matchesObject5(Object value) {
    return (super.moduleManager.shieldBreaker != null
        && super.moduleManager.shieldBreaker.initialized
        && super.moduleManager.shieldBreaker.matchesObject5(value));
  }

  public boolean isActive() {
    return (super.moduleManager.shieldBreaker != null
        && super.moduleManager.shieldBreaker.initialized
        && super.moduleManager.shieldBreaker.isActive());
  }

  public void execute2() {
    if (super.moduleManager.shieldBreaker != null
        && super.moduleManager.shieldBreaker.initialized) {
      super.moduleManager.shieldBreaker.clearState();
    }
  }

  @Override
  public float getFloat() {
    return 130.0F;
  }

  public boolean matchesBoolean(boolean flag, boolean flag2) {
    TriggerBot triggerBot2;
    return (triggerBot2 = (TriggerBot) this.append()) != null
        ? triggerBot2.matchesBoolean(flag, flag2)
        : flag2;
  }
}
