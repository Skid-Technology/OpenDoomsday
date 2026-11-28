package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;

public abstract class EntityIconDrawerBase implements EntityIconRenderer {
  public static EntityIconDrawerBase getEntityIconDrawerBa() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      Class<? extends EntityIconDrawerBase> classValue = null;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        classValue = EntityIconDrawer1_8_9.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        classValue = EntityIconDrawer1_9.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, minecraftVersion, MinecraftVersion.V1_13_2)) {
        classValue = EntityIconDrawer1_13_1.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        classValue = EntityIconDrawer1_14.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        classValue = EntityIconDrawer1_17.class;
      }

      if (classValue == null) {
        return null;
      }

      return (EntityIconDrawerBase) Reflector.getObject(classValue);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(EntityIconDrawerBase.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }
}
