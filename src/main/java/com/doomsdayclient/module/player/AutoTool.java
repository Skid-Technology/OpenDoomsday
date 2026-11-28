package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.autotool.AutoToolMode1_13;
import com.doomsdayclient.module.player.autotool.AutoToolMode1_14;
import com.doomsdayclient.module.player.autotool.AutoToolMode1_17;
import com.doomsdayclient.module.player.autotool.AutoToolMode1_8_9;
import com.doomsdayclient.module.player.autotool.AutoToolMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class AutoTool extends ClientModule {
  public BooleanSetting autoTool;
  public BooleanSetting switchBack;
  public BooleanSetting antiBreak;
  public final ModeSetting prefer;

  public AutoTool(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTOTOOL, (byte) 1);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_AUTOWEAPON);

    booleanSetting3.protectedString2 = StringTable.STR_AUTO_WEAPON;
    this.autoTool = booleanSetting3.appendBoolean(true);
    BooleanSetting switchBack2 = this.getBooleanSetting(StringTable.STR_SWITCHBACK);

    switchBack2.protectedString2 = StringTable.STR_SWITCH_BACK;
    this.switchBack = switchBack2;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_ANTIBREAK);

    booleanSetting4.protectedString2 = StringTable.STR_ANTI_BREAK;
    this.antiBreak = booleanSetting4.appendBoolean(true);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_PREFER);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_NONE2, StringTable.STR_SILK_TOUCH2, StringTable.STR_FORTUNE
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting prefer2;
    (prefer2 = modeSetting2.appendInt(0)).visible = true;
    prefer2.initialized = true;
    this.prefer = prefer2;
  }

  public AutoTool(AutoTool autoTool2) {
    super(autoTool2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_AUTOWEAPON);

    booleanSetting3.protectedString2 = StringTable.STR_AUTO_WEAPON;
    this.autoTool = booleanSetting3.appendBoolean(true);
    BooleanSetting switchBack2 = this.getBooleanSetting(StringTable.STR_SWITCHBACK);

    switchBack2.protectedString2 = StringTable.STR_SWITCH_BACK;
    this.switchBack = switchBack2;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_ANTIBREAK);

    booleanSetting4.protectedString2 = StringTable.STR_ANTI_BREAK;
    this.antiBreak = booleanSetting4.appendBoolean(true);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_PREFER);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_NONE2, StringTable.STR_SILK_TOUCH2, StringTable.STR_FORTUNE
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting prefer2;
    (prefer2 = modeSetting2.appendInt(0)).visible = true;
    prefer2.initialized = true;
    this.prefer = prefer2;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static AutoTool getAutoTool(ModuleManager moduleManager2) {
    return new AutoTool(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoTool moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (AutoTool) createObject(AutoToolMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoTool) createObject(AutoToolMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoTool) createObject(AutoToolMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoTool) createObject(AutoToolMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoTool) createObject(AutoToolMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoTool.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean isActive() {
    return (super.moduleManager.autoMine != null
        && super.moduleManager.autoMine.isSupported()
        && super.moduleManager.autoMine.isActive());
  }

  public void execute2() {
    AutoTool autoTool2;
    if ((autoTool2 = (AutoTool) this.append()) != null) {
      autoTool2.execute2();
    }
  }
}
