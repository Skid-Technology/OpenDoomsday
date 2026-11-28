package com.doomsdayclient.mc.window;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class ScaledResolutionAccess extends VersionedAccessor {
  public static ScaledResolutionAccess scaledResolutionAccess;

  public static ScaledResolutionAccess getScaledResolutionAc(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_0, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (ScaledResolutionAccess) Reflector.getObject(ScaledResolutionAccess1_0.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_3)) {
        return (ScaledResolutionAccess) Reflector.getObject(ScaledResolutionAccess26_3.class);
      }

      return (ScaledResolutionAccess) Reflector.getObject(ScaledResolutionAccessAdapter26_3.class);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ScaledResolutionAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract int getInt();

  public abstract int readInt();

  public static ScaledResolutionAccess getScaledResolutionAc() {
    if (scaledResolutionAccess == null) {
      scaledResolutionAccess = getScaledResolutionAc(MinecraftVersion.minecraftVersion);
    }

    return scaledResolutionAccess;
  }
}
