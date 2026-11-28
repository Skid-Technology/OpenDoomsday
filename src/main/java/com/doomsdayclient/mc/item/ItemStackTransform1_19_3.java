package com.doomsdayclient.mc.item;

import net.minecraft.obf.MC_CLASSlB;

public class ItemStackTransform1_19_3 extends ItemStackTransform {
  @Override
  public Object getObject(Object textureAtlasSprite) {
    return ((MC_CLASSlB) textureAtlasSprite).MC_METHODaO();
  }
}
