package com.doomsdayclient;

import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSII;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSmI;

public class MinecraftVersionEntry26_1 extends MinecraftVersionEntry {
  private MC_CLASS_A mc_A;
  private MC_CLASS6C mc6C;
  private static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private Object object;

  @Override
  public void setObject(Object mc6C2) {
    if (mc6C2 instanceof MC_CLASS6C) {
      this.mc6C = (MC_CLASS6C) mc6C2;
    } else if (mc6C2 instanceof MC_CLASSaB) {
      this.mc6C = ((MC_CLASSaB) mc6C2).MC_METHOD8S();
    }

    this.mc_A = null;
  }

  public static MC_CLASS_A getMc_A(MC_CLASS6C item) {
    return item == MC_CLASSRD.MC_FIELD9C ? MC_CLASS_A.MC_FIELD4B : new MC_CLASS_A(getMc8B(item));
  }

  private static MC_CLASS8B getMc8B(MC_CLASS6C item) {
    MC_CLASSmI dataComponentMap =
        MC_CLASSmI.MC_METHOD9S()
            .MC_METHOD0S(MC_CLASSII.MC_FIELDJK)
            .MC_METHODAT(MC_CLASSII.MC_FIELDyH, item.MC_METHOD$S().MC_METHOD_S().MC_METHOD6Q())
            .MC_METHODAT(MC_CLASSII.MC_FIELDKK, MC_CLASSQB.MC_METHODCT(item.MC_METHODBT()))
            .MC_METHODDT();
    return MC_CLASS8B.MC_METHODET(item, dataComponentMap);
  }

  @Override
  public Object getMc_A() {
    if (this.mc_A == null || this.object != mcAA.MC_FIELDiB) {
      if (mcAA.MC_FIELDiB == null) {
        this.mc_A = getMc_A(this.mc6C);
      } else {
        this.mc_A = new MC_CLASS_A(this.mc6C);
      }

      this.object = mcAA.MC_FIELDiB;
    }

    return this.mc_A;
  }
}
