package com.doomsdayclient.mc.block;

import java.util.Arrays;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSeB;

public class MutableBlockPosAccessAdapter1_21_4 extends MC_CLASSUB {
  public MC_CLASSTB mcTB = MC_CLASSTB.MC_FIELD5A;
  public boolean enabled;
  private int index;
  private MutableBlockPosAccessHandler1_21_4[] mutableBlockPosAccessHandls =
      new MutableBlockPosAccessHandler1_21_4[] {new MutableBlockPosAccessHandler1_21_4(this)};

  public void MC_METHODyC(int intValue) {
    int mutableBlockPosAccessHandlIndex = this.mutableBlockPosAccessHandls.length;
    if ((intValue = this.index + intValue) > mutableBlockPosAccessHandlIndex) {
      for (this.mutableBlockPosAccessHandls =
              Arrays.copyOf(this.mutableBlockPosAccessHandls, intValue);
          mutableBlockPosAccessHandlIndex < intValue;
          mutableBlockPosAccessHandlIndex++) {
        this.mutableBlockPosAccessHandls[mutableBlockPosAccessHandlIndex] =
            new MutableBlockPosAccessHandler1_21_4(this);
      }
    }
  }

  public MC_CLASSVB MC_METHODzC() {
    this.MC_METHODyC(1);
    return this.mutableBlockPosAccessHandls[this.index++];
  }

  public void MC_METHOD1C() {
    this.mcTB = MC_CLASSTB.MC_FIELD5A;
    this.enabled = false;

    for (int mutableBlockPosAccessHandlIndex = 0;
        mutableBlockPosAccessHandlIndex < this.index;
        mutableBlockPosAccessHandlIndex++) {
      this.mutableBlockPosAccessHandls[mutableBlockPosAccessHandlIndex].MC_METHODqC();
    }

    this.index = 0;
  }

  public MutableBlockPosAccessHandler1_21_4 getMutableBlockPosAcc() {
    return this.mutableBlockPosAccessHandls[0];
  }

  public boolean MC_METHOD2C() {
    return (this.index == 0);
  }

  public boolean MC_METHOD3C() {
    return this.getMutableBlockPosAcc().isActive();
  }

  public boolean MC_METHOD4C() {
    return this.getMutableBlockPosAcc().isValid();
  }

  public MC_CLASSdB MC_METHOD5C(MC_CLASScB randomSource) {
    if (this.index == 0) {
      return null;
    } else {
      MC_CLASSAA mcAA;
      return (mcAA = this.mutableBlockPosAccessHandls[randomSource.MC_METHOD6C(this.index)].mcAA)
              == null
          ? null
          : mcAA.MC_METHOD7C();
    }
  }

  public MC_CLASSaB MC_METHOD8C() {
    return this.getMutableBlockPosAcc().getMcaB();
  }

  public void MC_METHOD9C(
      MC_CLASScA poseStack, MC_CLASSeB multiBufferSource, int intValue, int intValue2) {}
}
