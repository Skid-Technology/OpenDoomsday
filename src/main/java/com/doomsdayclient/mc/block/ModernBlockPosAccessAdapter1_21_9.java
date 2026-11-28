package com.doomsdayclient.mc.block;

import java.util.Arrays;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSvB;

public class ModernBlockPosAccessAdapter1_21_9 extends MC_CLASStB {
  private ModernBlockPosAccessHandler1_21_9[] modernBlockPosAccessHandles =
      new ModernBlockPosAccessHandler1_21_9[] {new ModernBlockPosAccessHandler1_21_9(this)};
  private int index;

  public MC_CLASS9B MC_METHOD4D() {
    if (this.index >= this.modernBlockPosAccessHandles.length) {
      int modernBlockPosAccessHandleIndex = this.modernBlockPosAccessHandles.length;

      for (this.modernBlockPosAccessHandles =
              Arrays.copyOf(this.modernBlockPosAccessHandles, this.index + 1);
          modernBlockPosAccessHandleIndex < this.modernBlockPosAccessHandles.length;
          modernBlockPosAccessHandleIndex++) {
        this.modernBlockPosAccessHandles[modernBlockPosAccessHandleIndex] =
            new ModernBlockPosAccessHandler1_21_9(this);
      }
    }

    return this.modernBlockPosAccessHandles[this.index++];
  }

  @Override
  public void MC_METHOD5D() {
    super.MC_METHOD5D();

    for (int modernBlockPosAccessHandleIndex = 0;
        modernBlockPosAccessHandleIndex < this.index;
        modernBlockPosAccessHandleIndex++) {
      this.modernBlockPosAccessHandles[modernBlockPosAccessHandleIndex].MC_METHOD6D();
    }

    this.index = 0;
  }

  public boolean MC_METHOD7D() {
    return (this.index == 0);
  }

  public int getInt(Object itemStack) {
    MC_CLASSMA instance;
    (instance = MC_CLASSMA.MC_METHODCA())
        .MC_METHODED()
        .MC_METHODFD(
            this,
            (MC_CLASSUA) itemStack,
            MC_CLASSvB.MC_FIELDMB,
            instance.MC_FIELDAA,
            instance.MC_FIELDoA,
            0);
    if (this.index == 0) {
      return -1;
    } else {
      int[] indices = this.modernBlockPosAccessHandles[0].ints;
      return indices != null && indices.length != 0 ? indices[0] : -1;
    }
  }
}
