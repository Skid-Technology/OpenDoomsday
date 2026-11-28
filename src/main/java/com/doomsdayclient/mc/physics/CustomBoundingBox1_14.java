package com.doomsdayclient.mc.physics;

import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Optional;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSkA;

public class CustomBoundingBox1_14 extends MC_CLASSaB implements CustomBoundingBox {
  public FastArrayList fastArrayList;

  public CustomBoundingBox1_14(MC_CLASSkA blockPos, MC_CLASSkA blockPos2) {
    super(blockPos, blockPos2);
  }

  public CustomBoundingBox1_14(MC_CLASSkA blockPos) {
    super(blockPos);
  }

  public CustomBoundingBox1_14(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    super(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6);
  }

  public CustomBoundingBox1_14(MC_CLASSMA vector3d, MC_CLASSMA vector3d2) {
    super(vector3d, vector3d2);
  }

  public CustomBoundingBox1_14(MC_CLASSaB axisAlignedBB) {
    super(
        axisAlignedBB.MC_FIELDcB,
        axisAlignedBB.MC_FIELDgB,
        axisAlignedBB.MC_FIELDeB,
        axisAlignedBB.MC_FIELDbB,
        axisAlignedBB.MC_FIELDfB,
        axisAlignedBB.MC_FIELDdB);
  }

  @Override
  public Optional MC_METHODhK(MC_CLASSMA vector3d, MC_CLASSMA vector3d2) {
    Optional optional;
    if ((optional = super.MC_METHODhK(vector3d, vector3d2)) != null
        && !optional.equals(Optional.empty())) {
      return optional;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if ((optional =
                      ((MC_CLASSaB) this.fastArrayList.getObject(index))
                          .MC_METHODhK(vector3d, vector3d2))
                  != null
              && !optional.equals(Optional.empty())) {
            return optional;
          }
        }
      }

      return Optional.empty();
    }
  }

  @Override
  public MC_CLASSaB MC_METHOD_B(double doubleValue, double doubleValue2, double doubleValue3) {
    double total = this.MC_FIELDcB;
    double total2 = this.MC_FIELDgB;
    double total3 = this.MC_FIELDeB;
    double total4 = this.MC_FIELDbB;
    double total5 = this.MC_FIELDfB;
    double total6 = this.MC_FIELDdB;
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

    CustomBoundingBox1_14 customBoundingBox1_14 =
        new CustomBoundingBox1_14(total, total2, total3, total4, total5, total6);
    if (this.fastArrayList != null) {
      customBoundingBox1_14.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_14.fastArrayList.matchesObject(
            ((MC_CLASSaB) this.fastArrayList.getObject(index))
                .MC_METHOD_B(doubleValue, doubleValue2, doubleValue3));
      }
    }

    return customBoundingBox1_14;
  }

  @Override
  public MC_CLASSaB MC_METHOD$B(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = this.MC_FIELDcB - doubleValue;
    double difference2 = this.MC_FIELDgB - doubleValue2;
    double difference3 = this.MC_FIELDeB - doubleValue3;
    double sum = this.MC_FIELDbB + doubleValue;
    double sum2 = this.MC_FIELDfB + doubleValue2;
    double sum3 = this.MC_FIELDdB + doubleValue3;
    CustomBoundingBox1_14 customBoundingBox1_14 =
        new CustomBoundingBox1_14(difference, difference2, difference3, sum, sum2, sum3);
    if (this.fastArrayList != null) {
      customBoundingBox1_14.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_14.fastArrayList.matchesObject(
            ((MC_CLASSaB) this.fastArrayList.getObject(index))
                .MC_METHOD$B(doubleValue, doubleValue2, doubleValue3));
      }
    }

    return customBoundingBox1_14;
  }

  @Override
  public MC_CLASSaB MC_METHODBC(double doubleValue, double doubleValue2, double doubleValue3) {
    CustomBoundingBox1_14 customBoundingBox1_14 =
        new CustomBoundingBox1_14(
            this.MC_FIELDcB + doubleValue,
            this.MC_FIELDgB + doubleValue2,
            this.MC_FIELDeB + doubleValue3,
            this.MC_FIELDbB + doubleValue,
            this.MC_FIELDfB + doubleValue2,
            this.MC_FIELDdB + doubleValue3);
    if (this.fastArrayList != null) {
      customBoundingBox1_14.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_14.fastArrayList.matchesObject(
            ((MC_CLASSaB) this.fastArrayList.getObject(index))
                .MC_METHODBC(doubleValue, doubleValue2, doubleValue3));
      }
    }

    return customBoundingBox1_14;
  }

  @Override
  public MC_CLASSaB MC_METHODRD(MC_CLASSkA blockPos) {
    CustomBoundingBox1_14 customBoundingBox1_14 =
        new CustomBoundingBox1_14(
            this.MC_FIELDcB + blockPos.MC_METHOD1A(),
            this.MC_FIELDgB + blockPos.MC_METHOD2A(),
            this.MC_FIELDeB + blockPos.MC_METHOD3A(),
            this.MC_FIELDbB + blockPos.MC_METHOD1A(),
            this.MC_FIELDfB + blockPos.MC_METHOD2A(),
            this.MC_FIELDdB + blockPos.MC_METHOD3A());
    if (this.fastArrayList != null) {
      customBoundingBox1_14.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_14.fastArrayList.matchesObject(
            ((MC_CLASSaB) this.fastArrayList.getObject(index)).MC_METHODRD(blockPos));
      }
    }

    return customBoundingBox1_14;
  }

  @Override
  public boolean MC_METHODiK(MC_CLASSMA vector3d) {
    if (super.MC_METHODiK(vector3d)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSaB) this.fastArrayList.getObject(index)).MC_METHODiK(vector3d)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public boolean MC_METHODjK(double doubleValue, double doubleValue2, double doubleValue3) {
    if (super.MC_METHODjK(doubleValue, doubleValue2, doubleValue3)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSaB) this.fastArrayList.getObject(index))
              .MC_METHODjK(doubleValue, doubleValue2, doubleValue3)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public boolean MC_METHODkK(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    if (super.MC_METHODkK(
        doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSaB) this.fastArrayList.getObject(index))
              .MC_METHODkK(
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
