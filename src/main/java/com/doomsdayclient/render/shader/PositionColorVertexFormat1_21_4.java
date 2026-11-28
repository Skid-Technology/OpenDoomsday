package com.doomsdayclient.render.shader;

import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASS_B;

public class PositionColorVertexFormat1_21_4 extends PositionColorVertexFormat {
  public MC_CLASSFB mcFB = MC_CLASSIA.MC_METHODDA().MC_METHODJC();

  @Override
  public Object getObject() {
    return MC_CLASS_B.MC_FIELDmB;
  }

  @Override
  public Object readObject() {
    return this.mcFB.MC_METHODIE(MC_CLASS_B.MC_FIELDmB);
  }
}
