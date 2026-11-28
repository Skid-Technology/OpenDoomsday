package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS.F;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS0F;
import net.minecraft.obf.MC_CLASS1E;
import net.minecraft.obf.MC_CLASS3F;
import net.minecraft.obf.MC_CLASS4F;
import net.minecraft.obf.MC_CLASS5F;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS6F;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS8F;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASS9F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAD;
import net.minecraft.obf.MC_CLASSAG;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSCD;
import net.minecraft.obf.MC_CLASSCG;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSDG;
import net.minecraft.obf.MC_CLASSEE;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSGF;
import net.minecraft.obf.MC_CLASSHF;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSTG;
import net.minecraft.obf.MC_CLASSUG;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSVG;
import net.minecraft.obf.MC_CLASSXG;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASS_F;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSiD;
import net.minecraft.obf.MC_CLASSjD;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSqA;

public class LatestTargetFilter {
  private static final MC_CLASSYD MC_YD = new MC_CLASSYD();
  private static MC_CLASSDA mcDA = new MC_CLASSDA(0.0, 0.0, 0.0);
  private static MC_CLASSDA mcDA2 = new MC_CLASSDA(0.0, 0.0, 0.0);
  public final Vec3d vec3d = new Vec3d();
  public final Vec3d vec3d2 = new Vec3d();
  public final Vec3d vec3d3 = new Vec3d();
  private MC_CLASSVA mcVA;
  private MC_CLASSCG mcCG;
  private double x;
  private double y;
  private double z;
  private float width;
  private float height;
  public ClientSessionStateAdapter clientSessionStateAdapter;
  public MC_CLASSDA mcDA3;
  private static MC_CLASSGC mcGC;
  public static final MC_CLASSAD MC_AD =
      C.MC_METHODUE(new MC_CLASSDA(0.0, 0.0, 0.0), MC_CLASSaA.MC_FIELDFC, MC_CLASSMA.MC_FIELDNC);
  public boolean enabled = true;
  public Object object;
  private final LatestTargetFilterPredicate latestTargetFilterPredicat =
      new LatestTargetFilterPredicate(this);
  public boolean active;
  public int index;
  public int count;
  public float yaw = -1.0F;
  public int size = 5;
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public WeakHashMap weakHashMap = new WeakHashMap();

  public LatestTargetFilter(ClientSessionStateAdapter clientSessionStateAdapter2) {
    this.clientSessionStateAdapter = clientSessionStateAdapter2;
    if (clientSessionStateAdapter2.memberAccessorBase58 != null) {
      mcGC =
          (MC_CLASSGC) clientSessionStateAdapter2.memberAccessorBase58.readObject(MC_CLASSPC.class);
    }
  }

  public boolean matchesMcVA(
      MC_CLASSVA livingEntity,
      MC_CLASS_A itemStack,
      double doubleValue,
      boolean flag,
      float floatValue) {
    MC_CLASS6C item;
    if ((item = itemStack.MC_METHODlB()) instanceof MC_CLASSiD) {
      double powerForTime = 1.0;
      if (livingEntity instanceof MC_CLASSeA) {
        powerForTime = MC_CLASSiD.MC_METHODJF(((MC_CLASSeA) livingEntity).MC_METHOD4K());
      }

      if (powerForTime <= 0.1) {
        powerForTime = 1.0;
      }

      if (this.yaw >= 0.0F) {
        powerForTime = this.yaw;
      }

      double product = powerForTime * 3.0;
      MC_CLASSCG arrow = MC_CLASSDG.MC_FIELDzE;
      double doubleValue2 = 0.6;
      double doubleValue3 = 0.05;

      double doubleValue4 = 0.0;
      this.applyMcVA(
          livingEntity,
          doubleValue4,
          product,
          doubleValue,
          doubleValue3,
          doubleValue2,
          flag,
          floatValue,
          arrow);
    } else if (item instanceof MC_CLASSjD) {
      if (MinecraftGameBridge.matchesObject31(itemStack)) {
        MC_CLASSCG fireworkRocket = MC_CLASSDG.MC_FIELDDF;
        double doubleValue5 = 0.6;
        double doubleValue6 = 0.0;
        double doubleValue7 = 1.6F;
        double doubleValue8 = 0.0;
        this.applyMcVA(
            livingEntity,
            doubleValue8,
            doubleValue7,
            doubleValue,
            doubleValue6,
            doubleValue5,
            false,
            floatValue,
            fireworkRocket);
      } else {
        MC_CLASSCG arrow2 = MC_CLASSDG.MC_FIELDzE;
        double doubleValue9 = 0.6;
        double doubleValue10 = 0.05;
        double doubleValue11 = 3.15F;
        double doubleValue12 = 0.0;
        this.applyMcVA(
            livingEntity,
            doubleValue12,
            doubleValue11,
            doubleValue,
            doubleValue10,
            doubleValue9,
            false,
            floatValue,
            arrow2);
      }
    } else if (item instanceof MC_CLASSTG) {
      this.applyMcVA(livingEntity, floatValue);
    } else if (item instanceof MC_CLASS7C) {
      MC_CLASSCG trident = MC_CLASSDG.MC_FIELD2E;
      double doubleValue13 = 0.99;
      double doubleValue14 = 0.05;
      double doubleValue15 = 2.5;
      double doubleValue16 = 0.0;
      this.applyMcVA(
          livingEntity,
          doubleValue16,
          doubleValue15,
          doubleValue,
          doubleValue14,
          doubleValue13,
          flag,
          floatValue,
          trident);
    } else if (item instanceof MC_CLASSGF) {
      MC_CLASSCG snowball = MC_CLASSDG.MC_FIELD3E;
      double doubleValue17 = 0.8;
      double doubleValue18 = 0.03;
      double doubleValue19 = 1.5;
      double doubleValue20 = 0.0;
      this.applyMcVA(
          livingEntity,
          doubleValue20,
          doubleValue19,
          doubleValue,
          doubleValue18,
          doubleValue17,
          flag,
          floatValue,
          snowball);
    } else if (item instanceof MC_CLASSHF) {
      MC_CLASSCG egg = MC_CLASSDG.MC_FIELD4E;
      double doubleValue21 = 0.8;
      double doubleValue22 = 0.03;
      double doubleValue23 = 1.5;
      double doubleValue24 = 0.0;
      this.applyMcVA(
          livingEntity,
          doubleValue24,
          doubleValue23,
          doubleValue,
          doubleValue22,
          doubleValue21,
          flag,
          floatValue,
          egg);
    } else if (item instanceof MC_CLASSEE) {
      MC_CLASSCG enderPearl = MC_CLASSDG.MC_FIELD5E;
      double doubleValue25 = 0.8;
      double doubleValue26 = 0.03;
      double doubleValue27 = 1.5;
      double doubleValue28 = 0.0;
      this.applyMcVA(
          livingEntity,
          doubleValue28,
          doubleValue27,
          doubleValue,
          doubleValue26,
          doubleValue25,
          flag,
          floatValue,
          enderPearl);
    } else if (item instanceof MC_CLASSUG) {
      MC_CLASSCG experienceBottle = MC_CLASSDG.MC_FIELD6E;
      double doubleValue29 = 0.8;
      double doubleValue30 = 0.07;
      double doubleValue31 = 0.7;
      double doubleValue32 = -20.0;
      this.applyMcVA(
          livingEntity,
          doubleValue32,
          doubleValue31,
          doubleValue,
          doubleValue30,
          doubleValue29,
          flag,
          floatValue,
          experienceBottle);
    } else {
      if (!(item instanceof MC_CLASSVG)) {
        return false;
      }

      MC_CLASSCG splashPotion = MC_CLASSDG.MC_FIELDEF;
      double doubleValue33 = 0.8;
      double doubleValue34 = 0.05;
      double doubleValue35 = 0.5;
      double doubleValue36 = -20.0;
      this.applyMcVA(
          livingEntity,
          doubleValue36,
          doubleValue35,
          doubleValue,
          doubleValue34,
          doubleValue33,
          flag,
          floatValue,
          splashPotion);
    }

    return true;
  }

  public Vec3d createVec3d(Vec3d vec3d4, MC_CLASSVA entity, double doubleValue) {
    vec3d4.x = MC_CLASSBD.MC_METHODJE(doubleValue, entity.MC_FIELDnB, entity.MC_METHODIE());
    if (entity == mcAA.MC_FIELDWA
        && entity == mcAA.MC_METHOD7B()
        && mcAA.MC_FIELDxB.MC_METHODaH() == MC_CLASS1E.MC_FIELDoD) {
      vec3d4.y = RenderHelper.y;
    } else {
      vec3d4.y =
          MC_CLASSBD.MC_METHODJE(doubleValue, entity.MC_FIELDoB, entity.MC_METHODKE())
              + entity.MC_METHOD5K(entity.MC_METHODEE());
    }

    vec3d4.z = MC_CLASSBD.MC_METHODJE(doubleValue, entity.MC_FIELDpB, entity.MC_METHODLE());
    return vec3d4;
  }

  public void applyMcVA(
      MC_CLASSVA mcVA2,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double x2,
      double z2,
      boolean flag,
      float floatValue,
      MC_CLASSCG mcCG2) {
    this.createVec3d(this.vec3d, mcVA2, floatValue);
    double yRot = mcVA2.MC_METHODUD();
    double xRot = mcVA2.MC_METHODVD();
    double x3;
    double y2;
    double z3;
    if (doubleValue3 == 0.0) {
      x3 = -MathHelper.getDouble13(yRot * 0.017453292) * MathHelper.getDouble14(xRot * 0.017453292);
      y2 = -MathHelper.getDouble13((xRot + doubleValue) * 0.017453292);
      z3 = MathHelper.getDouble14(yRot * 0.017453292) * MathHelper.getDouble14(xRot * 0.017453292);
    } else {
      MC_CLASSDA upVector = mcVA2.MC_METHOD6K(1.0F);
      TargetFilterFactory targetFilterFactory =
          new TargetFilterFactory()
              .append(doubleValue3, upVector.MC_FIELDlA, upVector.MC_FIELDmA, upVector.MC_FIELDnA);
      MC_CLASSDA viewVector = mcVA2.MC_METHODTF(1.0F);
      Vec3d vec3d4;
      Vec3d vec3d5 =
          vec3d4 = new Vec3d(viewVector.MC_FIELDlA, viewVector.MC_FIELDmA, viewVector.MC_FIELDnA);
      targetFilterFactory.createVec3d(vec3d5, vec3d5);
      x3 = vec3d4.x;
      y2 = vec3d4.y;
      z3 = vec3d4.z;
    }

    if (this.mcDA3 != null) {
      this.vec3d2
          .append(x3, y2, z3)
          .configure()
          .configure(this.mcDA3.MC_FIELDlA, this.mcDA3.MC_FIELDmA, this.mcDA3.MC_FIELDnA)
          .appendDouble(doubleValue2);
    } else {
      this.vec3d2.append(x3, y2, z3).configure().appendDouble(doubleValue2);
    }

    if (flag) {
      MC_CLASSDA deltaMovement = mcVA2.MC_METHODhF();
      this.vec3d2.configure(
          deltaMovement.MC_FIELDlA,
          mcVA2.MC_METHODcF() ? 0.0 : deltaMovement.MC_FIELDmA,
          deltaMovement.MC_FIELDnA);
    }

    this.mcVA = mcVA2;
    this.x = x2;
    this.y = 0.99;
    this.z = z2;
    this.height = mcCG2.MC_METHOD7K();
    this.width = mcCG2.MC_METHOD8K();
    this.mcCG = mcCG2;
  }

  public boolean matchesMcVA(MC_CLASSVA entity, boolean flag, MC_CLASSDA vec3, MC_CLASSDA vec32) {
    if (this.matchesMcVA(entity, flag)) {
      this.vec3d.append(vec3.MC_FIELDlA, vec3.MC_FIELDmA, vec3.MC_FIELDnA);
      this.vec3d2.append(vec32.MC_FIELDlA, vec32.MC_FIELDmA, vec32.MC_FIELDnA);
      return true;
    } else {
      return false;
    }
  }

  public boolean matchesMcPC(MC_CLASSPC abstractArrow) {
    if (abstractArrow == null) {
      return false;
    } else {
      if (mcGC != null) {
        if ((Boolean) abstractArrow.MC_METHOD9K().MC_METHODMH(mcGC)) {
          return true;
        }
      } else {
        if (abstractArrow.MC_FIELDFF != abstractArrow.MC_METHOD0K()
            || abstractArrow.MC_FIELDGF != abstractArrow.MC_METHOD$K()
            || abstractArrow.MC_FIELDHF != abstractArrow.MC_METHOD_K()) {
          this.weakHashMap.remove(abstractArrow);
        }

        if (this.weakHashMap.get(abstractArrow) != null) {
          return true;
        }

        if (MinecraftGameBridge.matchesObject32(abstractArrow)) {
          this.weakHashMap.put(abstractArrow, abstractArrow);
          return true;
        }
      }

      return false;
    }
  }

  public boolean matchesMcVA(MC_CLASSVA abstractArrow, boolean flag) {
    if (abstractArrow instanceof MC_CLASSPC && this.matchesMcPC((MC_CLASSPC) abstractArrow)) {
      return false;
    } else {
      if (abstractArrow instanceof MC_CLASS3F) {
        double doubleValue = 0.6;
        double doubleValue2 = 0.05;
        this.applyMcVA(abstractArrow, doubleValue2, doubleValue, flag);
      } else if (abstractArrow instanceof MC_CLASS8F) {
        double doubleValue3 = 0.99;
        double doubleValue4 = 0.05;
        this.applyMcVA(abstractArrow, doubleValue4, doubleValue3, flag);
      } else if (abstractArrow instanceof F
          || abstractArrow instanceof MC_CLASS9F
          || abstractArrow instanceof MC_CLASS0F) {
        double doubleValue5 = 0.8;
        double doubleValue6 = 0.03;
        this.applyMcVA(abstractArrow, doubleValue6, doubleValue5, flag);
      } else if (abstractArrow instanceof MC_CLASS_F) {
        double doubleValue7 = 0.8;
        double doubleValue8 = 0.07;
        this.applyMcVA(abstractArrow, doubleValue8, doubleValue7, flag);
      } else if (abstractArrow instanceof MC_CLASSAG) {
        double doubleValue9 = 0.8;
        double doubleValue10 = 0.05;
        this.applyMcVA(abstractArrow, doubleValue10, doubleValue9, flag);
      } else {
        if (!(abstractArrow instanceof MC_CLASS6F)
            && !(abstractArrow instanceof MC_CLASS4F)
            && !(abstractArrow instanceof MC_CLASS5F)) {
          return false;
        }

        double doubleValue11 = 1.0;
        double doubleValue12 = 0.0;
        this.applyMcVA(abstractArrow, doubleValue12, doubleValue11, flag);
        this.y = 1.0;
      }

      this.mcCG = abstractArrow.MC_METHODAL();
      if (abstractArrow.MC_METHODBL()) {
        this.x = 0.0;
      }

      return true;
    }
  }

  private void applyMcVA(MC_CLASSVA mcVA2, double x2, double z2, boolean flag) {
    this.vec3d.append(mcVA2.MC_METHODIE(), mcVA2.MC_METHODKE(), mcVA2.MC_METHODLE());
    MC_CLASSDA deltaMovement;
    double length = (deltaMovement = mcVA2.MC_METHODhF()).MC_METHODgF();
    this.vec3d2
        .append(deltaMovement.MC_FIELDlA, deltaMovement.MC_FIELDmA, deltaMovement.MC_FIELDnA)
        .configure()
        .appendDouble(length);
    if (flag) {
      this.vec3d2.configure(
          deltaMovement.MC_FIELDlA,
          mcVA2.MC_METHODcF() ? 0.0 : deltaMovement.MC_FIELDmA,
          deltaMovement.MC_FIELDnA);
    }

    this.mcVA = mcVA2;
    this.x = x2;
    this.y = 0.99;
    this.z = z2;
    this.height = mcVA2.MC_METHODXE();
    this.width = mcVA2.MC_METHODYE();
  }

  public void applyMcVA(MC_CLASSVA mcVA2, float floatValue) {
    double viewYRot = mcVA2.MC_METHODCL(floatValue);
    double viewXRot = mcVA2.MC_METHODKB(floatValue);
    double doubleValue =
        MathHelper.getDouble14(-viewYRot * (float) (Math.PI / 180.0) - (float) Math.PI);
    double doubleValue2 =
        MathHelper.getDouble13(-viewYRot * (float) (Math.PI / 180.0) - (float) Math.PI);
    double doubleValue3 = -MathHelper.getDouble14(-viewXRot * (float) (Math.PI / 180.0));
    double doubleValue4 = MathHelper.getDouble13(-viewXRot * (float) (Math.PI / 180.0));
    this.createVec3d(this.vec3d, mcVA2, floatValue);
    this.vec3d3.append(this.vec3d.x, this.vec3d.y, this.vec3d.z);
    this.vec3d.build(doubleValue2 * 0.3, 0.0, doubleValue * 0.3);
    this.vec3d2.append(
        -doubleValue2,
        MC_CLASSBD.MC_METHODvB(-(doubleValue4 / doubleValue3), -5.0, 5.0),
        -doubleValue);
    double doubleValue5 = this.vec3d2.readDouble();
    this.vec3d2.append2(
        0.6 / doubleValue5 + 0.5, 0.6 / doubleValue5 + 0.5, 0.6 / doubleValue5 + 0.5);
    this.mcVA = mcVA2;
    this.x = 0.03;
    this.y = 0.92;
    this.z = 0.0;
    this.height = MC_CLASSDG.MC_FIELDCF.MC_METHOD7K();
    this.width = MC_CLASSDG.MC_FIELDCF.MC_METHOD8K();
    this.mcCG = MC_CLASSDG.MC_FIELDCF;
  }

  public MC_CLASSCG getMcCG() {
    return this.mcCG;
  }

  public MC_CLASSAD getMcAD() {
    mcDA2 = new MC_CLASSDA(this.vec3d.x, this.vec3d.y, this.vec3d.z);
    if (this.active
        && (this.mcCG == MC_CLASSDG.MC_FIELD3E
            || this.mcCG == MC_CLASSDG.MC_FIELD4E
            || this.mcCG == MC_CLASSDG.MC_FIELD5E
            || this.mcCG == MC_CLASSDG.MC_FIELD6E
            || BlockPosAccess.matchesObject2(this.mcCG))) {
      this.vec3d2.build(0.0, this.x, 0.0);
      this.vec3d2.appendDouble(this.isActive() ? this.z : this.y);
      this.vec3d.configure(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z);
    } else {
      this.vec3d.configure(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z);
      this.vec3d2.appendDouble(this.isActive() ? this.z : this.y);
      this.vec3d2.build(0.0, this.x, 0.0);
    }

    if (this.vec3d.y < mcAA.MC_FIELDiB.MC_METHOD1H() - 16) {
      return MC_AD;
    } else {
      double total;
      if ((total = this.vec3d.y) < mcAA.MC_FIELDiB.MC_METHOD1H()) {
        total += 16.0;
      } else if (total > mcAA.MC_FIELDiB.MC_METHODDL()) {
        total -= 96.0;
      }

      if (!mcAA.MC_FIELDiB.MC_METHODQI(MC_YD.MC_METHODZI(this.vec3d.x, total, this.vec3d.z))) {
        return MC_AD;
      } else if ((mcDA = new MC_CLASSDA(this.vec3d.x, this.vec3d.y, this.vec3d.z))
          .MC_METHODfF(mcDA2)) {
        return MC_AD;
      } else {
        MC_CLASSAD hitResult = (MC_CLASSAD) this.getObject();
        this.index++;
        return hitResult.MC_METHODoB() == MC_CLASS_C.MC_FIELDtB ? null : hitResult;
      }
    }
  }

  private boolean isActive() {
    int count2 = MC_CLASSBD.MC_METHODXC(this.vec3d.x - this.height / 2.0F);
    int intValue = MC_CLASSBD.MC_METHODDH(this.vec3d.x + this.height / 2.0F);
    int intValue2 = MC_CLASSBD.MC_METHODXC(this.vec3d.y);
    int count3 = MC_CLASSBD.MC_METHODDH(this.vec3d.y + this.width);
    int intValue3 = MC_CLASSBD.MC_METHODXC(this.vec3d.z - this.height / 2.0F);

    for (int index2 = MC_CLASSBD.MC_METHODDH(this.vec3d.z + this.height / 2.0F);
        count2 < intValue;
        count2++) {
      for (int index3 = intValue2; index3 < count3; index3++) {
        for (int index4 = intValue3; index4 < index2; index4++) {
          MC_YD.MC_METHOD6C(count2, index3, index4);
          MC_CLASSZA fluidState;
          if ((fluidState = mcAA.MC_FIELDiB.MC_METHODvE(MC_YD)).MC_METHODvC()
                  == MC_CLASSXG.MC_FIELDIF
              && index3 + fluidState.MC_METHODEL(mcAA.MC_FIELDiB, MC_YD) >= this.vec3d.y) {
            return true;
          }
        }
      }
    }

    return false;
  }

  private Object getObject() {
    MC_CLASSAD hitResult;
    if ((hitResult =
                mcAA.MC_FIELDiB.MC_METHODnB(
                    new MC_CLASS8C(
                        mcDA2,
                        mcDA,
                        MC_CLASS9C.MC_FIELDjB,
                        this.z == 0.0 ? MC_CLASS0C.MC_FIELDJF : MC_CLASS0C.MC_FIELDkB,
                        this.mcVA)))
            .MC_METHODoB()
        != MC_CLASS_C.MC_FIELDtB) {
      mcDA = hitResult.MC_METHODTE();
    }

    MC_CLASSmB aabb =
        new MC_CLASSmB(
                mcDA2.MC_FIELDlA - this.height / 2.0F,
                mcDA2.MC_FIELDmA,
                mcDA2.MC_FIELDnA - this.height / 2.0F,
                mcDA2.MC_FIELDlA + this.height / 2.0F,
                mcDA2.MC_FIELDmA + this.width,
                mcDA2.MC_FIELDnA + this.height / 2.0F)
            .MC_METHODaE(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z).MC_METHODFL(1.0);
    MC_CLASSCD mcCD;
    if ((mcCD =
            createMcCD(
                mcAA.MC_FIELDiB,
                this.mcVA == mcAA.MC_FIELDWA ? null : this.mcVA,
                mcDA2,
                mcDA,
                aabb,
                this.latestTargetFilterPredicat))
        != null) {
      hitResult = mcCD;
    }

    return hitResult;
  }

  public static MC_CLASSCD createMcCD(
      MC_CLASSqA level,
      MC_CLASSVA entity,
      MC_CLASSDA vec3,
      MC_CLASSDA vec32,
      MC_CLASSmB aabb,
      Predicate predicate) {
    float floatValue = 0.3F;
    return createMcCD(level, entity, vec3, vec32, aabb, predicate, floatValue);
  }

  public static MC_CLASSCD createMcCD(
      MC_CLASSqA level,
      MC_CLASSVA entity,
      MC_CLASSDA vec3,
      MC_CLASSDA vec32,
      MC_CLASSmB aabb,
      Predicate predicate,
      float floatValue) {
    double maxValue = Double.MAX_VALUE;
    Optional optional = Optional.empty();
    MC_CLASSVA entity2 = null;
    Iterator iterator = level.MC_METHODGL(entity, aabb, predicate).iterator();

    while (iterator.hasNext()) {
      double doubleValue;
      MC_CLASSVA item;
      Optional optional2;
      if ((optional2 =
                  (item = (MC_CLASSVA) iterator.next())
                      .MC_METHODmB().MC_METHODFL(floatValue).MC_METHODZE(vec3, vec32))
              .isPresent()
          && (doubleValue = vec3.MC_METHODyE((MC_CLASSDA) optional2.get())) < maxValue) {
        entity2 = item;
        maxValue = doubleValue;
        optional = optional2;
      }
    }

    return entity2 == null ? null : new MC_CLASSCD(entity2, (MC_CLASSDA) optional.get());
  }
}
