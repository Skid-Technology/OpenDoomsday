package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.safewalk.SafeWalkMode1_13_1;
import com.doomsdayclient.module.movement.safewalk.SafeWalkMode1_14;
import com.doomsdayclient.module.movement.safewalk.SafeWalkMode1_17;
import com.doomsdayclient.module.movement.safewalk.SafeWalkMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class SafeWalk extends ClientModule {
  public BooleanSetting safeWalk = this.getBooleanSetting(StringTable.protectedString34);
  public FloatSetting predict;
  public BooleanSetting safeJump;
  public BooleanSetting allowKnockback;
  public DoubleSetting maxHeight;
  public DoubleSetting distance2;
  public BooleanSetting onlyBlocks;
  public BooleanSetting onlyMovingBackwards;

  public static SafeWalk getSafeWalk(ModuleManager moduleManager2) {
    return new SafeWalk(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    SafeWalk moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (SafeWalk) createObject(SafeWalkMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (SafeWalk) createObject(SafeWalkMode1_13_1.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (SafeWalk) createObject(SafeWalkMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (SafeWalk) createObject(SafeWalkMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(SafeWalk.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public SafeWalk(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_SAFEWALK, (byte) 2);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_PREDICT)).z = 1.0F;
    floatSetting.width = 3.0F;
    this.predict = floatSetting.appendFloat(1.0F).appendByte((byte) 1).append2(this.safeWalk, true);
    BooleanSetting safeJump2 = this.getBooleanSetting(StringTable.STR_SAFEJUMP);

    safeJump2.protectedString2 = StringTable.STR_SAFE_JUMP;
    this.safeJump = safeJump2;
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_ALLOWKNOCKBACK).appendByte((byte) 1);

    booleanSetting3.protectedString2 = StringTable.STR_ALLOW_KNOCKBACK;
    this.allowKnockback = booleanSetting3.build(this.safeJump, true);
    DoubleSetting doubleSetting2 = this.getDoubleSetting(StringTable.STR_MAXHEIGHT);

    doubleSetting2.protectedString2 = StringTable.STR_MAX_HEIGHT;
    DoubleSetting maxHeight2;
    (maxHeight2 = doubleSetting2.appendDouble(0.95)).minX = 0.125;
    maxHeight2.z = 4.0;
    this.maxHeight = maxHeight2;
    DoubleSetting distance22;
    (distance22 = this.getDoubleSetting(StringTable.STR_DISTANCE).appendDouble(0.0)).minX = 0.0;
    distance22.z = 0.3;
    this.distance2 = distance22;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_ONLYBLOCKS);

    booleanSetting4.protectedString2 = StringTable.STR_ONLY_HOLD_BLOCKS;
    this.onlyBlocks = booleanSetting4.appendByte((byte) 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.protectedString28);

    booleanSetting5.protectedString2 = StringTable.STR_ONLY_MOVING_BACKWARDS;
    this.onlyMovingBackwards = booleanSetting5.appendByte((byte) 1);
  }

  public SafeWalk(SafeWalk safeWalk2) {
    super(safeWalk2);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_PREDICT)).z = 1.0F;
    floatSetting.width = 3.0F;
    this.predict = floatSetting.appendFloat(1.0F).appendByte((byte) 1).append2(this.safeWalk, true);
    BooleanSetting safeJump2 = this.getBooleanSetting(StringTable.STR_SAFEJUMP);

    safeJump2.protectedString2 = StringTable.STR_SAFE_JUMP;
    this.safeJump = safeJump2;
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_ALLOWKNOCKBACK).appendByte((byte) 1);

    booleanSetting3.protectedString2 = StringTable.STR_ALLOW_KNOCKBACK;
    this.allowKnockback = booleanSetting3.build(this.safeJump, true);
    DoubleSetting doubleSetting2 = this.getDoubleSetting(StringTable.STR_MAXHEIGHT);

    doubleSetting2.protectedString2 = StringTable.STR_MAX_HEIGHT;
    DoubleSetting maxHeight2;
    (maxHeight2 = doubleSetting2.appendDouble(0.95)).minX = 0.125;
    maxHeight2.z = 4.0;
    this.maxHeight = maxHeight2;
    DoubleSetting distance22;
    (distance22 = this.getDoubleSetting(StringTable.STR_DISTANCE).appendDouble(0.0)).minX = 0.0;
    distance22.z = 0.3;
    this.distance2 = distance22;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_ONLYBLOCKS);

    booleanSetting4.protectedString2 = StringTable.STR_ONLY_HOLD_BLOCKS;
    this.onlyBlocks = booleanSetting4.appendByte((byte) 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.protectedString28);

    booleanSetting5.protectedString2 = StringTable.STR_ONLY_MOVING_BACKWARDS;
    this.onlyMovingBackwards = booleanSetting5.appendByte((byte) 1);
  }
}
