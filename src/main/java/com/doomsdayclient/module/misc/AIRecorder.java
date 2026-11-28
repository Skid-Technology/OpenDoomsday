package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.airecorder.AIRecorderMode1_17;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class AIRecorder extends ClientModule {
  public final BooleanSetting aIRecorder =
      this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
  public final BooleanSetting mobs =
      this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(false);
  public final BooleanSetting animals =
      this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false);
  public final BooleanSetting externalAIM =
      this.getBooleanSetting(StringTable.STR_EXTERNAL_AIM).appendBoolean(false);
  public final FloatSetting range2;
  public final FloatSetting accuracyRect;
  public final BooleanSetting debugRect;

  public static AIRecorder getAIRecorder(ModuleManager moduleManager2) {
    return new AIRecorder(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AIRecorder moduleFactory3 = null;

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
        moduleFactory3 = (AIRecorder) createObject(AIRecorderMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AIRecorder.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AIRecorder(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AIRECORDER, (byte) 5);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_RANGE)).z = 1.0F;
    floatSetting.width = 6.0F;
    this.range2 = floatSetting.appendFloat(4.0F);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_ACCURACYRECT)).z = 0.1F;
    floatSetting2.width = 1.0F;
    this.accuracyRect = floatSetting2.appendFloat(0.75F);
    this.debugRect = this.getBooleanSetting(StringTable.STR_DEBUGRECT).appendBoolean(false);
  }

  public AIRecorder(AIRecorder aIRecorder2) {
    super(aIRecorder2);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_RANGE)).z = 1.0F;
    floatSetting.width = 6.0F;
    this.range2 = floatSetting.appendFloat(4.0F);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_ACCURACYRECT)).z = 0.1F;
    floatSetting2.width = 1.0F;
    this.accuracyRect = floatSetting2.appendFloat(0.75F);
    this.debugRect = this.getBooleanSetting(StringTable.STR_DEBUGRECT).appendBoolean(false);
  }

  public AIRecorder append() {
    return (AIRecorder) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
