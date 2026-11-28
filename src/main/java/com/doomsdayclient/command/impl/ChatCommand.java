package com.doomsdayclient.command.impl;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.command.Command;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class ChatCommand extends Command {
  public ChatCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_CHAT3};
    super.protectedString = StringTable.STR_ADD_MESSAGE_TO_CHAT_NOT_SEND_TO_SE;
  }

  public static ChatCommand getChatCommand(DoomsDay doomsDay2) {
    ChatCommand chatCommand = null;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_12_2)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatCommand1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_13_2)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatCommand1_12.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_14_4)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatCommand1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_15_2)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatCommand1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_16_5)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatCommand1_19.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_17_1)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatComponentCommand1_19_1.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_18_2)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatComponentCommand1_19_3.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_19_2)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatComponentCommand1_20_1.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_19_3)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatComponentCommand1_20_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_19_4)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatComponentCommand1_20_6.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_20_1)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatComponentCommand1_21_1.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_2,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V1_20_2)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatComponentCommand1_21_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_3,
          doomsDay2.clientState.minecraftVersion,
          MinecraftVersion.V26_3)) {
        chatCommand = (ChatCommand) Reflector.getObject(ChatComponentCommand26_1.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ChatCommand.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return chatCommand;
  }

  public abstract Object findObject(String text);

  @Override
  public ProtectedString getProtectedString() {
    return StringTable.STR_CHAT_MESSAGE;
  }
}
