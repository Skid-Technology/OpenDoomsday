package com.doomsdayclient.mc.player;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSjH;

public class EquippedHandsAccess1_19_4 extends EquippedHandsAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public Object getObject() {
    return this.mcAA.MC_FIELDiB.MC_METHODfO().MC_METHODgO();
  }

  @Override
  public Object readObject() {
    return this.mcAA.MC_FIELDiB.MC_METHODfO().MC_METHODhO();
  }

  @Override
  public Object getObject(Object explosion) {
    return this.mcAA.MC_FIELDiB.MC_METHODfO().MC_METHODiO((MC_CLASSjH) explosion);
  }

  @Override
  public Object computeObject(Object entity, Object entity2) {
    return this.mcAA
        .MC_FIELDiB
        .MC_METHODfO()
        .MC_METHODjO((MC_CLASSVA) entity, (MC_CLASSVA) entity2);
  }

  @Override
  public Object createObject(Object entity, Object entity2) {
    return this.mcAA
        .MC_FIELDiB
        .MC_METHODfO()
        .MC_METHODkO((MC_CLASSVA) entity, (MC_CLASSVA) entity2);
  }
}
