package com.doomsdayclient.mc.item;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class EnchantmentHelper {
  public static EnchantmentHelper getEnchantmentHelper(ModuleManager moduleManager) {
    EnchantmentHelper enchantmentHelper = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        enchantmentHelper = (EnchantmentHelper) Reflector.getObject(EnchantmentHelper1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        enchantmentHelper = (EnchantmentHelper) Reflector.getObject(EnchantmentHelper1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        enchantmentHelper = (EnchantmentHelper) Reflector.getObject(EnchantmentHelper1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        enchantmentHelper = (EnchantmentHelper) Reflector.getObject(EnchantmentHelper1_17.class);
      }

      enchantmentHelper.setModuleManager(moduleManager);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(EnchantmentHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return enchantmentHelper;
  }

  public abstract float getFloat(Object value);

  public abstract void setModuleManager(ModuleManager moduleManager);

  public abstract float createFloat(Object value, Object value2);

  public abstract float getFloat(Iterable items);

  public abstract String getString(Object value);

  public abstract float findFloat(Object value);

  public abstract float createFloat(Iterable items, float floatValue, Object value);

  public abstract float createFloat(Object value, float floatValue, Object value2);

  public abstract boolean matchesObject(Object value);

  public abstract boolean supportsObject(Object value);

  public abstract boolean containsObject(Object value);

  public abstract boolean checkObject(Object value);

  public abstract boolean isValidObject(Object value);

  public abstract boolean matchesObject2(Object value);

  public abstract boolean matchesObject3(Object value);
}
