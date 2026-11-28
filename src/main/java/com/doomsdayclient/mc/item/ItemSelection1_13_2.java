package com.doomsdayclient.mc.item;

import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.setting.visitor.BlockHighlightVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSmA;

public class ItemSelection1_13_2 extends ItemStackMatcher1_13_2 implements ItemSelectionFilter {
  public BlockHighlightVisitor blockHighlightVisitor;

  @Override
  public AbstractItemEntry getAbstractItemEntry(JsonObject jsonObject) {
    ProtectedString text;
    ProtectedString text2;
    if ((text2 = text = jsonObject.getProtectedString(StringTable.STR_KEY)) == null) {
      return null;
    } else {
      int intValue = jsonObject.getInt(StringTable.STR_META);
      MC_CLASS0A item;
      if ((item =
              (MC_CLASS0A) MC_CLASSTB.MC_FIELDvJ.MC_METHOD7B(new MC_CLASSUB(text2.readString())))
          == null) {
        return null;
      } else {
        MC_CLASSmA itemStack = new MC_CLASSmA(item);
        ItemSelectionEntry1_13 abstractItemEntry;
        (abstractItemEntry =
                    new ItemSelectionEntry1_13(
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
  public ItemEntry1_13 getItemEntry1_13(MC_CLASSmA itemStack) {
    String path = MC_CLASSTB.MC_FIELDvJ.MC_METHOD9B(itemStack.MC_METHODXB()).MC_METHOD0B();
    String namespace = MC_CLASSTB.MC_FIELDvJ.MC_METHOD9B(itemStack.MC_METHODXB()).MC_METHODXE();
    if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
      path = namespace + ':' + path;
    }

    return new ItemSelectionEntry1_13(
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
