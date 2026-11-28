package com.doomsdayclient.render.shader;

import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASS_B;

public class PositionVertexFormat1_21_4 extends PositionVertexFormat {
  private static final MC_CLASSFB MC_FB = MC_CLASSIA.MC_METHODDA().MC_METHODJC();

  @Override
  public Object getObject() {
    return MC_CLASS_B.MC_FIELDoB;
  }

  @Override
  public Object readObject() {
    return MC_FB.MC_METHODIE(MC_CLASS_B.MC_FIELDoB);
  }
}
