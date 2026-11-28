package com.doomsdayclient.render.shader;

import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSZB;

public class PositionTexColorVertexFormat1_21_2 extends PositionTexColorVertexFormat {
  private static final MC_CLASSZB MC_ZB = MC_CLASSIA.MC_METHODMA().MC_METHODzD();

  @Override
  public Object getObject() {
    return MC_CLASSDC.MC_FIELDLC;
  }

  @Override
  public Object readObject() {
    return MC_ZB.MC_METHODQF(MC_CLASSDC.MC_FIELDLC);
  }
}
