package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS_E;
import net.minecraft.obf.MC_CLASSaE;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShF;
import net.minecraft.obf.MC_CLASSiF;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSkF;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSwF;
import net.minecraft.obf.MC_CLASSxF;
import net.minecraft.obf.MC_CLASSyB;

public class ItemIconDrawer1_13_1 extends ItemIconDrawerBase {
  private ItemIconDrawer1_13_1() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMc0A(((MC_CLASSmA) itemStack).MC_METHODXB())));
  }

  private boolean matchesMc0A(MC_CLASS0A item) {
    if (item instanceof MC_CLASSkF) {
      return false;
    } else {
      return !(!(item instanceof MC_CLASSwF)
          && !(item instanceof MC_CLASSgF)
          && !(item instanceof MC_CLASShF)
          && !(item instanceof MC_CLASSaE)
          && !(item instanceof MC_CLASSiF)
          && !(item instanceof MC_CLASSjF)
          && !(item instanceof MC_CLASSkF)
          && !(item instanceof MC_CLASS_E)
          && !(item instanceof MC_CLASSxF)
          && item != MC_CLASSyB.MC_FIELD_J);
    }
  }
}
