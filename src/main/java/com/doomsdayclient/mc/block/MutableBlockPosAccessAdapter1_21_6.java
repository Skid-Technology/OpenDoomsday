package com.doomsdayclient.mc.block;

import java.util.Arrays;
import java.util.function.Supplier;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSqA;
import org.joml.Vector3f;

public class MutableBlockPosAccessAdapter1_21_6 extends MC_CLASSQA {
  public MC_CLASSNA mcNA = MC_CLASSNA.MC_FIELD9A;
  private int index;
  private MutableBlockPosAccessHandler1_21_6[] mutableBlockPosAccessHandls =
      new MutableBlockPosAccessHandler1_21_6[] {new MutableBlockPosAccessHandler1_21_6(this)};
  public static final Vector3f[] VECTOR3FS = new Vector3f[0];
  public static final Supplier SUPPLIER = new MutableBlockPosAccessSupplier1_21_6();

  public void MC_METHODcA(int intValue) {
    int mutableBlockPosAccessHandlIndex = this.mutableBlockPosAccessHandls.length;
    if ((intValue = this.index + intValue) > mutableBlockPosAccessHandlIndex) {
      for (this.mutableBlockPosAccessHandls =
              Arrays.copyOf(this.mutableBlockPosAccessHandls, intValue);
          mutableBlockPosAccessHandlIndex < intValue;
          mutableBlockPosAccessHandlIndex++) {
        this.mutableBlockPosAccessHandls[mutableBlockPosAccessHandlIndex] =
            new MutableBlockPosAccessHandler1_21_6(this);
      }
    }
  }

  public MC_CLASSTA MC_METHODdA() {
    this.MC_METHODcA(1);
    return this.mutableBlockPosAccessHandls[this.index++];
  }

  public void MC_METHODeA() {
    this.mcNA = MC_CLASSNA.MC_FIELD9A;

    for (int mutableBlockPosAccessHandlIndex = 0;
        mutableBlockPosAccessHandlIndex < this.index;
        mutableBlockPosAccessHandlIndex++) {
      this.mutableBlockPosAccessHandls[mutableBlockPosAccessHandlIndex].MC_METHODSA();
    }

    this.index = 0;
  }

  public MutableBlockPosAccessHandler1_21_6 getMutableBlockPosAcc() {
    return this.mutableBlockPosAccessHandls[0];
  }

  public boolean MC_METHODfA() {
    return (this.index == 0);
  }

  public MC_CLASSlA MC_METHODgA(MC_CLASSqA randomSource) {
    return this.index == 0
        ? null
        : this.mutableBlockPosAccessHandls[randomSource.MC_METHODhA(this.index)].mclA;
  }

  public void MC_METHODiA(
      MC_CLASSEA poseStack, MC_CLASSCA multiBufferSource, int intValue, int intValue2) {
    int count = 0;

    while (count < this.index) {
      count++;
    }
  }
}
