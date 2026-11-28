package com.doomsdayclient.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class RenderBackend {
  private static volatile int index = 0;

  private static int getInt() {
    if (index == 0) {
      initialize();
    }

    return index;
  }

  private static synchronized void initialize() {
    if (index == 0) {
      int index2 = 1;
      if (MinecraftVersion.minecraftVersion != null
          && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        index2 = ((RenderDeviceProbe) Reflector.getObject(VulkanDeviceProbe.class)).getInt();
      } else if (MinecraftVersion.minecraftVersion != null
          && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_3)) {
        index2 = ((RenderDeviceProbe) Reflector.getObject(GlDeviceProbe.class)).getInt();
      }

      ClientState.focused = (index2 == 2);
      index = index2;
      ProtectedStringBuilder builder = new ProtectedStringBuilder(StringTable.STR_RENDERBACKEND);
      ProtectedStringBuilder builder2 = new ProtectedStringBuilder(16);
      switch (index2) {
        case 1:
          builder2.appendProtectedCharSeque(StringTable.STR_GL);
          break;
        case 2:
          builder2.appendProtectedCharSeque(StringTable.STR_VULKAN);
          break;
        case 3:
          builder2.appendProtectedCharSeque(StringTable.STR_OTHER_NON_GL);
          break;
        default:
          builder2.appendProtectedCharSeque(StringTable.STR_UNKNOWN);
      }

      ClientLog.setProtectedCharSeque(builder.appendProtectedCharSeque(builder2));
    }
  }

  public static boolean isActive() {
    return (getInt() == 2);
  }

  public static boolean isValid() {
    return !(!ClientState.dirty && getInt() == 1);
  }
}
