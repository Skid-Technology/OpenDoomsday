package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.brightness.BrightnessAdapter1_13;
import com.doomsdayclient.module.render.brightness.BrightnessAdapter1_14;
import com.doomsdayclient.module.render.brightness.BrightnessAdapter1_17;
import com.doomsdayclient.module.render.brightness.BrightnessAdapter1_18;
import com.doomsdayclient.module.render.brightness.BrightnessAdapter1_19;
import com.doomsdayclient.module.render.brightness.BrightnessAdapter1_8_9;
import com.doomsdayclient.module.render.brightness.BrightnessAdapter1_9;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Brightness extends ClientModule {
  public double scale;
  public final ModeSetting brightness;

  public Brightness(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_BRIGHTNESS, (byte) 6);
    ModeSetting brightness2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_GAMMA, StringTable.STR_NIGHT_VISION};

    brightness2.protectedStrings = protectedStrings2;
    brightness2.visible = true;
    brightness2.initialized = true;
    this.brightness = brightness2;
  }

  public Brightness(Brightness brightness2) {
    super(brightness2);
    ModeSetting brightness3 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_GAMMA, StringTable.STR_NIGHT_VISION};

    brightness3.protectedStrings = protectedStrings2;
    brightness3.visible = true;
    brightness3.initialized = true;
    this.brightness = brightness3;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Brightness getBrightness(ModuleManager moduleManager2) {
    return new Brightness(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Brightness moduleFactory3 = null;
    MinecraftVersion minecraftVersion = super.moduleManager.clientState.minecraftVersion;

    try {
      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Brightness) createObject(BrightnessAdapter1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Brightness) createObject(BrightnessAdapter1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Brightness) createObject(BrightnessAdapter1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Brightness) createObject(BrightnessAdapter1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)) {
        moduleFactory3 = (Brightness) createObject(BrightnessAdapter1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, MinecraftVersion.V1_18_2)) {
        moduleFactory3 = (Brightness) createObject(BrightnessAdapter1_18.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Brightness) createObject(BrightnessAdapter1_19.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Brightness.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void execute2() {
    Brightness brightness2;
    if ((brightness2 = this.append()) != null) {
      brightness2.execute2();
    }
  }

  public void execute28() {
    Brightness brightness2;
    if ((brightness2 = this.append()) != null) {
      brightness2.execute28();
    }
  }

  public Brightness append() {
    return (Brightness) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
