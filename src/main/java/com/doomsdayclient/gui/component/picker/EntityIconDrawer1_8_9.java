package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSdC;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSfC;

public class EntityIconDrawer1_8_9 extends EntityIconDrawerBase {
  private EntityIconDrawer1_8_9() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    if (itemStack == null) {
      return false;
    } else {
      MC_CLASSNA itemStack2;
      return (((itemStack2 = (MC_CLASSNA) itemStack).MC_METHODVA() instanceof MC_CLASS_A
              && MC_CLASS_A.MC_METHODyB(itemStack2.MC_METHOD0A()))
          || (this.matchesMcdA(itemStack2.MC_METHODVA())));
    }
  }

  private boolean matchesMcdA(MC_CLASSdA item) {
    return !(!(item instanceof MC_CLASSdC)
        && !(item instanceof MC_CLASSeC)
        && !(item instanceof MC_CLASSfC));
  }
}
