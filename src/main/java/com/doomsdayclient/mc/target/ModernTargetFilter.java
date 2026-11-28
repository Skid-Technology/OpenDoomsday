package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import net.minecraft.obf.MC_CLASS1G;
import net.minecraft.obf.MC_CLASS2G;
import net.minecraft.obf.MC_CLASS3G;
import net.minecraft.obf.MC_CLASS4G;
import net.minecraft.obf.MC_CLASS5G;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSFE;
import net.minecraft.obf.MC_CLASSFG;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSOF;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSVF;
import net.minecraft.obf.MC_CLASSYE;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqG;
import net.minecraft.obf.MC_CLASSrD;
import net.minecraft.obf.MC_CLASSrG;
import net.minecraft.obf.MC_CLASSsG;
import net.minecraft.obf.MC_CLASStG;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSuG;
import net.minecraft.obf.MC_CLASSvG;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSwG;
import net.minecraft.obf.MC_CLASSxG;
import net.minecraft.obf.MC_CLASSyG;
import net.minecraft.obf.MC_CLASSzG;

public class ModernTargetFilter {
  private static final MC_CLASSlB MCL_B = new MC_CLASSlB();
  private static MC_CLASSMA mcMA = new MC_CLASSMA(0.0, 0.0, 0.0);
  private static MC_CLASSMA mcMA2 = new MC_CLASSMA(0.0, 0.0, 0.0);
  public final Vec3d vec3d = new Vec3d();
  public final Vec3d vec3d2 = new Vec3d();
  public final Vec3d vec3d3 = new Vec3d();
  private MC_CLASSPA mcPA;
  private MC_CLASSFE mcFE;
  private double x;
  private double y;
  private double z;
  private float width;
  private float height;
  public MinecraftBridge minecraftBridge;
  public MC_CLASSMA mcMA3;
  public static final MC_CLASShA MCH_A =
      MC_CLASSjA.MC_METHOD8J(
          new MC_CLASSMA(0.0, 0.0, 0.0), MC_CLASSDB.MC_FIELDmC, MC_CLASSkA.MC_FIELDlH);
  public boolean enabled = true;
  public Object object;
  private final ModernTargetFilterPredicate modernTargetFilterPredicat =
      new ModernTargetFilterPredicate(this);
  public boolean active;
  public int index;
  public int count;
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public WeakHashMap weakHashMap = new WeakHashMap();
  public int size = -1;

  public ModernTargetFilter(MinecraftBridge minecraftBridge2) {
    this.minecraftBridge = minecraftBridge2;
  }

  public boolean matchesMcPA(
      MC_CLASSPA livingEntity,
      MC_CLASSpA itemStack,
      double doubleValue,
      boolean flag,
      float floatValue) {
    MC_CLASS_A item;
    if ((item = itemStack.MC_METHODVB()) instanceof MC_CLASSvG) {
      double arrowVelocity = 1.0;
      if (livingEntity instanceof MC_CLASSwA) {
        arrowVelocity = MC_CLASSvG.MC_METHODTR(((MC_CLASSwA) livingEntity).MC_METHODeR());
      }

      if (arrowVelocity <= 0.1) {
        arrowVelocity = 1.0;
      }

      if (this.size >= 0) {
        arrowVelocity = this.size;
      }

      double product = arrowVelocity * 3.0;
      MC_CLASSFE arrow = MC_CLASSFE.MC_FIELDjK;
      double doubleValue2 = 0.6;
      double doubleValue3 = 0.05;

      double doubleValue4 = 0.0;
      this.applyMcPA(
          livingEntity,
          doubleValue4,
          product,
          doubleValue,
          doubleValue3,
          doubleValue2,
          flag,
          floatValue,
          arrow);
    } else if (item instanceof MC_CLASSrD) {
      if (MinecraftGameBridge.matchesObject31(itemStack)) {
        MC_CLASSFE fireworkRocket = MC_CLASSFE.MC_FIELDkK;
        double doubleValue5 = 0.6;
        double doubleValue6 = 0.0;
        double doubleValue7 = 1.6F;
        double doubleValue8 = 0.0;
        this.applyMcPA(
            livingEntity,
            doubleValue8,
            doubleValue7,
            doubleValue,
            doubleValue6,
            doubleValue5,
            flag,
            floatValue,
            fireworkRocket);
      } else {
        MC_CLASSFE arrow2 = MC_CLASSFE.MC_FIELDjK;
        double doubleValue9 = 0.6;
        double doubleValue10 = 0.05;
        double doubleValue11 = 3.15F;
        double doubleValue12 = 0.0;
        this.applyMcPA(
            livingEntity,
            doubleValue12,
            doubleValue11,
            doubleValue,
            doubleValue10,
            doubleValue9,
            flag,
            floatValue,
            arrow2);
      }
    } else if (item instanceof MC_CLASSOF) {
      this.applyMcPA(livingEntity, floatValue);
    } else if (item instanceof MC_CLASSFG) {
      MC_CLASSFE trident = MC_CLASSFE.MC_FIELDlK;
      double doubleValue13 = 0.99;
      double doubleValue14 = 0.05;
      double doubleValue15 = 2.5;
      double doubleValue16 = 0.0;
      this.applyMcPA(
          livingEntity,
          doubleValue16,
          doubleValue15,
          doubleValue,
          doubleValue14,
          doubleValue13,
          flag,
          floatValue,
          trident);
    } else if (item instanceof MC_CLASSqG) {
      MC_CLASSFE snowball = MC_CLASSFE.MC_FIELDmK;
      double doubleValue17 = 0.8;
      double doubleValue18 = 0.03;
      double doubleValue19 = 1.5;
      double doubleValue20 = 0.0;
      this.applyMcPA(
          livingEntity,
          doubleValue20,
          doubleValue19,
          doubleValue,
          doubleValue18,
          doubleValue17,
          flag,
          floatValue,
          snowball);
    } else if (item instanceof MC_CLASSrG) {
      MC_CLASSFE egg = MC_CLASSFE.MC_FIELDnK;
      double doubleValue21 = 0.8;
      double doubleValue22 = 0.03;
      double doubleValue23 = 1.5;
      double doubleValue24 = 0.0;
      this.applyMcPA(
          livingEntity,
          doubleValue24,
          doubleValue23,
          doubleValue,
          doubleValue22,
          doubleValue21,
          flag,
          floatValue,
          egg);
    } else if (item instanceof MC_CLASSVF) {
      MC_CLASSFE enderPearl = MC_CLASSFE.MC_FIELDoK;
      double doubleValue25 = 0.8;
      double doubleValue26 = 0.03;
      double doubleValue27 = 1.5;
      double doubleValue28 = 0.0;
      this.applyMcPA(
          livingEntity,
          doubleValue28,
          doubleValue27,
          doubleValue,
          doubleValue26,
          doubleValue25,
          flag,
          floatValue,
          enderPearl);
    } else if (item instanceof MC_CLASSsG) {
      MC_CLASSFE experienceBottle = MC_CLASSFE.MC_FIELDpK;
      double doubleValue29 = 0.8;
      double doubleValue30 = 0.07;
      double doubleValue31 = 0.7;
      double doubleValue32 = -20.0;
      this.applyMcPA(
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
      if (!(item instanceof MC_CLASStG) && !(item instanceof MC_CLASSuG)) {
        return false;
      }

      MC_CLASSFE potion = MC_CLASSFE.MC_FIELDqK;
      double doubleValue33 = 0.8;
      double doubleValue34 = 0.05;
      double doubleValue35 = 0.5;
      double doubleValue36 = -20.0;
      this.applyMcPA(
          livingEntity,
          doubleValue36,
          doubleValue35,
          doubleValue,
          doubleValue34,
          doubleValue33,
          flag,
          floatValue,
          potion);
    }

    return true;
  }

  public Vec3d createVec3d(Vec3d vec3d4, MC_CLASSPA entity, double doubleValue) {
    MC_CLASSMA positionVec = entity.MC_METHODmD();
    vec3d4.x = MC_CLASSkB.MC_METHOD5G(doubleValue, entity.MC_FIELDvC, positionVec.MC_FIELDSA);
    if (entity == mcAA.MC_FIELDFA
        && entity == mcAA.MC_FIELDZE
        && this.minecraftBridge.postChainEffectAccess.isActive()) {
      vec3d4.y = RenderHelper.y;
    } else {
      vec3d4.y =
          MC_CLASSkB.MC_METHOD5G(doubleValue, entity.MC_FIELDwC, positionVec.MC_FIELDTA)
              + entity.MC_METHODVR(entity.MC_METHODUR());
    }

    vec3d4.z = MC_CLASSkB.MC_METHOD5G(doubleValue, entity.MC_FIELDxC, positionVec.MC_FIELDUA);
    return vec3d4;
  }

  public void applyMcPA(
      MC_CLASSPA mcPA2,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double x2,
      double z2,
      boolean flag,
      float floatValue,
      MC_CLASSFE mcFE2) {
    this.createVec3d(this.vec3d, mcPA2, floatValue);
    double yaw = mcPA2.MC_METHODWR(floatValue);
    double pitch = mcPA2.MC_METHODXR(floatValue);
    double x3;
    double y2;
    double z3;
    if (doubleValue3 == 0.0) {
      x3 = -MathHelper.getDouble13(yaw * 0.017453292) * MathHelper.getDouble14(pitch * 0.017453292);
      y2 = -MathHelper.getDouble13((pitch + doubleValue) * 0.017453292);
      z3 = MathHelper.getDouble14(yaw * 0.017453292) * MathHelper.getDouble14(pitch * 0.017453292);
    } else {
      MC_CLASSMA upVector = mcPA2.MC_METHODYR(1.0F);
      TargetFilterFactory targetFilterFactory =
          new TargetFilterFactory()
              .append(doubleValue3, upVector.MC_FIELDSA, upVector.MC_FIELDTA, upVector.MC_FIELDUA);
      MC_CLASSMA look = mcPA2.MC_METHODOE(1.0F);
      Vec3d vec3d4;
      Vec3d vec3d5 = vec3d4 = new Vec3d(look.MC_FIELDSA, look.MC_FIELDTA, look.MC_FIELDUA);
      targetFilterFactory.createVec3d(vec3d5, vec3d5);
      x3 = vec3d4.x;
      y2 = vec3d4.y;
      z3 = vec3d4.z;
    }

    if (this.mcMA3 != null) {
      this.vec3d2
          .append(x3, y2, z3)
          .configure()
          .configure(this.mcMA3.MC_FIELDSA, this.mcMA3.MC_FIELDTA, this.mcMA3.MC_FIELDUA)
          .appendDouble(doubleValue2);
    } else {
      this.vec3d2.append(x3, y2, z3).configure().appendDouble(doubleValue2);
    }

    if (flag) {
      MC_CLASSMA motion = mcPA2.MC_METHODaI();
      this.vec3d2.configure(
          motion.MC_FIELDSA,
          this.minecraftBridge.minecraftGameBridge.matchesObject10(mcPA2) ? 0.0 : motion.MC_FIELDTA,
          motion.MC_FIELDUA);
    }

    this.mcPA = mcPA2;
    this.x = x2;
    this.y = 0.99;
    this.z = z2;
    this.height = mcFE2.MC_METHODZR();
    this.width = mcFE2.MC_METHODaR();
    this.mcFE = mcFE2;
  }

  public boolean matchesMcYE(MC_CLASSYE abstractArrowEntity) {
    MC_CLASSMA positionVec = abstractArrowEntity.MC_METHODkR();
    if (abstractArrowEntity.MC_FIELDwK != positionVec.MC_FIELDSA
        || abstractArrowEntity.MC_FIELDxK != positionVec.MC_FIELDTA
        || abstractArrowEntity.MC_FIELDyK != positionVec.MC_FIELDUA) {
      this.weakHashMap.remove(abstractArrowEntity);
    }

    if (this.weakHashMap.get(abstractArrowEntity) != null) {
      return true;
    } else if (MinecraftGameBridge.matchesObject32(abstractArrowEntity)) {
      this.weakHashMap.put(abstractArrowEntity, abstractArrowEntity);
      return true;
    } else {
      return false;
    }
  }

  public boolean matchesMcPA(
      MC_CLASSPA entity, boolean flag, MC_CLASSMA vector3d, MC_CLASSMA vector3d2) {
    if (this.matchesMcPA(entity, flag)) {
      this.vec3d.append(vector3d.MC_FIELDSA, vector3d.MC_FIELDTA, vector3d.MC_FIELDUA);
      this.vec3d2.append(vector3d2.MC_FIELDSA, vector3d2.MC_FIELDTA, vector3d2.MC_FIELDUA);
      return true;
    } else {
      return false;
    }
  }

  public boolean matchesMcPA(MC_CLASSPA abstractArrowEntity, boolean flag) {
    if (abstractArrowEntity instanceof MC_CLASSYE
        && this.matchesMcYE((MC_CLASSYE) abstractArrowEntity)) {
      return false;
    } else {
      if (abstractArrowEntity instanceof MC_CLASSYE) {
        double doubleValue = 0.6;
        double doubleValue2 = 0.05;
        this.applyMcPA(abstractArrowEntity, doubleValue2, doubleValue, flag);
      } else if (abstractArrowEntity instanceof MC_CLASSwG) {
        double doubleValue3 = 0.99;
        double doubleValue4 = 0.05;
        this.applyMcPA(abstractArrowEntity, doubleValue4, doubleValue3, flag);
      } else if (abstractArrowEntity instanceof MC_CLASSxG
          || abstractArrowEntity instanceof MC_CLASSyG
          || abstractArrowEntity instanceof MC_CLASSzG) {
        double doubleValue5 = 0.8;
        double doubleValue6 = 0.03;
        this.applyMcPA(abstractArrowEntity, doubleValue6, doubleValue5, flag);
      } else if (abstractArrowEntity instanceof MC_CLASS1G) {
        double doubleValue7 = 0.8;
        double doubleValue8 = 0.07;
        this.applyMcPA(abstractArrowEntity, doubleValue8, doubleValue7, flag);
      } else if (abstractArrowEntity instanceof MC_CLASS2G) {
        double doubleValue9 = 0.8;
        double doubleValue10 = 0.05;
        this.applyMcPA(abstractArrowEntity, doubleValue10, doubleValue9, flag);
      } else {
        if (!(abstractArrowEntity instanceof MC_CLASS3G)
            && !(abstractArrowEntity instanceof MC_CLASS4G)
            && !(abstractArrowEntity instanceof MC_CLASS5G)) {
          return false;
        }

        double doubleValue11 = 1.0;
        double doubleValue12 = 0.0;
        this.applyMcPA(abstractArrowEntity, doubleValue12, doubleValue11, flag);
        this.y = 1.0;
      }

      if (abstractArrowEntity.MC_METHODbR()) {
        this.x = 0.0;
      }

      return true;
    }
  }

  public void applyMcPA(MC_CLASSPA mcPA2, double x2, double z2, boolean flag) {
    MC_CLASSMA motion = mcPA2.MC_METHODmD();
    this.vec3d.append(motion.MC_FIELDSA, motion.MC_FIELDTA, motion.MC_FIELDUA);
    double length = (motion = mcPA2.MC_METHODaI()).MC_METHODKO();
    this.vec3d2
        .append(motion.MC_FIELDSA, motion.MC_FIELDTA, motion.MC_FIELDUA)
        .configure()
        .appendDouble(length);
    if (flag) {
      this.vec3d2.configure(
          motion.MC_FIELDSA,
          this.minecraftBridge.minecraftGameBridge.matchesObject10(mcPA2) ? 0.0 : motion.MC_FIELDTA,
          motion.MC_FIELDUA);
    }

    this.mcPA = mcPA2;
    this.x = x2;
    this.y = 0.99;
    this.z = z2;
    this.height = mcPA2.MC_METHODnD();
    this.width = mcPA2.MC_METHODoD();
  }

  public void applyMcPA(MC_CLASSPA mcPA2, float floatValue) {
    double yaw = mcPA2.MC_METHODWR(floatValue);
    double pitch = mcPA2.MC_METHODXR(floatValue);
    double doubleValue = MathHelper.getDouble14(-yaw * (float) (Math.PI / 180.0) - (float) Math.PI);
    double doubleValue2 =
        MathHelper.getDouble13(-yaw * (float) (Math.PI / 180.0) - (float) Math.PI);
    double doubleValue3 = -MathHelper.getDouble14(-pitch * (float) (Math.PI / 180.0));
    double doubleValue4 = MathHelper.getDouble13(-pitch * (float) (Math.PI / 180.0));
    this.createVec3d(this.vec3d, mcPA2, floatValue);
    this.vec3d3.append(this.vec3d.x, this.vec3d.y, this.vec3d.z);
    this.vec3d.build(doubleValue2 * 0.3, 0.0, doubleValue * 0.3);
    this.vec3d2.append(
        -doubleValue2,
        MC_CLASSkB.MC_METHOD6L(-(doubleValue4 / doubleValue3), -5.0, 5.0),
        -doubleValue);
    double doubleValue5 = this.vec3d2.readDouble();
    this.vec3d2.append2(
        0.6 / doubleValue5 + 0.5, 0.6 / doubleValue5 + 0.5, 0.6 / doubleValue5 + 0.5);
    this.mcPA = mcPA2;
    this.x = 0.03;
    this.y = 0.92;
    this.z = 0.0;
    this.height = MC_CLASSFE.MC_FIELDiK.MC_METHODZR();
    this.width = MC_CLASSFE.MC_FIELDiK.MC_METHODaR();
    this.mcFE = MC_CLASSFE.MC_FIELDiK;
  }

  public MC_CLASSFE getMcFE() {
    return this.mcFE;
  }

  public MC_CLASShA getMchA() {
    mcMA2 = new MC_CLASSMA(this.vec3d.x, this.vec3d.y, this.vec3d.z);
    if (this.active
        && (this.mcFE == MC_CLASSFE.MC_FIELDmK
            || this.mcFE == MC_CLASSFE.MC_FIELDnK
            || this.mcFE == MC_CLASSFE.MC_FIELDoK
            || this.mcFE == MC_CLASSFE.MC_FIELDpK
            || this.mcFE == MC_CLASSFE.MC_FIELDqK)) {
      this.vec3d2.build(0.0, this.x, 0.0);
      this.vec3d2.appendDouble(this.isActive() ? this.z : this.y);
      this.vec3d.configure(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z);
    } else {
      this.vec3d.configure(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z);
      this.vec3d2.appendDouble(this.isActive() ? this.z : this.y);
      this.vec3d2.build(0.0, this.x, 0.0);
    }

    if (this.vec3d.y < -16.0) {
      return MCH_A;
    } else {
      double total = this.vec3d.y;
      if (this.vec3d.y < -16.0) {
        total += 16.0;
      } else if (total > 256.0) {
        total -= 96.0;
      }

      if (!mcAA.MC_FIELDjA.MC_METHOD1M(MCL_B.MC_METHODeN(this.vec3d.x, total, this.vec3d.z))) {
        return MCH_A;
      } else if ((mcMA = new MC_CLASSMA(this.vec3d.x, this.vec3d.y, this.vec3d.z))
          .MC_METHODcR(mcMA2)) {
        return MCH_A;
      } else {
        MC_CLASShA rayTraceResult = (MC_CLASShA) this.getObject();
        this.index++;
        return rayTraceResult.MC_METHOD5C() == MC_CLASSuB.MC_FIELDCC ? null : rayTraceResult;
      }
    }
  }

  private boolean isActive() {
    return false;
  }

  private Object getObject() {
    MC_CLASShA rayTraceResult;
    if ((rayTraceResult =
                mcAA.MC_FIELDjA.MC_METHODKD(
                    new MC_CLASS6B(
                        mcMA2,
                        mcMA,
                        MC_CLASS7B.MC_FIELDfH,
                        this.z == 0.0 ? MC_CLASS8B.MC_FIELD2G : MC_CLASS8B.MC_FIELDgC,
                        this.mcPA)))
            .MC_METHOD5C()
        != MC_CLASSuB.MC_FIELDCC) {
      mcMA = rayTraceResult.MC_METHOD6C();
    }

    MC_CLASSaB axisAlignedBB =
        new MC_CLASSaB(
                mcMA2.MC_FIELDSA - this.height / 2.0F,
                mcMA2.MC_FIELDTA,
                mcMA2.MC_FIELDUA - this.height / 2.0F,
                mcMA2.MC_FIELDSA + this.height / 2.0F,
                mcMA2.MC_FIELDTA + this.width,
                mcMA2.MC_FIELDUA + this.height / 2.0F)
            .MC_METHOD_B(this.vec3d2.x, this.vec3d2.y, this.vec3d2.z)
            .MC_METHODMJ(1.0);
    MC_CLASSiA mciA;
    if ((mciA =
            createMciA(
                mcAA.MC_FIELDjA,
                this.mcPA == mcAA.MC_FIELDFA ? null : this.mcPA,
                mcMA2,
                mcMA,
                axisAlignedBB,
                this.modernTargetFilterPredicat))
        != null) {
      rayTraceResult = mciA;
    }

    return rayTraceResult;
  }

  public static MC_CLASSiA createMciA(
      MC_CLASSmA world,
      MC_CLASSPA entity,
      MC_CLASSMA vector3d,
      MC_CLASSMA vector3d2,
      MC_CLASSaB axisAlignedBB,
      Predicate predicate) {
    double maxValue = Double.MAX_VALUE;
    MC_CLASSPA entity2 = null;
    MC_CLASSMA positionVec = null;
    Iterator iterator = world.MC_METHODfR(entity, axisAlignedBB, predicate).iterator();

    while (iterator.hasNext()) {
      double doubleValue;
      MC_CLASSPA item;
      Optional optional;
      if ((optional =
                  (item = (MC_CLASSPA) iterator.next())
                      .MC_METHODQE()
                      .MC_METHODMJ(0.3F)
                      .MC_METHODhK(vector3d, vector3d2))
              .isPresent()
          && (doubleValue = vector3d.MC_METHODNE((MC_CLASSMA) optional.get())) < maxValue) {
        entity2 = item;
        maxValue = doubleValue;
        positionVec = (MC_CLASSMA) optional.get();
      }
    }

    if (entity2 == null) {
      return null;
    } else {
      if (positionVec == null) {
        positionVec = entity2.MC_METHODmD();
      }

      return entity2 == null ? null : new MC_CLASSiA(entity2, positionVec);
    }
  }
}
