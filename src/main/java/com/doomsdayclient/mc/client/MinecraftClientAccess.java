package com.doomsdayclient.mc.client;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;

public abstract class MinecraftClientAccess extends VersionedAccessor {
  public ModuleManager moduleManager2;
  public static MinecraftClientAccess minecraftClientAccess;

  public static MinecraftClientAccess getMinecraftClientAcc(ModuleManager moduleManager22) {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      MinecraftClientAccess minecraftClientAccess2 = null;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        minecraftClientAccess2 =
            (MinecraftClientAccess) Reflector.getObject(MinecraftClientAccess1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        minecraftClientAccess2 =
            (MinecraftClientAccess) Reflector.getObject(MinecraftClientAccess1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        minecraftClientAccess2 =
            (MinecraftClientAccess) Reflector.getObject(MinecraftClientAccess1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        minecraftClientAccess2 =
            (MinecraftClientAccess) Reflector.getObject(MinecraftClientAccess1_17.class);
      }

      minecraftClientAccess2.moduleManager2 = moduleManager22;
      minecraftClientAccess = minecraftClientAccess2;
      return minecraftClientAccess2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(MinecraftClientAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object getObject();

  public abstract Object getMcAA();

  public abstract Object readObject();

  public abstract ProtectedString getProtectedString();

  public abstract void setProtectedCharSeque(ProtectedCharSequence protectedCharSeque);
}
