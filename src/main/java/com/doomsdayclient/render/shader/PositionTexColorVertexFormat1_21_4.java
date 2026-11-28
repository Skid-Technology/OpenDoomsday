package com.doomsdayclient.render.shader;

import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASS_B;

public class PositionTexColorVertexFormat1_21_4 extends PositionTexColorVertexFormat {
  private static final MC_CLASSFB MC_FB = MC_CLASSIA.MC_METHODDA().MC_METHODJC();

  @Override
  public Object getObject() {
    return MC_CLASS_B.MC_FIELDpB;
  }

  @Override
  public Object readObject() {
    return MC_FB.MC_METHODIE(MC_CLASS_B.MC_FIELDpB);
  }
}
