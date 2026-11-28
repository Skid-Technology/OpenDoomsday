package com.doomsdayclient.mc.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class WeaponSwingSpeedHelper extends VersionedAccessor {
  public static WeaponSwingSpeedHelper getWeaponSwingSpeedHe(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (WeaponSwingSpeedHelper) Reflector.getObject(WeaponSwingSpeedHelper1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_9_1)) {
        return (WeaponSwingSpeedHelper) Reflector.getObject(WeaponSwingSpeedHelper1_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9_2, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (WeaponSwingSpeedHelper) Reflector.getObject(WeaponSwingSpeedHelper1_9_2.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(WeaponSwingSpeedHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract float createFloat(float floatValue, float floatValue2, float floatValue3);

  public abstract float createFloat(float floatValue, float floatValue2);
}
