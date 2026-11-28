package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.targetpearl.TargetPearlMode1_13;
import com.doomsdayclient.module.combat.targetpearl.TargetPearlMode1_14;
import com.doomsdayclient.module.combat.targetpearl.TargetPearlMode1_17;
import com.doomsdayclient.module.combat.targetpearl.TargetPearlMode1_21;
import com.doomsdayclient.module.combat.targetpearl.TargetPearlMode1_8_9;
import com.doomsdayclient.module.combat.targetpearl.TargetPearlMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class TargetPearl extends ClientModule {
  public ModeSetting targetPearl;
  public BooleanSetting booleanSetting2;
  public BooleanSetting considerPlayerSpeed;
  public FloatSetting fov;
  public BooleanSetting aimAfterThrow;
  public RangeIntSetting delay;
  public final ModeSetting aim;
  public FloatSetting speed2;
  public UiRenderHelper uiRenderHelper;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static TargetPearl getTargetPearl(ModuleManager moduleManager2) {
    return new TargetPearl(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    TargetPearl moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (TargetPearl) createObject(TargetPearlMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (TargetPearl) createObject(TargetPearlMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (TargetPearl) createObject(TargetPearlMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (TargetPearl) createObject(TargetPearlMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_20_6)) {
        moduleFactory3 = (TargetPearl) createObject(TargetPearlMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, MinecraftVersion.V26_3)) {
        moduleFactory3 = (TargetPearl) createObject(TargetPearlMode1_21.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(TargetPearl.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private TargetPearl(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_TARGETPEARL, (byte) 3);
    ModeSetting targetPearl2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_AUTO, StringTable.STR_MANUAL};

    targetPearl2.protectedStrings = protectedStrings2;
    targetPearl2.visible = true;
    targetPearl2.initialized = true;
    this.targetPearl = targetPearl2;
    this.booleanSetting2 = this.getBooleanSetting(StringTable.STR_1_21_22);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_CONSIDERPLAYERSPEED);

    booleanSetting4.protectedString2 = StringTable.STR_CONSIDER_YOUR_SPEED;
    this.considerPlayerSpeed = booleanSetting4.appendBoolean(true);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_FOV2)).z = 10.0F;
    floatSetting.width = 50.0F;
    this.fov = floatSetting.appendFloat(25.0F).build(this.targetPearl, 1);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_AIMAFTERTHROW);

    booleanSetting6.protectedString2 = StringTable.STR_AIM_AFTER_THROW;
    this.aimAfterThrow = booleanSetting6.appendByte((byte) 1);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 0;
    rangeIntSetting.offset = 1000;
    this.delay = rangeIntSetting.append(200, 400).build(this.targetPearl, 0);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_AIM);
    protectedStrings2 = new ProtectedString[] {StringTable.STR_INSTANT, StringTable.STR_WIND};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.appendInt(0)).visible = true;
    modeSetting3.initialized = true;
    this.aim = modeSetting3.build(this.targetPearl, 0);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_SPEED)).z = 3.0F;
    floatSetting2.width = 8.0F;
    this.speed2 = floatSetting2.appendFloat(4.0F).build(this.targetPearl, 0).build(this.aim, 1);
  }

  public TargetPearl(TargetPearl targetPearl2) {
    super(targetPearl2);
    ModeSetting targetPearl3 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_AUTO, StringTable.STR_MANUAL};

    targetPearl3.protectedStrings = protectedStrings2;
    targetPearl3.visible = true;
    targetPearl3.initialized = true;
    this.targetPearl = targetPearl3;
    this.booleanSetting2 = this.getBooleanSetting(StringTable.STR_1_21_22);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_CONSIDERPLAYERSPEED);

    booleanSetting4.protectedString2 = StringTable.STR_CONSIDER_YOUR_SPEED;
    this.considerPlayerSpeed = booleanSetting4.appendBoolean(true);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_FOV2)).z = 10.0F;
    floatSetting.width = 50.0F;
    this.fov = floatSetting.appendFloat(25.0F).build(this.targetPearl, 1);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_AIMAFTERTHROW);

    booleanSetting6.protectedString2 = StringTable.STR_AIM_AFTER_THROW;
    this.aimAfterThrow = booleanSetting6.appendByte((byte) 1);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 0;
    rangeIntSetting.offset = 1000;
    this.delay = rangeIntSetting.append(200, 400).build(this.targetPearl, 0);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_AIM);
    protectedStrings2 = new ProtectedString[] {StringTable.STR_INSTANT, StringTable.STR_WIND};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.appendInt(0)).visible = true;
    modeSetting3.initialized = true;
    this.aim = modeSetting3.build(this.targetPearl, 0);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_SPEED)).z = 3.0F;
    floatSetting2.width = 8.0F;
    this.speed2 = floatSetting2.appendFloat(4.0F).build(this.targetPearl, 0).build(this.aim, 1);
  }

  public boolean isActive() {
    TargetPearl targetPearl2;
    return (((targetPearl2 = (TargetPearl) this.append()) != null) && (targetPearl2.isActive()));
  }
}
