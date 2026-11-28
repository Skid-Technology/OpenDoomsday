package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.autodrain.AutoDrainMode1_13;
import com.doomsdayclient.module.combat.autodrain.AutoDrainMode1_14;
import com.doomsdayclient.module.combat.autodrain.AutoDrainMode1_17;
import com.doomsdayclient.module.combat.autodrain.AutoDrainMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class AutoDrain extends ClientModule {
  public final BooleanSetting autoDrain;
  public final BooleanSetting autoSwap;
  public final BooleanSetting instantSwap;
  public IntSetting delay;
  public final FloatSetting fov;
  public final FloatSetting reach;
  public final ModeSetting aim;
  public FloatSetting speed2;
  public final BooleanSetting useWaterOrLava;
  public final BooleanSetting whenUseHand;
  public IntSetting keepLavaTicks;
  public static final int COUNT = 9;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static AutoDrain getAutoDrain(ModuleManager moduleManager2) {
    return new AutoDrain(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoDrain moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoDrain) createObject(AutoDrainMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoDrain) createObject(AutoDrainMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoDrain) createObject(AutoDrainMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoDrain) createObject(AutoDrainMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoDrain.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AutoDrain(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTODRAIN, (byte) 3);
    BooleanSetting autoDrain2 = this.getBooleanSetting(StringTable.STR_INSTANTCLICK);

    autoDrain2.protectedString2 = StringTable.STR_INSTANT_CLICK;
    this.autoDrain = autoDrain2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_AUTOSWAP);

    booleanSetting3.protectedString2 = StringTable.STR_AUTO_SWAP;
    this.autoSwap = booleanSetting3.appendBoolean(true);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_INSTANTSWAP);

    booleanSetting4.protectedString2 = StringTable.STR_INSTANT_SWAP;
    this.instantSwap = booleanSetting4.build(this.autoSwap, true);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY)).size = 0;
    intSetting.length = 400;
    this.delay = intSetting.appendInt(0);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_FOV2)).z = 10.0F;
    floatSetting.width = 90.0F;
    FloatSetting floatSetting3 = floatSetting.appendFloat(70.0F);

    floatSetting3.protectedString4 = StringTable.STR_INFINITY;
    this.fov = floatSetting3.withFloat(90.0F);
    FloatSetting floatSetting4;
    (floatSetting4 = this.getFloatSetting(StringTable.STR_REACH)).z = 2.0F;
    floatSetting4.width = 5.0F;
    this.reach = floatSetting4.appendFloat(4.5F);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_AIM);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_INSTANT, StringTable.STR_WIND};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting aim2;
    (aim2 = modeSetting2.appendInt(0)).visible = true;
    aim2.initialized = true;
    this.aim = aim2;
    FloatSetting floatSetting5;
    (floatSetting5 = this.getFloatSetting(StringTable.STR_SPEED)).z = 3.0F;
    floatSetting5.width = 8.0F;
    this.speed2 = floatSetting5.appendFloat(4.0F).build(this.aim, 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_USEWATERORLAVA);

    booleanSetting5.protectedString2 = StringTable.STR_USE_WATER_OR_LAVA_BUCKETS;
    this.useWaterOrLava = booleanSetting5.appendBoolean(true).appendByte((byte) 1);
    this.whenUseHand =
        this.getBooleanSetting(StringTable.STR_WHEN_USE_HAND)
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_ATTACK_WHEN_EATING_DRINKING_BLOCKI)
            .appendByte((byte) 1);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_KEEPLAVATICKS)).size = 0;
    intSetting2.length = 8;
    IntSetting intSetting4 =
        intSetting2
            .appendInt(0)
            .appendByte((byte) 1)
            .build(this.useWaterOrLava, true)
            .build(this.autoDrain, false)
            .withInt(8);

    intSetting4.protectedString4 = StringTable.STR_KEEP_ALWAYS;
    this.keepLavaTicks = intSetting4.withProtectedString(StringTable.STR_KEEP_LAVA_TICKS);
  }

  public AutoDrain(AutoDrain autoDrain2) {
    super(autoDrain2);
    BooleanSetting autoDrain3 = this.getBooleanSetting(StringTable.STR_INSTANTCLICK);

    autoDrain3.protectedString2 = StringTable.STR_INSTANT_CLICK;
    this.autoDrain = autoDrain3;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_AUTOSWAP);

    booleanSetting3.protectedString2 = StringTable.STR_AUTO_SWAP;
    this.autoSwap = booleanSetting3.appendBoolean(true);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_INSTANTSWAP);

    booleanSetting4.protectedString2 = StringTable.STR_INSTANT_SWAP;
    this.instantSwap = booleanSetting4.build(this.autoSwap, true);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY)).size = 0;
    intSetting.length = 400;
    this.delay = intSetting.appendInt(0);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_FOV2)).z = 10.0F;
    floatSetting.width = 90.0F;
    FloatSetting floatSetting3 = floatSetting.appendFloat(70.0F);

    floatSetting3.protectedString4 = StringTable.STR_INFINITY;
    this.fov = floatSetting3.withFloat(90.0F);
    FloatSetting floatSetting4;
    (floatSetting4 = this.getFloatSetting(StringTable.STR_REACH)).z = 2.0F;
    floatSetting4.width = 5.0F;
    this.reach = floatSetting4.appendFloat(4.5F);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_AIM);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_INSTANT, StringTable.STR_WIND};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting aim2;
    (aim2 = modeSetting2.appendInt(0)).visible = true;
    aim2.initialized = true;
    this.aim = aim2;
    FloatSetting floatSetting5;
    (floatSetting5 = this.getFloatSetting(StringTable.STR_SPEED)).z = 3.0F;
    floatSetting5.width = 8.0F;
    this.speed2 = floatSetting5.appendFloat(4.0F).build(this.aim, 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_USEWATERORLAVA);

    booleanSetting5.protectedString2 = StringTable.STR_USE_WATER_OR_LAVA_BUCKETS;
    this.useWaterOrLava = booleanSetting5.appendBoolean(true).appendByte((byte) 1);
    this.whenUseHand =
        this.getBooleanSetting(StringTable.STR_WHEN_USE_HAND)
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_ATTACK_WHEN_EATING_DRINKING_BLOCKI)
            .appendByte((byte) 1);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_KEEPLAVATICKS)).size = 0;
    intSetting2.length = 8;
    IntSetting intSetting4 =
        intSetting2
            .appendInt(0)
            .appendByte((byte) 1)
            .build(this.useWaterOrLava, true)
            .build(this.autoDrain, false)
            .withInt(8);

    intSetting4.protectedString4 = StringTable.STR_KEEP_ALWAYS;
    this.keepLavaTicks = intSetting4.withProtectedString(StringTable.STR_KEEP_LAVA_TICKS);
  }

  public boolean isActive() {
    AutoDrain autoDrain2;
    return (((autoDrain2 = (AutoDrain) this.append()) != null) && (autoDrain2.isActive()));
  }
}
