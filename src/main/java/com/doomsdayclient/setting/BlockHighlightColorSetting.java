package com.doomsdayclient.setting;

import com.doomsdayclient.mc.item.ItemFilterPredicate;
import com.doomsdayclient.setting.visitor.BlockHighlightVisitor;
import com.doomsdayclient.setting.visitor.ColorSettingVisitor;
import com.doomsdayclient.setting.visitor.SettingVisitor;

public class BlockHighlightColorSetting extends ColorSetting {
  private ItemFilterPredicate itemFilterPredicate;

  public BlockHighlightColorSetting(ItemFilterPredicate itemFilterPredicate2) {
    super(null);
    this.itemFilterPredicate = itemFilterPredicate2;
  }

  @Override
  public final void setColorSettingVisito(ColorSettingVisitor colorSettingVisito) {
    for (int index2 = 0; index2 < super.fastArrayList2.getIndex(); index2++) {
      SettingVisitor blockHighlightVisitor;
      BlockHighlightVisitor blockHighlightVisitor2;
      if ((blockHighlightVisitor = (SettingVisitor) super.fastArrayList2.getObject(index2))
              instanceof BlockHighlightVisitor
          && (blockHighlightVisitor2 = (BlockHighlightVisitor) blockHighlightVisitor)
              != colorSettingVisito) {
        blockHighlightVisitor2.applyItemFilterPredicat(this.itemFilterPredicate, this);
      }
    }
  }
}
