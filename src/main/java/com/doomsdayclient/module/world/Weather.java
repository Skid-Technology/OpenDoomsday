package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.weather.WeatherMode1_13;
import com.doomsdayclient.module.world.weather.WeatherMode1_14;
import com.doomsdayclient.module.world.weather.WeatherMode1_17;
import com.doomsdayclient.module.world.weather.WeatherMode1_8;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Weather extends ClientModule {
  public final ModeSetting weather;

  public Weather(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_WEATHER, (byte) 7);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_SUN, StringTable.STR_RAIN, StringTable.STR_THUNDER};

    modeSetting2.protectedStrings = protectedStrings2;
    this.weather = modeSetting2.appendInt(0);
  }

  public Weather(Weather weather2) {
    super(weather2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_SUN, StringTable.STR_RAIN, StringTable.STR_THUNDER};

    modeSetting2.protectedStrings = protectedStrings2;
    this.weather = modeSetting2.appendInt(0);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Weather getWeather(ModuleManager moduleManager2) {
    return new Weather(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Weather moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Weather) createObject(WeatherMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Weather) createObject(WeatherMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Weather) createObject(WeatherMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Weather) createObject(WeatherMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Weather.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}
