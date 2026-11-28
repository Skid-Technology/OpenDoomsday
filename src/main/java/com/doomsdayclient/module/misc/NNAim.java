package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.nnaim.NNAimMode1_17;
import com.doomsdayclient.setting.BlockListSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class NNAim extends ClientModule {
  public final BooleanSetting nNAim =
      this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
  public final BooleanSetting mobs =
      this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(false);
  public final BooleanSetting animals =
      this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false);
  public final FloatSetting range2;
  public final FloatSetting accuracyRect;
  public final BooleanSetting debugRect;
  public final BlockListSetting path;

  public static NNAim getNNAim(ModuleManager moduleManager2) {
    return new NNAim(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NNAim moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (!super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
          && !minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
          && !minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
          && minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NNAim) createObject(NNAimMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NNAim.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private NNAim(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NNAIM, (byte) 5);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_RANGE)).z = 1.0F;
    floatSetting.width = 6.0F;
    this.range2 = floatSetting.appendFloat(4.0F);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_ACCURACYRECT)).z = 0.1F;
    floatSetting2.width = 1.0F;
    this.accuracyRect = floatSetting2.appendFloat(0.75F);
    this.debugRect = this.getBooleanSetting(StringTable.STR_DEBUGRECT).appendBoolean(false);
    this.path = this.getBlockListSetting(StringTable.STR_PATH);
  }

  public NNAim(NNAim nNAim2) {
    super(nNAim2);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_RANGE)).z = 1.0F;
    floatSetting.width = 6.0F;
    this.range2 = floatSetting.appendFloat(4.0F);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_ACCURACYRECT)).z = 0.1F;
    floatSetting2.width = 1.0F;
    this.accuracyRect = floatSetting2.appendFloat(0.75F);
    this.debugRect = this.getBooleanSetting(StringTable.STR_DEBUGRECT).appendBoolean(false);
    this.path = this.getBlockListSetting(StringTable.STR_PATH);
  }

  public NNAim append() {
    return (NNAim) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
