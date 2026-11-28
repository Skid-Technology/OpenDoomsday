package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASSFH;
import net.minecraft.obf.MC_CLASSGF;
import net.minecraft.obf.MC_CLASSHF;
import net.minecraft.obf.MC_CLASS_A;

public class EntityIconDrawer1_17 extends EntityIconDrawerBase {
  private EntityIconDrawer1_17() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMc6C(((MC_CLASS_A) itemStack).MC_METHODlB())));
  }

  private boolean matchesMc6C(MC_CLASS6C item) {
    return !(!(item instanceof MC_CLASSFH)
        && !(item instanceof MC_CLASS7C)
        && !(item instanceof MC_CLASSGF)
        && !(item instanceof MC_CLASSHF));
  }
}
