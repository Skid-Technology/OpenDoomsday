package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.freelook.FreeLookMode1_13;
import com.doomsdayclient.module.player.freelook.FreeLookMode1_14;
import com.doomsdayclient.module.player.freelook.FreeLookMode1_17;
import com.doomsdayclient.module.player.freelook.FreeLookMode1_8_9;
import com.doomsdayclient.module.player.freelook.FreeLookMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class FreeLook extends ClientModule {
  public final IntSetting delay;
  public final BooleanSetting rightClick;
  public final BooleanSetting holdKeybind;
  public final BooleanSetting lookVector;

  public FreeLook(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.protectedString18, (byte) 1);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY)).size = 2;
    intSetting.length = 100;
    this.delay = intSetting.appendInt(5);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_RIGHTCLICK);

    booleanSetting3.protectedString2 = StringTable.STR_RIGHT_CLICK;
    this.rightClick = booleanSetting3.appendBoolean(true);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_HOLDKEYBIND);

    booleanSetting4.protectedString2 = StringTable.STR_HOLD_KEYBIND;
    this.holdKeybind = booleanSetting4.appendBoolean(true);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_LOOKVECTOR);

    booleanSetting5.protectedString2 = StringTable.STR_LOOK_VECTOR;
    this.lookVector = booleanSetting5.appendBoolean(true);
  }

  public FreeLook(FreeLook freeLook) {
    super(freeLook);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY)).size = 2;
    intSetting.length = 100;
    this.delay = intSetting.appendInt(5);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_RIGHTCLICK);

    booleanSetting3.protectedString2 = StringTable.STR_RIGHT_CLICK;
    this.rightClick = booleanSetting3.appendBoolean(true);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_HOLDKEYBIND);

    booleanSetting4.protectedString2 = StringTable.STR_HOLD_KEYBIND;
    this.holdKeybind = booleanSetting4.appendBoolean(true);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_LOOKVECTOR);

    booleanSetting5.protectedString2 = StringTable.STR_LOOK_VECTOR;
    this.lookVector = booleanSetting5.appendBoolean(true);
  }

  public static FreeLook getFreeLook(ModuleManager moduleManager2) {
    return new FreeLook(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    FreeLook moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (FreeLook) createObject(FreeLookMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (FreeLook) createObject(FreeLookMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (FreeLook) createObject(FreeLookMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (FreeLook) createObject(FreeLookMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (FreeLook) createObject(FreeLookMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(FreeLook.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean matchesObject5(Object value) {
    FreeLook freeLook;
    return (((freeLook = (FreeLook) this.append()) != null) && (freeLook.matchesObject5(value)));
  }
}
