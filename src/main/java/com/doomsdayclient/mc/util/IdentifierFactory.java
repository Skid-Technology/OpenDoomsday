package com.doomsdayclient.mc.util;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public class IdentifierFactory extends VersionedAccessor {
  public static IdentifierFactory getIdentifierFactory(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        return (IdentifierFactory) Reflector.getObject(Identifier1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V1_18_2)) {
        return (IdentifierFactory) Reflector.getObject(Identifier1_18.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V26_3)) {
        return (IdentifierFactory) Reflector.getObject(Identifier1_19.class);
      }

      return new IdentifierFactory();
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(IdentifierFactory.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public Object getObject(String text) {
    return null;
  }
}
