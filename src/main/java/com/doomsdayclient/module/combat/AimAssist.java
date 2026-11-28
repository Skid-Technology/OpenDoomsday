package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.aimassist.AimAssistMode1_13;
import com.doomsdayclient.module.combat.aimassist.AimAssistMode1_14;
import com.doomsdayclient.module.combat.aimassist.AimAssistMode1_17;
import com.doomsdayclient.module.combat.aimassist.AimAssistMode1_8;
import com.doomsdayclient.module.combat.aimassist.AimAssistMode1_8_9;
import com.doomsdayclient.module.combat.aimassist.AimAssistMode1_9;
import com.doomsdayclient.module.combat.aimassist.AimAssistModeAdapter1_13;
import com.doomsdayclient.module.combat.aimassist.AimAssistModeAdapter1_14;
import com.doomsdayclient.module.combat.aimassist.AimAssistModeAdapter1_17;
import com.doomsdayclient.platform.probe.RenderSettingsInitializer;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class AimAssist extends ClientModule {
  public final BooleanSetting players;
  public final BooleanSetting mobs;
  public final BooleanSetting animals;
  public final BooleanSetting crystal;
  public final BooleanSetting villagers;
  public final ModeSetting aimMode;
  public final FloatSetting speed2;
  public final FloatSetting sensitivity;
  public final FloatSetting speed22;
  public final FloatSetting speed1;
  public final FloatSetting experimentSpeed;
  public final FloatSetting experimentReaction;
  public final FloatSetting overshootFactor;
  public final FloatSetting prediction;
  public final FloatSetting distance2;
  public final ModeSetting aimPosition;
  public final FloatSetting aimPositionHeight;
  public final BooleanSetting vertAim;
  public final FloatSetting fov;
  public final BooleanSetting allowBreakBlocks;
  public final BooleanSetting mouseBlock;
  public final BooleanSetting onlyWeapon;
  public final BooleanSetting aimThroughBlocks;
  public final ModeSetting aimWhen;
  public final BooleanSetting delayedClick;
  public final ModeSetting clickMode;
  public final RangeIntSetting clickDelay;
  public final PrecisionFloatSetting cPS18;
  public final PrecisionFloatSetting clickCooldown;
  public final ModeSetting hitsMode;
  public final ModeSetting proirity;
  public final ModeSetting focusMode;
  public final KeybindSetting focusBind;
  public final FloatSetting followDistance;
  public final BooleanSetting clickAimAssist;
  public final BooleanSetting deepScan;
  public final BooleanSetting clickAimAssist2;
  public final FloatSetting doubleClickChance;
  public RenderSettingsInitializer renderSettingsInitializer = new RenderSettingsInitializer();
  public static byte tag = 0;
  public static byte opcode = 1;
  public int index = -1;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public void setObject7(Object object7) {}

  public static AimAssist getAimAssist(ModuleManager moduleManager2) {
    return new AimAssist(moduleManager2, StringTable.STR_AIMASSIST);
  }

  public static AimAssist findAimAssist(ModuleManager moduleManager2) {
    return new AimAssist(moduleManager2, StringTable.STR_CLICKAIMASSIST);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AimAssist moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (this.isActive3()) {
        if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
          moduleFactory3 = (AimAssist) createObject(AimAssistMode1_8_9.class, this);
        } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
          moduleFactory3 = (AimAssist) createObject(AimAssistMode1_9.class, this);
        } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
          moduleFactory3 = (AimAssist) createObject(AimAssistModeAdapter1_13.class, this);
        } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
          moduleFactory3 = (AimAssist) createObject(AimAssistModeAdapter1_14.class, this);
        } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
          moduleFactory3 = (AimAssist) createObject(AimAssistModeAdapter1_17.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AimAssist) createObject(AimAssistMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AimAssist) createObject(AimAssistMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AimAssist) createObject(AimAssistMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AimAssist) createObject(AimAssistMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AimAssist.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AimAssist(ModuleManager moduleManager2, ProtectedString text) {
    super(moduleManager2, text, (byte) 3);
    if (text.matchesProtectedCharSeque(StringTable.STR_CLICKAIMASSIST)) {
      this.clickAimAssist = null;
      ModeSetting aimWhen2;
      (aimWhen2 = this.getModeSetting(StringTable.STR_AIMWHEN)).initialized = true;
      aimWhen2.visible = true;
      ProtectedString[] protectedStrings2 =
          new ProtectedString[] {StringTable.STR_PRESS, StringTable.STR_CLICK};
      aimWhen2.protectedStrings = protectedStrings2;

      aimWhen2.protectedString2 = StringTable.STR_AIM_WHEN;
      this.aimWhen = aimWhen2;
      BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_DELAYEDCLICK);

      booleanSetting3.protectedString2 = StringTable.STR_DELAYED_CLICK;
      this.delayedClick = booleanSetting3.appendBoolean(true).build(this.aimWhen, 1);
      if (moduleManager2.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        PrecisionFloatSetting precisionFloatSetting;
        (precisionFloatSetting =
                    this.getPrecisionFloatSett(StringTable.STR_CPS1_8)
                        .appendProtectedString2(StringTable.STR_CPS)
                        .append(11.0F, 11.0F))
                .height =
            1.0F;
        precisionFloatSetting.yaw = 30.0F;
        this.cPS18 = precisionFloatSetting.append().build(this.aimWhen, 0).configure();
        FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_DOUBLECLICKCHANCE);

        floatSetting2.protectedString2 = StringTable.STR_DOUBLE_CLICK_CHANCE;
        FloatSetting doubleClickChance2;
        (doubleClickChance2 = floatSetting2.appendFloat(0.0F)).z = 0.0F;
        doubleClickChance2.width = 100.0F;
        doubleClickChance2.active = true;
        this.doubleClickChance = doubleClickChance2;
        this.clickCooldown = null;
        this.clickMode = null;
        this.clickDelay = null;
      } else {
        ModeSetting modeSetting = this.getModeSetting(StringTable.STR_CLICKMODE);
        protectedStrings2 =
            new ProtectedString[] {
              StringTable.STR_COOLDOWN,
              StringTable.STR_CPS,
              StringTable.STR_DELAY,
              StringTable.protectedString33
            };
        aimWhen2 = modeSetting;
        modeSetting.protectedStrings = protectedStrings2;
        ModeSetting modeSetting2;
        (modeSetting2 = aimWhen2.appendInt(0)).visible = true;
        modeSetting2.initialized = true;

        modeSetting2.protectedString2 = StringTable.STR_CLICK_MODE;
        this.clickMode = modeSetting2.build(this.aimWhen, 0);
        PrecisionFloatSetting precisionFloatSetting2;
        (precisionFloatSetting2 =
                    this.getPrecisionFloatSett(StringTable.STR_CLICKCOOLDOWN)
                        .appendProtectedString2(StringTable.STR_COOLDOWN)
                        .append(90.0F, 120.0F))
                .height =
            75.0F;
        precisionFloatSetting2.yaw = 200.0F;
        this.clickCooldown =
            precisionFloatSetting2.build().build(this.clickMode, 0, 3).build(this.aimWhen, 0);
        PrecisionFloatSetting precisionFloatSetting3;
        (precisionFloatSetting3 =
                    this.getPrecisionFloatSett(StringTable.STR_CPS)
                        .appendProtectedString2(StringTable.STR_CPS)
                        .append(8.0F, 8.0F))
                .height =
            1.0F;
        precisionFloatSetting3.yaw = 30.0F;
        this.cPS18 =
            precisionFloatSetting3
                .append()
                .build(this.aimWhen, 0)
                .build(this.clickMode, 1)
                .configure();
        RangeIntSetting rangeIntSetting;
        (rangeIntSetting =
                    this.getRangeIntSetting(StringTable.STR_CLICKDELAY)
                        .withProtectedString(StringTable.STR_DELAY)
                        .append(150, 200))
                .capacity =
            50;
        rangeIntSetting.offset = 1000;
        this.clickDelay = rangeIntSetting.build(this.clickMode, 2).build(this.aimWhen, 0, 3);
        FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_DOUBLECLICKCHANCE);

        floatSetting4.protectedString2 = StringTable.STR_DOUBLE_CLICK_CHANCE;
        FloatSetting floatSetting5;
        (floatSetting5 = floatSetting4.appendFloat(0.0F)).z = 0.0F;
        floatSetting5.width = 100.0F;
        floatSetting5.active = true;
        this.doubleClickChance = floatSetting5.build(this.clickMode, 1);
      }

      ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_HITSMODE);
      ProtectedString protectedString27 = StringTable.STR_HITS_MODE;
      aimWhen2 = modeSetting3;
      modeSetting3.protectedString2 = protectedString27;
      protectedStrings2 =
          new ProtectedString[] {
            StringTable.STR_ALWAYS, StringTable.STR_ONLY_CRITS, StringTable.STR_PRIORITIZE_CRITS
          };
      aimWhen2.protectedStrings = protectedStrings2;
      aimWhen2.visible = true;
      aimWhen2.initialized = true;
      this.hitsMode = aimWhen2.build(this.aimWhen, 0);
      BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_ALLOWBREAKBLOCKS);

      booleanSetting4.protectedString2 = StringTable.STR_ALLOW_BREAK_BLOCKS;
      this.allowBreakBlocks = booleanSetting4.appendByte((byte) 1);
      this.getMultiSelectSetting(StringTable.STR_AIM_OPTIONS);
    } else {
      this.delayedClick = null;
      this.aimWhen = null;
      this.clickMode = null;
      this.clickCooldown = null;
      this.cPS18 = null;
      this.clickDelay = null;
      this.hitsMode = null;
      this.doubleClickChance = null;
      this.allowBreakBlocks = null;
      BooleanSetting clickAimAssist3 =
          this.getBooleanSetting(StringTable.STR_ONLYWHENPRESSLMB).appendByte((byte) 1);

      clickAimAssist3.protectedString2 = StringTable.STR_ONLY_WHEN_PRESS_LMB;
      this.clickAimAssist = clickAimAssist3;
    }

    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    this.mobs = this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(false);
    this.animals =
        this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
    this.crystal =
        this.getBooleanSetting(StringTable.STR_CRYSTAL).appendBoolean(false).appendByte((byte) 1);
    this.villagers =
        this.getBooleanSetting(StringTable.STR_VILLAGERS).appendBoolean(false).appendByte((byte) 1);
    ModeSetting modeSetting4 = this.getModeSetting(StringTable.STR_AIMMODE);
    ProtectedString protectedString210 = StringTable.STR_AIM_MODE;
    ModeSetting aimMode2 = modeSetting4;
    modeSetting4.protectedString2 = protectedString210;
    ProtectedString[] protectedStrings3 =
        new ProtectedString[] {
          StringTable.STR_WIND,
          StringTable.STR_SIMPLE,
          StringTable.STR_EXPERIMENT,
          StringTable.STR_EXPERIMENT_2,
          StringTable.STR_WIND_2
        };
    aimMode2.protectedStrings = protectedStrings3;
    aimMode2.initialized = true;
    aimMode2.visible = true;
    this.aimMode = aimMode2;
    FloatSetting floatSetting6;
    (floatSetting6 = this.getFloatSetting(StringTable.STR_SPEED).appendFloat(4.0F)).z = 1.0F;
    floatSetting6.width = 8.0F;
    FloatSetting speed23 = floatSetting6.build(this.aimMode, 0, 4);
    protectedString210 = StringTable.STR_SPEED;

    speed23.protectedString2 = protectedString210;
    this.speed2 = speed23;
    FloatSetting floatSetting8;
    (floatSetting8 = this.getFloatSetting(StringTable.STR_SENSITIVITY).appendFloat(5.0F)).z = 1.0F;
    floatSetting8.width = 8.0F;
    this.sensitivity = floatSetting8.build(this.aimMode, 0, 4);
    FloatSetting floatSetting9;
    (floatSetting9 = this.getFloatSetting(StringTable.STR_SPEED_1).appendFloat(45.0F)).z = 5.0F;
    floatSetting9.width = 100.0F;
    this.speed1 = floatSetting9.build(this.aimMode, 1);
    FloatSetting floatSetting10;
    (floatSetting10 = this.getFloatSetting(StringTable.STR_SPEED_2).appendFloat(15.0F)).z = 2.0F;
    floatSetting10.width = 97.0F;
    this.speed22 = floatSetting10.build(this.aimMode, 1);
    FloatSetting floatSetting12 = this.getFloatSetting(StringTable.STR_EXPERIMENTSPEED);
    protectedString210 = StringTable.STR_SPEED;

    floatSetting12.protectedString2 = protectedString210;
    FloatSetting floatSetting13;
    (floatSetting13 = floatSetting12.appendFloat(1.0F)).z = 0.5F;
    floatSetting13.width = 2.0F;
    this.experimentSpeed = floatSetting13.build(this.aimMode, 2, 3);
    FloatSetting floatSetting15 = this.getFloatSetting(StringTable.STR_EXPERIMENTREACTION);
    protectedString210 = StringTable.STR_REACTION_TIME_MS;

    floatSetting15.protectedString2 = protectedString210;
    FloatSetting floatSetting16;
    (floatSetting16 = floatSetting15.appendFloat(180.0F)).z = 80.0F;
    floatSetting16.width = 400.0F;
    this.experimentReaction = floatSetting16.build(this.aimMode, 2, 3);
    FloatSetting floatSetting18 = this.getFloatSetting(StringTable.protectedString16);
    protectedString210 = StringTable.STR_OVERSHOOT_FACTOR;

    floatSetting18.protectedString2 = protectedString210;
    FloatSetting floatSetting19;
    (floatSetting19 = floatSetting18.appendFloat(1.0F)).z = 0.0F;
    floatSetting19.width = 2.0F;
    this.overshootFactor = floatSetting19.build(this.aimMode, 2, 3);
    FloatSetting floatSetting20;
    (floatSetting20 = this.getFloatSetting(StringTable.STR_PREDICTION).appendFloat(0.5F)).z = 0.0F;
    floatSetting20.width = 3.0F;
    this.prediction = floatSetting20.withFloat(0.0F);
    FloatSetting floatSetting21;
    (floatSetting21 = this.getFloatSetting(StringTable.STR_DISTANCE).appendFloat(4.0F)).z = 2.9F;
    floatSetting21.width = 16.0F;
    protectedString210 = StringTable.STR_INFINITY;
    floatSetting21.protectedString4 = protectedString210;
    this.distance2 = floatSetting21.withFloat(16.0F);
    modeSetting4 = this.getModeSetting(StringTable.STR_AIMPOSITION);
    protectedString210 = StringTable.STR_AIM_POSITION;
    aimMode2 = modeSetting4;
    modeSetting4.protectedString2 = protectedString210;
    ProtectedString[] protectedStrings4 =
        new ProtectedString[] {StringTable.STR_CENTER, StringTable.STR_RANDOM};
    aimMode2.protectedStrings = protectedStrings4;
    aimMode2.initialized = true;
    aimMode2.visible = true;
    this.aimPosition = aimMode2;
    FloatSetting floatSetting22;
    (floatSetting22 = this.getFloatSetting(StringTable.STR_AIMPOSITIONHEIGHT).appendFloat(20.0F))
            .z =
        20.0F;
    floatSetting22.width = 90.0F;
    floatSetting22.active = true;
    FloatSetting floatSetting24 = floatSetting22.withFloat(20.0F);
    protectedString210 = StringTable.STR_AUTO;

    floatSetting24.protectedString4 = protectedString210;
    protectedString210 = StringTable.STR_AIM_POSITION_HEIGHT;
    floatSetting24.protectedString2 = protectedString210;
    this.aimPositionHeight = floatSetting24.build(this.aimPosition, 0).appendByte((byte) 1);
    FloatSetting floatSetting25;
    (floatSetting25 = this.getFloatSetting(StringTable.STR_FOV2).appendFloat(360.0F)).z = 0.0F;
    floatSetting25.width = 360.0F;
    this.fov = floatSetting25.appendByte((byte) 1);
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_MOUSEBLOCK);
    protectedString210 = StringTable.STR_MOUSE_BLOCK;

    booleanSetting7.protectedString2 = protectedString210;
    this.mouseBlock = booleanSetting7.appendBoolean(false).appendByte((byte) 1);
    BooleanSetting booleanSetting9 = this.getBooleanSetting(StringTable.STR_ONLYWEAPON);
    protectedString210 = StringTable.STR_ONLY_WEAPON;

    booleanSetting9.protectedString2 = protectedString210;
    this.onlyWeapon = booleanSetting9.appendBoolean(false);
    BooleanSetting booleanSetting11 = this.getBooleanSetting(StringTable.STR_AIMTHROUGHBLOCKS);
    protectedString210 = StringTable.STR_AIM_THROUGH_BLOCKS;

    booleanSetting11.protectedString2 = protectedString210;
    this.aimThroughBlocks = booleanSetting11.appendBoolean(true).appendByte((byte) 1);
    (aimMode2 = this.getModeSetting(StringTable.STR_PROIRITY)).initialized = true;
    aimMode2.visible = true;
    ProtectedString[] protectedStrings5 =
        new ProtectedString[] {StringTable.STR_DISTANCE, StringTable.STR_MOUSE};
    aimMode2.protectedStrings = protectedStrings5;
    this.proirity = aimMode2;
    BooleanSetting booleanSetting13 = this.getBooleanSetting(StringTable.STR_VERTAIM);
    protectedString210 = StringTable.STR_VERTICAL_AIM;

    booleanSetting13.protectedString2 = protectedString210;
    this.vertAim = booleanSetting13.appendBoolean(true);
    (aimMode2 = this.getModeSetting(StringTable.STR_FOCUSMODE2)).initialized = true;
    aimMode2.visible = true;
    ProtectedString[] protectedStrings6 =
        new ProtectedString[] {StringTable.STR_AUTO, StringTable.STR_KEYBIND};
    aimMode2.protectedStrings = protectedStrings6;
    protectedString210 = StringTable.STR_FOCUS_MODE;
    aimMode2.protectedString2 = protectedString210;
    this.focusMode = aimMode2.appendByte((byte) 1);
    this.focusBind =
        this.findKeybindSetting(StringTable.STR_FOCUSBIND)
            .appendProtectedString2(StringTable.STR_FOCUS_BIND)
            .configure()
            .build(this.focusMode, 1)
            .appendByte((byte) 1);
    FloatSetting floatSetting27 = this.getFloatSetting(StringTable.STR_FOLLOWDISTANCE);
    protectedString210 = StringTable.STR_MAX_FOCUS_DISTANCE;

    floatSetting27.protectedString2 = protectedString210;
    FloatSetting floatSetting28;
    (floatSetting28 = floatSetting27.appendFloat(4.6F)).z = 4.0F;
    floatSetting28.width = 16.0F;
    protectedString210 = StringTable.STR_INFINITY;
    floatSetting28.protectedString4 = protectedString210;
    this.followDistance = floatSetting28.withFloat(16.0F).appendByte((byte) 1);
    if (text.matchesProtectedCharSeque(StringTable.STR_CLICKAIMASSIST)) {
      this.clickAimAssist2 = null;
    } else {
      BooleanSetting booleanSetting15 = this.getBooleanSetting(StringTable.STR_AIMINGUI);
      protectedString210 = StringTable.protectedString7;

      booleanSetting15.protectedString2 = protectedString210;
      this.clickAimAssist2 = booleanSetting15.appendBoolean(false).appendByte((byte) 1);
    }

    BooleanSetting booleanSetting17 = this.getBooleanSetting(StringTable.STR_DEEPSCAN);
    protectedString210 = StringTable.STR_CALCULATE_AIM_THROUGH_HALF_BLOCKS;

    booleanSetting17.protectedString2 = protectedString210;
    this.deepScan = booleanSetting17.appendBoolean(true).appendByte((byte) 1);
  }

  public AimAssist(AimAssist aimAssist) {
    super(aimAssist);
    this.players = aimAssist.players;
    this.mobs = aimAssist.mobs;
    this.animals = aimAssist.animals;
    this.crystal = aimAssist.crystal;
    this.clickAimAssist2 = aimAssist.clickAimAssist2;
    this.aimMode = aimAssist.aimMode;
    this.speed2 = aimAssist.speed2;
    this.sensitivity = aimAssist.sensitivity;
    this.speed1 = aimAssist.speed1;
    this.speed22 = aimAssist.speed22;
    this.experimentSpeed = aimAssist.experimentSpeed;
    this.experimentReaction = aimAssist.experimentReaction;
    this.overshootFactor = aimAssist.overshootFactor;
    this.prediction = aimAssist.prediction;
    this.distance2 = aimAssist.distance2;
    this.mouseBlock = aimAssist.mouseBlock;
    this.clickAimAssist = aimAssist.clickAimAssist;
    this.aimWhen = aimAssist.aimWhen;
    this.delayedClick = aimAssist.delayedClick;
    this.aimPositionHeight = aimAssist.aimPositionHeight;
    this.proirity = aimAssist.proirity;
    this.focusMode = aimAssist.focusMode;
    this.focusBind = aimAssist.focusBind;
    this.followDistance = aimAssist.followDistance;
    this.deepScan = aimAssist.deepScan;
    this.clickMode = aimAssist.clickMode;
    this.clickCooldown = aimAssist.clickCooldown;
    this.cPS18 = aimAssist.cPS18;
    this.hitsMode = aimAssist.hitsMode;
    this.fov = aimAssist.fov;
    this.aimPosition = aimAssist.aimPosition;
    this.vertAim = aimAssist.vertAim;
    this.clickDelay = aimAssist.clickDelay;
    this.onlyWeapon = aimAssist.onlyWeapon;
    this.villagers = aimAssist.villagers;
    this.doubleClickChance = aimAssist.doubleClickChance;
    this.aimThroughBlocks = aimAssist.aimThroughBlocks;
    this.allowBreakBlocks = aimAssist.allowBreakBlocks;
  }

  public boolean matchesObject(Object value, double doubleValue, double doubleValue2) {
    AimAssist aimAssist;
    return (((aimAssist = (AimAssist) this.append()) != null)
        && (aimAssist.matchesObject(value, doubleValue, doubleValue2)));
  }

  public float createFloat(Object value) {
    AimAssist aimAssist;
    return (aimAssist = (AimAssist) this.append()) != null
        ? aimAssist.createFloat(value)
        : Float.NaN;
  }

  public float lookupFloat(Object value) {
    AimAssist aimAssist;
    return (aimAssist = (AimAssist) this.append()) != null
        ? aimAssist.lookupFloat(value)
        : Float.NaN;
  }

  public Object getObject() {
    AimAssist aimAssist;
    return (aimAssist = (AimAssist) this.append()) != null ? aimAssist.getObject() : null;
  }

  public boolean matchesBoolean(boolean flag, boolean flag2) {
    AimAssist aimAssist;
    return (aimAssist = (AimAssist) this.append()) != null
        ? aimAssist.matchesBoolean(flag, flag2)
        : flag2;
  }

  public boolean matchesObject5(Object value) {
    return (super.moduleManager.shieldBreaker != null
        && super.moduleManager.shieldBreaker.initialized
        && super.moduleManager.shieldBreaker.matchesObject5(value));
  }

  public void execute2() {
    if (super.moduleManager.shieldBreaker != null
        && super.moduleManager.shieldBreaker.initialized) {
      super.moduleManager.shieldBreaker.clearState();
    }
  }

  public boolean isActive() {
    return (super.moduleManager.shieldBreaker != null
        && super.moduleManager.shieldBreaker.initialized
        && super.moduleManager.shieldBreaker.isActive());
  }

  public boolean isActive3() {
    return super.protectedString.matchesProtectedCharSeque(StringTable.STR_CLICKAIMASSIST);
  }

  public boolean isActive4() {
    return true;
  }

  @Override
  public float getFloat() {
    return 130.0F;
  }
}
