package com.doomsdayclient.mc.item;

import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.mc.block.BlockPresetEntry;
import com.doomsdayclient.mc.block.BlockPresetRegistry;
import com.doomsdayclient.setting.visitor.BlockHighlightVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;

public class ItemSelection1_8 extends ItemStackMatcher1_8 implements ItemSelectionFilter {
  public BlockHighlightVisitor blockHighlightVisitor;

  @Override
  public AbstractItemEntry getAbstractItemEntry(JsonObject jsonObject) {
    ProtectedString text;
    ProtectedString text2;
    if ((text2 = text = jsonObject.getProtectedString(StringTable.STR_KEY)) == null) {
      return null;
    } else {
      ProtectedString text3 = null;
      int intValue;
      if ((intValue = text2.fromInt(58)) >= 0) {
        text3 = text2.append(0, intValue);
        text2 = text2.withInt(intValue + 1);
      }

      int intValue2 = intValue = jsonObject.getInt(StringTable.STR_META);
      MC_CLASSbA byNameOrId;
      BlockPresetEntry blockPresetEntry;
      if ((blockPresetEntry = BlockPresetRegistry.computeBlockPresetEntry(text2, intValue2))
          != null) {
        if (text3 != null) {
          byNameOrId =
              MC_CLASSbA.MC_METHODyM(
                  text3.readString() + ':' + blockPresetEntry.protectedString.readString());
        } else {
          byNameOrId = MC_CLASSbA.MC_METHODyM(blockPresetEntry.protectedString.readString());
        }
      } else if (text3 != null) {
        byNameOrId = MC_CLASSbA.MC_METHODyM(text3.readString() + ':' + text2.readString());
      } else {
        byNameOrId = MC_CLASSbA.MC_METHODyM(text2.readString());
      }

      if (byNameOrId == null) {
        return null;
      } else {
        MC_CLASSaA itemStack = new MC_CLASSaA(byNameOrId);
        ItemSelectionEntry1_8 abstractItemEntry;
        (abstractItemEntry =
                    new ItemSelectionEntry1_8(
                        text, intValue, itemStack, this.blockHighlightVisitor))
                .enabled =
            jsonObject.matchesProtectedString(StringTable.STR_SELECTED2);
        abstractItemEntry.blockHighlightColorSetting.setObject(
            jsonObject.getObject(StringTable.STR_OUTLINE2));
        abstractItemEntry.blockHighlightColorSetting2.setObject(
            jsonObject.getObject(StringTable.STR_FILL2));
        return abstractItemEntry;
      }
    }
  }

  @Override
  public ItemEntry1_8 getItemEntry1_8(MC_CLASSaA itemStack) {
    String text = findString(itemStack.MC_METHODvA());
    BlockPresetEntry blockPresetEntry;
    String text2 =
        (blockPresetEntry =
                BlockPresetRegistry.createBlockPresetEntry(
                    new ProtectedString(getString(itemStack.MC_METHODvA())),
                    itemStack.MC_METHODXD()))
            .protectedString.readString();
    int index = blockPresetEntry.index;
    if (!StringTable.STR_MINECRAFT3.checkString(text)) {
      text2 = text + ':' + text2;
    }

    return new ItemSelectionEntry1_8(
        new ProtectedString(text2), index, itemStack, this.blockHighlightVisitor);
  }

  @Override
  public void setBlockHighlightVisitor(BlockHighlightVisitor blockHighlightVisitor2) {
    this.blockHighlightVisitor = blockHighlightVisitor2;
  }

  public BlockHighlightVisitor getBlockHighlightVisitor() {
    return this.blockHighlightVisitor;
  }
}
