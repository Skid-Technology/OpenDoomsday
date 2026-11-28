package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.autoleave.AutoLeaveMode1_13;
import com.doomsdayclient.module.misc.autoleave.AutoLeaveMode1_14;
import com.doomsdayclient.module.misc.autoleave.AutoLeaveMode1_17;
import com.doomsdayclient.module.misc.autoleave.AutoLeaveMode1_8;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.setting.BlockListSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class AutoLeave extends ClientModule {
  public FloatSetting autoLeave;
  public IntSetting hP;
  public ModeSetting mode;
  public BlockListSetting command;

  public static AutoLeave getAutoLeave(ModuleManager moduleManager2) {
    return new AutoLeave(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoLeave moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoLeave) createObject(AutoLeaveMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoLeave) createObject(AutoLeaveMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoLeave) createObject(AutoLeaveMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoLeave) createObject(AutoLeaveMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoLeave.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AutoLeave(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTOLEAVE, (byte) 5);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_RANGE).withFloat(0.0F)).z = 0.0F;
    floatSetting.width = 120.0F;
    this.autoLeave = floatSetting.appendFloat(40.0F);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_HP).withInt(0)).size = 0;
    intSetting.length = 16;
    this.hP = intSetting.appendInt(0);
    ModeSetting mode2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_DISCONNECT, StringTable.STR_COMMAND2};

    mode2.protectedStrings = protectedStrings2;
    mode2.initialized = true;
    mode2.visible = true;
    this.mode = mode2;
    this.command =
        this.getBlockListSetting(StringTable.STR_COMMAND2)
            .append2(this.mode, 1)
            .appendProtectedString2(StringTable.STR_SPAWN);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_B417;
    } else {
      super.protectedString3 = StringTable.STR_AUTOMATICALLY_DISCONNECTS_FROM_SER;
    }
  }

  public AutoLeave(AutoLeave autoLeave2) {
    super(autoLeave2);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_RANGE).withFloat(0.0F)).z = 0.0F;
    floatSetting.width = 120.0F;
    this.autoLeave = floatSetting.appendFloat(40.0F);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_HP).withInt(0)).size = 0;
    intSetting.length = 16;
    this.hP = intSetting.appendInt(0);
    ModeSetting mode2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_DISCONNECT, StringTable.STR_COMMAND2};

    mode2.protectedStrings = protectedStrings2;
    mode2.initialized = true;
    mode2.visible = true;
    this.mode = mode2;
    this.command =
        this.getBlockListSetting(StringTable.STR_COMMAND2)
            .append2(this.mode, 1)
            .appendProtectedString2(StringTable.STR_SPAWN);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_B417;
    } else {
      super.protectedString3 = StringTable.STR_AUTOMATICALLY_DISCONNECTS_FROM_SER;
    }
  }

  public AutoLeave append() {
    return (AutoLeave) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
