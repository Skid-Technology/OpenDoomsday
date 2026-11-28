package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASS9B;

public class ModernBlockPosAccessHandler1_21_9 extends MC_CLASS9B {
  private final ModernBlockPosAccessAdapter1_21_9 modernBlockPosAccessAdapte;
  public int[] ints;

  public ModernBlockPosAccessHandler1_21_9(
      ModernBlockPosAccessAdapter1_21_9 modernBlockPosAccessAdapte2) {
    super(modernBlockPosAccessAdapte2);
    this.modernBlockPosAccessAdapte = modernBlockPosAccessAdapte2;
  }

  @Override
  public int[] MC_METHOD3D(int intValue) {
    int[] ints2 = super.MC_METHOD3D(intValue);
    this.ints = ints2;
    return ints2;
  }
}
