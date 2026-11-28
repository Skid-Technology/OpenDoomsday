package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.nobadeffects.NoBadEffectsMode1_15;
import com.doomsdayclient.module.render.nobadeffects.NoBadEffectsMode1_15_2;
import com.doomsdayclient.module.render.nobadeffects.NoBadEffectsMode1_17;
import com.doomsdayclient.module.render.nobadeffects.NoBadEffectsMode1_8_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.text.StringTable;

public class NoBadEffects extends ClientModule {
  public BooleanSetting noBadEffects =
      this.getBooleanSetting(StringTable.STR_NAUSEA).appendBoolean(true);
  public BooleanSetting blind = this.getBooleanSetting(StringTable.STR_BLIND).appendBoolean(true);
  public BooleanSetting wither = this.getBooleanSetting(StringTable.STR_WITHER).appendBoolean(true);
  public BooleanSetting darkness =
      this.getBooleanSetting(StringTable.STR_DARKNESS).appendBoolean(true);
  public MultiSelectSetting multiSelectSetting = this.getMultiSelectSetting(StringTable.STR_EMPTY4);
  public BooleanSetting removeEffects;

  public NoBadEffects(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOBADEFFECTS, (byte) 6);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_REMOVEEFFECTS);

    booleanSetting3.protectedString2 = StringTable.STR_REMOVE_EFFECTS;
    this.removeEffects = booleanSetting3.appendBoolean(false);
  }

  public NoBadEffects(NoBadEffects noBadEffects2) {
    super(noBadEffects2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_REMOVEEFFECTS);

    booleanSetting3.protectedString2 = StringTable.STR_REMOVE_EFFECTS;
    this.removeEffects = booleanSetting3.appendBoolean(false);
  }

  public static NoBadEffects getNoBadEffects(ModuleManager moduleManager2) {
    return new NoBadEffects(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoBadEffects moduleFactory3 = null;
    MinecraftVersion minecraftVersion = super.moduleManager.clientState.minecraftVersion;

    try {
      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (NoBadEffects) createObject(NoBadEffectsMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoBadEffects) createObject(NoBadEffects1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoBadEffects) createObject(NoBadEffects1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (NoBadEffects) createObject(NoBadEffects1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_15_1)) {
        moduleFactory3 = (NoBadEffects) createObject(NoBadEffectsMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15_2, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoBadEffects) createObject(NoBadEffectsMode1_15_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoBadEffects) createObject(NoBadEffectsMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoBadEffects.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public NoBadEffects append() {
    return (NoBadEffects) super.append();
  }

  public boolean supportsObject(Object value, Object value2) {
    NoBadEffects noBadEffects2;
    return (((noBadEffects2 = this.append()) != null)
        && (noBadEffects2.supportsObject(value, value2)));
  }

  public void execute2() {
    NoBadEffects noBadEffects2;
    if ((noBadEffects2 = this.append()) != null) {
      noBadEffects2.execute2();
    }
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
