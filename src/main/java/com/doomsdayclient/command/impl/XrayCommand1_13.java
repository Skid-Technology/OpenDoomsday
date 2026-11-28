package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.mc.block.BlockPropertyInfo1_13_2;
import com.doomsdayclient.mc.block.BlockStateMatcher1_13;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSWA;

public class XrayCommand1_13 extends XrayCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    Xray xray = super.doomsDay.moduleManager.xray;
    BlockPropertyInfo1_13_2 blockPropertyInfo =
        (BlockPropertyInfo1_13_2) super.doomsDay.moduleManager.xray.getBlockPropertyInfo();
    if (super.doomsDay.moduleManager != null) {
      if (texts.length < 3) {
        commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_XRAY_ADD_DEL_LIST);
        return true;
      }

      if (!texts[1].checkProtectedString(StringTable.STR_ADD)
          && !texts[1].checkProtectedString(StringTable.STR_DEL2)) {
        if (!texts[1].checkProtectedString(StringTable.protectedString127)) {
          commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_XRAY_ADD_DEL_BLOC);
          return true;
        }

        if (blockPropertyInfo.getInt() == 0) {
          commandSender.setProtectedCharSeque(StringTable.STR_XRAY_LIST_IS_EMPTY);
        } else {
          ProtectedStringBuilder builder;
          (builder = new ProtectedStringBuilder())
              .appendProtectedCharSeque(StringTable.STR_BLOCKS_IN_XRAY_LIST);

          for (int index = 0; index < blockPropertyInfo.getInt(); index++) {
            builder.appendString(blockPropertyInfo.getBlockStateMatcher1(index).getString());
            if (index < blockPropertyInfo.getInt() - 1) {
              builder.appendChar(',');
              builder.appendChar(' ');
            }
          }

          commandSender.setProtectedCharSeque(builder);
        }
      } else {
        String text = texts[2].readString();
        MC_CLASSWA block;
        if ((block = (MC_CLASSWA) MC_CLASSTB.MC_FIELDTB.MC_METHOD7B(new MC_CLASSUB(text))) == null
            || block == MC_CLASSFB.MC_FIELDUB) {
          try {
            block = (MC_CLASSWA) MC_CLASSTB.MC_FIELDTB.MC_METHOD8B(NumberParser.getInt(text));
          } catch (Exception exception) {
          }
        }

        if (block != null && block != MC_CLASSFB.MC_FIELDUB) {
          String path = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(block).MC_METHOD0B();
          if (text.equalsIgnoreCase("air")) {
            commandSender.setProtectedCharSeque(StringTable.STR_ARE_YOU_KIDDING_ME);
            return true;
          }

          BlockStateMatcher1_13 blockStateMatcher1_13 = new BlockStateMatcher1_13(path, block);
          if (texts[1].checkProtectedString(StringTable.STR_ADD)) {
            if (blockPropertyInfo.matchesBlockStateMatcher1(blockStateMatcher1_13)) {
              ProtectedStringBuilder builder2;
              (builder2 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcher1_13.getString());
              builder2.appendProtectedCharSeque(StringTable.STR_ALREADY_IN_XRAY_LIST);
              commandSender.setProtectedCharSeque(builder2);
            } else {
              blockPropertyInfo.supportsBlockStateMatcher1(blockStateMatcher1_13);
              blockPropertyInfo.tick();
              ProtectedStringBuilder builder3;
              (builder3 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcher1_13.getString());
              builder3.appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_ADDED_TO_XRAY_LIST);
              commandSender.setProtectedCharSeque(builder3);
              if (xray.initialized) {
                xray.execute2();
              }
            }
          } else if (texts[1].checkProtectedString(StringTable.STR_DEL2)) {
            if (blockPropertyInfo.matchesBlockStateMatcher1(blockStateMatcher1_13)) {
              blockPropertyInfo.containsBlockStateMatcher1(blockStateMatcher1_13);
              blockPropertyInfo.tick();
              ProtectedStringBuilder builder4;
              (builder4 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcher1_13.getString());
              builder4.appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_REMOVED_FROM_XRAY_LIS);
              commandSender.setProtectedCharSeque(builder4);
              if (xray.initialized) {
                xray.execute2();
              }
            } else {
              ProtectedStringBuilder builder5;
              (builder5 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcher1_13.getString());
              builder5.appendProtectedCharSeque(StringTable.STR_DOES_NOT_EXIST_IN_THE_XRAY_LIST);
              commandSender.setProtectedCharSeque(builder5);
            }
          }
        } else {
          ProtectedStringBuilder builder6;
          (builder6 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
              .appendProtectedCharSeque(texts[2]);
          builder6.appendProtectedCharSeque(StringTable.STR_NOT_FOUND);
          commandSender.setProtectedCharSeque(builder6);
        }
      }
    } else {
      commandSender.setProtectedCharSeque(StringTable.STR_MOD_IS_NOT_LOADED);
    }

    return false;
  }
}
