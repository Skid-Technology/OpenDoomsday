package com.doomsdayclient.mc.block;

import java.util.Arrays;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSwB;

public class ModernBlockPosAccessAdapter1_21_11 extends MC_CLASSwB {
  private ModernBlockPosAccessHandler1_21_11[] modernBlockPosAccessHandles =
      new ModernBlockPosAccessHandler1_21_11[] {new ModernBlockPosAccessHandler1_21_11(this)};
  private int index;

  public MC_CLASSIC MC_METHOD6D() {
    if (this.index >= this.modernBlockPosAccessHandles.length) {
      int modernBlockPosAccessHandleIndex = this.modernBlockPosAccessHandles.length;

      for (this.modernBlockPosAccessHandles =
              Arrays.copyOf(this.modernBlockPosAccessHandles, this.index + 1);
          modernBlockPosAccessHandleIndex < this.modernBlockPosAccessHandles.length;
          modernBlockPosAccessHandleIndex++) {
        this.modernBlockPosAccessHandles[modernBlockPosAccessHandleIndex] =
            new ModernBlockPosAccessHandler1_21_11(this);
      }
    }

    return this.modernBlockPosAccessHandles[this.index++];
  }

  @Override
  public void MC_METHOD7D() {
    super.MC_METHOD7D();

    for (int modernBlockPosAccessHandleIndex = 0;
        modernBlockPosAccessHandleIndex < this.index;
        modernBlockPosAccessHandleIndex++) {
      this.modernBlockPosAccessHandles[modernBlockPosAccessHandleIndex].MC_METHOD8D();
    }

    this.index = 0;
  }

  public boolean MC_METHOD9D() {
    return (this.index == 0);
  }

  public int getInt(Object itemStack) {
    MC_CLASSNA instance;
    (instance = MC_CLASSNA.MC_METHODEA())
        .MC_METHOD3C()
        .MC_METHOD4C(
            this,
            (MC_CLASSCB) itemStack,
            MC_CLASS1B.MC_FIELDMB,
            instance.MC_FIELDPA,
            instance.MC_FIELDSA,
            0);
    if (this.index == 0) {
      return -1;
    } else {
      int[] indices = this.modernBlockPosAccessHandles[0].ints;
      return indices != null && indices.length != 0 ? indices[0] : -1;
    }
  }
}
