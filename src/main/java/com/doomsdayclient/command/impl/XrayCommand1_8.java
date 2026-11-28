package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.mc.block.BlockPropertyInfoLegacy;
import com.doomsdayclient.mc.block.BlockStateMatcherLegacy;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSQB;

public class XrayCommand1_8 extends XrayCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    Xray xray = super.doomsDay.moduleManager.xray;
    BlockPropertyInfoLegacy blockPropertyInfo =
        (BlockPropertyInfoLegacy) super.doomsDay.moduleManager.xray.getBlockPropertyInfo();
    if (super.doomsDay.moduleManager != null) {
      if (texts.length < 2) {
        commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_XRAY_ADD_DEL_LIST);
        return true;
      }

      if ((texts[1].checkProtectedString(StringTable.STR_ADD)
              || texts[1].checkProtectedString(StringTable.STR_DEL2))
          && texts.length > 2) {
        ProtectedString text;
        int intValue = (text = texts[2]).fromInt(58);
        String text2 = null;
        String path;
        if (intValue >= 0) {
          path = text.append(0, intValue).readString();
          text2 = text.withInt(intValue + 1).readString();
        } else {
          path = text.readString();
        }

        MC_CLASS8A blockFromName;
        if ((blockFromName = MC_CLASS8A.MC_METHODTB(path)) == null) {
          ProtectedStringBuilder builder;
          (builder = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
              .appendProtectedCharSeque(texts[2]);
          builder.appendProtectedCharSeque(StringTable.STR_NOT_FOUND);
          commandSender.setProtectedCharSeque(builder);
        } else {
          intValue = 0;
          if (text2 != null) {
            try {
              intValue = NumberParser.getInt(text2);
            } catch (Exception exception) {
            }

            if (intValue == -1) {
              intValue = BlockPropertyInfoLegacy.createInt(blockFromName, text2);
            }

            if (intValue < 0) {
              ProtectedStringBuilder builder2;
              (builder2 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockFromName.MC_METHODtB());
              builder2.appendProtectedCharSeque(StringTable.STR_WITH_METADATA);
              builder2.appendString(text2);
              builder2.appendProtectedCharSeque(StringTable.STR_NOT_FOUND);
              commandSender.setProtectedCharSeque(builder2);
              return true;
            }
          }

          path = ((MC_CLASSQB) MC_CLASS8A.MC_FIELDUB.MC_METHODCD(blockFromName)).MC_METHOD1B();
          if ((text2 = BlockPropertyInfoLegacy.createString(blockFromName, intValue)) == null
              && intValue >= 0) {
            text2 = Integer.toString(intValue);
          }

          BlockStateMatcherLegacy blockStateMatcherLegacy =
              new BlockStateMatcherLegacy(blockFromName, intValue, path, text2);
          if (texts[1].checkProtectedString(StringTable.STR_ADD)) {
            if (blockPropertyInfo.matchesBlockStateMatcherL(blockStateMatcherLegacy)) {
              ProtectedStringBuilder builder3;
              (builder3 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcherLegacy.getString());
              builder3.appendProtectedCharSeque(StringTable.STR_ALREADY_IN_XRAY_LIST);
              commandSender.setProtectedCharSeque(builder3);
            } else {
              blockPropertyInfo.supportsBlockStateMatcherL(blockStateMatcherLegacy);
              blockPropertyInfo.tick();
              ProtectedStringBuilder builder4;
              (builder4 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcherLegacy.getString());
              builder4.appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_ADDED_TO_XRAY_LIST);
              commandSender.setProtectedCharSeque(builder4);
              if (xray.initialized) {
                xray.execute2();
              }
            }
          } else if (texts[1].checkProtectedString(StringTable.STR_DEL2)) {
            if (blockPropertyInfo.matchesBlockStateMatcherL(blockStateMatcherLegacy)) {
              blockPropertyInfo.containsBlockStateMatcherL(blockStateMatcherLegacy);
              blockPropertyInfo.tick();
              ProtectedStringBuilder builder5;
              (builder5 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcherLegacy.getString());
              builder5.appendProtectedCharSeque(StringTable.STR_SUCCESSFULLY_REMOVED_FROM_XRAY_LIS);
              commandSender.setProtectedCharSeque(builder5);
              if (xray.initialized) {
                xray.execute2();
              }
            } else {
              ProtectedStringBuilder builder6;
              (builder6 = new ProtectedStringBuilder(StringTable.STR_BLOCK2))
                  .appendString(blockStateMatcherLegacy.getString());
              builder6.appendProtectedCharSeque(StringTable.STR_DOES_NOT_EXIST_IN_THE_XRAY_LIST);
              commandSender.setProtectedCharSeque(builder6);
            }
          }
        }
      } else {
        if (!texts[1].checkProtectedString(StringTable.protectedString127)) {
          commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_XRAY_ADD_DEL_BLOC);
          return true;
        }

        if (blockPropertyInfo.getInt() == 0) {
          commandSender.setProtectedCharSeque(StringTable.STR_XRAY_LIST_IS_EMPTY);
        } else {
          ProtectedStringBuilder builder7;
          (builder7 = new ProtectedStringBuilder())
              .appendProtectedCharSeque(StringTable.STR_BLOCKS_IN_XRAY_LIST);

          for (int index = 0; index < blockPropertyInfo.getInt(); index++) {
            builder7.appendString(blockPropertyInfo.getBlockStateMatcherL(index).getString());
            if (index < blockPropertyInfo.getInt() - 1) {
              builder7.appendProtectedCharSeque(StringTable.STR_COMMA_SPACE);
            }
          }

          commandSender.setProtectedCharSeque(builder7);
        }
      }
    } else {
      commandSender.setProtectedCharSeque(StringTable.STR_MOD_IS_NOT_LOADED);
    }

    return false;
  }
}
