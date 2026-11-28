package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASS_E;
import net.minecraft.obf.MC_CLASSaE;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSfF;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASShF;
import net.minecraft.obf.MC_CLASSiF;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSkF;
import net.minecraft.obf.MC_CLASSlF;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSmF;
import net.minecraft.obf.MC_CLASSnD;
import net.minecraft.obf.MC_CLASSnF;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSoF;
import net.minecraft.obf.MC_CLASSpF;
import net.minecraft.obf.MC_CLASSqF;
import net.minecraft.obf.MC_CLASSrE;
import net.minecraft.obf.MC_CLASSrF;
import net.minecraft.obf.MC_CLASSsF;
import net.minecraft.obf.MC_CLASStF;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSuF;

public class MidTargetFilter {
  private static final MC_CLASShB MCH_B = new MC_CLASShB();
  private static MC_CLASS4A mc4A = new MC_CLASS4A(0.0, 0.0, 0.0);
  private static MC_CLASS4A mc4A2 = new MC_CLASS4A(0.0, 0.0, 0.0);
  public final Vec3d vec3d = new Vec3d();
  public final Vec3d vec3d2 = new Vec3d();
  public final Vec3d vec3d3 = new Vec3d();
  private MC_CLASSHA mcHA;
  private MC_CLASSlF mclF;
  private double x;
  private double y;
  private double z;
  private float width;
  private float height;
  public MC_CLASS4A mc4A3;
  public static final MC_CLASSfA MCF_A =
      new MC_CLASSfA(
          MC_CLASSoB.MC_FIELD9B,
          new MC_CLASS4A(0.0, 0.0, 0.0),
          MC_CLASSBB.MC_FIELDeC,
          MC_CLASSgA.MC_FIELDmG);
  public boolean enabled = true;
  private final MidTargetFilterPredicate midTargetFilterPredicate =
      new MidTargetFilterPredicate(this);
  public boolean active;
  public int index;
  public int count;
  public float yaw = -1.0F;
  public Object object;
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public WeakHashMap weakHashMap = new WeakHashMap();

  public boolean matchesMcHA(
      MC_CLASSHA entityLivingBase,
      MC_CLASSmA itemStack,
      double doubleValue,
      boolean flag,
      float floatValue) {
    MC_CLASS0A item;
    if ((item = itemStack.MC_METHODXB()) instanceof MC_CLASSfF) {
      double arrowVelocity = 1.0;
      if (entityLivingBase instanceof MC_CLASSuA) {
        arrowVelocity = MC_CLASSfF.MC_METHOD6N(((MC_CLASSuA) entityLivingBase).MC_METHOD5N());
      }

      if (arrowVelocity <= 0.1) {
        arrowVelocity = 1.0;
      }

      if (this.yaw >= 0.0F) {
        arrowVelocity = this.yaw;
      }

      double product = arrowVelocity * 3.0;
      MC_CLASSlF arrow = MC_CLASSlF.MC_FIELDxJ;
      double doubleValue2 = 0.6;
      double doubleValue3 = 0.05;

      double doubleValue4 = 0.0;
      this.applyMcHA(
          entityLivingBase,
          doubleValue4,
          product,
          doubleValue,
          doubleValue3,
          doubleValue2,
          flag,
          floatValue,
          arrow);
    } else if (item instanceof MC_CLASSrE) {
      this.applyMcHA(entityLivingBase, floatValue);
    } else if (item instanceof MC_CLASS_E) {
      MC_CLASSlF trident = MC_CLASSlF.MC_FIELDyJ;
      double doubleValue5 = 0.99;
      double doubleValue6 = 0.05;
      double doubleValue7 = 2.5;
      double doubleValue8 = 0.0;
      this.applyMcHA(
          entityLivingBase,
          doubleValue8,
          doubleValue7,
          doubleValue,
          doubleValue6,
          doubleValue5,
          flag,
          floatValue,
          trident);
    } else if (item instanceof MC_CLASSgF) {
      MC_CLASSlF snowball = MC_CLASSlF.MC_FIELDzJ;
      double doubleValue9 = 0.8;
      double doubleValue10 = 0.03;
      double doubleValue11 = 1.5;
      double doubleValue12 = 0.0;
      this.applyMcHA(
          entityLivingBase,
          doubleValue12,
          doubleValue11,
          doubleValue,
          doubleValue10,
          doubleValue9,
          flag,
          floatValue,
          snowball);
    } else if (item instanceof MC_CLASShF) {
      MC_CLASSlF egg = MC_CLASSlF.MC_FIELD1J;
      double doubleValue13 = 0.8;
      double doubleValue14 = 0.03;
      double doubleValue15 = 1.5;
      double doubleValue16 = 0.0;
      this.applyMcHA(
          entityLivingBase,
          doubleValue16,
          doubleValue15,
          doubleValue,
          doubleValue14,
          doubleValue13,
          flag,
          floatValue,
          egg);
    } else if (item instanceof MC_CLASSaE) {
      MC_CLASSlF enderPearl = MC_CLASSlF.MC_FIELD2J;
      double doubleValue17 = 0.8;
      double doubleValue18 = 0.03;
      double doubleValue19 = 1.5;
      double doubleValue20 = 0.0;
      this.applyMcHA(
          entityLivingBase,
          doubleValue20,
          doubleValue19,
          doubleValue,
          doubleValue18,
          doubleValue17,
          flag,
          floatValue,
          enderPearl);
    } else if (item instanceof MC_CLASSiF) {
      MC_CLASSlF experienceBottle = MC_CLASSlF.MC_FIELD3J;
      double doubleValue21 = 0.8;
      double doubleValue22 = 0.07;
      double doubleValue23 = 0.7;
      double doubleValue24 = -20.0;
      this.applyMcHA(
          entityLivingBase,
          doubleValue24,
          doubleValue23,
          doubleValue,
          doubleValue22,
          doubleValue21,
          flag,
          floatValue,
          experienceBottle);
    } else {
      if (!(item instanceof MC_CLASSjF) && !(item instanceof MC_CLASSkF)) {
        return false;
      }

      MC_CLASSlF potion = MC_CLASSlF.MC_FIELD4J;
      double doubleValue25 = 0.8;
      double doubleValue26 = 0.05;
      double doubleValue27 = 0.5;
      double doubleValue28 = -20.0;
      this.applyMcHA(
          entityLivingBase,
          doubleValue28,
          doubleValue27,
          doubleValue,
          doubleValue26,
          doubleValue25,
          flag,
          floatValue,
          potion);
    }

    return true;
  }

  public static float createFloat(float floatValue, float floatValue2, float floatValue3) {
    return floatValue2 + floatValue * (floatValue3 - floatValue2);
  }

  public static double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue2 + doubleValue * (doubleValue3 - doubleValue2);
  }

  public Vec3d createVec3d(Vec3d vec3d4, MC_CLASSHA entity, double doubleValue) {
    vec3d4.x = createDouble(doubleValue, entity.MC_FIELDtC, entity.MC_FIELDoC);
    vec3d4.y =
        createDouble(doubleValue, entity.MC_FIELDuC, entity.MC_FIELDpC) + entity.MC_METHOD0F();
    vec3d4.z = createDouble(doubleValue, entity.MC_FIELDvC, entity.MC_FIELDqC);
    return vec3d4;
  }

  public void applyMcHA(
      MC_CLASSHA mcHA2,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double x2,
      double z2,
      boolean flag,
      float floatValue,
      MC_CLASSlF mclF2) {
    this.createVec3d(this.vec3d, mcHA2, floatValue);
    double yaw2 = mcHA2.MC_METHODRN(floatValue);
    double pitch = mcHA2.MC_METHOD7N(floatValue);
    double product =
        -MathHelper.getDouble13(yaw2 * 0.017453292) * MathHelper.getDouble14(pitch * 0.017453292);
    double doubleValue4 = -MathHelper.getDouble13((pitch + doubleValue) * 0.017453292);
    double product2 =
        MathHelper.getDouble14(yaw2 * 0.017453292) * MathHelper.getDouble14(pitch * 0.017453292);
    if (this.mc4A3 != null) {
      this.vec3d2
          .append(product, doubleValue4, product2)
          .configure()
          .configure(this.mc4A3.MC_FIELDDC, this.mc4A3.MC_FIELDEC, this.mc4A3.MC_FIELDFC)
          .appendDouble(doubleValue2);
    } else {
      this.vec3d2.append(product, doubleValue4, product2).configure().appendDouble(doubleValue2);
    }

    if (flag) {
      this.vec3d2.configure(
          mcHA2.MC_FIELDKF, mcHA2.MC_FIELDyC ? 0.0 : mcHA2.MC_FIELDIF, mcHA2.MC_FIELDLF);
    }

    this.mcHA = mcHA2;
    this.x = x2;
    this.y = 0.99;
    this.z = z2;
    this.setMclF(mclF2);
    this.mclF = mclF2;
  }

  public boolean matchesMcnD(MC_CLASSnD entityArrow) {
    if (entityArrow.MC_FIELDAK != entityArrow.MC_FIELDBK
        || entityArrow.MC_FIELDCK != entityArrow.MC_FIELDDK
        || entityArrow.MC_FIELDEK != entityArrow.MC_FIELDFK) {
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

  public boolean matchesMcHA(
      MC_CLASSHA entity, boolean flag, MC_CLASS4A vec3d4, MC_CLASS4A vec3d5) {
    if (this.matchesMcHA(entity, flag)) {
      this.vec3d.append(vec3d4.MC_FIELDDC, vec3d4.MC_FIELDEC, vec3d4.MC_FIELDFC);
      this.vec3d2.append(vec3d5.MC_FIELDDC, vec3d5.MC_FIELDEC, vec3d5.MC_FIELDFC);
      return true;
    } else {
      return false;
    }
  }

  public boolean matchesMcHA(MC_CLASSHA entityArrow, boolean flag) {
    if (entityArrow instanceof MC_CLASSnD && this.matchesMcnD((MC_CLASSnD) entityArrow)) {
      return false;
    } else {
      if (entityArrow instanceof MC_CLASSnD) {
        double doubleValue = 0.6;
        double doubleValue2 = 0.05;
        this.applyMcHA(entityArrow, doubleValue2, doubleValue, flag);
      } else if (entityArrow instanceof MC_CLASSmF) {
        double doubleValue3 = 0.99;
        double doubleValue4 = 0.05;
        this.applyMcHA(entityArrow, doubleValue4, doubleValue3, flag);
      } else if (entityArrow instanceof MC_CLASSnF
          || entityArrow instanceof MC_CLASSoF
          || entityArrow instanceof MC_CLASSpF) {
        double doubleValue5 = 0.8;
        double doubleValue6 = 0.03;
        this.applyMcHA(entityArrow, doubleValue6, doubleValue5, flag);
      } else if (entityArrow instanceof MC_CLASSqF) {
        double doubleValue7 = 0.8;
        double doubleValue8 = 0.07;
        this.applyMcHA(entityArrow, doubleValue8, doubleValue7, flag);
      } else if (entityArrow instanceof MC_CLASSrF) {
        double doubleValue9 = 0.8;
        double doubleValue10 = 0.05;
        this.applyMcHA(entityArrow, doubleValue10, doubleValue9, flag);
      } else {
        if (!(entityArrow instanceof MC_CLASSsF)
            && !(entityArrow instanceof MC_CLASStF)
            && !(entityArrow instanceof MC_CLASSuF)) {
          return false;
        }

        double doubleValue11 = 1.0;
        double doubleValue12 = 0.0;
        this.applyMcHA(entityArrow, doubleValue12, doubleValue11, flag);
        this.y = 1.0;
      }

      if (entityArrow.MC_METHOD8N()) {
        this.x = 0.0;
      }

      return true;
    }
  }

  public void applyMcHA(MC_CLASSHA mcHA2, double x2, double z2, boolean flag) {
    this.vec3d.append(mcHA2.MC_FIELDoC, mcHA2.MC_FIELDpC, mcHA2.MC_FIELDqC);
    double doubleValue =
        MC_CLASSgB.MC_METHOD5H(
            mcHA2.MC_FIELDKF * mcHA2.MC_FIELDKF
                + mcHA2.MC_FIELDIF * mcHA2.MC_FIELDIF
                + mcHA2.MC_FIELDLF * mcHA2.MC_FIELDLF);
    this.vec3d2
        .append(mcHA2.MC_FIELDKF, mcHA2.MC_FIELDIF, mcHA2.MC_FIELDLF)
        .configure()
        .appendDouble(doubleValue);
    if (flag) {
      this.vec3d2.configure(
          mcHA2.MC_FIELDKF, mcHA2.MC_FIELDyC ? 0.0 : mcHA2.MC_FIELDIF, mcHA2.MC_FIELDLF);
    }

    this.mcHA = mcHA2;
    this.x = x2;
    this.y = 0.99;
    this.z = z2;
    this.height = mcHA2.MC_FIELDrC;
    this.width = mcHA2.MC_FIELDsC;
  }

  public void applyMcHA(MC_CLASSHA mcHA2, float floatValue) {
    double yaw2 = mcHA2.MC_METHODRN(floatValue);
    double pitch = mcHA2.MC_METHOD7N(floatValue);
    double doubleValue =
        MathHelper.getDouble14(-yaw2 * (float) (Math.PI / 180.0) - (float) Math.PI);
    double doubleValue2 =
        MathHelper.getDouble13(-yaw2 * (float) (Math.PI / 180.0) - (float) Math.PI);
    double doubleValue3 = -MathHelper.getDouble14(-pitch * (float) (Math.PI / 180.0));
    double doubleValue4 = MathHelper.getDouble13(-pitch * (float) (Math.PI / 180.0));
    this.createVec3d(this.vec3d, mcHA2, floatValue);
    this.vec3d3.append(this.vec3d.x, this.vec3d.y, this.vec3d.z);
    this.vec3d.build(doubleValue2 * 0.3, 0.0, doubleValue * 0.3);
    this.vec3d2.append(
        -doubleValue2,
        MC_CLASSgB.MC_METHODsJ(-(doubleValue4 / doubleValue3), -5.0, 5.0),
        -doubleValue);
    double doubleValue5 = this.vec3d2.readDouble();
    this.vec3d2.append2(
        0.6 / doubleValue5 + 0.5, 0.6 / doubleValue5 + 0.5, 0.6 / doubleValue5 + 0.5);
    this.mcHA = mcHA2;
    this.x = 0.03;
    this.y = 0.92;
    this.z = 0.0;
    this.setMclF(MC_CLASSlF.MC_FIELDwJ);
    this.mclF = MC_CLASSlF.MC_FIELDwJ;
  }

  private void setMclF(MC_CLASSlF mclF2) {
    if (mclF2 == MC_CLASSlF.MC_FIELDwJ) {
      this.height = 0.25F;
      this.width = 0.25F;
    } else if (mclF2 == MC_CLASSlF.MC_FIELDxJ || mclF2 == MC_CLASSlF.MC_FIELDyJ) {
      this.height = 0.5F;
      this.width = 0.5F;
    } else if (mclF2 == MC_CLASSlF.MC_FIELDzJ
        || mclF2 == MC_CLASSlF.MC_FIELD1J
        || mclF2 == MC_CLASSlF.MC_FIELD2J
        || mclF2 == MC_CLASSlF.MC_FIELD3J
        || mclF2 == MC_CLASSlF.MC_FIELD4J) {
      this.height = 0.25F;
      this.width = 0.25F;
    } else if (mclF2 != MC_CLASSlF.MC_FIELD5J && mclF2 != MC_CLASSlF.MC_FIELD6J) {
      if (mclF2 == MC_CLASSlF.MC_FIELD7J || mclF2 == MC_CLASSlF.MC_FIELD8J) {
        this.height = 0.3125F;
        this.width = 0.3125F;
      }
    } else {
      this.height = 1.0F;
      this.width = 1.0F;
    }
  }

  public MC_CLASSlF getMclF() {
    return this.mclF;
  }

  public MC_CLASSfA getMcfA() {
    mc4A2 = new MC_CLASS4A(this.vec3d.x, this.vec3d.y, this.vec3d.z);
    if (this.active
        && (this.mclF == MC_CLASSlF.MC_FIELDzJ
            || this.mclF == MC_CLASSlF.MC_FIELD1J
            || this.mclF == MC_CLASSlF.MC_FIELD2J
            || this.mclF == MC_CLASSlF.MC_FIELD3J
            || this.mclF == MC_CLASSlF.MC_FIELD4J)) {
      this.vec3d2.build(0.0, this.x, 0.0);
      this.vec3d2.appendDouble(this.isActive() ? this.z : this.y);
      this.vec3d.configure(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z);
    } else {
      this.vec3d.configure(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z);
      this.vec3d2.appendDouble(this.isActive() ? this.z : this.y);
      this.vec3d2.build(0.0, this.x, 0.0);
    }

    if (this.vec3d.y < -16.0) {
      return MCF_A;
    } else {
      double total = this.vec3d.y;
      if (this.vec3d.y < -16.0) {
        total += 16.0;
      } else if (total > 256.0) {
        total -= 96.0;
      }

      if (!mcAA.MC_FIELDjA.MC_METHODXK(MCH_B.MC_METHODVK(this.vec3d.x, total, this.vec3d.z))) {
        return MCF_A;
      } else if ((mc4A = new MC_CLASS4A(this.vec3d.x, this.vec3d.y, this.vec3d.z))
          .MC_METHOD9N(mc4A2)) {
        return MCF_A;
      } else {
        MC_CLASSfA rayTraceResult = (MC_CLASSfA) this.getObject();
        this.index++;
        return rayTraceResult.MC_FIELD8B == MC_CLASSoB.MC_FIELD9B ? null : rayTraceResult;
      }
    }
  }

  private boolean isActive() {
    return false;
  }

  private Object getObject() {
    MC_CLASSfA mcfA2;
    if ((mcfA2 = mcAA.MC_FIELDjA.MC_METHODFD(mc4A2, mc4A, MC_CLASS1B.MC_FIELDfC, true, false))
        == null) {
      mcfA2 = MCF_A;
    }

    if (mcfA2 != null && mcfA2.MC_FIELD8B != MC_CLASSoB.MC_FIELD9B) {
      mc4A = mcfA2.MC_FIELD0B;
    }

    MC_CLASSXB axisAlignedBB =
        new MC_CLASSXB(
                mc4A2.MC_FIELDDC - this.height / 2.0F,
                mc4A2.MC_FIELDEC,
                mc4A2.MC_FIELDFC - this.height / 2.0F,
                mc4A2.MC_FIELDDC + this.height / 2.0F,
                mc4A2.MC_FIELDEC + this.width,
                mc4A2.MC_FIELDFC + this.height / 2.0F)
            .MC_METHODAC(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z)
            .MC_METHOD5D(1.0);
    MC_CLASSfA mcfA;
    if ((mcfA =
            createMcfA(
                mcAA.MC_FIELDjA,
                this.mcHA == mcAA.MC_FIELDAA ? null : this.mcHA,
                mc4A2,
                mc4A,
                axisAlignedBB,
                this.midTargetFilterPredicate))
        != null) {
      mcfA2 = mcfA;
    }

    return mcfA2;
  }

  public static MC_CLASSfA createMcfA(
      MC_CLASSjA world,
      MC_CLASSHA entity,
      MC_CLASS4A vec3d4,
      MC_CLASS4A vec3d5,
      MC_CLASSXB axisAlignedBB,
      Predicate predicate) {
    double maxValue = Double.MAX_VALUE;
    MC_CLASSHA entity2 = null;
    MC_CLASS4A vec3d6 = null;
    Iterator iterator = world.MC_METHOD0N(entity, axisAlignedBB, predicate).iterator();

    while (iterator.hasNext()) {
      double doubleValue;
      MC_CLASSHA item;
      MC_CLASSfA intercept;
      if ((intercept =
                  (item = (MC_CLASSHA) iterator.next())
                      .MC_METHOD2D()
                      .MC_METHOD5D(0.3F)
                      .MC_METHOD6D(vec3d4, vec3d5))
              != null
          && (doubleValue = vec3d4.MC_METHOD$N(intercept.MC_FIELD0B)) < maxValue) {
        entity2 = item;
        maxValue = doubleValue;
        vec3d6 = intercept.MC_FIELD0B;
      }
    }

    if (entity2 == null) {
      return null;
    } else {
      if (vec3d6 == null) {
        vec3d6 = new MC_CLASS4A(entity2.MC_FIELDoC, entity2.MC_FIELDpC, entity2.MC_FIELDqC);
      }

      return entity2 == null ? null : new MC_CLASSfA(entity2, vec3d6);
    }
  }
}
