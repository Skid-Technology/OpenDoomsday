package com.doomsdayclient.mc.chat;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;

public abstract class ChatScreenOpener {
  public DoomsDay doomsDay;

  public static ChatScreenOpener getChatScreenOpener(DoomsDay doomsDay2) {
    ChatScreenOpener chatScreenOpener = null;

    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (!MinecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)
          && !MinecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)
          && !MinecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        if (MinecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_5)) {
          chatScreenOpener = (ChatScreenOpener) Reflector.getObject(ChatScreenOpener1_16.class);
        } else {
          MinecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3);
        }
      }

      if (chatScreenOpener != null) {
        chatScreenOpener.doomsDay = doomsDay2;
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ChatScreenOpener.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return chatScreenOpener;
  }

  public abstract void update();
}
