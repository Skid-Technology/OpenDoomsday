package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFI;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSOC;
import net.minecraft.obf.MC_CLASS_A;

public class ModernBlockPosAccessAdapter26_3 extends MC_CLASSNC {
  private MC_CLASSOC mcOC;

  @Override
  public MC_CLASSOC MC_METHODgS() {
    MC_CLASSOC mcOC2 = super.MC_METHODgS();
    if (this.mcOC == null) {
      this.mcOC = mcOC2;
    }

    return mcOC2;
  }

  public int getInt(Object itemStack) {
    MC_CLASSAA instance;
    (instance = MC_CLASSAA.MC_METHODuA())
        .MC_METHODMQ()
        .MC_METHODNQ(
            this,
            (MC_CLASS_A) itemStack,
            MC_CLASSFI.MC_FIELDwH,
            instance.MC_FIELDiB,
            instance.MC_FIELDWA,
            0);
    if (!this.MC_METHODhS() && this.mcOC != null) {
      it.unimi.dsi.fastutil.ints.IntList list = this.mcOC.MC_METHODiS();
      return list.isEmpty() ? -1 : list.getInt(0);
    } else {
      return -1;
    }
  }
}
