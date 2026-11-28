package com.doomsdayclient.mc.item;

import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.setting.BlockHighlightColorSetting;
import com.doomsdayclient.setting.visitor.BlockHighlightVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSaA;

public class ItemSelectionEntry1_8 extends ItemEntry1_8 implements ItemFilterPredicate {
  public BlockHighlightColorSetting blockHighlightColorSetting =
      new BlockHighlightColorSetting(this);
  public BlockHighlightColorSetting blockHighlightColorSetting2 =
      new BlockHighlightColorSetting(this);

  public ItemSelectionEntry1_8(
      ProtectedString text,
      int intValue,
      MC_CLASSaA itemStack,
      BlockHighlightVisitor blockHighlightVisitor) {
    super(text, intValue, itemStack);
    this.blockHighlightColorSetting.fastArrayList2.matchesObject(blockHighlightVisitor);
    this.blockHighlightColorSetting2.fastArrayList2.matchesObject(blockHighlightVisitor);
  }

  @Override
  public JsonObject getJsonObject() {
    JsonObject jsonObject = super.getJsonObject();
    Object value;
    if ((value = this.blockHighlightColorSetting.getObject()) != null) {
      jsonObject.createObject(StringTable.STR_OUTLINE2, value);
    }

    if ((value = this.blockHighlightColorSetting2.getObject()) != null) {
      jsonObject.createObject(StringTable.STR_FILL2, value);
    }

    return jsonObject;
  }

  @Override
  public BlockHighlightColorSetting getBlockHighlightColorSetting() {
    return this.blockHighlightColorSetting;
  }

  @Override
  public BlockHighlightColorSetting getBlockHighlightColorSetting2() {
    return this.blockHighlightColorSetting2;
  }
}
