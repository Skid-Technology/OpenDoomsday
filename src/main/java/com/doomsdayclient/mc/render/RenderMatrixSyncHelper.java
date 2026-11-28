package com.doomsdayclient.mc.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class RenderMatrixSyncHelper extends VersionedAccessor {
  public static RenderMatrixSyncHelper getRenderMatrixSyncHe(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (RenderMatrixSyncHelper) Reflector.getObject(RenderMatrixSyncHelper1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (RenderMatrixSyncHelper) Reflector.getObject(RenderMatrixSyncHelper1_15.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(RenderMatrixSyncHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void execute();

  public abstract void tick();
}
