package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSkC;

public class DrawContext1_20 extends DrawContextFactory {
  @Override
  public Object getObject(Object guiGraphics) {
    return ((MC_CLASSkC) guiGraphics).MC_METHOD3F();
  }
}
