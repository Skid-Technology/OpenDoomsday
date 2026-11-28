package com.doomsdayclient.mc.item;

import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.setting.visitor.BlockHighlightVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSpA;

public class ItemSelection1_14 extends ItemStackMatcher1_14 implements ItemSelectionFilter {
  public BlockHighlightVisitor blockHighlightVisitor;

  @Override
  public AbstractItemEntry getAbstractItemEntry(JsonObject jsonObject) {
    ProtectedString text;
    ProtectedString text2;
    if ((text2 = text = jsonObject.getProtectedString(StringTable.STR_KEY)) == null) {
      return null;
    } else {
      int intValue = jsonObject.getInt(StringTable.STR_META);
      MC_CLASS_A orDefault;
      if ((orDefault =
              (MC_CLASS_A) MC_CLASSVB.MC_FIELDrI.MC_METHOD6B(new MC_CLASSXB(text2.readString())))
          == null) {
        return null;
      } else {
        MC_CLASSpA itemStack = new MC_CLASSpA(orDefault);
        ItemSelectionEntry1_14 abstractItemEntry;
        (abstractItemEntry =
                    new ItemSelectionEntry1_14(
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
  public ItemEntry1_14 getItemEntry1_14(MC_CLASSpA itemStack) {
    String path = MC_CLASSVB.MC_FIELDrI.MC_METHOD8B(itemStack.MC_METHODVB()).MC_METHOD9B();
    String namespace = MC_CLASSVB.MC_FIELDrI.MC_METHOD8B(itemStack.MC_METHODVB()).MC_METHODqN();
    if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
      path = namespace + ':' + path;
    }

    return new ItemSelectionEntry1_14(
        new ProtectedString(path), 0, itemStack, this.blockHighlightVisitor);
  }

  @Override
  public void setBlockHighlightVisitor(BlockHighlightVisitor blockHighlightVisitor2) {
    this.blockHighlightVisitor = blockHighlightVisitor2;
  }

  public BlockHighlightVisitor getBlockHighlightVisitor() {
    return this.blockHighlightVisitor;
  }
}
