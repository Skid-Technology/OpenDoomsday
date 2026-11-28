package com.doomsdayclient.gui.component.picker;

import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASSEE;
import net.minecraft.obf.MC_CLASSFH;
import net.minecraft.obf.MC_CLASSGF;
import net.minecraft.obf.MC_CLASSHF;
import net.minecraft.obf.MC_CLASSTG;
import net.minecraft.obf.MC_CLASSUG;
import net.minecraft.obf.MC_CLASSVG;
import net.minecraft.obf.MC_CLASS_A;

public class BlockIconDrawer1_17 extends BlockIconDrawerBase {
  private BlockIconDrawer1_17() {}

  @Override
  public boolean matchesObject(Object itemStack) {
    return (!(itemStack == null) && (this.matchesMc6C(((MC_CLASS_A) itemStack).MC_METHODlB())));
  }

  private boolean matchesMc6C(MC_CLASS6C item) {
    return !(!(item instanceof MC_CLASSFH)
        && !(item instanceof MC_CLASSTG)
        && !(item instanceof MC_CLASS7C)
        && !(item instanceof MC_CLASSGF)
        && !(item instanceof MC_CLASSHF)
        && !(item instanceof MC_CLASSEE)
        && !(item instanceof MC_CLASSUG)
        && !(item instanceof MC_CLASSVG));
  }
}
