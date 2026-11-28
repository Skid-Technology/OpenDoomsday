package com.doomsdayclient.mc.block;

import java.util.Arrays;
import java.util.function.Supplier;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSgB;
import org.joml.Vector3f;

public class MutableBlockPosAccessAdapter1_21_5 extends MC_CLASSHC {
  public MC_CLASSGC mcGC = MC_CLASSGC.MC_FIELDAD;
  private int index;
  private MutableBlockPosAccessHandler1_21_5[] mutableBlockPosAccessHandls =
      new MutableBlockPosAccessHandler1_21_5[] {new MutableBlockPosAccessHandler1_21_5(this)};
  public static final Vector3f[] VECTOR3FS = new Vector3f[0];
  public static final Supplier SUPPLIER = new MutableBlockPosAccessSupplier1_21_5();

  public void MC_METHODaF(int intValue) {
    int mutableBlockPosAccessHandlIndex = this.mutableBlockPosAccessHandls.length;
    if ((intValue = this.index + intValue) > mutableBlockPosAccessHandlIndex) {
      for (this.mutableBlockPosAccessHandls =
              Arrays.copyOf(this.mutableBlockPosAccessHandls, intValue);
          mutableBlockPosAccessHandlIndex < intValue;
          mutableBlockPosAccessHandlIndex++) {
        this.mutableBlockPosAccessHandls[mutableBlockPosAccessHandlIndex] =
            new MutableBlockPosAccessHandler1_21_5(this);
      }
    }
  }

  public MC_CLASSIC MC_METHODbF() {
    this.MC_METHODaF(1);
    return this.mutableBlockPosAccessHandls[this.index++];
  }

  public void MC_METHODcF() {
    this.mcGC = MC_CLASSGC.MC_FIELDAD;

    for (int mutableBlockPosAccessHandlIndex = 0;
        mutableBlockPosAccessHandlIndex < this.index;
        mutableBlockPosAccessHandlIndex++) {
      this.mutableBlockPosAccessHandls[mutableBlockPosAccessHandlIndex].MC_METHODQF();
    }

    this.index = 0;
  }

  public MutableBlockPosAccessHandler1_21_5 getMutableBlockPosAcc() {
    return this.mutableBlockPosAccessHandls[0];
  }

  public boolean MC_METHODdF() {
    return (this.index == 0);
  }

  public MC_CLASSgB MC_METHODeF(MC_CLASSQC randomSource) {
    return this.index == 0
        ? null
        : this.mutableBlockPosAccessHandls[randomSource.MC_METHODfF(this.index)].mcgB;
  }

  public void MC_METHODgF(
      MC_CLASSAB poseStack, MC_CLASSDC multiBufferSource, int intValue, int intValue2) {
    int count = 0;

    while (count < this.index) {
      count++;
    }
  }
}
