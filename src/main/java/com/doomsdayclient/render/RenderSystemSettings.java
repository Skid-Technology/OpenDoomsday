package com.doomsdayclient.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.render.vulkan.VulkanBlitPipeline1_21;
import com.doomsdayclient.render.vulkan.VulkanBlitPipeline26_1;
import com.doomsdayclient.render.vulkan.VulkanOverlayPassBase;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CompactArrayList;
import com.doomsdayclient.util.thread.ClientWorkerThread;
import org.lwjgl.Version;

public class RenderSystemSettings extends ClientWorkerThread {
  public static CompactArrayList compactArrayList = new CompactArrayList();
  private static Boolean booleanRef;

  public static RenderSystemSettings getRenderSystemSettin() {
    return new RenderSystemSettings();
  }

  public static void initialize() {
    if (ClientState.dirty) {
      VulkanOverlayPassBase.initialize();
    } else {
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        VulkanBlitPipeline1_21.initialize();
      }

      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
        VulkanBlitPipeline26_1.initialize();
      }
    }
  }

  public static boolean isSupported() {
    if (booleanRef == null) {
      String version;
      int length = (version = Version.getVersion()).length();

      for (int versionIndex = 0; versionIndex < version.length(); versionIndex++) {
        char character;
        if ((character = version.charAt(versionIndex)) != '.' && !Character.isDigit(character)) {
          length = versionIndex;
          break;
        }
      }

      version = version.substring(0, length);
      booleanRef =
          MinecraftVersion.getInt(new ProtectedString(version), StringTable.STR_3_2_1) <= 0;
    }

    return booleanRef;
  }
}
