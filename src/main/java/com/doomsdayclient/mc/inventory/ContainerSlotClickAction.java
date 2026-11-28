package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class ContainerSlotClickAction extends ContainerSlotActionBase {
  public int count;
  public int size;
  public int length;
  public MinecraftBridge minecraftBridge;

  public static ContainerSlotClickAction createContainerSlotClick(
      ModuleManager moduleManager, int count2, int size2, int length2) {
    ContainerSlotClickAction containerSlotClick = null;
    MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        containerSlotClick =
            (ContainerSlotClickAction) Reflector.getObject(ContainerSlotClickAction1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        containerSlotClick =
            (ContainerSlotClickAction) Reflector.getObject(ContainerSlotClickAction1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        containerSlotClick =
            (ContainerSlotClickAction) Reflector.getObject(ContainerSlotClickAction1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        containerSlotClick =
            (ContainerSlotClickAction) Reflector.getObject(ContainerSlotClickAction1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        containerSlotClick =
            (ContainerSlotClickAction) Reflector.getObject(ContainerSlotClickAction1_17.class);
      }

      containerSlotClick.count = count2;
      containerSlotClick.size = size2;
      containerSlotClick.length = length2;
      containerSlotClick.minecraftBridge = moduleManager.minecraftBridge;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(InventoryHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return containerSlotClick;
  }
}
