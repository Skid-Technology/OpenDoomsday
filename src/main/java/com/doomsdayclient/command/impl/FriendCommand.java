package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class FriendCommand extends Command {
  public FriendCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_FRIEND};
    super.protectedString = StringTable.STR_MANAGING_FRIENDS;
  }

  @Override
  public final boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (constantTimeEquals != null);
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    if (texts.length < 2) {
      commandSender.setProtectedCharSeque(StringTable.STR_FRIEND_ADD_DEL_CHANGE);
      return true;
    } else {
      if (texts[1].matchesProtectedString(StringTable.STR_ADD)) {
        if (texts.length < 3) {
          commandSender.setProtectedCharSeque(StringTable.STR_FRIEND_ADD_NAME_ALIAS);
          return true;
        }

        ProtectedString text = texts[2];
        if (super.doomsDay.moduleManager.friendManager.matchesProtectedString(text)) {
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder(text)
                  .appendProtectedCharSeque(StringTable.STR_ALREADY_EXISTS_IN_THE_FRIEND_LIST));
          return true;
        }

        if (texts.length == 3) {
          super.doomsDay.moduleManager.friendManager.matchesProtectedString(
              texts[2], StringTable.STR_EMPTY4);
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder(text)
                  .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_ADDED_TO_THE_FRIEND_L));
        } else {
          super.doomsDay.moduleManager.friendManager.matchesProtectedString(texts[2], texts[3]);
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder(text)
                  .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_ADDED_TO_THE_FRIEND_L2)
                  .appendProtectedCharSeque(texts[3]));
        }
      } else if (texts[1].matchesProtectedString(StringTable.STR_DEL2)) {
        if (texts.length < 3) {
          commandSender.setProtectedCharSeque(StringTable.STR_FRIEND_DEL_NAME);
          return true;
        }

        ProtectedString text2 = texts[2];
        if (!super.doomsDay.moduleManager.friendManager.matchesProtectedString(text2)) {
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder(text2)
                  .appendProtectedCharSeque(StringTable.STR_DOES_NOT_EXIST));
          return true;
        }

        super.doomsDay.moduleManager.friendManager.checkProtectedString(text2);
        commandSender.setProtectedCharSeque(
            new ProtectedStringBuilder(text2)
                .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_DELETED_FROM_THE_FRIE));
      } else if (texts[1].matchesProtectedString(StringTable.STR_CHANGE)) {
        if (texts.length < 4) {
          commandSender.setProtectedCharSeque(StringTable.STR_FRIEND_CHANGE_OLD_NAME_NEW_NAME_AL);
          return true;
        }

        ProtectedString text3 = texts[2];
        if (!super.doomsDay.moduleManager.friendManager.matchesProtectedString(text3)) {
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder(text3)
                  .appendProtectedCharSeque(StringTable.STR_DOES_NOT_EXIST));
          return true;
        }

        ProtectedString text4 = texts[3];
        if (texts.length > 4) {
          super.doomsDay.moduleManager.friendManager.applyProtectedString(text3, text4, texts[4]);
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder(text3)
                  .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_CHANGED_TO)
                  .appendProtectedCharSeque(text4)
                  .appendString(" as ")
                  .appendProtectedCharSeque(texts[4]));
        } else {
          super.doomsDay.moduleManager.friendManager.applyProtectedString(
              text3, text4, StringTable.STR_EMPTY4);
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder(text3)
                  .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_CHANGED_TO)
                  .appendProtectedCharSeque(text4));
        }
      } else {
        commandSender.setProtectedCharSeque(StringTable.STR_FRIEND_ADD_DEL_CHANGE);
      }

      return true;
    }
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_FRIEND_ADD_DEL_CHANGE;
  }
}
