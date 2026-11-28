package com.doomsdayclient;

import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;

public abstract class MinecraftVersionEntry {
  public static MinecraftVersionEntry getMinecraftVersionEn(Object value) {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      MinecraftVersionEntry minecraftVersionEn = null;
      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_11)) {
        minecraftVersionEn =
            (MinecraftVersionEntry) Reflector.getObject(MinecraftVersionEntry1_17.class);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, MinecraftVersion.V26_3)) {
        minecraftVersionEn =
            (MinecraftVersionEntry) Reflector.getObject(MinecraftVersionEntry26_1.class);
      }

      if (minecraftVersionEn != null) {
        minecraftVersionEn.setObject(value);
      }

      return minecraftVersionEn;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ItemPickerComponent.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void setObject(Object object);

  public abstract Object getMc_A();
}
