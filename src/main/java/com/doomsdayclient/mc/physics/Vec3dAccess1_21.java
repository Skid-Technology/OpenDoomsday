package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASSED;
import net.minecraft.obf.MC_CLASSGD;

public class Vec3dAccess1_21 extends Vec3dAccess1_19_3 {
  @Override
  public Object fromObject(Object playerTeam) {
    return MC_CLASSGD.MC_METHODIH(((MC_CLASSED) playerTeam).MC_METHODHH());
  }

  @Override
  public void dispatch() {
    MC_CLASS2A.MC_METHODJH().set(MC_CLASS2A.MC_METHODpA());
  }
}
