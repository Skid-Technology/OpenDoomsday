package com.doomsdayclient.mc.window;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public class GlViewportHelper extends VersionedAccessor {
  public static GlViewportHelper getGlViewportHelper(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (GlViewportHelper) Reflector.getObject(GlViewportHelper1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9_3, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (GlViewportHelper) Reflector.getObject(GlViewportHelper1_9_3.class);
      }

      return new GlViewportHelper();
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(GlViewportHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public void applyObject(Object value, int intValue, int intValue2, int intValue3) {}
}
