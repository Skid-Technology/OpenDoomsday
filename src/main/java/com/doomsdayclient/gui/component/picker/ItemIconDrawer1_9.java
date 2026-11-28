package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASSBF;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSDF;
import net.minecraft.obf.MC_CLASSEF;
import net.minecraft.obf.MC_CLASSFF;
import net.minecraft.obf.MC_CLASSNF;
import net.minecraft.obf.MC_CLASSOF;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASS_D;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;

public class ItemIconDrawer1_9 extends ItemIconDrawerBase {
  private ItemIconDrawer1_9() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    if (itemStack == null) {
      return false;
    } else {
      MC_CLASSaA itemStack2;
      return (((itemStack2 = (MC_CLASSaA) itemStack).MC_METHODvA() == MC_CLASSYC.MC_FIELDUJ
              && itemStack2.MC_METHODXD() == 1)
          || (this.matchesMcbA(itemStack2.MC_METHODvA())));
    }
  }

  private boolean matchesMcbA(MC_CLASSbA item) {
    if (item instanceof MC_CLASSFF) {
      return false;
    } else {
      return !(!(item instanceof MC_CLASSNF)
          && !(item instanceof MC_CLASSBF)
          && !(item instanceof MC_CLASSCF)
          && !(item instanceof MC_CLASS_D)
          && !(item instanceof MC_CLASSDF)
          && !(item instanceof MC_CLASSEF)
          && !(item instanceof MC_CLASSFF)
          && !(item instanceof MC_CLASSOF));
    }
  }
}
