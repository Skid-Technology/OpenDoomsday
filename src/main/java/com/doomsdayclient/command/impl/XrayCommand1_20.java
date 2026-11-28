package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.mc.block.BlockPropertyInfo1_17;
import com.doomsdayclient.mc.block.BlockStateMatcher1_17;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSkB;

public class XrayCommand1_20 extends XrayCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    Xray xray = super.doomsDay.moduleManager.xray;
    BlockPropertyInfo1_17 blockPropertyInfo =
        (BlockPropertyInfo1_17) super.doomsDay.moduleManager.xray.getBlockPropertyInfo();
    if (super.doomsDay.moduleManager != null) {
      if (texts.length < 2) {
        commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_XRAY_ADD_DEL_LIST);
        return true;
      }

      if ((texts[1].checkProtectedString(StringTable.STR_ADD)
              || texts[1].checkProtectedString(StringTable.STR_DEL2))
          && texts.length > 2) {
        String path;
        if ((path = texts[2].readString()).equalsIgnoreCase("air")) {
          commandSender.setProtectedCharSeque(StringTable.STR_ARE_YOU_KIDDING_ME);
          return true;
        }

        MC_CLASSaB block;
        if ((block =
                    (MC_CLASSaB)
                        WorldChunkBlockAccess.getObject2(WorldChunkBlockAccess.findObject(path)))
                == null
            || block == MC_CLASSWD.MC_FIELD$C) {
          try {
            block = (MC_CLASSaB) WorldChunkBlockAccess.findObject(NumberParser.getInt(path));
          } catch (Exception exception) {
          }
        }

        if (block != null && block != MC_CLASSWD.MC_FIELD$C) {
          path = ((MC_CLASSkB) WorldChunkBlockAccess.getObject3(block)).MC_METHODsK();
          BlockStateMatcher1_17 blockStateMatcher1_17 = new BlockStateMatcher1_17(path, block);
          if (texts[1].checkProtectedString(StringTable.STR_ADD)) {
            if (blockPropertyInfo.matchesBlockStateMatcher1(blockStateMatcher1_17)) {
              ProtectedStringBuilder builder;
              (builder = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcher1_17.getString());
              builder.appendProtectedCharSeque(StringTable.STR_ALREADY_IN_XRAY_LIST);
            } else {
              blockPropertyInfo.supportsBlockStateMatcher1(blockStateMatcher1_17);
              blockPropertyInfo.tick();
              ProtectedStringBuilder builder2;
              (builder2 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcher1_17.getString());
              builder2.appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_ADDED_TO_XRAY_LIST);
              commandSender.setProtectedCharSeque(builder2);
              if (xray.initialized) {
                xray.execute2();
              }
            }
          } else if (texts[1].checkProtectedString(StringTable.STR_DEL2)) {
            if (blockPropertyInfo.matchesBlockStateMatcher1(blockStateMatcher1_17)) {
              blockPropertyInfo.containsBlockStateMatcher1(blockStateMatcher1_17);
              blockPropertyInfo.tick();
              ProtectedStringBuilder builder3;
              (builder3 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcher1_17.getString());
              builder3.appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_REMOVED_FROM_XRAY_LIS);
              commandSender.setProtectedCharSeque(builder3);
              if (xray.initialized) {
                xray.execute2();
              }
            } else {
              ProtectedStringBuilder builder4;
              (builder4 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcher1_17.getString());
              builder4.appendProtectedCharSeque(StringTable.STR_DOES_NOT_EXIST_IN_THE_XRAY_LIST);
              commandSender.setProtectedCharSeque(builder4);
            }
          }
        } else {
          ProtectedStringBuilder builder5;
          (builder5 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
              .appendProtectedCharSeque(texts[2]);
          builder5.appendProtectedCharSeque(StringTable.STR_NOT_FOUND);
          commandSender.setProtectedCharSeque(builder5);
        }
      } else {
        if (!texts[1].checkProtectedString(StringTable.protectedString127)) {
          commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_XRAY_ADD_DEL_BLOC);
          return true;
        }

        if (blockPropertyInfo.getInt() == 0) {
          commandSender.setProtectedCharSeque(StringTable.STR_XRAY_LIST_IS_EMPTY);
        } else {
          ProtectedStringBuilder builder6;
          (builder6 = new ProtectedStringBuilder())
              .appendProtectedCharSeque(StringTable.STR_BLOCKS_IN_XRAY_LIST);

          for (int index = 0; index < blockPropertyInfo.getInt(); index++) {
            builder6.appendString(blockPropertyInfo.getBlockStateMatcher1(index).getString());
            if (index < blockPropertyInfo.getInt() - 1) {
              builder6.appendString(", ");
            }
          }

          commandSender.setProtectedCharSeque(builder6);
        }
      }
    } else {
      commandSender.setProtectedCharSeque(StringTable.STR_MOD_IS_NOT_LOADED);
    }

    return false;
  }
}
