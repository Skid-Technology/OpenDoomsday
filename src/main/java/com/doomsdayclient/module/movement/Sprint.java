package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.sprint.SprintMode1_13;
import com.doomsdayclient.module.movement.sprint.SprintMode1_14;
import com.doomsdayclient.module.movement.sprint.SprintMode1_17;
import com.doomsdayclient.module.movement.sprint.SprintMode1_8_9;
import com.doomsdayclient.module.movement.sprint.SprintMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.PacketReadBuffer;

public class Sprint extends ClientModule {
  public static final int COUNT = 0;
  public static final int SIZE = 1;
  public static final int LENGTH = 2;
  public final ModeSetting sprint;
  public final BooleanSetting whenShifting;
  public static final int CAPACITY = 0;
  public static final int OFFSET = 1;
  public static final int DELAY = 2;
  public static final int TICKS = 3;
  public final BooleanSetting booleanSetting2;
  public final ModeSetting modeSetting;
  public final BooleanSetting back;
  public final BooleanSetting leftRight;
  public final BooleanSetting backBypass;
  public final BooleanSetting directionJump;
  public final BooleanSetting booleanSetting3;
  public final BooleanSetting whenFalling;
  public final BooleanSetting keepSprint;
  public final FloatSetting factor;
  public final IntSetting delayAfterHit;
  public final BooleanSetting spoofState;
  public boolean running;
  public boolean loaded;
  public PacketReadBuffer packetReadBuffer;
  public static boolean ready;

  public static Sprint getSprint(ModuleManager moduleManager2) {
    return new Sprint(moduleManager2);
  }

  private BooleanSetting readBooleanSetting() {
    if (!MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13)) {
      BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_INWATER);

      booleanSetting5.protectedString2 = StringTable.STR_IN_WATER;
      return booleanSetting5.appendBoolean(true);
    } else {
      return null;
    }
  }

  private ModeSetting getModeSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13)) {
      ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_WATER);

      modeSetting3.protectedString2 = StringTable.STR_WATER;
      ProtectedString[] protectedStrings2 =
          new ProtectedString[] {
            StringTable.STR_NONE2,
            StringTable.STR_SWIM,
            StringTable.STR_SHALLOW,
            StringTable.STR_SWIM_SHALLOW
          };
      modeSetting3.protectedStrings = protectedStrings2;
      ModeSetting modeSetting4;
      (modeSetting4 = modeSetting3.appendInt(1)).visible = true;
      modeSetting4.initialized = true;
      return modeSetting4;
    } else {
      return null;
    }
  }

  public boolean isActive() {
    int intValue;
    return (!((intValue = this.modeSetting.getInt()) != 1 && intValue != 3));
  }

  public boolean isActive3() {
    int intValue;
    return (!((intValue = this.modeSetting.getInt()) != 2 && intValue != 3));
  }

  public void updateBoolean(boolean running2, boolean loaded2) {
    if (running2 && !this.running) {
      this.loaded = loaded2;
    }

    this.running = running2;
  }

  public boolean isActive4() {
    int intValue;
    return ((intValue = this.sprint.getInt()) == 2 || intValue == 1 && this.loaded);
  }

  private BooleanSetting buildBooleanSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9)) {
      BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_CANCELWHENCRIT);

      booleanSetting5.protectedString2 = StringTable.STR_CANCEL_WHEN_CRIT;
      return booleanSetting5.appendByte((byte) 1);
    } else {
      return null;
    }
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Sprint moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Sprint) createObject(SprintMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Sprint) createObject(SprintMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Sprint) createObject(SprintMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Sprint) createObject(SprintMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Sprint) createObject(SprintMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Sprint.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public Sprint(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_SPRINT, (byte) 2);
    ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_WHENEATING);

    modeSetting3.protectedString2 = StringTable.STR_WHEN_EATING;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_NONE2, StringTable.STR_KEEP, StringTable.STR_ALWAYS};
    modeSetting3.protectedStrings = protectedStrings2;
    ModeSetting sprint2;
    (sprint2 = modeSetting3.appendInt(0)).visible = true;
    sprint2.initialized = true;
    this.sprint = sprint2;
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_WHENSHIFTING);

    booleanSetting5.protectedString2 = StringTable.STR_WHEN_SHIFTING;
    this.whenShifting = booleanSetting5.appendBoolean(true);
    this.booleanSetting2 = this.readBooleanSetting();
    this.modeSetting = this.getModeSetting();
    this.back =
        this.getBooleanSetting(StringTable.STR_BACK).appendBoolean(false).appendByte((byte) 2);
    this.leftRight =
        this.getBooleanSetting(StringTable.STR_LEFTRIGHT).appendBoolean(false).appendByte((byte) 2);
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_BACKBYPASS);

    booleanSetting7.protectedString2 = StringTable.STR_BACKNCPBYPASS;
    this.backBypass = booleanSetting7.appendBoolean(false).appendByte((byte) 2);
    BooleanSetting booleanSetting9 = this.getBooleanSetting(StringTable.STR_DIRECTIONJUMP);

    booleanSetting9.protectedString2 = StringTable.STR_DIRECTION_JUMP;
    this.directionJump = booleanSetting9.appendByte((byte) 1).appendByte((byte) 2);
    this.booleanSetting3 = this.buildBooleanSetting();
    BooleanSetting booleanSetting11 = this.getBooleanSetting(StringTable.STR_WHENFALLING);

    booleanSetting11.protectedString2 = StringTable.STR_WHEN_FALLING;
    this.whenFalling = booleanSetting11.appendBoolean(true).appendByte((byte) 1);
    BooleanSetting keepSprint2 = this.getBooleanSetting(StringTable.STR_KEEPSPRINT);

    keepSprint2.protectedString2 = StringTable.STR_KEEP_SPRINT;
    this.keepSprint = keepSprint2;
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_FACTOR);

    floatSetting2.protectedString2 = StringTable.STR_KEEP_SPRINT_FACTOR;
    FloatSetting floatSetting3;
    (floatSetting3 = floatSetting2.appendByte((byte) 1)).z = 0.6F;
    floatSetting3.width = 1.0F;
    this.factor = floatSetting3.appendFloat(0.99F).build(this.keepSprint, true);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_DELAYAFTERHIT)
                    .withProtectedString(StringTable.STR_DELAY_AFTER_HIT))
            .size =
        0;
    IntSetting intSetting2;
    (intSetting2 = intSetting.withInt(0).appendInt(1)).length = 6;
    this.delayAfterHit = intSetting2.appendByte((byte) 1);
    BooleanSetting booleanSetting14 = this.getBooleanSetting(StringTable.STR_SPOOFSTATE);

    booleanSetting14.protectedString2 = StringTable.STR_SPOOF_STATE_DETECTED_BY_MOST_ANTIC;
    this.spoofState = booleanSetting14.appendByte((byte) 1);
  }

  public Sprint(Sprint sprint2) {
    super(sprint2);
    ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_WHENEATING);

    modeSetting3.protectedString2 = StringTable.STR_WHEN_EATING;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_NONE2, StringTable.STR_KEEP, StringTable.STR_ALWAYS};
    modeSetting3.protectedStrings = protectedStrings2;
    ModeSetting sprint3;
    (sprint3 = modeSetting3.appendInt(0)).visible = true;
    sprint3.initialized = true;
    this.sprint = sprint3;
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_WHENSHIFTING);

    booleanSetting5.protectedString2 = StringTable.STR_WHEN_SHIFTING;
    this.whenShifting = booleanSetting5.appendBoolean(true);
    this.booleanSetting2 = this.readBooleanSetting();
    this.modeSetting = this.getModeSetting();
    this.back =
        this.getBooleanSetting(StringTable.STR_BACK).appendBoolean(false).appendByte((byte) 2);
    this.leftRight =
        this.getBooleanSetting(StringTable.STR_LEFTRIGHT).appendBoolean(false).appendByte((byte) 2);
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_BACKBYPASS);

    booleanSetting7.protectedString2 = StringTable.STR_BACKNCPBYPASS;
    this.backBypass = booleanSetting7.appendBoolean(false).appendByte((byte) 2);
    BooleanSetting booleanSetting9 = this.getBooleanSetting(StringTable.STR_DIRECTIONJUMP);

    booleanSetting9.protectedString2 = StringTable.STR_DIRECTION_JUMP;
    this.directionJump = booleanSetting9.appendByte((byte) 1).appendByte((byte) 2);
    this.booleanSetting3 = this.buildBooleanSetting();
    BooleanSetting booleanSetting11 = this.getBooleanSetting(StringTable.STR_WHENFALLING);

    booleanSetting11.protectedString2 = StringTable.STR_WHEN_FALLING;
    this.whenFalling = booleanSetting11.appendBoolean(true).appendByte((byte) 1);
    BooleanSetting keepSprint2 = this.getBooleanSetting(StringTable.STR_KEEPSPRINT);

    keepSprint2.protectedString2 = StringTable.STR_KEEP_SPRINT;
    this.keepSprint = keepSprint2;
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_FACTOR);

    floatSetting2.protectedString2 = StringTable.STR_KEEP_SPRINT_FACTOR;
    FloatSetting floatSetting3;
    (floatSetting3 = floatSetting2.appendByte((byte) 1)).z = 0.6F;
    floatSetting3.width = 1.0F;
    this.factor = floatSetting3.appendFloat(0.99F).build(this.keepSprint, true);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_DELAYAFTERHIT)
                    .withProtectedString(StringTable.STR_DELAY_AFTER_HIT))
            .size =
        0;
    IntSetting intSetting2;
    (intSetting2 = intSetting.withInt(0).appendInt(1)).length = 6;
    this.delayAfterHit = intSetting2.appendByte((byte) 1);
    BooleanSetting booleanSetting14 = this.getBooleanSetting(StringTable.STR_SPOOFSTATE);

    booleanSetting14.protectedString2 = StringTable.STR_SPOOF_STATE_DETECTED_BY_MOST_ANTIC;
    this.spoofState = booleanSetting14.appendByte((byte) 1);
  }

  @Override
  public boolean matchesObject(Object value, boolean flag) {
    Sprint sprint2;
    return (sprint2 = this.append()) != null ? sprint2.matchesObject(value, flag) : flag;
  }

  public void setObject7(Object object7) {
    Sprint sprint2;
    if ((sprint2 = this.append()) != null) {
      sprint2.setObject7(object7);
    }
  }

  public void updateBoolean(boolean flag) {
    Sprint sprint2;
    if ((sprint2 = this.append()) != null) {
      sprint2.updateBoolean(flag);
    }
  }

  public void execute2() {
    Sprint sprint2;
    if ((sprint2 = this.append()) != null) {
      sprint2.execute2();
    }
  }

  public Sprint append() {
    return (Sprint) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
