package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.event.listener.OnLiquidCollisionBoundsListener;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.waterwalk.WaterWalkMode1_13;
import com.doomsdayclient.module.movement.waterwalk.WaterWalkMode1_14;
import com.doomsdayclient.module.movement.waterwalk.WaterWalkMode1_17;
import com.doomsdayclient.module.movement.waterwalk.WaterWalkMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class WaterWalk extends ClientModule {
  public BooleanSetting waterWalk;
  public DoubleSetting offset;
  public static int index = 0;
  public static int count = 1;
  public static int size = 2;
  public static int length = 3;
  public static int capacity = 4;
  public final ModeSetting mode;
  public final DoubleSetting upSpeed;
  public final DoubleSetting downSpeed;

  public static WaterWalk getWaterWalk(ModuleManager moduleManager2) {
    return new WaterWalk(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public WaterWalk(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_WATERWALK, (byte) 2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_USEHALFBLOCK);

    booleanSetting3.protectedString2 = StringTable.STR_HALF_WATER_BLOCK;
    this.waterWalk = booleanSetting3.appendBoolean(true);
    DoubleSetting offset2;
    (offset2 = this.getDoubleSetting(StringTable.STR_OFFSET).appendDouble(0.001)).minX = 0.001;
    offset2.z = 0.5;
    this.offset = offset2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_SOLID,
          StringTable.STR_JUMP,
          StringTable.STR_BIGJUMP,
          StringTable.STR_MATRIX,
          StringTable.STR_MATRIXSPEED
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting mode2;
    (mode2 = modeSetting2.appendInt(0)).visible = true;
    this.mode = mode2;
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_UPSPEED).appendDouble(7.999)).minX =
        0.22;
    doubleSetting.z = 7.999;
    this.upSpeed = doubleSetting.build(this.mode, capacity);
    DoubleSetting doubleSetting2;
    (doubleSetting2 = this.getDoubleSetting(StringTable.STR_DOWNSPEED).appendDouble(1.459)).minX =
        0.22;
    doubleSetting2.z = 7.999;
    this.downSpeed = doubleSetting2.build(this.mode, capacity);
  }

  public WaterWalk(WaterWalk waterWalk2) {
    super(waterWalk2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_USEHALFBLOCK);

    booleanSetting3.protectedString2 = StringTable.STR_HALF_WATER_BLOCK;
    this.waterWalk = booleanSetting3.appendBoolean(true);
    DoubleSetting offset2;
    (offset2 = this.getDoubleSetting(StringTable.STR_OFFSET).appendDouble(0.001)).minX = 0.001;
    offset2.z = 0.5;
    this.offset = offset2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_SOLID,
          StringTable.STR_JUMP,
          StringTable.STR_BIGJUMP,
          StringTable.STR_MATRIX,
          StringTable.STR_MATRIXSPEED
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting mode2;
    (mode2 = modeSetting2.appendInt(0)).visible = true;
    this.mode = mode2;
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_UPSPEED).appendDouble(7.999)).minX =
        0.22;
    doubleSetting.z = 7.999;
    this.upSpeed = doubleSetting.build(this.mode, capacity);
    DoubleSetting doubleSetting2;
    (doubleSetting2 = this.getDoubleSetting(StringTable.STR_DOWNSPEED).appendDouble(1.459)).minX =
        0.22;
    doubleSetting2.z = 7.999;
    this.downSpeed = doubleSetting2.build(this.mode, capacity);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    WaterWalk moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (WaterWalk) createObject(WaterWalkMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (WaterWalk) createObject(WaterWalkMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (WaterWalk) createObject(WaterWalkMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (WaterWalk) createObject(WaterWalkMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(WaterWalk.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public Object[] createObjectArray(
      OnLiquidCollisionBoundsListener onLiquidCollisionBoundsListener,
      Object value,
      Object value2,
      Object value3,
      Object value4) {
    WaterWalk waterWalk2;
    return (waterWalk2 = this.append()) != null
        ? waterWalk2.createObjectArray(
            onLiquidCollisionBoundsListener, value, value2, value3, value4)
        : null;
  }

  public void setObject7(Object object7) {
    WaterWalk waterWalk2;
    if ((waterWalk2 = this.append()) != null) {
      waterWalk2.setObject7(object7);
    }
  }

  public boolean[] createBooleanArray(Object value, Object value2) {
    WaterWalk waterWalk2;
    return (waterWalk2 = this.append()) != null
        ? waterWalk2.createBooleanArray(value, value2)
        : null;
  }

  public Object createObject(Object value) {
    WaterWalk waterWalk2;
    return (waterWalk2 = this.append()) != null ? waterWalk2.createObject(value) : null;
  }

  public boolean[] getBooleanArray(Object value) {
    WaterWalk waterWalk2;
    return (waterWalk2 = this.append()) != null ? waterWalk2.getBooleanArray(value) : null;
  }

  public WaterWalk append() {
    return (WaterWalk) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
