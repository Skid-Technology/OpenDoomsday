package com.doomsdayclient.mc.block;

import java.util.Arrays;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSiA;

public class MutableBlockPosAccessHandler1_21_4 extends MC_CLASSVB {
  private final MutableBlockPosAccessAdapter1_21_4 mutableBlockPosAccessAdapt;
  public MC_CLASSAA mcAA;
  private MC_CLASSiA mciA;
  private MC_CLASSYB mcYB;
  public int[] ints;
  private MC_CLASSZB mcZB;
  private Object object;

  public MutableBlockPosAccessHandler1_21_4(
      MutableBlockPosAccessAdapter1_21_4 mutableBlockPosAccessAdapt2) {
    super(mutableBlockPosAccessAdapt2);
    this.mutableBlockPosAccessAdapt = mutableBlockPosAccessAdapt2;
    this.mcYB = MC_CLASSYB.MC_FIELD3A;
    this.ints = new int[0];
  }

  public void MC_METHODqC() {
    this.mcAA = null;
    this.mciA = null;
    this.mcYB = MC_CLASSYB.MC_FIELD3A;
    this.mcZB = null;
    this.object = null;
    Arrays.fill(this.ints, -1);
  }

  public void MC_METHODrC(MC_CLASSAA mcAA2, MC_CLASSiA mciA2) {
    this.mcAA = mcAA2;
    this.mciA = mciA2;
  }

  public void MC_METHODsC(MC_CLASSZB specialModelRenderer, Object object2, MC_CLASSAA mcAA2) {
    this.mcAA = mcAA2;
    this.mcZB = this.getMcZB(specialModelRenderer);
    this.object = object2;
  }

  private MC_CLASSZB getMcZB(MC_CLASSZB mcZB2) {
    return mcZB2;
  }

  public void MC_METHODtC(MC_CLASSYB mcYB2) {
    this.mcYB = mcYB2;
  }

  public int[] MC_METHODuC(int intIndex) {
    if (intIndex > this.ints.length) {
      this.ints = new int[intIndex];
      Arrays.fill(this.ints, -1);
    }

    return this.ints;
  }

  public MC_CLASSaB getMcaB() {
    return this.mcAA != null
        ? this.mcAA.MC_METHODvC().MC_METHODwC(this.mutableBlockPosAccessAdapt.mcTB)
        : MC_CLASSaB.MC_FIELD4A;
  }

  public boolean isActive() {
    return (this.mcAA != null && this.mcAA.MC_METHODoC());
  }

  public boolean isValid() {
    return (this.mcAA != null && this.mcAA.MC_METHODxC());
  }
}
