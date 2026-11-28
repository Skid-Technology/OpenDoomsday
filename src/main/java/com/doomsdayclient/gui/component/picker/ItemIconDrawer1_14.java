package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS8G;
import net.minecraft.obf.MC_CLASS9G;
import net.minecraft.obf.MC_CLASSFG;
import net.minecraft.obf.MC_CLASSVF;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqG;
import net.minecraft.obf.MC_CLASSrG;
import net.minecraft.obf.MC_CLASSsG;
import net.minecraft.obf.MC_CLASStG;
import net.minecraft.obf.MC_CLASSuG;

public class ItemIconDrawer1_14 extends ItemIconDrawerBase {
  private ItemIconDrawer1_14() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMc_A(((MC_CLASSpA) itemStack).MC_METHODVB())));
  }

  private boolean matchesMc_A(MC_CLASS_A item) {
    if (item instanceof MC_CLASSuG) {
      return false;
    } else {
      return !(!(item instanceof MC_CLASS8G)
          && !(item instanceof MC_CLASSqG)
          && !(item instanceof MC_CLASSrG)
          && !(item instanceof MC_CLASSVF)
          && !(item instanceof MC_CLASSsG)
          && !(item instanceof MC_CLASStG)
          && !(item instanceof MC_CLASSuG)
          && !(item instanceof MC_CLASSFG)
          && !(item instanceof MC_CLASS9G)
          && item != MC_CLASS5B.MC_FIELDvK);
    }
  }
}
