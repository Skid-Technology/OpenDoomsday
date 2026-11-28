package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.moveclickbypass.MoveClickBypassMode1_13;
import com.doomsdayclient.module.movement.moveclickbypass.MoveClickBypassMode1_14;
import com.doomsdayclient.module.movement.moveclickbypass.MoveClickBypassMode1_17;
import com.doomsdayclient.module.movement.moveclickbypass.MoveClickBypassMode1_8;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class MoveClickBypass extends ClientModule {
  public static final int COUNT = 0;
  public static final int SIZE = 1;
  public final ModeSetting moveClickBypass;
  public final IntSetting preDelay;
  public final IntSetting postDelay;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && !MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_2));
  }

  public MoveClickBypass(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_MOVECLICKBYPASS, (byte) 2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_NCP, StringTable.STR_LEGIT};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting moveClickBypass2;
    (moveClickBypass2 = modeSetting2.appendInt(0)).visible = true;
    moveClickBypass2.initialized = true;
    this.moveClickBypass = moveClickBypass2;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_PREDELAY)).size = 0;
    intSetting.length = 10;
    this.preDelay = intSetting.appendInt(3).build(this.moveClickBypass, 1);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_POSTDELAY)).size = 0;
    intSetting2.length = 10;
    this.postDelay = intSetting2.appendInt(0).build(this.moveClickBypass, 1);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_INVENTORYMOVE_AUTOARMOR;
    } else {
      super.protectedString3 = StringTable.STR_TRIES_TO_BYPASS_ANTICHEAT_WHEN_YOU;
    }
  }

  public MoveClickBypass(MoveClickBypass moveClickBypass2) {
    super(moveClickBypass2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_NCP, StringTable.STR_LEGIT};

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting moveClickBypass3;
    (moveClickBypass3 = modeSetting2.appendInt(0)).visible = true;
    moveClickBypass3.initialized = true;
    this.moveClickBypass = moveClickBypass3;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_PREDELAY)).size = 0;
    intSetting.length = 10;
    this.preDelay = intSetting.appendInt(3).build(this.moveClickBypass, 1);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_POSTDELAY)).size = 0;
    intSetting2.length = 10;
    this.postDelay = intSetting2.appendInt(0).build(this.moveClickBypass, 1);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_INVENTORYMOVE_AUTOARMOR;
    } else {
      super.protectedString3 = StringTable.STR_TRIES_TO_BYPASS_ANTICHEAT_WHEN_YOU;
    }
  }

  public static MoveClickBypass getMoveClickBypass(ModuleManager moduleManager2) {
    return new MoveClickBypass(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    MoveClickBypass moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (MoveClickBypass) createObject(MoveClickBypassMode1_8.class, this);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (MoveClickBypass) createObject(MoveClickBypassMode1_13.class, this);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (MoveClickBypass) createObject(MoveClickBypassMode1_14.class, this);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        moduleFactory3 = (MoveClickBypass) createObject(MoveClickBypassMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(MoveClickBypass.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean matchesObject(Object value, double doubleValue, double doubleValue2) {
    MoveClickBypass moveClickBypass2;
    return (((moveClickBypass2 = this.append()) != null)
        && (moveClickBypass2.matchesObject(value, doubleValue, doubleValue2)));
  }

  public MoveClickBypass append() {
    return (MoveClickBypass) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
