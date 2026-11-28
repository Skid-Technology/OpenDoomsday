package com.doomsdayclient.mc.physics;

import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Optional;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSmB;

public class CustomBoundingBox1_17 extends MC_CLASSmB implements CustomBoundingBox {
  public FastArrayList fastArrayList;

  public CustomBoundingBox1_17(MC_CLASSMA blockPos) {
    super(blockPos);
  }

  public CustomBoundingBox1_17(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    super(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6);
  }

  public CustomBoundingBox1_17(MC_CLASSDA vec3, MC_CLASSDA vec32) {
    super(vec3, vec32);
  }

  public CustomBoundingBox1_17(MC_CLASSmB aabb) {
    super(
        aabb.MC_FIELDhB,
        aabb.MC_FIELDfB,
        aabb.MC_FIELDrB,
        aabb.MC_FIELDgB,
        aabb.MC_FIELDeB,
        aabb.MC_FIELDqB);
  }

  @Override
  public Optional MC_METHODZE(MC_CLASSDA vec3, MC_CLASSDA vec32) {
    Optional optional;
    if ((optional = super.MC_METHODZE(vec3, vec32)) != null && !optional.equals(Optional.empty())) {
      return optional;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if ((optional =
                      ((MC_CLASSmB)
                              ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).object)
                          .MC_METHODZE(vec3, vec32))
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
  public MC_CLASSmB MC_METHODaE(double doubleValue, double doubleValue2, double doubleValue3) {
    double total = this.MC_FIELDhB;
    double total2 = this.MC_FIELDfB;
    double total3 = this.MC_FIELDrB;
    double total4 = this.MC_FIELDgB;
    double total5 = this.MC_FIELDeB;
    double total6 = this.MC_FIELDqB;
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

    CustomBoundingBox1_17 customBoundingBox1_17 =
        new CustomBoundingBox1_17(total, total2, total3, total4, total5, total6);
    if (this.fastArrayList != null) {
      customBoundingBox1_17.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_17.fastArrayList.matchesObject(
            new ExpandedHitboxBounds(
                ((MC_CLASSmB) ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).object)
                    .MC_METHODaE(doubleValue, doubleValue2, doubleValue3),
                ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).address));
      }
    }

    return customBoundingBox1_17;
  }

  @Override
  public MC_CLASSmB MC_METHODbE(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = this.MC_FIELDhB - doubleValue;
    double difference2 = this.MC_FIELDfB - doubleValue2;
    double difference3 = this.MC_FIELDrB - doubleValue3;
    double sum = this.MC_FIELDgB + doubleValue;
    double sum2 = this.MC_FIELDeB + doubleValue2;
    double sum3 = this.MC_FIELDqB + doubleValue3;
    CustomBoundingBox1_17 customBoundingBox1_17 =
        new CustomBoundingBox1_17(difference, difference2, difference3, sum, sum2, sum3);
    if (this.fastArrayList != null) {
      customBoundingBox1_17.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_17.fastArrayList.matchesObject(
            new ExpandedHitboxBounds(
                ((MC_CLASSmB) ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).object)
                    .MC_METHODbE(doubleValue, doubleValue2, doubleValue3),
                ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).address));
      }
    }

    return customBoundingBox1_17;
  }

  @Override
  public MC_CLASSmB MC_METHODOE(double x, double y, double z) {
    CustomBoundingBox1_17 customBoundingBox1_17 =
        new CustomBoundingBox1_17(
            this.MC_FIELDhB + x,
            this.MC_FIELDfB + y,
            this.MC_FIELDrB + z,
            this.MC_FIELDgB + x,
            this.MC_FIELDeB + y,
            this.MC_FIELDqB + z);
    if (this.fastArrayList != null) {
      customBoundingBox1_17.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_17.fastArrayList.matchesObject(
            new ExpandedHitboxBounds(
                ((MC_CLASSmB) ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).object)
                    .MC_METHODOE(x, y, z),
                ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).address));
      }
    }

    return customBoundingBox1_17;
  }

  @Override
  public MC_CLASSmB MC_METHODcE(MC_CLASSMA blockPos) {
    CustomBoundingBox1_17 customBoundingBox1_17 =
        new CustomBoundingBox1_17(
            this.MC_FIELDhB + blockPos.MC_METHODlC(),
            this.MC_FIELDfB + blockPos.MC_METHODmC(),
            this.MC_FIELDrB + blockPos.MC_METHODnC(),
            this.MC_FIELDgB + blockPos.MC_METHODlC(),
            this.MC_FIELDeB + blockPos.MC_METHODmC(),
            this.MC_FIELDqB + blockPos.MC_METHODnC());
    if (this.fastArrayList != null) {
      customBoundingBox1_17.fastArrayList = new FastArrayList();

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        customBoundingBox1_17.fastArrayList.matchesObject(
            new ExpandedHitboxBounds(
                ((MC_CLASSmB) ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).object)
                    .MC_METHODcE(blockPos),
                ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).address));
      }
    }

    return customBoundingBox1_17;
  }

  @Override
  public boolean MC_METHODdE(MC_CLASSDA vec3) {
    if (super.MC_METHODdE(vec3)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSmB) ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).object)
              .MC_METHODdE(vec3)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public boolean MC_METHODeE(double doubleValue, double doubleValue2, double doubleValue3) {
    if (super.MC_METHODeE(doubleValue, doubleValue2, doubleValue3)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSmB) ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).object)
              .MC_METHODeE(doubleValue, doubleValue2, doubleValue3)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public boolean MC_METHODfE(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    if (super.MC_METHODfE(
        doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6)) {
      return true;
    } else {
      if (this.fastArrayList != null) {
        for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
          if (((MC_CLASSmB) ((ExpandedHitboxBounds) this.fastArrayList.getObject(index)).object)
              .MC_METHODfE(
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
