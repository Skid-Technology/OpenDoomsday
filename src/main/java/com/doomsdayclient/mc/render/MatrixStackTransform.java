package com.doomsdayclient.mc.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class MatrixStackTransform extends VersionedAccessor {
  public static MatrixStackTransform getMatrixStackTransfo(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (MatrixStackTransform) Reflector.getObject(MatrixStackTransform1_16.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(MatrixStackTransform.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object getObject(Object value);
}
