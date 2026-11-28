package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.base.Predicate;
import java.util.Iterator;
import java.util.WeakHashMap;
import net.minecraft.obf.MC_CLASS7D;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAF;
import net.minecraft.obf.MC_CLASSBF;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSDF;
import net.minecraft.obf.MC_CLASSGF;
import net.minecraft.obf.MC_CLASSHF;
import net.minecraft.obf.MC_CLASSIF;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSJF;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSLF;
import net.minecraft.obf.MC_CLASSMD;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_D;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSyA;

public class LegacyTargetFilter {
  private static final EntityTargetMatcher ENTITY_TARGET_MATCHER =
      AbstractEntityTargetFilter.getEntityTargetMatche();
  private static MC_CLASSyA mcyA = new MC_CLASSyA(0.0, 0.0, 0.0);
  private static MC_CLASSyA mcyA2 = new MC_CLASSyA(0.0, 0.0, 0.0);
  public final Vec3d vec3d = new Vec3d();
  public final Vec3d vec3d2 = new Vec3d();
  public final Vec3d vec3d3 = new Vec3d();
  private MC_CLASSJA mcJA;
  private int index;
  private double x;
  private double y;
  private double z;
  private float width;
  private float height;
  public MC_CLASSyA mcyA3;
  public static final MC_CLASSnA MCN_A =
      new MC_CLASSnA(
          MC_CLASSiB.MC_FIELDAC,
          new MC_CLASSyA(0.0, 0.0, 0.0),
          MC_CLASS_A.MC_FIELDdC,
          MC_CLASSoA.MC_FIELD7F);
  public boolean enabled = true;
  private final LegacyTargetFilterPredicate legacyTargetFilterPredicat =
      new LegacyTargetFilterPredicate(this);
  public boolean active;
  public int count;
  public int size;
  public float yaw = -1.0F;
  public Object object;
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public WeakHashMap weakHashMap = new WeakHashMap();
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public static final int SIZE = 2;
  public static final int LENGTH = 3;
  public static final int CAPACITY = 4;
  public static final int OFFSET = 5;
  public static final int DELAY = 6;
  public static final int TICKS = 7;
  public static final int COLOR = 8;
  public static final int WIDTH = 9;
  public static final int HEIGHT = 10;

  public static float getFloat(int intValue) {
    float floatValue;
    floatValue = intValue / 20.0F;
    float floatValue2;
    if ((floatValue2 = (floatValue * floatValue + floatValue * 2.0F) / 3.0F) > 1.0F) {
      floatValue2 = 1.0F;
    }

    return floatValue2;
  }

  public boolean matchesMcJA(
      MC_CLASSJA entity, MC_CLASSaA itemStack, double doubleValue, boolean flag, float floatValue) {
    MC_CLASSbA item;
    if ((item = itemStack.MC_METHODvA()) instanceof MC_CLASSAF) {
      double yaw2 = 1.0;
      if (entity instanceof MC_CLASSZA) {
        yaw2 = getFloat(MinecraftGameBridge.getInt13(entity));
      }

      if (yaw2 <= 0.1) {
        yaw2 = 1.0;
      }

      if (this.yaw >= 0.0F) {
        yaw2 = this.yaw;
      }

      double product = yaw2 * 3.0;
      double doubleValue2 = 0.6;
      double doubleValue3 = 0.05;

      double doubleValue4 = 0.0;
      this.applyMcJA(
          entity,
          doubleValue4,
          product,
          doubleValue,
          doubleValue3,
          doubleValue2,
          flag,
          floatValue,
          0);
    } else if (item instanceof MC_CLASS7D) {
      this.applyMcJA(entity, floatValue);
    } else if (item instanceof MC_CLASSBF) {
      double doubleValue5 = 0.8;
      double doubleValue6 = 0.03;
      double doubleValue7 = 1.5;
      double doubleValue8 = 0.0;
      this.applyMcJA(
          entity,
          doubleValue8,
          doubleValue7,
          doubleValue,
          doubleValue6,
          doubleValue5,
          flag,
          floatValue,
          5);
    } else if (item instanceof MC_CLASSCF) {
      double doubleValue9 = 0.8;
      double doubleValue10 = 0.03;
      double doubleValue11 = 1.5;
      double doubleValue12 = 0.0;
      this.applyMcJA(
          entity,
          doubleValue12,
          doubleValue11,
          doubleValue,
          doubleValue10,
          doubleValue9,
          flag,
          floatValue,
          1);
    } else if (item instanceof MC_CLASS_D) {
      double doubleValue13 = 0.8;
      double doubleValue14 = 0.03;
      double doubleValue15 = 1.5;
      double doubleValue16 = 0.0;
      this.applyMcJA(
          entity,
          doubleValue16,
          doubleValue15,
          doubleValue,
          doubleValue14,
          doubleValue13,
          flag,
          floatValue,
          2);
    } else if (item instanceof MC_CLASSDF) {
      double doubleValue17 = 0.8;
      double doubleValue18 = 0.07;
      double doubleValue19 = 0.7;
      double doubleValue20 = -20.0;
      this.applyMcJA(
          entity,
          doubleValue20,
          doubleValue19,
          doubleValue,
          doubleValue18,
          doubleValue17,
          flag,
          floatValue,
          3);
    } else {
      if (!MinecraftGameBridge.matchesObject34(itemStack)) {
        return false;
      }

      double doubleValue21 = 0.8;
      double doubleValue22 = 0.05;
      double doubleValue23 = 0.5;
      double doubleValue24 = -20.0;
      this.applyMcJA(
          entity,
          doubleValue24,
          doubleValue23,
          doubleValue,
          doubleValue22,
          doubleValue21,
          flag,
          floatValue,
          4);
    }

    return true;
  }

  public static float createFloat(float floatValue, float floatValue2, float floatValue3) {
    return floatValue2 + floatValue * (floatValue3 - floatValue2);
  }

  public static double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue2 + doubleValue * (doubleValue3 - doubleValue2);
  }

  public Vec3d createVec3d(Vec3d vec3d4, MC_CLASSJA entity, double doubleValue) {
    vec3d4.x = createDouble(doubleValue, entity.MC_FIELDsC, entity.MC_FIELDnC);
    vec3d4.y =
        createDouble(doubleValue, entity.MC_FIELDtC, entity.MC_FIELDoC) + entity.MC_METHODiF();
    vec3d4.z = createDouble(doubleValue, entity.MC_FIELDuC, entity.MC_FIELDpC);
    return vec3d4;
  }

  public void applyMcJA(
      MC_CLASSJA mcJA2,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double x2,
      double z2,
      boolean flag,
      float floatValue,
      int index2) {
    this.createVec3d(this.vec3d, mcJA2, floatValue);
    double rotationYaw = mcJA2.MC_FIELD_D;
    double rotationPitch = mcJA2.MC_FIELD$D;
    double product =
        -MathHelper.getDouble13(rotationYaw * 0.017453292)
            * MathHelper.getDouble14(rotationPitch * 0.017453292);
    double doubleValue4 = -MathHelper.getDouble13((rotationPitch + doubleValue) * 0.017453292);
    double product2 =
        MathHelper.getDouble14(rotationYaw * 0.017453292)
            * MathHelper.getDouble14(rotationPitch * 0.017453292);
    if (this.mcyA3 != null) {
      this.vec3d2
          .append(product, doubleValue4, product2)
          .configure()
          .configure(this.mcyA3.MC_FIELDGC, this.mcyA3.MC_FIELDHC, this.mcyA3.MC_FIELDIC)
          .appendDouble(doubleValue2);
    } else {
      this.vec3d2.append(product, doubleValue4, product2).configure().appendDouble(doubleValue2);
    }

    if (flag) {
      this.vec3d2.configure(
          mcJA2.MC_FIELDtE, mcJA2.MC_FIELDyC ? 0.0 : mcJA2.MC_FIELDuE, mcJA2.MC_FIELDvE);
    }

    this.mcJA = mcJA2;
    this.x = x2;
    this.y = 0.99;
    this.z = z2;
    this.setInt(index2);
    this.index = index2;
  }

  public boolean matchesMcMD(MC_CLASSMD entityArrow) {
    if (entityArrow.MC_FIELDeJ != entityArrow.MC_FIELDfJ
        || entityArrow.MC_FIELDgJ != entityArrow.MC_FIELDhJ
        || entityArrow.MC_FIELDiJ != entityArrow.MC_FIELDjJ) {
      this.weakHashMap.remove(entityArrow);
    }

    if (this.weakHashMap.get(entityArrow) != null) {
      return true;
    } else if (MinecraftGameBridge.matchesObject32(entityArrow)) {
      this.weakHashMap.put(entityArrow, entityArrow);
      return true;
    } else {
      return false;
    }
  }

  public boolean matchesMcJA(
      MC_CLASSJA entity, boolean flag, MC_CLASSyA vec3d4, MC_CLASSyA vec3d5) {
    if (this.matchesMcJA(entity, flag)) {
      this.vec3d.append(vec3d4.MC_FIELDGC, vec3d4.MC_FIELDHC, vec3d4.MC_FIELDIC);
      this.vec3d2.append(vec3d5.MC_FIELDGC, vec3d5.MC_FIELDHC, vec3d5.MC_FIELDIC);
      return true;
    } else {
      return false;
    }
  }

  public boolean matchesMcJA(MC_CLASSJA entityArrow, boolean flag) {
    if (entityArrow instanceof MC_CLASSMD && this.matchesMcMD((MC_CLASSMD) entityArrow)) {
      return false;
    } else {
      if (entityArrow instanceof MC_CLASSMD) {
        double doubleValue = 0.6;
        double doubleValue2 = 0.05;
        this.applyMcJA(entityArrow, doubleValue2, doubleValue, flag);
      } else if (entityArrow instanceof MC_CLASSGF
          || entityArrow instanceof MC_CLASSHF
          || entityArrow instanceof MC_CLASSIF) {
        double doubleValue3 = 0.8;
        double doubleValue4 = 0.03;
        this.applyMcJA(entityArrow, doubleValue4, doubleValue3, flag);
      } else if (entityArrow instanceof MC_CLASSJF) {
        double doubleValue5 = 0.8;
        double doubleValue6 = 0.07;
        this.applyMcJA(entityArrow, doubleValue6, doubleValue5, flag);
      } else if (entityArrow instanceof MC_CLASSKF) {
        double doubleValue7 = 0.8;
        double doubleValue8 = 0.05;
        this.applyMcJA(entityArrow, doubleValue8, doubleValue7, flag);
      } else {
        if (!(entityArrow instanceof MC_CLASSLF) && !(entityArrow instanceof MC_CLASSMF)) {
          return false;
        }

        double doubleValue9 = 1.0;
        double doubleValue10 = 0.0;
        this.applyMcJA(entityArrow, doubleValue10, doubleValue9, flag);
        this.y = 1.0;
      }

      if (MinecraftGameBridge.matchesObject30(entityArrow)) {
        this.x = 0.0;
      }

      return true;
    }
  }

  public void applyMcJA(MC_CLASSJA mcJA2, double x2, double z2, boolean flag) {
    this.vec3d.append(mcJA2.MC_FIELDnC, mcJA2.MC_FIELDoC, mcJA2.MC_FIELDpC);
    double doubleValue =
        MC_CLASSRA.MC_METHODdH(
            mcJA2.MC_FIELDtE * mcJA2.MC_FIELDtE
                + mcJA2.MC_FIELDuE * mcJA2.MC_FIELDuE
                + mcJA2.MC_FIELDvE * mcJA2.MC_FIELDvE);
    this.vec3d2
        .append(mcJA2.MC_FIELDtE, mcJA2.MC_FIELDuE, mcJA2.MC_FIELDvE)
        .configure()
        .appendDouble(doubleValue);
    if (flag) {
      this.vec3d2.configure(
          mcJA2.MC_FIELDtE, mcJA2.MC_FIELDyC ? 0.0 : mcJA2.MC_FIELDuE, mcJA2.MC_FIELDvE);
    }

    this.mcJA = mcJA2;
    this.x = x2;
    this.y = 0.99;
    this.z = z2;
    this.height = mcJA2.MC_FIELDqC;
    this.width = mcJA2.MC_FIELDrC;
  }

  public void applyMcJA(MC_CLASSJA mcJA2, float floatValue) {
    double rotationYaw = mcJA2.MC_FIELD_D;
    double rotationPitch = mcJA2.MC_FIELD$D;
    double doubleValue =
        MathHelper.getDouble14(-rotationYaw * (float) (Math.PI / 180.0) - (float) Math.PI);
    double doubleValue2 =
        MathHelper.getDouble13(-rotationYaw * (float) (Math.PI / 180.0) - (float) Math.PI);
    double doubleValue3 = -MathHelper.getDouble14(-rotationPitch * (float) (Math.PI / 180.0));
    double doubleValue4 = MathHelper.getDouble13(-rotationPitch * (float) (Math.PI / 180.0));
    this.createVec3d(this.vec3d, mcJA2, floatValue);
    this.vec3d3.append(this.vec3d.x, this.vec3d.y, this.vec3d.z);
    this.vec3d.build(doubleValue2 * 0.3, 0.0, doubleValue * 0.3);
    this.vec3d2.append(
        -doubleValue2,
        MC_CLASSRA.MC_METHOD9I(-(doubleValue4 / doubleValue3), -5.0, 5.0),
        -doubleValue);
    double doubleValue5 = this.vec3d2.readDouble();
    this.vec3d2.append2(
        0.6 / doubleValue5 + 0.5, 0.6 / doubleValue5 + 0.5, 0.6 / doubleValue5 + 0.5);
    this.mcJA = mcJA2;
    this.x = 0.03;
    this.y = 0.917;
    this.z = 0.0;
    this.setInt(6);
    this.index = 6;
  }

  private void setInt(int intValue) {
    if (intValue == 6) {
      this.height = 0.25F;
      this.width = 0.25F;
    } else if (intValue == 0) {
      this.height = 0.5F;
      this.width = 0.5F;
    } else if (intValue == 5 || intValue == 1 || intValue == 2 || intValue == 3 || intValue == 4) {
      this.height = 0.25F;
      this.width = 0.25F;
    } else if (intValue != 7 && intValue != 8) {
      if (intValue == 9 || intValue == 10) {
        this.height = 0.3125F;
        this.width = 0.3125F;
      }
    } else {
      this.height = 1.0F;
      this.width = 1.0F;
    }
  }

  public int getIndex() {
    return this.index;
  }

  public MC_CLASSnA getMcnA() {
    mcyA2 = new MC_CLASSyA(this.vec3d.x, this.vec3d.y, this.vec3d.z);
    if (this.active
        && (this.index == 5
            || this.index == 1
            || this.index == 2
            || this.index == 3
            || this.index == 4)) {
      this.vec3d2.build(0.0, this.x, 0.0);
      this.vec3d2.appendDouble(this.isActive() ? this.z : this.y);
      this.vec3d.configure(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z);
    } else {
      this.vec3d.configure(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z);
      this.vec3d2.appendDouble(this.isActive() ? this.z : this.y);
      this.vec3d2.build(0.0, this.x, 0.0);
    }

    if (this.vec3d.y < -16.0) {
      return MCN_A;
    } else {
      double total = this.vec3d.y;
      if (this.vec3d.y < -16.0) {
        total += 16.0;
      } else if (total > 256.0) {
        total -= 96.0;
      }

      ENTITY_TARGET_MATCHER.applyDouble(this.vec3d.x, total, this.vec3d.z);
      if (!mcAA.MC_FIELDlA.MC_METHODqJ((MC_CLASSoA) ENTITY_TARGET_MATCHER)) {
        return MCN_A;
      } else if ((mcyA = new MC_CLASSyA(this.vec3d.x, this.vec3d.y, this.vec3d.z)).MC_FIELDGC
              == mcyA2.MC_FIELDGC
          && mcyA.MC_FIELDHC == mcyA2.MC_FIELDHC
          && mcyA.MC_FIELDIC == mcyA2.MC_FIELDIC) {
        return MCN_A;
      } else {
        MC_CLASSnA rayTraceResult = (MC_CLASSnA) this.getObject();
        this.count++;
        return rayTraceResult.MC_FIELD_B == MC_CLASSiB.MC_FIELDAC ? null : rayTraceResult;
      }
    }
  }

  private boolean isActive() {
    return false;
  }

  private Object getObject() {
    MC_CLASSnA mcnA2;
    if ((mcnA2 = mcAA.MC_FIELDlA.MC_METHOD0C(mcyA2, mcyA, false, true, false)) == null) {
      mcnA2 = MCN_A;
    }

    if (mcnA2 != null && mcnA2.MC_FIELD_B != MC_CLASSiB.MC_FIELDAC) {
      mcyA = mcnA2.MC_FIELDBC;
    }

    MC_CLASSWA mcWA =
        createMcWA(
            new MC_CLASSWA(
                    mcyA2.MC_FIELDGC - this.height / 2.0F,
                    mcyA2.MC_FIELDHC,
                    mcyA2.MC_FIELDIC - this.height / 2.0F,
                    mcyA2.MC_FIELDGC + this.height / 2.0F,
                    mcyA2.MC_FIELDHC + this.width,
                    mcyA2.MC_FIELDIC + this.height / 2.0F)
                .MC_METHOD6B(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z),
            1.0);
    MC_CLASSnA mcnA;
    if ((mcnA =
            createMcnA(
                mcAA.MC_FIELDlA,
                this.mcJA == mcAA.MC_FIELDDA ? null : this.mcJA,
                mcyA2,
                mcyA,
                mcWA,
                this.legacyTargetFilterPredicat))
        != null) {
      mcnA2 = mcnA;
    }

    return mcnA2;
  }

  public static MC_CLASSWA createMcWA(
      MC_CLASSWA axisAlignedBB, double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = axisAlignedBB.MC_FIELDhB - doubleValue;
    double difference2 = axisAlignedBB.MC_FIELDlB - doubleValue2;
    double difference3 = axisAlignedBB.MC_FIELDjB - doubleValue3;
    double sum = axisAlignedBB.MC_FIELDgB + doubleValue;
    double sum2 = axisAlignedBB.MC_FIELDkB + doubleValue2;
    double sum3 = axisAlignedBB.MC_FIELDiB + doubleValue3;
    return new MC_CLASSWA(difference, difference2, difference3, sum, sum2, sum3);
  }

  public static MC_CLASSWA createMcWA(MC_CLASSWA axisAlignedBB, double doubleValue) {
    return createMcWA(axisAlignedBB, doubleValue, doubleValue, doubleValue);
  }

  public static MC_CLASSnA createMcnA(
      MC_CLASSPA world,
      MC_CLASSJA entity,
      MC_CLASSyA vec3d4,
      MC_CLASSyA vec3d5,
      MC_CLASSWA axisAlignedBB,
      Predicate predicate) {
    double maxValue = Double.MAX_VALUE;
    MC_CLASSJA entity2 = null;
    MC_CLASSyA vec3d6 = null;
    Iterator iterator = world.MC_METHOD1M(entity, axisAlignedBB, predicate).iterator();

    while (iterator.hasNext()) {
      double doubleValue;
      MC_CLASSJA item;
      MC_CLASSnA intercept;
      if ((intercept =
                  createMcWA((item = (MC_CLASSJA) iterator.next()).MC_METHODnD(), 0.3F)
                      .MC_METHODqD(vec3d4, vec3d5))
              != null
          && (doubleValue = vec3d4.MC_METHOD2M(intercept.MC_FIELDBC)) < maxValue) {
        entity2 = item;
        maxValue = doubleValue;
        vec3d6 = intercept.MC_FIELDBC;
      }
    }

    if (entity2 == null) {
      return null;
    } else {
      if (vec3d6 == null) {
        vec3d6 = new MC_CLASSyA(entity2.MC_FIELDnC, entity2.MC_FIELDoC, entity2.MC_FIELDpC);
      }

      return entity2 == null ? null : new MC_CLASSnA(entity2, vec3d6);
    }
  }
}
