package com.doomsdayclient.mc.target;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import java.util.Comparator;

public abstract class TargetEntityComparator implements Comparator {
  public float x;

  public static TargetEntityComparator getTargetEntityCompar(MinecraftVersion minecraftVersion) {
    TargetEntityComparator targetEntityCompar = null;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        targetEntityCompar =
            (TargetEntityComparator) Reflector.getObject(TargetEntityComparator1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        targetEntityCompar =
            (TargetEntityComparator) Reflector.getObject(TargetEntityComparator1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        targetEntityCompar =
            (TargetEntityComparator) Reflector.getObject(TargetEntityComparator1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        targetEntityCompar =
            (TargetEntityComparator) Reflector.getObject(TargetEntityComparator1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        targetEntityCompar =
            (TargetEntityComparator) Reflector.getObject(TargetEntityComparator1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        targetEntityCompar =
            (TargetEntityComparator) Reflector.getObject(TargetEntityComparator1_17.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(TargetEntityComparator.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return targetEntityCompar;
  }

  public final void setX(float x2) {
    this.x = x2;
  }
}
