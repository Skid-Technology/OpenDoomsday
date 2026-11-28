package com.doomsdayclient.command.impl;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.mod.FabricModMenuHider;
import com.doomsdayclient.platform.mod.ForgeModListHider;
import com.doomsdayclient.platform.mod.LegacyForgeLoaderHider;
import com.doomsdayclient.platform.mod.ModHiderRegistry;
import com.doomsdayclient.platform.probe.FileSystemProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class ModCommand extends Command {
  public ModCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_MOD2};
    super.protectedString = StringTable.STR_MANAGING_FORGE_FABRIC_MODS;
  }

  @Override
  public final boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (!(constantTimeEquals == null
        || !ModHiderRegistry.isActive() && !ClientState.staticMember));
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    if (ModHiderRegistry.isActive()) {
      if (texts.length < 2) {
        commandSender.setProtectedCharSeque(StringTable.STR_MOD_DEL_DELFILE_RESTORE_RESTOREALL);
        return true;
      } else {
        if (texts[1].matchesProtectedString(StringTable.STR_DEL2)) {
          if (texts.length < 3) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_DEL_MOD_ID);
            return true;
          }

          String text;
          if (ModHiderRegistry.supportsString(text = texts[2].readString())) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_ALREADY_DELETED);
            return true;
          }

          if (!ModHiderRegistry.matchesString(text)) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_DOESN_T_EXISTS);
            return true;
          }

          if (ModHiderRegistry.containsString(text)) {
            commandSender.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_MOD)
                    .appendString(text)
                    .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_DELETED));
          } else {
            commandSender.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_MOD)
                    .appendString(text)
                    .appendProtectedCharSeque(StringTable.STR_NOT_DELETED));
          }
        } else if (texts[1].matchesProtectedString(StringTable.STR_RESTORE)) {
          if (texts.length < 3) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_RESTORE_MOD_ID);
            return true;
          }

          String text2;
          if (!ModHiderRegistry.supportsString(text2 = texts[2].readString())) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_WAS_NOT_DELETED);
            return true;
          }

          if (!ModHiderRegistry.matchesString(text2)) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_DOESN_T_EXISTS);
            return true;
          }

          if ((ClientState.selected
              ? ForgeModListHider.checkString(text2)
              : (ClientState.locked
                  ? LegacyForgeLoaderHider.checkString(text2)
                  : (ClientState.supported ? FabricModMenuHider.checkString(text2) : false)))) {
            commandSender.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_MOD)
                    .appendString(text2)
                    .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_RESTORED));
          } else {
            commandSender.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_MOD)
                    .appendString(text2)
                    .appendProtectedCharSeque(StringTable.STR_NOT_RESTORED));
          }
        } else if (texts[1].matchesProtectedString(StringTable.STR_RESTOREALL)) {
          int intValue =
              ClientState.selected
                  ? ForgeModListHider.getInt()
                  : (ClientState.locked
                      ? LegacyForgeLoaderHider.getInt()
                      : (ClientState.supported ? FabricModMenuHider.getInt() : 0));
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder()
                  .appendInt(intValue)
                  .appendProtectedCharSeque(StringTable.STR_MODS_WAS_RESTORED));
        } else if (texts[1].matchesProtectedString(StringTable.STR_DELFILE)) {
          if (texts.length < 3) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_DELFILE_MOD_ID);
            return true;
          }

          ProtectedString text3;
          if ((text3 = ModHiderRegistry.getProtectedString(texts[2].readString().toString()))
              == null) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_DOESN_T_EXISTS);
            return true;
          }

          if (text3 != null && text3.getInt() > 0) {
            FileSystemProbe fileSystemProbe;
            if (!(fileSystemProbe = new FileSystemProbe(text3)).isActive()) {
              commandSender.setProtectedCharSeque(StringTable.STR_MOD_DOESN_T_EXISTS);
              return true;
            }

            if (fileSystemProbe.isReady()) {
              commandSender.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_MOD_FILE)
                      .appendProtectedCharSeque(text3)
                      .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_DELETED2));
            } else if (WindowsEnvironmentKeys.isSupported()) {
              ArrayList items = new ArrayList();
              super.doomsDay.nativeBridge.getInt((List) items);
              ProtectedString text4 = text3.withInt(text3.fromInt(58) + 1);
              Iterator iterator = items.iterator();

              while (iterator.hasNext()) {
                Object[] item;
                char[] characters = (char[]) (item = (Object[]) iterator.next())[0];
                char[] characters2 = (char[]) item[1];
                if (characters.length == 4) {
                  ProtectedString text5 = new ProtectedString(characters);
                  ProtectedString text6 = new ProtectedString(characters2);
                  int intValue2 = ((int[]) item[2])[0];
                  if (text5.matchesProtectedString(StringTable.STR_FILE)
                      && text6.containsProtectedString(text4)) {
                    if (super.doomsDay.nativeBridge.matchesLong(intValue2)) {
                      ClientLog.setProtectedCharSeque(StringTable.STR_MOD_CLOSED);
                    } else {
                      ClientLog.setProtectedCharSeque(StringTable.STR_MOD_NOT_CLOSED);
                    }
                  }
                }

                UnsafeMemory.setCharArray(characters);
                UnsafeMemory.setCharArray(characters2);
              }
            }

            if (fileSystemProbe.isReady()) {
              commandSender.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_MOD_FILE)
                      .appendProtectedCharSeque(text3)
                      .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_DELETED2));
            } else {
              commandSender.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_FAILED_TO_DELETE_MOD_FILE)
                      .appendProtectedCharSeque(text3));
            }
          }
        } else if (texts[1].matchesProtectedString(StringTable.protectedString127)) {
          FastArrayList fastArrayList;
          if ((fastArrayList = ModHiderRegistry.getFastArrayList()) == null) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_LIST_IS_EMPTY);
          } else {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_LIST);

            for (int index = 0; index < fastArrayList.getIndex(); index++) {
              commandSender.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_SYMBOL_7C20)
                      .appendString((String) fastArrayList.getObject(index)));
            }
          }
        } else {
          commandSender.setProtectedCharSeque(StringTable.STR_MOD_DEL_DELFILE_RESTORE_RESTOREALL);
        }

        return true;
      }
    } else if (texts.length < 2) {
      commandSender.setProtectedCharSeque(StringTable.STR_MOD_DELFILE_LIST);
      return true;
    } else {
      if (texts[1].matchesProtectedString(StringTable.STR_DELFILE)) {
        if (texts.length < 3) {
          commandSender.setProtectedCharSeque(StringTable.STR_MOD_DELFILE_MOD_ID);
          return true;
        }

        ProtectedString text7;
        if ((text7 = ModHiderRegistry.getProtectedString(texts[2].readString().toString()))
            == null) {
          commandSender.setProtectedCharSeque(StringTable.STR_MOD_DOESN_T_EXISTS);
          return true;
        }

        if (text7 != null && text7.getInt() > 0) {
          FileSystemProbe fileSystemProbe2;
          if (!(fileSystemProbe2 = new FileSystemProbe(text7)).isActive()) {
            commandSender.setProtectedCharSeque(StringTable.STR_MOD_DOESN_T_EXISTS);
            return true;
          }

          if (fileSystemProbe2.isReady()) {
            commandSender.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_MOD_FILE)
                    .appendProtectedCharSeque(text7)
                    .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_DELETED2));
          } else if (WindowsEnvironmentKeys.isSupported()) {
            ArrayList items2 = new ArrayList();
            super.doomsDay.nativeBridge.getInt((List) items2);
            ProtectedString text8 = text7.withInt(text7.fromInt(58) + 1);
            Iterator iterator2 = items2.iterator();

            while (iterator2.hasNext()) {
              Object[] item2;
              char[] characters3 = (char[]) (item2 = (Object[]) iterator2.next())[0];
              char[] characters4 = (char[]) item2[1];
              if (characters3.length == 4) {
                ProtectedString text9 = new ProtectedString(characters3);
                ProtectedString text10 = new ProtectedString(characters4);
                int intValue3 = ((int[]) item2[2])[0];
                if (text9.matchesProtectedString(StringTable.STR_FILE)
                    && text10.containsProtectedString(text8)) {
                  if (super.doomsDay.nativeBridge.matchesLong(intValue3)) {
                    ClientLog.setProtectedCharSeque(StringTable.STR_MOD_CLOSED);
                  } else {
                    ClientLog.setProtectedCharSeque(StringTable.STR_MOD_NOT_CLOSED);
                  }
                }
              }

              UnsafeMemory.setCharArray(characters3);
              UnsafeMemory.setCharArray(characters4);
            }
          }

          if (fileSystemProbe2.isReady()) {
            commandSender.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_MOD_FILE)
                    .appendProtectedCharSeque(text7)
                    .appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_DELETED2));
          } else {
            commandSender.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_FAILED_TO_DELETE_MOD_FILE)
                    .appendProtectedCharSeque(text7));
          }
        }
      } else if (texts[1].matchesProtectedString(StringTable.protectedString127)) {
        FastArrayList fastArrayList2;
        if ((fastArrayList2 = ModHiderRegistry.getFastArrayList()) == null) {
          commandSender.setProtectedCharSeque(StringTable.STR_MOD_LIST_IS_EMPTY);
        } else {
          commandSender.setProtectedCharSeque(StringTable.STR_MOD_LIST);

          for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
            commandSender.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_SYMBOL_7C20)
                    .appendString((String) fastArrayList2.getObject(index2)));
          }
        }
      } else {
        commandSender.setProtectedCharSeque(StringTable.STR_MOD_DELFILE_LIST);
      }

      return true;
    }
  }

  @Override
  public final ProtectedString getProtectedString() {
    return ModHiderRegistry.isActive()
        ? StringTable.STR_MOD_DEL_DELFILE_RESTORE_RESTOREALL
        : StringTable.STR_MOD_DELFILE_LIST;
  }
}
