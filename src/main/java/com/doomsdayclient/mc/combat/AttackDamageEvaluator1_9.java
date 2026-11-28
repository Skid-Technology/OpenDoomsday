package com.doomsdayclient.mc.combat;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS8D;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSfE;
import net.minecraft.obf.MC_CLASSgE;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSqC;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsC;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuC;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvD;
import net.minecraft.obf.MC_CLASSxD;
import net.minecraft.obf.MC_CLASSyA;

public class AttackDamageEvaluator1_9 extends AttackDamageEvaluator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private FastArrayList fastArrayList = new FastArrayList();
  private FastArrayList fastArrayList2 = new FastArrayList();
  public ArrayList arrayList = new ArrayList();
  public String string;
  public String string2;

  public AttackDamageEvaluator1_9() {
    this.fastArrayList.matchesObject(MC_CLASSDB.MC_FIELD8F);
    this.fastArrayList.matchesObject(MC_CLASSDB.MC_FIELD9F);
    this.fastArrayList.matchesObject(MC_CLASSDB.MC_FIELD0F);
    this.fastArrayList.matchesObject(MC_CLASSDB.MC_FIELD$F);
    this.fastArrayList2.matchesObject(MC_CLASSDB.MC_FIELDFG);
    this.string = StringTable.STR_GENERIC_ATTACKSPEED.readString().intern();
    this.string2 = StringTable.protectedString55.readString().intern();
  }

  @Override
  public double fromObject(Object item) {
    if ((item = ((MC_CLASSaA) item).MC_METHODvA()) instanceof MC_CLASSKC) {
      return 1.6F;
    } else if (item == MC_CLASSYC.MC_FIELDWI || item == MC_CLASSYC.MC_FIELDXI) {
      return 0.8F;
    } else if (item == MC_CLASSYC.MC_FIELDaH) {
      return 0.9F;
    } else if (item instanceof MC_CLASSLC) {
      return 1.0;
    } else if (item instanceof MC_CLASSfE) {
      return 1.0;
    } else if (item instanceof MC_CLASS8D) {
      return 1.2F;
    } else if (item == MC_CLASSYC.MC_FIELDYI || item == MC_CLASSYC.MC_FIELDZI) {
      return 1.0;
    } else if (item == MC_CLASSYC.MC_FIELDaI) {
      return 2.0;
    } else if (item == MC_CLASSYC.MC_FIELDbI) {
      return 3.0;
    } else {
      return item instanceof MC_CLASSgE ? 4.0 : 4.0;
    }
  }

  @Override
  public double findDouble(Object minecraftValue2) {
    MC_CLASSaA minecraftValue = (MC_CLASSaA) minecraftValue2;
    double total = this.mcAA.MC_FIELDDA.MC_METHODeI(MC_CLASSxD.MC_FIELDgG).MC_METHODfI();
    Multimap itemAttributeModifiers;
    Collection items;
    Iterator iterator;
    if ((itemAttributeModifiers = minecraftValue.MC_METHODvA().MC_METHODdI(MC_CLASSuC.MC_FIELDeG))
            != null
        && (items = itemAttributeModifiers.get(this.string)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSvD item = (MC_CLASSvD) iterator.next();
      total += item.MC_METHODcI();
    }

    return total;
  }

  @Override
  public double getDouble(Object itemStack) {
    MC_CLASSaA itemStack2 = (MC_CLASSaA) itemStack;
    double total = 1.0;
    if (itemStack2 != null) {
      Multimap itemAttributeModifiers;
      Collection items;
      Iterator iterator;
      if ((itemAttributeModifiers = itemStack2.MC_METHODvA().MC_METHODdI(MC_CLASSuC.MC_FIELDeG))
              != null
          && (items = itemAttributeModifiers.get(this.string2)) != null
          && (iterator = items.iterator()).hasNext()) {
        MC_CLASSvD item = (MC_CLASSvD) iterator.next();
        total = 1.0 + item.MC_METHODcI();
      }

      int enchantmentLevel;
      if (itemStack2.MC_METHODaH() != null
          && (enchantmentLevel = MC_CLASStA.MC_METHOD$A(MC_CLASSrA.MC_FIELDfG, itemStack2)) != 0) {
        total += 0.5 * enchantmentLevel + 0.5;
      }
    }

    return total;
  }

  @Override
  public double createDouble(boolean flag, boolean flag2) {
    double doubleValue = 0.0;
    if (flag) {
      for (MC_CLASSJA entity : this.mcAA.MC_FIELDlA.MC_METHODkH()) {
        MC_CLASSDA player = this.mcAA.MC_FIELDDA;
        MC_CLASSyA positionVector = entity.MC_METHODlH();

        double doubleValue2 = this.computeDouble(player, positionVector, false);
        if (entity instanceof MC_CLASSEC && doubleValue < doubleValue2) {
          doubleValue = doubleValue2;
        } else if (entity instanceof MC_CLASSNA) {
          MC_CLASSNA entityPlayer = (MC_CLASSNA) entity;
          if (!super.moduleManager.matchesObject(entityPlayer)
              && this.mcAA.MC_FIELDDA.MC_METHODaE(entity) < 25.0
              && this.mcAA.MC_FIELDDA != entityPlayer) {
            double doubleValue3 = this.createDouble(entity, true);
            if (doubleValue < doubleValue3) {
              doubleValue = doubleValue3;
            }
          }
        }
      }

      if (this.mcAA.MC_FIELDDA != null && this.mcAA.MC_FIELDDA.MC_FIELDGG != 0) {
        Iterator iterator = this.mcAA.MC_FIELDlA.MC_FIELDoE.iterator();

        while (iterator.hasNext()) {
          MC_CLASSOB item;
          MC_CLASSoA pos = (item = (MC_CLASSOB) iterator.next()).MC_METHOD0F();
          if (!(this.mcAA.MC_FIELDDA.MC_METHODmH(pos) > 30.0)) {
            try {
              if (super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject19(item)) {
                MC_CLASSDA player2 = this.mcAA.MC_FIELDDA;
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
        && this.mcAA.MC_FIELDDA.MC_FIELD3B > 3.0F
        && (doubleValue5 = this.mcAA.MC_FIELDDA.MC_FIELD3B * 0.5) > doubleValue) {
      doubleValue = doubleValue5;
    }

    return doubleValue;
  }

  @Override
  public double createDouble(Object minecraftValue2, boolean flag) {
    MC_CLASSNA minecraftValue = (MC_CLASSNA) minecraftValue2;
    double total = 0.0;
    MC_CLASSaA itemStack = (MC_CLASSaA) super.minecraftBridge.minecraftGameBridge.createObject();
    if (flag) {
      if (itemStack != null && itemStack.MC_METHODvA() == MC_CLASSYC.MC_FIELD_F) {
        total = 7.0;
      } else if (itemStack != null && itemStack.MC_METHODvA() == MC_CLASSYC.MC_FIELDAG) {
        total = 4.0;
      } else if (itemStack != null && itemStack.MC_METHODvA() == MC_CLASSYC.MC_FIELDBG) {
        total = 6.0;
      } else if (itemStack != null && itemStack.MC_METHODvA() == MC_CLASSYC.MC_FIELDCG) {
        total = 5.0;
      } else if (itemStack != null && itemStack.MC_METHODvA() == MC_CLASSYC.MC_FIELDDG) {
        total = 4.0;
      }

      total *= 1.5;
    }

    int enchantmentLevel;

    if (itemStack.MC_METHODaH() != null
        && (enchantmentLevel = super.minecraftBridge.itemCooldownQuery.createInt(16, itemStack))
            != 0) {

      total += 0.5 * enchantmentLevel + 0.5;
    }

    MC_CLASSvA activePotionEffect;
    if (minecraftValue.MC_METHODbH(MC_CLASSWB.MC_FIELDFF)
        && (activePotionEffect = minecraftValue.MC_METHODcH(MC_CLASSWB.MC_FIELDFF)) != null) {
      int sum = activePotionEffect.MC_METHODHB() + 1;
      total += 3 * sum;
    }

    total = this.createDouble(this.mcAA.MC_FIELDDA, total);
    this.arrayList.clear();
    this.arrayList.add(this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODwF(0));
    this.arrayList.add(this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODwF(1));
    this.arrayList.add(this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODwF(2));
    this.arrayList.add(this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODwF(3));
    float floatValue = (float) total;
    MC_CLASSqC cactus = MC_CLASSqC.MC_FIELDDE;

    ArrayList arrayList2 = this.arrayList;
    return (total =
                super.moduleManager.enchantmentHelper.createFloat(
                    (Iterable) arrayList2, floatValue, cactus))
            < 0.0
        ? 0.0
        : total;
  }

  public double createDouble(Object entity, Object minecraftValue2, boolean flag) {
    MC_CLASSJA entityLivingBase = (MC_CLASSJA) entity;
    MC_CLASSoA minecraftValue = (MC_CLASSoA) minecraftValue2;
    MC_CLASSyA vec3d =
        new MC_CLASSyA(
            minecraftValue.MC_METHOD6A() + 0.5,
            minecraftValue.MC_METHOD7A() + 0.5,
            minecraftValue.MC_METHOD8A() + 0.5);
    MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
    double difference = entityLivingBase.MC_FIELDnC - vec3d.MC_FIELDGC;
    double difference2 =
        entityLivingBase.MC_FIELDoC + entityLivingBase.MC_METHODiF() - vec3d.MC_FIELDHC;
    double difference3 = entityLivingBase.MC_FIELDpC - vec3d.MC_FIELDIC;
    double doubleValue =
        MC_CLASSRA.MC_METHODdH(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient =
        entityLivingBase.MC_METHODUG(vec3d.MC_FIELDGC, vec3d.MC_FIELDHC, vec3d.MC_FIELDIC) / 10.0;
    if (doubleValue != 0.0) {
      double blockDensity;
      if (flag) {
        blockDensity =
            this.createFloat(vec3d, entityLivingBase.MC_METHODnD(), this.fastArrayList2, null);
      } else {
        blockDensity = minecraft.MC_FIELDlA.MC_METHODeH(vec3d, entityLivingBase.MC_METHODnD());
      }

      double product = (1.0 - quotient) * blockDensity;
      float floatValue;
      double doubleValue2 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 10.0 + 1.0);
      if (entityLivingBase instanceof MC_CLASSZA) {
        doubleValue2 =
            this.createFloat(
                (MC_CLASSZA) entityLivingBase,
                this.getFloat(floatValue),
                new MC_CLASSsC(
                    minecraft.MC_FIELDlA,
                    minecraft.MC_FIELDDA,
                    vec3d.MC_FIELDGC,
                    vec3d.MC_FIELDHC,
                    vec3d.MC_FIELDIC,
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
    MC_CLASSJA entityLivingBase = (MC_CLASSJA) entity;
    MC_CLASSyA vec3d2 = (MC_CLASSyA) vec3d;
    double difference = entityLivingBase.MC_FIELDnC - vec3d2.MC_FIELDGC;
    double difference2 =
        entityLivingBase.MC_FIELDoC + entityLivingBase.MC_METHODiF() - vec3d2.MC_FIELDHC;
    double difference3 = entityLivingBase.MC_FIELDpC - vec3d2.MC_FIELDIC;
    double doubleValue =
        MC_CLASSRA.MC_METHODdH(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient =
        entityLivingBase.MC_METHODUG(vec3d2.MC_FIELDGC, vec3d2.MC_FIELDHC, vec3d2.MC_FIELDIC)
            / 12.0;
    if (doubleValue != 0.0) {
      double blockDensity;
      if (flag) {
        blockDensity =
            this.createFloat(vec3d2, entityLivingBase.MC_METHODnD(), null, this.fastArrayList);
      } else {
        blockDensity = this.mcAA.MC_FIELDlA.MC_METHODeH(vec3d2, entityLivingBase.MC_METHODnD());
      }

      double product = (1.0 - quotient) * blockDensity;
      float floatValue;
      double doubleValue2 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 12.0 + 1.0);
      if (entityLivingBase instanceof MC_CLASSZA) {
        doubleValue2 =
            this.createFloat(
                (MC_CLASSZA) entityLivingBase,
                this.getFloat(floatValue),
                new MC_CLASSsC(
                    this.mcAA.MC_FIELDlA,
                    this.mcAA.MC_FIELDDA,
                    vec3d2.MC_FIELDGC,
                    vec3d2.MC_FIELDHC,
                    vec3d2.MC_FIELDIC,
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
      MC_CLASSyA vec3d,
      MC_CLASSWA axisAlignedBB,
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
            if (this.createMcnA(
                    new MC_CLASSyA(sum + quotient4, sum2, sum3 + quotient5),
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

  private MC_CLASSnA createMcnA(
      MC_CLASSyA vec3d,
      MC_CLASSyA vec3d2,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    return this.createMcnA(vec3d, vec3d2, false, false, false, fastArrayList3, fastArrayList4);
  }

  private MC_CLASSnA createMcnA(
      MC_CLASSyA vec3d,
      MC_CLASSyA vec3d2,
      boolean flag,
      boolean flag2,
      boolean flag3,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    if (Double.isNaN(vec3d.MC_FIELDGC)
        || Double.isNaN(vec3d.MC_FIELDHC)
        || Double.isNaN(vec3d.MC_FIELDIC)) {
      return null;
    } else if (!Double.isNaN(vec3d2.MC_FIELDGC)
        && !Double.isNaN(vec3d2.MC_FIELDHC)
        && !Double.isNaN(vec3d2.MC_FIELDIC)) {
      int intValue = MC_CLASSRA.MC_METHODGC(vec3d2.MC_FIELDGC);
      int intValue2 = MC_CLASSRA.MC_METHODGC(vec3d2.MC_FIELDHC);
      int intValue3 = MC_CLASSRA.MC_METHODGC(vec3d2.MC_FIELDIC);
      int intValue4 = MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDGC);
      int intValue5 = MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDHC);
      int intValue6 = MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDIC);
      MC_CLASSoA blockPos = new MC_CLASSoA(intValue4, intValue5, intValue6);
      MC_CLASSqA blockState;
      MC_CLASS8A air = (blockState = this.mcAA.MC_FIELDlA.MC_METHOD9A(blockPos)).MC_METHODkB();
      if (fastArrayList3 != null && fastArrayList3.supportsObject(air)) {
        air = MC_CLASSDB.MC_FIELD2B;
        blockState = MC_CLASSDB.MC_FIELD2B.MC_METHODuB().MC_METHODfH();
      }

      if (fastArrayList4 != null && !fastArrayList4.supportsObject(air)) {
        air = MC_CLASSDB.MC_FIELD2B;
        blockState = MC_CLASSDB.MC_FIELD2B.MC_METHODuB().MC_METHODfH();
      }

      ItemDamageCalculation itemDamageCalculation = super.minecraftBridge.itemDamageCalculation;
      MC_CLASSnA mcnA;
      if ((!flag2
              || super.minecraftBridge.hitResultRayTraceAccess.createObject(
                      this.mcAA.MC_FIELDlA, blockPos, blockState)
                  != null)
          && air.MC_METHODgH(blockState, flag)
          && (mcnA =
                  (MC_CLASSnA)
                      itemDamageCalculation.createObject(
                          blockState, this.mcAA.MC_FIELDlA, blockPos, vec3d, vec3d2))
              != null) {
        return mcnA;
      } else {
        MC_CLASSnA mcnA2 = null;
        short count = 200;

        while (count-- >= 0) {

          if (Double.isNaN(vec3d.MC_FIELDGC)
              || Double.isNaN(vec3d.MC_FIELDHC)
              || Double.isNaN(vec3d.MC_FIELDIC)) {
            return null;
          }

          if (intValue4 == intValue && intValue5 == intValue2 && intValue6 == intValue3) {
            if (flag3) {
              return mcnA2;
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
          double difference = vec3d2.MC_FIELDGC - vec3d.MC_FIELDGC;
          double difference2 = vec3d2.MC_FIELDHC - vec3d.MC_FIELDHC;
          double difference3 = vec3d2.MC_FIELDIC - vec3d.MC_FIELDIC;
          if (byteValue != 0) {
            doubleValue4 = (doubleValue - vec3d.MC_FIELDGC) / difference;
          }

          if (byteValue2 != 0) {
            doubleValue5 = (doubleValue2 - vec3d.MC_FIELDHC) / difference2;
          }

          if (byteValue3 != 0) {
            doubleValue6 = (doubleValue3 - vec3d.MC_FIELDIC) / difference3;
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

          MC_CLASS_A enumFacing;
          if (doubleValue4 < doubleValue5 && doubleValue4 < doubleValue6) {
            enumFacing = intValue > intValue4 ? MC_CLASS_A.MC_FIELDbC : MC_CLASS_A.MC_FIELDcC;
            vec3d =
                new MC_CLASSyA(
                    doubleValue,
                    vec3d.MC_FIELDHC + difference2 * doubleValue4,
                    vec3d.MC_FIELDIC + difference3 * doubleValue4);
          } else if (doubleValue5 < doubleValue6) {
            enumFacing = intValue2 > intValue5 ? MC_CLASS_A.MC_FIELDdC : MC_CLASS_A.MC_FIELDYC;
            vec3d =
                new MC_CLASSyA(
                    vec3d.MC_FIELDGC + difference * doubleValue5,
                    doubleValue2,
                    vec3d.MC_FIELDIC + difference3 * doubleValue5);
          } else {
            enumFacing = intValue3 > intValue6 ? MC_CLASS_A.MC_FIELDZC : MC_CLASS_A.MC_FIELDaC;
            vec3d =
                new MC_CLASSyA(
                    vec3d.MC_FIELDGC + difference * doubleValue6,
                    vec3d.MC_FIELDHC + difference2 * doubleValue6,
                    doubleValue3);
          }

          intValue4 =
              MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDGC)
                  - (enumFacing == MC_CLASS_A.MC_FIELDcC ? 1 : 0);
          intValue5 =
              MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDHC)
                  - (enumFacing == MC_CLASS_A.MC_FIELDYC ? 1 : 0);
          intValue6 =
              MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDIC)
                  - (enumFacing == MC_CLASS_A.MC_FIELDaC ? 1 : 0);
          blockPos = new MC_CLASSoA(intValue4, intValue5, intValue6);
          MC_CLASSqA blockState2;
          MC_CLASS8A air2 =
              (blockState2 = this.mcAA.MC_FIELDlA.MC_METHOD9A(blockPos)).MC_METHODkB();
          if (fastArrayList3 != null && fastArrayList3.supportsObject(air2)) {
            air2 = MC_CLASSDB.MC_FIELD2B;
            blockState2 = MC_CLASSDB.MC_FIELD2B.MC_METHODuB().MC_METHODfH();
          }

          if (fastArrayList4 != null && !fastArrayList4.supportsObject(air2)) {
            air2 = MC_CLASSDB.MC_FIELD2B;
            blockState2 = MC_CLASSDB.MC_FIELD2B.MC_METHODuB().MC_METHODfH();
          }

          if (!flag2
              || blockState2.MC_METHODhH() == MC_CLASS5B.MC_FIELDEG
              || super.minecraftBridge.hitResultRayTraceAccess.createObject(
                      this.mcAA.MC_FIELDlA, blockPos, blockState)
                  != null) {
            if (air2.MC_METHODgH(blockState2, flag)) {
              MC_CLASSnA mcnA3;
              if ((mcnA3 =
                      (MC_CLASSnA)
                          itemDamageCalculation.createObject(
                              blockState, this.mcAA.MC_FIELDlA, blockPos, vec3d, vec3d2))
                  != null) {
                return mcnA3;
              }
            } else {
              mcnA2 = new MC_CLASSnA(MC_CLASSiB.MC_FIELDAC, vec3d, enumFacing, blockPos);
            }
          }
        }

        if (flag3) {
          return mcnA2;
        }

        return null;
      }
    } else {
      return null;
    }
  }

  private float createFloat(MC_CLASSZA entityPlayer, float floatValue, MC_CLASSsC explosion) {
    if (entityPlayer instanceof MC_CLASSNA) {
      MC_CLASSNA entityPlayer2 = (MC_CLASSNA) entityPlayer;
      MC_CLASSqC damageSource = MC_CLASSqC.MC_METHODtF(explosion);
      floatValue =
          super.minecraftBridge.weaponSwingSpeedHelper.createFloat(
              floatValue,
              entityPlayer2.MC_METHODWH(),
              super.moduleManager.enchantmentHelper.getFloat(entityPlayer2));
      int intValue = 0;

      try {
        this.arrayList.clear();
        this.arrayList.add(this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODwF(0));
        this.arrayList.add(this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODwF(1));
        this.arrayList.add(this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODwF(2));
        this.arrayList.add(this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODwF(3));
        intValue = super.minecraftBridge.itemCooldownQuery.createInt(this.arrayList, damageSource);
      } catch (Exception exception) {
        exception.printStackTrace();
      }

      float floatValue2 = MC_CLASSRA.MC_METHODrF(intValue, 0.0F, 20.0F);
      floatValue *= 1.0F - floatValue2 / 25.0F;
      if (entityPlayer.MC_METHODdG(MC_CLASSWB.MC_FIELDIF)) {
        floatValue -= floatValue / 4.0F;
      }

      return MathHelper.computeFloat(floatValue, 0.0F);
    } else {
      return super.minecraftBridge.weaponSwingSpeedHelper.createFloat(
          floatValue,
          entityPlayer.MC_METHODXH(),
          super.moduleManager.enchantmentHelper.getFloat(entityPlayer));
    }
  }

  private float getFloat(float floatValue) {
    int id = MC_CLASSAA.MC_METHODAA().MC_FIELDlA.MC_METHODYH().MC_METHODZH();
    return floatValue * (id == 0 ? 0.0F : (id == 2 ? 1.0F : (id == 1 ? 0.5F : 1.5F)));
  }

  private double createDouble(MC_CLASSNA entityPlayer, double doubleValue) {
    if (entityPlayer.MC_METHODbH(MC_CLASSWB.MC_FIELDIF)) {
      int sum = entityPlayer.MC_METHODcH(MC_CLASSWB.MC_FIELDIF).MC_METHODHB() + 1;
      doubleValue *= 1.0 - sum * 0.2;
    }

    return doubleValue < 0.0 ? 0.0 : doubleValue;
  }
}
