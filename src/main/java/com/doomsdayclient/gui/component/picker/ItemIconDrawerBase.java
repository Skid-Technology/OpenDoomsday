package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;

public abstract class ItemIconDrawerBase implements EntityIconRenderer {
  public static ItemIconDrawerBase getItemIconDrawerBase() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      Class<? extends ItemIconDrawerBase> classValue = null;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        classValue = ItemIconDrawer1_8_9.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        classValue = ItemIconDrawer1_9.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, minecraftVersion, MinecraftVersion.V1_13_2)) {
        classValue = ItemIconDrawer1_13_1.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        classValue = ItemIconDrawer1_14.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        classValue = ItemIconDrawer1_17.class;
      }

      if (classValue == null) {
        return null;
      }

      return (ItemIconDrawerBase) Reflector.getObject(classValue);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ItemIconDrawerBase.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }
}
