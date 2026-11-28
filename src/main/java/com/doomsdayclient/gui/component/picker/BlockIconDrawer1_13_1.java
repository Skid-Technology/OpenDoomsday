package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS_E;
import net.minecraft.obf.MC_CLASSaE;
import net.minecraft.obf.MC_CLASSfF;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShF;
import net.minecraft.obf.MC_CLASSiF;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSkF;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSrE;

public class BlockIconDrawer1_13_1 extends BlockIconDrawerBase {
  private BlockIconDrawer1_13_1() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMc0A(((MC_CLASSmA) itemStack).MC_METHODXB())));
  }

  private boolean matchesMc0A(MC_CLASS0A item) {
    return !(!(item instanceof MC_CLASSfF)
        && !(item instanceof MC_CLASSrE)
        && !(item instanceof MC_CLASSgF)
        && !(item instanceof MC_CLASShF)
        && !(item instanceof MC_CLASSaE)
        && !(item instanceof MC_CLASSiF)
        && !(item instanceof MC_CLASSjF)
        && !(item instanceof MC_CLASSkF)
        && !(item instanceof MC_CLASS_E));
  }
}
