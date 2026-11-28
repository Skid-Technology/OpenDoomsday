package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class HotbarSwapAction extends ContainerSlotActionBase {
  public int count;
  public MinecraftBridge minecraftBridge;

  public static HotbarSwapAction createHotbarSwapAction(ModuleManager moduleManager, int count2) {
    HotbarSwapAction hotbarSwapAction = null;
    MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        hotbarSwapAction = (HotbarSwapAction) Reflector.getObject(HotbarSwapAction1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        hotbarSwapAction = (HotbarSwapAction) Reflector.getObject(HotbarSwapAction1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        hotbarSwapAction = (HotbarSwapAction) Reflector.getObject(HotbarSwapAction1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        hotbarSwapAction = (HotbarSwapAction) Reflector.getObject(HotbarSwapAction1_17.class);
      }

      hotbarSwapAction.count = count2;
      hotbarSwapAction.minecraftBridge = moduleManager.minecraftBridge;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(HotbarSwapAction.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return hotbarSwapAction;
  }
}
