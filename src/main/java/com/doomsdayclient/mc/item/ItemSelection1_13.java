package com.doomsdayclient.mc.item;

import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.setting.visitor.BlockHighlightVisitor;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSmA;

public class ItemSelection1_13 extends ItemStackMatcher1_13 implements ItemSelectionFilter {
  public BlockHighlightVisitor blockHighlightVisitor;

  @Override
  public AbstractItemEntry getAbstractItemEntry(JsonObject jsonObject) {
    return null;
  }

  @Override
  public ItemEntry1_13 getItemEntry1_13(MC_CLASSmA itemStack) {
    return new ItemSelectionEntry1_13(
        new ProtectedString(itemStack.MC_METHOD4N()), 0, itemStack, this.blockHighlightVisitor);
  }

  @Override
  public void setBlockHighlightVisitor(BlockHighlightVisitor blockHighlightVisitor2) {
    this.blockHighlightVisitor = blockHighlightVisitor2;
  }

  public BlockHighlightVisitor getBlockHighlightVisitor() {
    return this.blockHighlightVisitor;
  }
}
