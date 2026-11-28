package com.doomsdayclient.mc.block;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSOC;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSuB;

public class MutableBlockPosAccessHandler1_21_5 extends MC_CLASSIC {
  private final MutableBlockPosAccessAdapter1_21_5 mutableBlockPosAccessAdapt;
  public final List list;
  public boolean enabled;
  @Nullable public MC_CLASSgB mcgB;
  public MC_CLASSNC mcNC;
  @Nullable private MC_CLASSuB mcuB;
  private MC_CLASSOC mcOC;
  public int[] ints;
  @Nullable private MC_CLASSPC mcPC;
  @Nullable private Object object;
  public Supplier supplier;

  public MutableBlockPosAccessHandler1_21_5(
      MutableBlockPosAccessAdapter1_21_5 mutableBlockPosAccessAdapt2) {
    super(mutableBlockPosAccessAdapt2);
    this.mutableBlockPosAccessAdapt = mutableBlockPosAccessAdapt2;
    this.list = new ArrayList();
    this.mcNC = MC_CLASSNC.MC_FIELD$C;
    this.mcOC = MC_CLASSOC.MC_FIELD_C;
    this.ints = new int[0];
    this.supplier = MutableBlockPosAccessAdapter1_21_5.SUPPLIER;
  }

  public void MC_METHODQF() {
    this.list.clear();
    this.mcuB = null;
    this.mcOC = MC_CLASSOC.MC_FIELD_C;
    this.mcPC = null;
    this.object = null;
    Arrays.fill(this.ints, -1);
    this.enabled = false;
    this.mcgB = null;
    this.mcNC = MC_CLASSNC.MC_FIELD$C;
    this.supplier = MutableBlockPosAccessAdapter1_21_5.SUPPLIER;
  }

  public List MC_METHODRF() {
    return this.list;
  }

  public void MC_METHODSF(MC_CLASSuB mcuB2) {
    this.mcuB = mcuB2;
  }

  public void MC_METHODTF(boolean enabled2) {
    this.enabled = enabled2;
  }

  public void MC_METHODUF(Supplier supplier2) {
    this.supplier = supplier2;
  }

  public void MC_METHODVF(MC_CLASSgB mcgB2) {
    this.mcgB = mcgB2;
  }

  public void MC_METHODWF(MC_CLASSNC mcNC2) {
    this.mcNC = mcNC2;
  }

  public void MC_METHODXF(MC_CLASSPC specialModelRenderer, Object object2) {
    this.mcPC = this.getMcPC(specialModelRenderer);
    this.object = object2;
  }

  private MC_CLASSPC getMcPC(MC_CLASSPC mcPC2) {
    return mcPC2;
  }

  public void MC_METHODYF(MC_CLASSOC mcOC2) {
    this.mcOC = mcOC2;
  }

  public int[] MC_METHODZF(int intIndex) {
    if (intIndex > this.ints.length) {
      this.ints = new int[intIndex];
      Arrays.fill(this.ints, -1);
    }

    return this.ints;
  }
}
