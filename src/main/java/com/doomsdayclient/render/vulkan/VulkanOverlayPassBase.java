package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public abstract class VulkanOverlayPassBase {
  private static VulkanOverlayPassBase vulkanOverlayPassBase;
  public static boolean enabled;
  private Object object;

  public static boolean isActive() {
    if (!ClientState.dirty) {
      return false;
    } else {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      return !(!MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21, MinecraftVersion.V1_21_1)
          && !minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)
          && !minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)
          && !minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V26_1, MinecraftVersion.V26_1_2));
    }
  }

  public static VulkanOverlayPassBase getVulkanOverlayPassB() {
    if (vulkanOverlayPassBase == null && isActive()) {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, MinecraftVersion.V1_21_1)) {
        vulkanOverlayPassBase =
            (VulkanOverlayPassBase) Reflector.getObject(VulkanOverlayPass1_21.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
        vulkanOverlayPassBase =
            (VulkanOverlayPassBase) Reflector.getObject(VulkanOverlayPass1_21_4.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
        vulkanOverlayPassBase =
            (VulkanOverlayPassBase) Reflector.getObject(VulkanOverlayPass1_21_11.class);
      } else {
        vulkanOverlayPassBase =
            (VulkanOverlayPassBase) Reflector.getObject(VulkanOverlayPassAdapter1_21_11.class);
      }
    }

    return vulkanOverlayPassBase;
  }

  public static void initialize() {
    if (vulkanOverlayPassBase != null) {
      vulkanOverlayPassBase.reset4();
    }
  }

  public static boolean isEnabled() {
    return enabled;
  }

  public final void setObject(Object object2) {
    this.object = object2;
    this.clearState();
  }

  public final void applyObject(Object value) {
    if (this.object == value) {
      this.object = null;
      this.reset2();
    }
  }

  public abstract void clearState();

  public abstract void reset2();

  public abstract void render();

  public abstract void reset3();

  public abstract boolean createBoolean();

  public abstract long getLong();

  public abstract int getInt();

  public abstract int readInt();

  public abstract int buildInt();

  public abstract void reset4();
}
