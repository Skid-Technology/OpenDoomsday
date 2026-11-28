package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASSgC;
import net.minecraft.obf.MC_CLASShC;
import net.minecraft.obf.MC_CLASSiC;

public class ItemIconDrawer1_8_9 extends ItemIconDrawerBase {
  private ItemIconDrawer1_8_9() {}

  @Override
  public boolean matchesObject(Object itemStack2) {
    if (itemStack2 == null) {
      return false;
    } else {
      MC_CLASSNA itemStack = (MC_CLASSNA) itemStack2;
      if (itemStack.MC_METHODVA() instanceof MC_CLASS_A
          && MC_CLASS_A.MC_METHODyB(itemStack.MC_METHOD0A())) {
        return true;
      } else {
        return itemStack.MC_METHODVA() == A.MC_FIELDrE && itemStack.MC_METHOD0A() == 1
            || this.matchesMcdA(itemStack.MC_METHODVA());
      }
    }
  }

  private boolean matchesMcdA(MC_CLASSdA item) {
    if (item == A.MC_FIELDxE) {
      return true;
    } else {
      return !(!(item instanceof MC_CLASSiC)
          && !(item instanceof MC_CLASSeC)
          && !(item instanceof MC_CLASSfC)
          && !(item instanceof MC_CLASSgC)
          && !(item instanceof MC_CLASShC));
    }
  }
}
