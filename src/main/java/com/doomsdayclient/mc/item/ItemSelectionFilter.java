package com.doomsdayclient.mc.item;

import com.doomsdayclient.setting.visitor.BlockHighlightVisitor;

public interface ItemSelectionFilter extends ItemMatchDescriptor {
  void setBlockHighlightVisitor(BlockHighlightVisitor blockHighlightVisitor);
}
