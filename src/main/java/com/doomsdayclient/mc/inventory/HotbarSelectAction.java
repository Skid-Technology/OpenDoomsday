package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class HotbarSelectAction extends ContainerSlotActionBase {
  public int count;
  public MinecraftBridge minecraftBridge;

  public static HotbarSelectAction createHotbarSelectAction(
      ModuleManager moduleManager, int count2) {
    HotbarSelectAction hotbarSelectAction = null;
    MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        hotbarSelectAction = (HotbarSelectAction) Reflector.getObject(HotbarSelectAction1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        hotbarSelectAction = (HotbarSelectAction) Reflector.getObject(HotbarSelectAction1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        hotbarSelectAction = (HotbarSelectAction) Reflector.getObject(HotbarSelectAction1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        hotbarSelectAction = (HotbarSelectAction) Reflector.getObject(HotbarSelectAction1_17.class);
      }

      hotbarSelectAction.count = count2;
      hotbarSelectAction.minecraftBridge = moduleManager.minecraftBridge;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(HotbarSelectAction.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return hotbarSelectAction;
  }

  public void setInt(int intValue) {
    this.minecraftBridge.minecraftGameBridge.setInt(intValue);
  }

  public void execute() {
    this.minecraftBridge.minecraftGameBridge.refresh();
  }

  public int getInt() {
    return this.minecraftBridge.minecraftGameBridge.getInt();
  }
}
