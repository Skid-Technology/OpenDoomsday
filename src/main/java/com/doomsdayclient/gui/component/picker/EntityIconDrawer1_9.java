package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASSAF;
import net.minecraft.obf.MC_CLASSBF;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;

public class EntityIconDrawer1_9 extends EntityIconDrawerBase {
  private EntityIconDrawer1_9() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMcbA(((MC_CLASSaA) itemStack).MC_METHODvA())));
  }

  private boolean matchesMcbA(MC_CLASSbA item) {
    return !(!(item instanceof MC_CLASSAF)
        && !(item instanceof MC_CLASSBF)
        && !(item instanceof MC_CLASSCF));
  }
}
