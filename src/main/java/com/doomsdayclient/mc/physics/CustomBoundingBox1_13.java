package com.doomsdayclient.mc.physics;

import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSgA;

public class CustomBoundingBox1_13 extends MC_CLASSXB implements CustomBoundingBox {
  public FastArrayList fastArrayList;

  public CustomBoundingBox1_13(MC_CLASSgA blockPos, MC_CLASSgA blockPos2) {
    super(blockPos, blockPos2);
  }

  public CustomBoundingBox1_13(MC_CLASSgA blockPos) {
    super(blockPos);
  }

  public CustomBoundingBox1_13(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    super(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6);
  }

  public CustomBoundingBox1_13(MC_CLASS4A vec3d, MC_CLASS4A vec3d2) {
    super(vec3d, vec3d2);
  }

  public CustomBoundingBox1_13(MC_CLASSXB axisAlignedBB) {
    super(
        axisAlignedBB.MC_FIELDhB,
        axisAlignedBB.MC_FIELDlB,
        axisAlignedBB.MC_FIELDjB,
        axisAlignedBB.MC_FIELDgB,
        axisAlignedBB.MC_FIELDkB,
        axisAlignedBB.MC_FIELDiB);
  }

  @Override
  public MC_CLASSfA MC_METHOD6D(MC_CLASS4A vec3d, MC_CLASS4A vec3d2) {
    MC_CLASSfA intercept;
    if ((intercept = super.MC_METHOD6D(vec3d, vec3d2)) != null) {
      return intercept;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if ((intercept =
                  ((MC_CLASSXB) this.fastArrayList.getObject(index)).MC_METHOD6D(vec3d, vec3d2))
              != null) {
            return intercept;
          }
        }
      }

      return null;
    }
  }

  @Override
  public MC_CLASSXB MC_METHODAC(double doubleValue, double doubleValue2, double doubleValue3) {
    double total = this.MC_FIELDhB;
    double total2 = this.MC_FIELDlB;
    double total3 = this.MC_FIELDjB;
    double total4 = this.MC_FIELDgB;
    double total5 = this.MC_FIELDkB;
    double total6 = this.MC_FIELDiB;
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

    CustomBoundingBox1_13 customBoundingBox1_13 =
        new CustomBoundingBox1_13(total, total2, total3, total4, total5, total6);
    if (this.fastArrayList != null) {
      customBoundingBox1_13.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_13.fastArrayList.matchesObject(
            ((MC_CLASSXB) this.fastArrayList.getObject(index))
                .MC_METHODAC(doubleValue, doubleValue2, doubleValue3));
      }
    }

    return customBoundingBox1_13;
  }

  @Override
  public MC_CLASSXB MC_METHOD_B(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = this.MC_FIELDhB - doubleValue;
    double difference2 = this.MC_FIELDlB - doubleValue2;
    double difference3 = this.MC_FIELDjB - doubleValue3;
    double sum = this.MC_FIELDgB + doubleValue;
    double sum2 = this.MC_FIELDkB + doubleValue2;
    double sum3 = this.MC_FIELDiB + doubleValue3;
    CustomBoundingBox1_13 customBoundingBox1_13 =
        new CustomBoundingBox1_13(difference, difference2, difference3, sum, sum2, sum3);
    if (this.fastArrayList != null) {
      customBoundingBox1_13.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_13.fastArrayList.matchesObject(
            ((MC_CLASSXB) this.fastArrayList.getObject(index))
                .MC_METHOD_B(doubleValue, doubleValue2, doubleValue3));
      }
    }

    return customBoundingBox1_13;
  }

  @Override
  public boolean MC_METHOD7D(MC_CLASS4A vec3d) {
    if (super.MC_METHOD7D(vec3d)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSXB) this.fastArrayList.getObject(index)).MC_METHOD7D(vec3d)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public boolean MC_METHODoI(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    if (super.MC_METHODoI(
        doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSXB) this.fastArrayList.getObject(index))
              .MC_METHODoI(
                  doubleValue,
                  doubleValue2,
                  doubleValue3,
                  doubleValue4,
                  doubleValue5,
                  doubleValue6)) {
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
