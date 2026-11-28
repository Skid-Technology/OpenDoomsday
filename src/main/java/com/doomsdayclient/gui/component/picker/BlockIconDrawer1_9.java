package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASS7D;
import net.minecraft.obf.MC_CLASSAF;
import net.minecraft.obf.MC_CLASSBF;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSDF;
import net.minecraft.obf.MC_CLASSEF;
import net.minecraft.obf.MC_CLASSFF;
import net.minecraft.obf.MC_CLASS_D;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;

public class BlockIconDrawer1_9 extends BlockIconDrawerBase {
  private BlockIconDrawer1_9() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMcbA(((MC_CLASSaA) itemStack).MC_METHODvA())));
  }

  private boolean matchesMcbA(MC_CLASSbA item) {
    return !(!(item instanceof MC_CLASSAF)
        && !(item instanceof MC_CLASS7D)
        && !(item instanceof MC_CLASSBF)
        && !(item instanceof MC_CLASSCF)
        && !(item instanceof MC_CLASS_D)
        && !(item instanceof MC_CLASSDF)
        && !(item instanceof MC_CLASSEF)
        && !(item instanceof MC_CLASSFF));
  }
}
