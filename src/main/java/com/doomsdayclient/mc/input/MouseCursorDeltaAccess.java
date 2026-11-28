package com.doomsdayclient.mc.input;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public class MouseCursorDeltaAccess extends VersionedAccessor {
  public static MouseCursorDeltaAccess getMouseCursorDeltaAc(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (MouseCursorDeltaAccess) Reflector.getObject(MouseCursorDeltaAccess1_19.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_19_3)) {
        return (MouseCursorDeltaAccess) Reflector.getObject(MouseCursorDeltaAccess1_19_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, minecraftVersion, MinecraftVersion.V1_19_4)) {
        return (MouseCursorDeltaAccess) Reflector.getObject(MouseCursorDeltaAccess1_19_4.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, minecraftVersion, MinecraftVersion.V1_20_1)) {
        return (MouseCursorDeltaAccess) Reflector.getObject(MouseCursorDeltaAccess1_20.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_2, minecraftVersion, MinecraftVersion.V1_20_2)) {
        return (MouseCursorDeltaAccess) Reflector.getObject(MouseCursorDeltaAccess1_20_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_3, minecraftVersion, MinecraftVersion.V1_20_4)) {
        return (MouseCursorDeltaAccess) Reflector.getObject(MouseCursorDeltaAccess1_20_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_5, minecraftVersion, MinecraftVersion.V1_20_6)) {
        return (MouseCursorDeltaAccess) Reflector.getObject(MouseCursorDeltaAccess1_20_5.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, minecraftVersion, MinecraftVersion.V26_3)) {
        return (MouseCursorDeltaAccess) Reflector.getObject(MouseCursorDeltaAccess1_21.class);
      }

      return new MouseCursorDeltaAccess();
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(MouseCursorDeltaAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public float getFloat(Object value) {
    return 0.3F;
  }
}
