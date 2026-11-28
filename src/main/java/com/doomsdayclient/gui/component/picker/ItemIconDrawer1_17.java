package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASS.I;
import net.minecraft.obf.MC_CLASS0I;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASSEE;
import net.minecraft.obf.MC_CLASSGF;
import net.minecraft.obf.MC_CLASSHF;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSUG;
import net.minecraft.obf.MC_CLASSVG;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_I;

public class ItemIconDrawer1_17 extends ItemIconDrawerBase {
  private ItemIconDrawer1_17() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMc6C(((MC_CLASS_A) itemStack).MC_METHODlB())));
  }

  private boolean matchesMc6C(MC_CLASS6C item) {
    if (item instanceof MC_CLASS0I) {
      return false;
    } else {
      return !(!(item instanceof I)
          && !(item instanceof MC_CLASS7C)
          && !(item instanceof MC_CLASSGF)
          && !(item instanceof MC_CLASSHF)
          && !(item instanceof MC_CLASSEE)
          && !(item instanceof MC_CLASSUG)
          && !(item instanceof MC_CLASSVG)
          && !(item instanceof MC_CLASS_I)
          && item != MC_CLASSRD.MC_FIELDyE);
    }
  }
}
