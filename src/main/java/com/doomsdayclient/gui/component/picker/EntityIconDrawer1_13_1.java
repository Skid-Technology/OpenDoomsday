package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS_E;
import net.minecraft.obf.MC_CLASSfF;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShF;
import net.minecraft.obf.MC_CLASSmA;

public class EntityIconDrawer1_13_1 extends EntityIconDrawerBase {
  private EntityIconDrawer1_13_1() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMc0A(((MC_CLASSmA) itemStack).MC_METHODXB())));
  }

  private boolean matchesMc0A(MC_CLASS0A item) {
    return !(!(item instanceof MC_CLASSfF)
        && !(item instanceof MC_CLASSgF)
        && !(item instanceof MC_CLASShF)
        && !(item instanceof MC_CLASS_E));
  }
}
