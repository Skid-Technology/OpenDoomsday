package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.fakelag.FakeLagMode1_13;
import com.doomsdayclient.module.player.fakelag.FakeLagMode1_14;
import com.doomsdayclient.module.player.fakelag.FakeLagMode1_17;
import com.doomsdayclient.module.player.fakelag.FakeLagMode1_8_9;
import com.doomsdayclient.module.player.fakelag.FakeLagMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class FakeLag extends ClientModule {
  public static final int COUNT = -443322;
  public ModeSetting fakeLag;
  public RangeIntSetting latencyDelay;
  public RangeIntSetting latencyInboundDelay;
  public RangeIntSetting blinkDelay;
  public BooleanSetting stopOnHurt;
  public BooleanSetting stopOnAttack;
  public BooleanSetting stopWhenEating;
  public BooleanSetting stopWhenInventoryClicking;
  public BooleanSetting renderSelf;
  public MultiSelectSetting conditions;
  public BooleanSetting bRange;
  public PrecisionFloatSetting range2;

  public FakeLag(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_FAKELAG, (byte) 1);
    ModeSetting fakeLag2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_LATENCY, StringTable.STR_BLINK};

    fakeLag2.protectedStrings = protectedStrings2;
    fakeLag2.visible = true;
    this.fakeLag = fakeLag2;
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_LATENCYDELAY).append(50, 50))
            .capacity =
        25;
    rangeIntSetting.offset = 2000;
    this.latencyDelay =
        rangeIntSetting.withProtectedString(StringTable.STR_DELAY).build(this.fakeLag, 0);
    RangeIntSetting rangeIntSetting2;
    (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_LATENCYINBOUNDDELAY).append(0, 0))
            .capacity =
        0;
    rangeIntSetting2.offset = 2000;
    this.latencyInboundDelay =
        rangeIntSetting2
            .withProtectedString(StringTable.STR_INBOUND_DELAY)
            .build(this.fakeLag, 0)
            .appendByte((byte) 1);
    RangeIntSetting rangeIntSetting3;
    (rangeIntSetting3 = this.getRangeIntSetting(StringTable.STR_BLINKDELAY).append(50, 50))
            .capacity =
        25;
    rangeIntSetting3.offset = 800;
    this.blinkDelay =
        rangeIntSetting3.withProtectedString(StringTable.STR_DELAY).build(this.fakeLag, 1);
    BooleanSetting stopOnHurt2 =
        this.getBooleanSetting(StringTable.STR_STOPONHURT).appendBoolean(false);

    stopOnHurt2.protectedString2 = StringTable.STR_STOP_ON_HURT;
    this.stopOnHurt = stopOnHurt2;
    BooleanSetting stopOnAttack2 =
        this.getBooleanSetting(StringTable.STR_STOPONATTACK).appendBoolean(false);

    stopOnAttack2.protectedString2 = StringTable.STR_STOP_ON_ATTACK;
    this.stopOnAttack = stopOnAttack2;
    BooleanSetting stopWhenEating2 =
        this.getBooleanSetting(StringTable.STR_STOPWHENEATING).appendBoolean(true);

    stopWhenEating2.protectedString2 = StringTable.STR_STOP_WHEN_EATING;
    this.stopWhenEating = stopWhenEating2;
    BooleanSetting booleanSetting6 =
        this.getBooleanSetting(StringTable.protectedString35).appendBoolean(true);

    booleanSetting6.protectedString2 = StringTable.STR_STOP_WHEN_INVENTORY_CLICKING;
    this.stopWhenInventoryClicking = booleanSetting6.appendByte((byte) 1);
    BooleanSetting renderSelf2 =
        this.getBooleanSetting(StringTable.STR_RENDERSELF).appendBoolean(true);

    renderSelf2.protectedString2 = StringTable.STR_RENDER_SELF;
    this.renderSelf = renderSelf2;
    this.conditions = this.getMultiSelectSetting(StringTable.STR_CONDITIONS);
    BooleanSetting bRange2 = this.getBooleanSetting(StringTable.STR_BRANGE).appendBoolean(false);

    bRange2.protectedString2 = StringTable.STR_RANGE;
    this.bRange = bRange2;
    PrecisionFloatSetting precisionFloatSett;
    (precisionFloatSett = this.getPrecisionFloatSett(StringTable.STR_RANGE)).height = 0.0F;
    precisionFloatSett.yaw = 10.0F;
    this.range2 =
        precisionFloatSett
            .append(0.0F, 6.0F)
            .appendFloat(0.75F)
            .appendProtectedString2(StringTable.STR_EMPTY4)
            .append(this.bRange, true);
  }

  public FakeLag(FakeLag fakeLag2) {
    super(fakeLag2);
    ModeSetting fakeLag3 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_LATENCY, StringTable.STR_BLINK};

    fakeLag3.protectedStrings = protectedStrings2;
    fakeLag3.visible = true;
    this.fakeLag = fakeLag3;
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_LATENCYDELAY).append(50, 50))
            .capacity =
        25;
    rangeIntSetting.offset = 2000;
    this.latencyDelay =
        rangeIntSetting.withProtectedString(StringTable.STR_DELAY).build(this.fakeLag, 0);
    RangeIntSetting rangeIntSetting2;
    (rangeIntSetting2 = this.getRangeIntSetting(StringTable.STR_LATENCYINBOUNDDELAY).append(0, 0))
            .capacity =
        0;
    rangeIntSetting2.offset = 2000;
    this.latencyInboundDelay =
        rangeIntSetting2
            .withProtectedString(StringTable.STR_INBOUND_DELAY)
            .build(this.fakeLag, 0)
            .appendByte((byte) 1);
    RangeIntSetting rangeIntSetting3;
    (rangeIntSetting3 = this.getRangeIntSetting(StringTable.STR_BLINKDELAY).append(50, 50))
            .capacity =
        25;
    rangeIntSetting3.offset = 800;
    this.blinkDelay =
        rangeIntSetting3.withProtectedString(StringTable.STR_DELAY).build(this.fakeLag, 1);
    BooleanSetting stopOnHurt2 =
        this.getBooleanSetting(StringTable.STR_STOPONHURT).appendBoolean(false);

    stopOnHurt2.protectedString2 = StringTable.STR_STOP_ON_HURT;
    this.stopOnHurt = stopOnHurt2;
    BooleanSetting stopOnAttack2 =
        this.getBooleanSetting(StringTable.STR_STOPONATTACK).appendBoolean(false);

    stopOnAttack2.protectedString2 = StringTable.STR_STOP_ON_ATTACK;
    this.stopOnAttack = stopOnAttack2;
    BooleanSetting stopWhenEating2 =
        this.getBooleanSetting(StringTable.STR_STOPWHENEATING).appendBoolean(true);

    stopWhenEating2.protectedString2 = StringTable.STR_STOP_WHEN_EATING;
    this.stopWhenEating = stopWhenEating2;
    BooleanSetting booleanSetting6 =
        this.getBooleanSetting(StringTable.protectedString35).appendBoolean(true);

    booleanSetting6.protectedString2 = StringTable.STR_STOP_WHEN_INVENTORY_CLICKING;
    this.stopWhenInventoryClicking = booleanSetting6.appendByte((byte) 1);
    BooleanSetting renderSelf2 =
        this.getBooleanSetting(StringTable.STR_RENDERSELF).appendBoolean(true);

    renderSelf2.protectedString2 = StringTable.STR_RENDER_SELF;
    this.renderSelf = renderSelf2;
    this.conditions = this.getMultiSelectSetting(StringTable.STR_CONDITIONS);
    BooleanSetting bRange2 = this.getBooleanSetting(StringTable.STR_BRANGE).appendBoolean(false);

    bRange2.protectedString2 = StringTable.STR_RANGE;
    this.bRange = bRange2;
    PrecisionFloatSetting precisionFloatSett;
    (precisionFloatSett = this.getPrecisionFloatSett(StringTable.STR_RANGE)).height = 0.0F;
    precisionFloatSett.yaw = 10.0F;
    this.range2 =
        precisionFloatSett
            .append(0.0F, 6.0F)
            .appendFloat(0.75F)
            .appendProtectedString2(StringTable.STR_EMPTY4)
            .append(this.bRange, true);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static FakeLag getFakeLag(ModuleManager moduleManager2) {
    return new FakeLag(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    FakeLag moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (FakeLag) createObject(FakeLagMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (FakeLag) createObject(FakeLagMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (FakeLag) createObject(FakeLagMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (FakeLag) createObject(FakeLagMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (FakeLag) createObject(FakeLagMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(FakeLag.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}
