package com.doomsdayclient.mc.physics;

import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;

public class CustomBoundingBox1_8_9 extends MC_CLASSjA implements CustomBoundingBox {
  public FastArrayList fastArrayList;

  public CustomBoundingBox1_8_9(MC_CLASSFA blockPos, MC_CLASSFA blockPos2) {
    super(blockPos, blockPos2);
  }

  public CustomBoundingBox1_8_9(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    super(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6);
  }

  public CustomBoundingBox1_8_9(MC_CLASSjA axisAlignedBB) {
    super(
        axisAlignedBB.MC_FIELD_B,
        axisAlignedBB.MC_FIELDBC,
        axisAlignedBB.MC_FIELDDC,
        axisAlignedBB.MC_FIELD$B,
        axisAlignedBB.MC_FIELDAC,
        axisAlignedBB.MC_FIELDCC);
  }

  @Override
  public MC_CLASSDA MC_METHOD3A(MC_CLASSkA vec3, MC_CLASSkA vec32) {
    MC_CLASSDA intercept;
    if ((intercept = super.MC_METHOD3A(vec3, vec32)) != null) {
      return intercept;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if ((intercept =
                  ((MC_CLASSjA) this.fastArrayList.getObject(index)).MC_METHOD3A(vec3, vec32))
              != null) {
            return intercept;
          }
        }
      }

      return null;
    }
  }

  @Override
  public MC_CLASSjA MC_METHODzA(double doubleValue, double doubleValue2, double doubleValue3) {
    double total = this.MC_FIELD_B;
    double total2 = this.MC_FIELDBC;
    double total3 = this.MC_FIELDDC;
    double total4 = this.MC_FIELD$B;
    double total5 = this.MC_FIELDAC;
    double total6 = this.MC_FIELDCC;
    if (doubleValue < 0.0) {
      total += doubleValue;
    } else if (doubleValue > 0.0) {
      total4 += doubleValue;
    }

    if (doubleValue2 < 0.0) {
      total2 += doubleValue2;
    } else if (doubleValue2 > 0.0) {
      total5 += doubleValue2;
    }

    if (doubleValue3 < 0.0) {
      total3 += doubleValue3;
    } else if (doubleValue3 > 0.0) {
      total6 += doubleValue3;
    }

    CustomBoundingBox1_8_9 customBoundingBox1_8_9 =
        new CustomBoundingBox1_8_9(total, total2, total3, total4, total5, total6);
    if (this.fastArrayList != null) {
      customBoundingBox1_8_9.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_8_9.fastArrayList.matchesObject(
            ((MC_CLASSjA) this.fastArrayList.getObject(index))
                .MC_METHODzA(doubleValue, doubleValue2, doubleValue3));
      }
    }

    return customBoundingBox1_8_9;
  }

  @Override
  public boolean MC_METHOD4A(MC_CLASSkA vec3) {
    if (super.MC_METHOD4A(vec3)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSjA) this.fastArrayList.getObject(index)).MC_METHOD4A(vec3)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public boolean MC_METHODpC(MC_CLASSjA axisAlignedBB) {
    if (super.MC_METHODpC(axisAlignedBB)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSjA) this.fastArrayList.getObject(index)).MC_METHODpC(axisAlignedBB)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public FastArrayList getFastArrayList() {
    return this.fastArrayList;
  }

  @Override
  public void setFastArrayList(FastArrayList fastArrayList2) {
    this.fastArrayList = fastArrayList2;
  }
}
