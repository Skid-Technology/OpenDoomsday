package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSIC;

public class ModernBlockPosAccessHandler1_21_11 extends MC_CLASSIC {
  private final ModernBlockPosAccessAdapter1_21_11 modernBlockPosAccessAdapte;
  public int[] ints;

  public ModernBlockPosAccessHandler1_21_11(
      ModernBlockPosAccessAdapter1_21_11 modernBlockPosAccessAdapte2) {
    super(modernBlockPosAccessAdapte2);
    this.modernBlockPosAccessAdapte = modernBlockPosAccessAdapte2;
  }

  @Override
  public int[] MC_METHOD5D(int intValue) {
    int[] ints2 = super.MC_METHOD5D(intValue);
    this.ints = ints2;
    return ints2;
  }
}
