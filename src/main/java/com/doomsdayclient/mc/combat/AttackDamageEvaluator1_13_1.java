package com.doomsdayclient.mc.combat;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAF;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSBF;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSME;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSWE;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASS_E;
import net.minecraft.obf.MC_CLASSbD;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSrD;
import net.minecraft.obf.MC_CLASStD;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvD;
import net.minecraft.obf.MC_CLASSwD;
import net.minecraft.obf.MC_CLASSyB;

public class AttackDamageEvaluator1_13_1 extends AttackDamageEvaluator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private FastArrayList fastArrayList = new FastArrayList();
  private FastArrayList fastArrayList2 = new FastArrayList();
  public ArrayList arrayList = new ArrayList();
  public String string;
  public String string2;

  public AttackDamageEvaluator1_13_1() {
    this.fastArrayList.matchesObject(MC_CLASSFB.MC_FIELDUG);
    this.fastArrayList.matchesObject(MC_CLASSFB.MC_FIELDVG);
    this.fastArrayList.matchesObject(MC_CLASSFB.MC_FIELDWG);
    this.fastArrayList.matchesObject(MC_CLASSFB.MC_FIELDXG);
    this.fastArrayList2.matchesObject(MC_CLASSvD.class);
    this.string = StringTable.STR_GENERIC_ATTACKSPEED.readString().intern();
    this.string2 = StringTable.protectedString55.readString().intern();
  }

  @Override
  public double findDouble(Object minecraftValue2) {
    MC_CLASSmA minecraftValue = (MC_CLASSmA) minecraftValue2;
    double total = this.mcAA.MC_FIELDAA.MC_METHOD$I(MC_CLASSrD.MC_FIELD_G).MC_METHOD_I();
    Multimap attributeModifiers;
    Collection items;
    Iterator iterator;
    if ((attributeModifiers = minecraftValue.MC_METHODXB().MC_METHODAJ(C.MC_FIELD$G)) != null
        && (items = attributeModifiers.get(this.string)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSME item = (MC_CLASSME) iterator.next();
      total += item.MC_METHOD0I();
    }

    return total;
  }

  @Override
  public double fromObject(Object item) {
    if ((item = ((MC_CLASSmA) item).MC_METHODXB()) instanceof MC_CLASSVC) {
      return 1.6F;
    } else if (item == MC_CLASSyB.MC_FIELDuI || item == MC_CLASSyB.MC_FIELDvI) {
      return 0.8F;
    } else if (item == MC_CLASSyB.MC_FIELD6H) {
      return 0.9F;
    } else if (item instanceof MC_CLASSWC) {
      return 1.0;
    } else if (item instanceof MC_CLASS_E) {
      return 1.1F;
    } else if (item instanceof MC_CLASSAF) {
      return 1.0;
    } else if (item instanceof MC_CLASSWE) {
      return 1.2F;
    } else if (item == MC_CLASSyB.MC_FIELDwI || item == MC_CLASSyB.MC_FIELDxI) {
      return 1.0;
    } else if (item == MC_CLASSyB.MC_FIELDyI) {
      return 2.0;
    } else if (item == MC_CLASSyB.MC_FIELDzI) {
      return 3.0;
    } else {
      return item instanceof MC_CLASSBF ? 4.0 : 4.0;
    }
  }

  @Override
  public double getDouble(Object itemStack) {
    MC_CLASSmA itemStack2 = (MC_CLASSmA) itemStack;
    double total = 1.0;
    Multimap attributeModifiers;
    Collection items;
    Iterator iterator;
    if ((attributeModifiers = itemStack2.MC_METHODXB().MC_METHODAJ(C.MC_FIELD$G)) != null
        && (items = attributeModifiers.get(this.string2)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSME item = (MC_CLASSME) iterator.next();
      total = 1.0 + item.MC_METHOD0I();
    }

    int enchantmentLevel;
    if (itemStack2.MC_METHOD2H() != null
        && (enchantmentLevel = MC_CLASSpA.MC_METHOD6A(MC_CLASSnA.MC_FIELDfG, itemStack2)) > 0) {
      total += 0.5 * enchantmentLevel + 0.5;
    }

    return total;
  }

  @Override
  public double createDouble(boolean flag, boolean flag2) {
    double doubleValue = 0.0;
    if (flag) {
      Iterator iterator = this.mcAA.MC_FIELDjA.MC_FIELDnC.iterator();

      while (iterator.hasNext()) {
        MC_CLASSHA item;
        if ((item = (MC_CLASSHA) iterator.next()) instanceof MC_CLASSPC
            && this.mcAA.MC_FIELDAA.MC_METHOD9D(item) < 16.0F) {
          MC_CLASSBA player = this.mcAA.MC_FIELDAA;
          MC_CLASS4A positionVector = item.MC_METHODzH();

          double doubleValue2 = this.computeDouble(player, positionVector, false);
          if (doubleValue < doubleValue2) {
            doubleValue = doubleValue2;
          }
        } else if (item instanceof MC_CLASSKA) {
          MC_CLASSKA entityPlayer = (MC_CLASSKA) item;
          if (!super.moduleManager.matchesObject(entityPlayer)
              && this.mcAA.MC_FIELDAA.MC_METHODoE(item) < 25.0
              && this.mcAA.MC_FIELDAA != entityPlayer) {
            double doubleValue3 = this.createDouble(item, true);
            if (doubleValue < doubleValue3) {
              doubleValue = doubleValue3;
            }
          }
        }
      }

      if (this.mcAA.MC_FIELDAA != null
          && this.mcAA.MC_FIELDAA.MC_FIELDYG != MC_CLASSwD.MC_FIELDZG) {
        iterator = this.mcAA.MC_FIELDjA.MC_FIELD_E.iterator();

        while (iterator.hasNext()) {
          MC_CLASSSB item2;
          MC_CLASSgA pos = (item2 = (MC_CLASSSB) iterator.next()).MC_METHODXG();
          if (!(this.mcAA.MC_FIELDAA.MC_METHOD1H(pos) > 30.0)) {
            try {
              if (item2 instanceof MC_CLASStD) {
                MC_CLASSBA player2 = this.mcAA.MC_FIELDAA;
                double doubleValue4 = this.createDouble(player2, pos, true);
                if (doubleValue < doubleValue4) {
                  doubleValue = doubleValue4;
                }
              }
            } catch (Exception exception) {
              ClientLog.applyThrowable(exception);
            }
          }
        }
      }
    }

    double doubleValue5;
    if (flag2
        && this.mcAA.MC_FIELDAA.MC_FIELDyB > 3.0F
        && (doubleValue5 = this.mcAA.MC_FIELDAA.MC_FIELDyB * 0.5) > doubleValue) {
      doubleValue = doubleValue5;
    }

    return doubleValue;
  }

  @Override
  public double createDouble(Object minecraftValue2, boolean flag) {
    MC_CLASSKA minecraftValue = (MC_CLASSKA) minecraftValue2;
    double total = 0.0;
    MC_CLASSmA heldItemMainhand = minecraftValue.MC_METHODHF();
    if (flag) {
      if (heldItemMainhand != null && heldItemMainhand.MC_METHODXB() == MC_CLASSyB.MC_FIELDaG) {
        total = 7.0;
      } else if (heldItemMainhand != null
          && heldItemMainhand.MC_METHODXB() == MC_CLASSyB.MC_FIELDbG) {
        total = 4.0;
      } else if (heldItemMainhand != null
          && heldItemMainhand.MC_METHODXB() == MC_CLASSyB.MC_FIELDcG) {
        total = 6.0;
      } else if (heldItemMainhand != null
          && heldItemMainhand.MC_METHODXB() == MC_CLASSyB.MC_FIELDdG) {
        total = 5.0;
      } else if (heldItemMainhand != null
          && heldItemMainhand.MC_METHODXB() == MC_CLASSyB.MC_FIELDeG) {
        total = 4.0;
      }

      total *= 1.5;
    }

    int enchantmentLevel;

    if (heldItemMainhand.MC_METHOD2H() != null
        && (enchantmentLevel = MC_CLASSpA.MC_METHOD6A(MC_CLASSnA.MC_FIELDfG, heldItemMainhand))
            > 0) {

      total += 0.5 * enchantmentLevel + 0.5;
    }

    MC_CLASSvA activePotionEffect;
    if (minecraftValue.MC_METHOD3H(MC_CLASSYB.MC_FIELDiF)
        && (activePotionEffect = minecraftValue.MC_METHOD4H(MC_CLASSYB.MC_FIELDiF)) != null) {
      int sum = activePotionEffect.MC_METHODDB() + 1;
      total += 3 * sum;
    }

    total = this.createDouble(this.mcAA.MC_FIELDAA, total);
    this.arrayList.clear();
    this.arrayList.add(this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODDG(0));
    this.arrayList.add(this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODDG(1));
    this.arrayList.add(this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODDG(2));
    this.arrayList.add(this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODDG(3));
    float floatValue = (float) total;
    MC_CLASS6C cactus = MC_CLASS6C.MC_FIELDJE;

    ArrayList arrayList2 = this.arrayList;
    return (total =
                super.moduleManager.enchantmentHelper.createFloat(
                    (Iterable) arrayList2, floatValue, cactus))
            < 0.0
        ? 0.0
        : total;
  }

  public double createDouble(Object entity, Object minecraftValue2, boolean flag) {
    MC_CLASSHA entityLivingBase = (MC_CLASSHA) entity;
    MC_CLASSgA minecraftValue = (MC_CLASSgA) minecraftValue2;
    MC_CLASS4A vec3d =
        new MC_CLASS4A(
            minecraftValue.MC_METHOD1A() + 0.5,
            minecraftValue.MC_METHOD2A() + 0.5,
            minecraftValue.MC_METHOD3A() + 0.5);
    double difference = entityLivingBase.MC_FIELDoC - vec3d.MC_FIELDDC;
    double difference2 =
        entityLivingBase.MC_FIELDpC + entityLivingBase.MC_METHOD0F() - vec3d.MC_FIELDEC;
    double difference3 = entityLivingBase.MC_FIELDqC - vec3d.MC_FIELDFC;
    double doubleValue =
        MC_CLASSgB.MC_METHOD5H(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient =
        entityLivingBase.MC_METHODtG(vec3d.MC_FIELDDC, vec3d.MC_FIELDEC, vec3d.MC_FIELDFC) / 10.0;
    if (doubleValue != 0.0) {
      double blockDensity;
      if (flag) {
        blockDensity =
            this.createFloat(vec3d, entityLivingBase.MC_METHOD2D(), this.fastArrayList2, null);
      } else {
        blockDensity = this.mcAA.MC_FIELDjA.MC_METHOD6H(vec3d, entityLivingBase.MC_METHOD2D());
      }

      double product = (1.0 - quotient) * blockDensity;
      float floatValue;
      double doubleValue2 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 10.0 + 1.0);
      if (entityLivingBase instanceof MC_CLASSuA) {
        doubleValue2 =
            this.createFloat(
                (MC_CLASSuA) entityLivingBase,
                this.getFloat(floatValue),
                new MC_CLASS7C(
                    this.mcAA.MC_FIELDjA,
                    this.mcAA.MC_FIELDAA,
                    vec3d.MC_FIELDDC,
                    vec3d.MC_FIELDEC,
                    vec3d.MC_FIELDFC,
                    6.0F,
                    false,
                    true));
      }

      return doubleValue2;
    } else {
      return 0.0;
    }
  }

  public double computeDouble(Object entity, Object vec3d, boolean flag) {
    MC_CLASSHA entityLivingBase = (MC_CLASSHA) entity;
    MC_CLASS4A vec3d2 = (MC_CLASS4A) vec3d;
    double difference = entityLivingBase.MC_FIELDoC - vec3d2.MC_FIELDDC;
    double difference2 =
        entityLivingBase.MC_FIELDpC + entityLivingBase.MC_METHOD0F() - vec3d2.MC_FIELDEC;
    double difference3 = entityLivingBase.MC_FIELDqC - vec3d2.MC_FIELDFC;
    double doubleValue =
        MC_CLASSgB.MC_METHOD5H(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient =
        entityLivingBase.MC_METHODtG(vec3d2.MC_FIELDDC, vec3d2.MC_FIELDEC, vec3d2.MC_FIELDFC)
            / 12.0;
    if (doubleValue != 0.0) {
      double blockDensity;
      if (flag) {
        blockDensity =
            this.createFloat(vec3d2, entityLivingBase.MC_METHOD2D(), null, this.fastArrayList);
      } else {
        blockDensity = this.mcAA.MC_FIELDjA.MC_METHOD6H(vec3d2, entityLivingBase.MC_METHOD2D());
      }

      double product = (1.0 - quotient) * blockDensity;
      float floatValue;
      double doubleValue2 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 12.0 + 1.0);
      if (entityLivingBase instanceof MC_CLASSuA) {
        doubleValue2 =
            this.createFloat(
                (MC_CLASSuA) entityLivingBase,
                this.getFloat(floatValue),
                new MC_CLASS7C(
                    this.mcAA.MC_FIELDjA,
                    this.mcAA.MC_FIELDAA,
                    vec3d2.MC_FIELDDC,
                    vec3d2.MC_FIELDEC,
                    vec3d2.MC_FIELDFC,
                    6.0F,
                    false,
                    true));
      }

      return doubleValue2;
    } else {
      return 0.0;
    }
  }

  private float createFloat(
      MC_CLASS4A vec3d,
      MC_CLASSXB axisAlignedBB,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    double quotient = 1.0 / ((axisAlignedBB.MC_FIELDgB - axisAlignedBB.MC_FIELDhB) * 2.0 + 1.0);
    double quotient2 = 1.0 / ((axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB) * 2.0 + 1.0);
    double quotient3 = 1.0 / ((axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB) * 2.0 + 1.0);
    double quotient4 = (1.0 - MathHelper.getDouble4(1.0 / quotient) * quotient) / 2.0;
    double quotient5 = (1.0 - MathHelper.getDouble4(1.0 / quotient3) * quotient3) / 2.0;
    if (quotient >= 0.0 && quotient2 >= 0.0 && quotient3 >= 0.0) {
      int count = 0;
      int count2 = 0;

      for (float index = 0.0F; index <= 1.0F; index = (float) (index + quotient)) {
        for (float index2 = 0.0F; index2 <= 1.0F; index2 = (float) (index2 + quotient2)) {
          for (float index3 = 0.0F; index3 <= 1.0F; index3 = (float) (index3 + quotient3)) {
            double sum =
                axisAlignedBB.MC_FIELDhB
                    + (axisAlignedBB.MC_FIELDgB - axisAlignedBB.MC_FIELDhB) * index;
            double sum2 =
                axisAlignedBB.MC_FIELDlB
                    + (axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB) * index2;
            double sum3 =
                axisAlignedBB.MC_FIELDjB
                    + (axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB) * index3;
            if (this.createMcfA(
                    new MC_CLASS4A(sum + quotient4, sum2, sum3 + quotient5),
                    vec3d,
                    fastArrayList3,
                    fastArrayList4)
                == null) {
              count++;
            }

            count2++;
          }
        }
      }

      return (float) count / count2;
    } else {
      return 0.0F;
    }
  }

  private MC_CLASSfA createMcfA(
      MC_CLASS4A vec3d,
      MC_CLASS4A vec3d2,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    return this.createMcfA(
        vec3d, vec3d2, MC_CLASS1B.MC_FIELDfC, false, false, fastArrayList3, fastArrayList4);
  }

  public MC_CLASSfA createMcfA(
      MC_CLASS4A vec3d,
      MC_CLASS4A vec3d2,
      MC_CLASS1B rayTraceFluidMode,
      boolean flag,
      boolean flag2,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    double total = vec3d.MC_FIELDDC;
    double total2 = vec3d.MC_FIELDEC;
    double total3 = vec3d.MC_FIELDFC;
    if (Double.isNaN(total) || Double.isNaN(total2) || Double.isNaN(total3)) {
      return null;
    } else if (!Double.isNaN(vec3d2.MC_FIELDDC)
        && !Double.isNaN(vec3d2.MC_FIELDEC)
        && !Double.isNaN(vec3d2.MC_FIELDFC)) {
      int intValue = MC_CLASSgB.MC_METHODMC(vec3d2.MC_FIELDDC);
      int intValue2 = MC_CLASSgB.MC_METHODMC(vec3d2.MC_FIELDEC);
      int intValue3 = MC_CLASSgB.MC_METHODMC(vec3d2.MC_FIELDFC);
      int intValue4 = MC_CLASSgB.MC_METHODMC(total);
      int intValue5 = MC_CLASSgB.MC_METHODMC(total2);
      int intValue6 = MC_CLASSgB.MC_METHODMC(total3);
      MC_CLASSgA blockPos = new MC_CLASSgA(intValue4, intValue5, intValue6);
      MC_CLASSkA defaultState = this.mcAA.MC_FIELDjA.MC_METHOD4A(blockPos);
      if (fastArrayList3 != null
          && fastArrayList3.supportsObject(defaultState.MC_METHODuB().getClass())) {
        defaultState = MC_CLASSFB.MC_FIELDUB.MC_METHODBD();
      }

      if (fastArrayList4 != null && !fastArrayList4.supportsObject(defaultState.MC_METHODuB())) {
        defaultState = MC_CLASSFB.MC_FIELDUB.MC_METHODBD();
      }

      MC_CLASSPB fluidState = this.mcAA.MC_FIELDjA.MC_METHODTC(blockPos);
      if (!flag || !defaultState.MC_METHODNC(this.mcAA.MC_FIELDjA, blockPos).MC_METHODhC()) {
        boolean collidable = defaultState.MC_METHODuB().MC_METHOD7H(defaultState);
        boolean flag3 = rayTraceFluidMode.MC_FIELDgG.test(fluidState);
        if (collidable || flag3) {
          MC_CLASSfA mcfA = null;
          if (collidable) {
            mcfA =
                MC_CLASSWA.MC_METHOD8H(defaultState, this.mcAA.MC_FIELDjA, blockPos, vec3d, vec3d2);
          }

          if (mcfA == null && flag3) {
            mcfA =
                MC_CLASSEB.MC_METHODfB(0.0, 0.0, 0.0, 1.0, fluidState.MC_METHOD9H(), 1.0)
                    .MC_METHOD0H(vec3d, vec3d2, blockPos);
          }

          if (mcfA != null) {
            return mcfA;
          }
        }
      }

      MC_CLASSfA mcfA2 = null;
      short count = 200;

      while (count-- >= 0) {

        if (Double.isNaN(total) || Double.isNaN(total2) || Double.isNaN(total3)) {
          return null;
        }

        if (intValue4 == intValue && intValue5 == intValue2 && intValue6 == intValue3) {
          if (flag2) {
            return mcfA2;
          }

          return null;
        }

        byte byteValue = 1;
        byte byteValue2 = 1;
        byte byteValue3 = 1;
        double doubleValue = 999.0;
        double doubleValue2 = 999.0;
        double doubleValue3 = 999.0;
        if (intValue > intValue4) {
          doubleValue = intValue4 + 1.0;
        } else if (intValue < intValue4) {
          doubleValue = intValue4 + 0.0;
        } else {
          byteValue = 0;
        }

        if (intValue2 > intValue5) {
          doubleValue2 = intValue5 + 1.0;
        } else if (intValue2 < intValue5) {
          doubleValue2 = intValue5 + 0.0;
        } else {
          byteValue2 = 0;
        }

        if (intValue3 > intValue6) {
          doubleValue3 = intValue6 + 1.0;
        } else if (intValue3 < intValue6) {
          doubleValue3 = intValue6 + 0.0;
        } else {
          byteValue3 = 0;
        }

        double doubleValue4 = 999.0;
        double doubleValue5 = 999.0;
        double doubleValue6 = 999.0;
        double difference = vec3d2.MC_FIELDDC - total;
        double difference2 = vec3d2.MC_FIELDEC - total2;
        double difference3 = vec3d2.MC_FIELDFC - total3;
        if (byteValue != 0) {
          doubleValue4 = (doubleValue - total) / difference;
        }

        if (byteValue2 != 0) {
          doubleValue5 = (doubleValue2 - total2) / difference2;
        }

        if (byteValue3 != 0) {
          doubleValue6 = (doubleValue3 - total3) / difference3;
        }

        if (doubleValue4 == -0.0) {
          doubleValue4 = -1.0E-4;
        }

        if (doubleValue5 == -0.0) {
          doubleValue5 = -1.0E-4;
        }

        if (doubleValue6 == -0.0) {
          doubleValue6 = -1.0E-4;
        }

        MC_CLASSBB enumFacing;
        if (doubleValue4 < doubleValue5 && doubleValue4 < doubleValue6) {
          enumFacing = intValue > intValue4 ? MC_CLASSBB.MC_FIELDcC : MC_CLASSBB.MC_FIELDdC;
          total = doubleValue;
          total2 += difference2 * doubleValue4;
          total3 += difference3 * doubleValue4;
        } else if (doubleValue5 < doubleValue6) {
          enumFacing = intValue2 > intValue5 ? MC_CLASSBB.MC_FIELDeC : MC_CLASSBB.MC_FIELDZC;
          total += difference * doubleValue5;
          total2 = doubleValue2;
          total3 += difference3 * doubleValue5;
        } else {
          enumFacing = intValue3 > intValue6 ? MC_CLASSBB.MC_FIELDaC : MC_CLASSBB.MC_FIELDbC;
          total += difference * doubleValue6;
          total2 += difference2 * doubleValue6;
          total3 = doubleValue3;
        }

        intValue4 = MC_CLASSgB.MC_METHODMC(total) - (enumFacing == MC_CLASSBB.MC_FIELDdC ? 1 : 0);
        intValue5 = MC_CLASSgB.MC_METHODMC(total2) - (enumFacing == MC_CLASSBB.MC_FIELDZC ? 1 : 0);
        intValue6 = MC_CLASSgB.MC_METHODMC(total3) - (enumFacing == MC_CLASSBB.MC_FIELDbC ? 1 : 0);
        blockPos = new MC_CLASSgA(intValue4, intValue5, intValue6);
        MC_CLASSkA defaultState2 = this.mcAA.MC_FIELDjA.MC_METHOD4A(blockPos);
        if (fastArrayList3 != null
            && fastArrayList3.supportsObject(defaultState2.MC_METHODuB().getClass())) {
          defaultState2 = MC_CLASSFB.MC_FIELDUB.MC_METHODBD();
        }

        if (fastArrayList4 != null && !fastArrayList4.supportsObject(defaultState2.MC_METHODuB())) {
          defaultState2 = MC_CLASSFB.MC_FIELDUB.MC_METHODBD();
        }

        MC_CLASSPB fluidState2 = this.mcAA.MC_FIELDjA.MC_METHODTC(blockPos);
        if (!flag
            || defaultState2.MC_METHOD$H() == MC_CLASSbD.MC_FIELDhG
            || !defaultState2.MC_METHODNC(this.mcAA.MC_FIELDjA, blockPos).MC_METHODhC()) {
          boolean collidable2 = defaultState2.MC_METHODuB().MC_METHOD7H(defaultState2);
          boolean flag4 = rayTraceFluidMode.MC_FIELDgG.test(fluidState2);
          if (!collidable2 && !flag4) {
            mcfA2 =
                new MC_CLASSfA(
                    MC_CLASSoB.MC_FIELD9B,
                    new MC_CLASS4A(total, total2, total3),
                    enumFacing,
                    blockPos);
          } else {
            MC_CLASSfA mcfA3 = null;
            if (collidable2) {
              mcfA3 =
                  MC_CLASSWA.MC_METHOD8H(
                      defaultState2, this.mcAA.MC_FIELDjA, blockPos, vec3d, vec3d2);
            }

            if (mcfA3 == null && flag4) {
              mcfA3 =
                  MC_CLASSEB.MC_METHODfB(0.0, 0.0, 0.0, 1.0, fluidState2.MC_METHOD9H(), 1.0)
                      .MC_METHOD0H(vec3d, vec3d2, blockPos);
            }

            if (mcfA3 != null) {
              return mcfA3;
            }
          }
        }
      }

      if (flag2) {
        return mcfA2;
      }

      return null;

    } else {
      return null;
    }
  }

  private float createFloat(
      MC_CLASSuA entityPlayer, float damageAfterAbsorb, MC_CLASS7C explosion) {
    if (entityPlayer instanceof MC_CLASSKA) {
      MC_CLASSKA entityPlayer2 = (MC_CLASSKA) entityPlayer;
      MC_CLASS6C damageSource = MC_CLASS6C.MC_METHODAG(explosion);
      damageAfterAbsorb =
          MC_CLASS_C.MC_METHODOG(
              damageAfterAbsorb,
              entityPlayer2.MC_METHOD_H(),
              super.moduleManager.enchantmentHelper.getFloat(entityPlayer2));
      int intValue = 0;

      try {
        this.arrayList.clear();
        this.arrayList.add(this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODDG(0));
        this.arrayList.add(this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODDG(1));
        this.arrayList.add(this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODDG(2));
        this.arrayList.add(this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODDG(3));
        intValue = super.minecraftBridge.itemCooldownQuery.createInt(this.arrayList, damageSource);
      } catch (Exception exception) {
        exception.printStackTrace();
      }

      float floatValue = MC_CLASSgB.MC_METHODAI(intValue, 0.0F, 20.0F);
      damageAfterAbsorb *= 1.0F - floatValue / 25.0F;
      if (entityPlayer.MC_METHOD5G(MC_CLASSYB.MC_FIELDlF)) {
        damageAfterAbsorb -= damageAfterAbsorb / 4.0F;
      }

      return MathHelper.computeFloat(damageAfterAbsorb, 0.0F);
    } else {
      return super.minecraftBridge.weaponSwingSpeedHelper.createFloat(
          damageAfterAbsorb,
          entityPlayer.MC_METHODBI(),
          super.moduleManager.enchantmentHelper.getFloat(entityPlayer));
    }
  }

  private float getFloat(float floatValue) {
    int id = this.mcAA.MC_FIELDjA.MC_METHODCI().MC_METHODDI();
    return floatValue * (id == 0 ? 0.0F : (id == 2 ? 1.0F : (id == 1 ? 0.5F : 1.5F)));
  }

  private double createDouble(MC_CLASSKA entityPlayer, double doubleValue) {
    if (entityPlayer.MC_METHOD3H(MC_CLASSYB.MC_FIELDlF)) {
      int sum = entityPlayer.MC_METHOD4H(MC_CLASSYB.MC_FIELDlF).MC_METHODDB() + 1;
      doubleValue *= 1.0 - sum * 0.2;
    }

    return doubleValue < 0.0 ? 0.0 : doubleValue;
  }
}
