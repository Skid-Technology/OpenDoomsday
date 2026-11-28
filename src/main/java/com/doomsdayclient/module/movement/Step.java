package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.step.StepMode1_13;
import com.doomsdayclient.module.movement.step.StepMode1_14;
import com.doomsdayclient.module.movement.step.StepMode1_17;
import com.doomsdayclient.module.movement.step.StepMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Step extends ClientModule {
  public static int index = 0;
  public static int count = 1;
  public static int size = 2;
  public ModeSetting step;
  public BooleanSetting customPackets;
  public IntSetting predictTicks;
  public IntSetting delay;
  public DoubleSetting height;
  public DoubleSetting boostDist;
  public BooleanSetting postSend;
  public BooleanSetting onlyOnGround;
  public BooleanSetting correctOnGround;

  public static Step getStep(ModuleManager moduleManager2) {
    return new Step(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Step moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Step) createObject(StepMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Step) createObject(StepMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Step) createObject(StepMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Step) createObject(StepMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Step.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public Step(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_STEP, (byte) 2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_VANILLA, StringTable.STR_NCP, StringTable.STR_MATRIX
        };

    modeSetting2.protectedStrings = protectedStrings2;
    this.step = modeSetting2.appendInt(count);
    this.customPackets = this.getBooleanSetting(StringTable.STR_CUSTOMPACKETS).appendBoolean(true);
    IntSetting predictTicks2;
    (predictTicks2 = this.getIntSetting(StringTable.STR_PREDICTTICKS).appendInt(2)).size = 0;
    predictTicks2.length = 10;
    this.predictTicks = predictTicks2;
    IntSetting delay2;
    (delay2 = this.getIntSetting(StringTable.STR_DELAY).appendInt(50)).size = 0;
    delay2.length = 50;
    this.delay = delay2;
    DoubleSetting height2;
    (height2 = this.getDoubleSetting(StringTable.STR_HEIGHT).appendDouble(1.25)).minX = 0.6;
    height2.z = 3.0;
    this.height = height2;
    DoubleSetting boostDist2;
    (boostDist2 = this.getDoubleSetting(StringTable.STR_BOOSTDIST).appendDouble(0.0)).minX = 0.0;
    boostDist2.z = 0.15;
    this.boostDist = boostDist2;
    this.postSend = this.getBooleanSetting(StringTable.STR_POSTSEND).appendBoolean(false);
    this.onlyOnGround = this.getBooleanSetting(StringTable.STR_ONLYONGROUND).appendBoolean(false);
    this.correctOnGround =
        this.getBooleanSetting(StringTable.STR_CORRECTONGROUND)
            .appendBoolean(true)
            .appendByte((byte) 1);
  }

  public Step(Step step2) {
    super(step2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_VANILLA, StringTable.STR_NCP, StringTable.STR_MATRIX
        };

    modeSetting2.protectedStrings = protectedStrings2;
    this.step = modeSetting2.appendInt(count);
    this.customPackets = this.getBooleanSetting(StringTable.STR_CUSTOMPACKETS).appendBoolean(true);
    IntSetting predictTicks2;
    (predictTicks2 = this.getIntSetting(StringTable.STR_PREDICTTICKS).appendInt(2)).size = 0;
    predictTicks2.length = 10;
    this.predictTicks = predictTicks2;
    IntSetting delay2;
    (delay2 = this.getIntSetting(StringTable.STR_DELAY).appendInt(50)).size = 0;
    delay2.length = 50;
    this.delay = delay2;
    DoubleSetting height2;
    (height2 = this.getDoubleSetting(StringTable.STR_HEIGHT).appendDouble(1.25)).minX = 0.6;
    height2.z = 3.0;
    this.height = height2;
    DoubleSetting boostDist2;
    (boostDist2 = this.getDoubleSetting(StringTable.STR_BOOSTDIST).appendDouble(0.0)).minX = 0.0;
    boostDist2.z = 0.15;
    this.boostDist = boostDist2;
    this.postSend = this.getBooleanSetting(StringTable.STR_POSTSEND).appendBoolean(false);
    this.onlyOnGround = this.getBooleanSetting(StringTable.STR_ONLYONGROUND).appendBoolean(false);
    this.correctOnGround =
        this.getBooleanSetting(StringTable.STR_CORRECTONGROUND)
            .appendBoolean(true)
            .appendByte((byte) 1);
  }

  @Override
  public void setObject(Object object) {
    Step step2;
    if ((step2 = this.append()) != null) {
      step2.setObject(object);
    }
  }

  @Override
  public void applyObject(Object value) {
    Step step2;
    if ((step2 = this.append()) != null) {
      step2.applyObject(value);
    }
  }

  public void setObject7(Object object7) {
    Step step2;
    if ((step2 = this.append()) != null) {
      step2.setObject7(object7);
    }
  }

  public Step append() {
    return (Step) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
