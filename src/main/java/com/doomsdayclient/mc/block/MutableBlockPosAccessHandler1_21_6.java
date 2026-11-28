package com.doomsdayclient.mc.block;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpA;

public class MutableBlockPosAccessHandler1_21_6 extends MC_CLASSTA {
  private final MutableBlockPosAccessAdapter1_21_6 mutableBlockPosAccessAdapt;
  public final List list;
  public boolean enabled;
  @Nullable public MC_CLASSlA mclA;
  public MC_CLASSmA mcmA;
  @Nullable private MC_CLASSnA mcnA;
  private MC_CLASSoA mcoA;
  public int[] ints;
  @Nullable private MC_CLASSpA mcpA;
  @Nullable private Object object;
  public Supplier supplier;

  public MutableBlockPosAccessHandler1_21_6(
      MutableBlockPosAccessAdapter1_21_6 mutableBlockPosAccessAdapt2) {
    super(mutableBlockPosAccessAdapt2);
    this.mutableBlockPosAccessAdapt = mutableBlockPosAccessAdapt2;
    this.list = new ArrayList();
    this.mcmA = MC_CLASSmA.MC_FIELD7A;
    this.mcoA = MC_CLASSoA.MC_FIELD8A;
    this.ints = new int[0];
    this.supplier = MutableBlockPosAccessAdapter1_21_6.SUPPLIER;
  }

  public void MC_METHODSA() {
    this.list.clear();
    this.mcnA = null;
    this.mcoA = MC_CLASSoA.MC_FIELD8A;
    this.mcpA = null;
    this.object = null;
    Arrays.fill(this.ints, -1);
    this.enabled = false;
    this.mclA = null;
    this.mcmA = MC_CLASSmA.MC_FIELD7A;
    this.supplier = MutableBlockPosAccessAdapter1_21_6.SUPPLIER;
  }

  public List MC_METHODTA() {
    return this.list;
  }

  public void MC_METHODUA(MC_CLASSnA mcnA2) {
    this.mcnA = mcnA2;
  }

  public void MC_METHODVA(boolean enabled2) {
    this.enabled = enabled2;
  }

  public void MC_METHODWA(Supplier supplier2) {
    this.supplier = supplier2;
  }

  public void MC_METHODXA(MC_CLASSlA mclA2) {
    this.mclA = mclA2;
  }

  public void MC_METHODYA(MC_CLASSmA mcmA2) {
    this.mcmA = mcmA2;
  }

  public void MC_METHODZA(MC_CLASSpA specialModelRenderer, Object object2) {
    this.mcpA = this.getMcpA(specialModelRenderer);
    this.object = object2;
  }

  private MC_CLASSpA getMcpA(MC_CLASSpA mcpA2) {
    return mcpA2;
  }

  public void MC_METHODaA(MC_CLASSoA mcoA2) {
    this.mcoA = mcoA2;
  }

  public int[] MC_METHODbA(int intIndex) {
    if (intIndex > this.ints.length) {
      this.ints = new int[intIndex];
      Arrays.fill(this.ints, -1);
    }

    return this.ints;
  }
}
