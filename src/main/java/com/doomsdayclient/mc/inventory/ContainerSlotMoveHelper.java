package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class ContainerSlotMoveHelper extends VersionedAccessor {
  public static ContainerSlotMoveHelper getContainerSlotMoveH(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (ContainerSlotMoveHelper) Reflector.getObject(ContainerSlotMoveHelper1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_9_4)) {
        return (ContainerSlotMoveHelper) Reflector.getObject(ContainerSlotMoveHelper1_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_10, minecraftVersion, MinecraftVersion.V1_10_2)) {
        return (ContainerSlotMoveHelper) Reflector.getObject(ContainerSlotMoveHelper1_10.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_11, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (ContainerSlotMoveHelper) Reflector.getObject(ContainerSlotMoveHelper1_11.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        return (ContainerSlotMoveHelper) Reflector.getObject(ContainerSlotMoveHelper1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V1_18_2)) {
        return (ContainerSlotMoveHelper) Reflector.getObject(ContainerSlotMoveHelper1_18.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V26_3)) {
        return (ContainerSlotMoveHelper) Reflector.getObject(ContainerSlotMoveHelper1_19.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ContainerSlotMoveHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object createObject(Object value, Object value2, int intValue);

  public abstract Object createObject(Object value, Object value2, int intValue, Object value3);
}
