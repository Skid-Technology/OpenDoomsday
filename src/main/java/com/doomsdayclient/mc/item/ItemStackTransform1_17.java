package com.doomsdayclient.mc.item;

import net.minecraft.obf.MC_CLASSGB;

public class ItemStackTransform1_17 extends ItemStackTransform {
  @Override
  public Object getObject(Object textureAtlasSprite) {
    return ((MC_CLASSGB) textureAtlasSprite).MC_METHOD_B().MC_METHODAC();
  }
}
