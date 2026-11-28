package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSRB;

public class MatrixStackTransform1_16 extends MatrixStackTransform {
  @Override
  public Object getObject(Object fluidState) {
    return ((MC_CLASSRB) fluidState).MC_METHODmJ();
  }
}
