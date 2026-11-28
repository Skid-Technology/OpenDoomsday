package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASSFG;
import net.minecraft.obf.MC_CLASSOF;
import net.minecraft.obf.MC_CLASSVF;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSpG;
import net.minecraft.obf.MC_CLASSqG;
import net.minecraft.obf.MC_CLASSrG;
import net.minecraft.obf.MC_CLASSsG;
import net.minecraft.obf.MC_CLASStG;
import net.minecraft.obf.MC_CLASSuG;

public class BlockIconDrawer1_14 extends BlockIconDrawerBase {
  private BlockIconDrawer1_14() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMc_A(((MC_CLASSpA) itemStack).MC_METHODVB())));
  }

  private boolean matchesMc_A(MC_CLASS_A item) {
    return !(!(item instanceof MC_CLASSpG)
        && !(item instanceof MC_CLASSOF)
        && !(item instanceof MC_CLASSqG)
        && !(item instanceof MC_CLASSrG)
        && !(item instanceof MC_CLASSVF)
        && !(item instanceof MC_CLASSsG)
        && !(item instanceof MC_CLASStG)
        && !(item instanceof MC_CLASSuG)
        && !(item instanceof MC_CLASSFG));
  }
}
