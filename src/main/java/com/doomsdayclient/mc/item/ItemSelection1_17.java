package com.doomsdayclient.mc.item;

import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.setting.visitor.BlockHighlightVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS_A;

public class ItemSelection1_17 extends ItemStackMatcher1_17 implements ItemSelectionFilter {
  public BlockHighlightVisitor blockHighlightVisitor;

  @Override
  public AbstractItemEntry getAbstractItemEntry(JsonObject jsonObject) {
    ProtectedString text;
    ProtectedString text2;
    if ((text2 = text = jsonObject.getProtectedString(StringTable.STR_KEY)) == null) {
      return null;
    } else {
      int intValue = jsonObject.getInt(StringTable.STR_META);
      MC_CLASS6C item;
      if ((item =
              (MC_CLASS6C)
                  WorldChunkBlockAccess.getObject4(
                      WorldChunkBlockAccess.findObject(text2.readString())))
          == null) {
        return null;
      } else {
        ItemSelectionEntry1_17 abstractItemEntry;
        (abstractItemEntry =
                    new ItemSelectionEntry1_17(text, intValue, item, this.blockHighlightVisitor))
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
  public ItemEntry1_17 getItemEntry1_17(MC_CLASS_A itemStack) {
    String text = WorldChunkBlockAccess.getString3(itemStack.MC_METHODlB());
    String text2 = WorldChunkBlockAccess.getString4(itemStack.MC_METHODlB());
    if (!StringTable.STR_MINECRAFT3.checkString(text2)) {
      text = text2 + ':' + text;
    }

    return new ItemSelectionEntry1_17(
        new ProtectedString(text), 0, itemStack.MC_METHODlB(), this.blockHighlightVisitor);
  }

  @Override
  public void setBlockHighlightVisitor(BlockHighlightVisitor blockHighlightVisitor2) {
    this.blockHighlightVisitor = blockHighlightVisitor2;
  }

  public BlockHighlightVisitor getBlockHighlightVisitor() {
    return this.blockHighlightVisitor;
  }
}
