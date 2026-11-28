package com.doomsdayclient.mc.combat;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSrA;

public class AttackDamageEvaluator1_8_9 extends AttackDamageEvaluator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private FastArrayList fastArrayList = new FastArrayList();
  private FastArrayList fastArrayList2 = new FastArrayList();
  public ArrayList arrayList = new ArrayList();
  public String string;

  public AttackDamageEvaluator1_8_9() {
    this.fastArrayList.matchesObject(MC_CLASShA.MC_FIELDzB);
    this.fastArrayList.matchesObject(MC_CLASShA.MC_FIELD1B);
    this.fastArrayList.matchesObject(MC_CLASShA.MC_FIELD2B);
    this.fastArrayList.matchesObject(MC_CLASShA.MC_FIELD3B);
    this.fastArrayList2.matchesObject(MC_CLASShA.MC_FIELDLC);
    this.string = StringTable.protectedString55.readString().intern();
  }

  @Override
  public double findDouble(Object value) {
    return 4.0;
  }

  @Override
  public double getDouble(Object itemStack) {
    MC_CLASSNA itemStack2 = (MC_CLASSNA) itemStack;
    double total = 1.0;
    if (itemStack2 != null) {
      Multimap itemAttributeModifiers;
      Collection items;
      Iterator iterator;
      if ((itemAttributeModifiers = itemStack2.MC_METHODVA().MC_METHOD$C()) != null
          && (items = itemAttributeModifiers.get(this.string)) != null
          && (iterator = items.iterator()).hasNext()) {
        MC_CLASShB item = (MC_CLASShB) iterator.next();
        total = 1.0 + item.MC_METHOD9C();
      }

      int intValue;
      if (itemStack2.MC_METHODVC() != null
          && (intValue =
                  super.minecraftBridge.itemCooldownQuery.createInt(
                      MC_CLASSPA.MC_FIELD$D.MC_FIELDIA, itemStack2))
              != 0) {
        total += 0.5 * intValue + 0.5;
      }
    }

    return total;
  }

  @Override
  public double createDouble(boolean flag, boolean flag2) {
    double doubleValue = 0.0;
    if (flag) {
      for (MC_CLASSEA entity : this.mcAA.MC_FIELDEA.MC_METHODiC()) {
        MC_CLASSKA thePlayer = this.mcAA.MC_FIELDFA;
        MC_CLASSkA positionVector = entity.MC_METHODjC();

        double doubleValue2 = this.computeDouble(thePlayer, positionVector, false);
        if (entity instanceof MC_CLASSrA && doubleValue < doubleValue2) {
          doubleValue = doubleValue2;
        } else if (entity instanceof MC_CLASSLA) {
          MC_CLASSLA entityPlayer = (MC_CLASSLA) entity;
          if (!super.moduleManager.matchesObject(entityPlayer)
              && this.mcAA.MC_FIELDFA.MC_METHODRB(entity) < 5.0
              && this.mcAA.MC_FIELDFA != entityPlayer) {
            double doubleValue3 = this.createDouble(entity, true);
            if (doubleValue < doubleValue3) {
              doubleValue = doubleValue3;
            }
          }
        }
      }
    }

    double doubleValue4;
    if (flag2
        && this.mcAA.MC_FIELDFA.MC_FIELDrA > 3.0F
        && (doubleValue4 = this.mcAA.MC_FIELDFA.MC_FIELDrA * 0.5) > doubleValue) {
      doubleValue = doubleValue4;
    }

    return doubleValue;
  }

  @Override
  public double createDouble(Object minecraftValue2, boolean flag) {
    MC_CLASSLA minecraftValue = (MC_CLASSLA) minecraftValue2;
    double total = 0.0;
    MC_CLASSNA currentEquippedItem = minecraftValue.MC_METHOD5B();
    if (flag) {
      if (currentEquippedItem != null && currentEquippedItem.MC_METHODVA() == A.MC_FIELD5B) {
        total = 7.0;
      } else if (currentEquippedItem != null && currentEquippedItem.MC_METHODVA() == A.MC_FIELD6B) {
        total = 4.0;
      } else if (currentEquippedItem != null && currentEquippedItem.MC_METHODVA() == A.MC_FIELD7B) {
        total = 6.0;
      } else if (currentEquippedItem != null && currentEquippedItem.MC_METHODVA() == A.MC_FIELD8B) {
        total = 5.0;
      } else if (currentEquippedItem != null && currentEquippedItem.MC_METHODVA() == A.MC_FIELD9B) {
        total = 4.0;
      }

      total *= 1.5;
    }

    int enchantmentLevel;

    if (currentEquippedItem.MC_METHODVC() != null
        && (enchantmentLevel =
                super.minecraftBridge.itemCooldownQuery.createInt(
                    MC_CLASSPA.MC_FIELD$D.MC_FIELDIA, currentEquippedItem))
            != 0) {

      total += 0.5 * enchantmentLevel + 0.5;
    }

    MC_CLASSVA activePotionEffect;
    if (minecraftValue.MC_METHODWC(MC_CLASSTA.MC_FIELD0B)
        && (activePotionEffect = minecraftValue.MC_METHODXC(MC_CLASSTA.MC_FIELD0B)) != null) {
      int sum = activePotionEffect.MC_METHODRA() + 1;
      total *= 1.3 * sum;
    }

    total = this.createDouble(this.mcAA.MC_FIELDFA, total);
    this.arrayList.clear();
    this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODPC(0));
    this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODPC(1));
    this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODPC(2));
    this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODPC(3));
    float floatValue = (float) total;
    MC_CLASSMB cactus = MC_CLASSMB.MC_FIELDoB;

    ArrayList arrayList2 = this.arrayList;
    return (total =
                super.moduleManager.enchantmentHelper.createFloat(
                    (Iterable) arrayList2, floatValue, cactus))
            < 0.0
        ? 0.0
        : total;
  }

  public double createDouble(Object entity, Object minecraftValue2, boolean flag) {
    MC_CLASSEA entityLivingBase = (MC_CLASSEA) entity;
    MC_CLASSFA minecraftValue = (MC_CLASSFA) minecraftValue2;
    MC_CLASSkA vec3 =
        new MC_CLASSkA(
            minecraftValue.MC_METHODDA() + 0.5,
            minecraftValue.MC_METHODEA() + 0.5,
            minecraftValue.MC_METHODFA() + 0.5);
    MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
    double difference = entityLivingBase.MC_FIELDFB - vec3.MC_FIELDuA;
    double difference2 =
        entityLivingBase.MC_FIELDGB + entityLivingBase.MC_METHODYC() - vec3.MC_FIELDvA;
    double difference3 = entityLivingBase.MC_FIELDHB - vec3.MC_FIELDwA;
    double doubleValue =
        MC_CLASSUB.MC_METHODZC(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient =
        entityLivingBase.MC_METHODaC(vec3.MC_FIELDuA, vec3.MC_FIELDvA, vec3.MC_FIELDwA) / 10.0;
    if (doubleValue != 0.0) {
      double blockDensity;
      if (flag) {
        blockDensity =
            this.createFloat(vec3, entityLivingBase.MC_METHODxA(), this.fastArrayList2, null);
      } else {
        blockDensity = minecraft.MC_FIELDEA.MC_METHODbC(vec3, entityLivingBase.MC_METHODxA());
      }

      double product = (1.0 - quotient) * blockDensity;
      float floatValue;
      double doubleValue2 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 10.0 + 1.0);
      if (entityLivingBase instanceof MC_CLASSUA) {
        doubleValue2 =
            this.createFloat(
                (MC_CLASSUA) entityLivingBase,
                this.getFloat(floatValue),
                new MC_CLASSRB(
                    minecraft.MC_FIELDEA,
                    minecraft.MC_FIELDFA,
                    vec3.MC_FIELDuA,
                    vec3.MC_FIELDvA,
                    vec3.MC_FIELDwA,
                    6.0F,
                    false,
                    true));
      }

      return doubleValue2;
    } else {
      return 0.0;
    }
  }

  public double computeDouble(Object entity, Object vec3, boolean flag) {
    MC_CLASSEA entityLivingBase = (MC_CLASSEA) entity;
    MC_CLASSkA vec32 = (MC_CLASSkA) vec3;
    double difference = entityLivingBase.MC_FIELDFB - vec32.MC_FIELDuA;
    double difference2 =
        entityLivingBase.MC_FIELDGB + entityLivingBase.MC_METHODYC() - vec32.MC_FIELDvA;
    double difference3 = entityLivingBase.MC_FIELDHB - vec32.MC_FIELDwA;
    double doubleValue =
        MC_CLASSUB.MC_METHODZC(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient =
        entityLivingBase.MC_METHODaC(vec32.MC_FIELDuA, vec32.MC_FIELDvA, vec32.MC_FIELDwA) / 12.0;
    if (doubleValue != 0.0) {
      double blockDensity;
      if (flag) {
        blockDensity =
            this.createFloat(vec32, entityLivingBase.MC_METHODxA(), null, this.fastArrayList);
      } else {
        blockDensity = this.mcAA.MC_FIELDEA.MC_METHODbC(vec32, entityLivingBase.MC_METHODxA());
      }

      double product = (1.0 - quotient) * blockDensity;
      float floatValue;
      double doubleValue2 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 12.0 + 1.0);
      if (entityLivingBase instanceof MC_CLASSUA) {
        doubleValue2 =
            this.createFloat(
                (MC_CLASSUA) entityLivingBase,
                this.getFloat(floatValue),
                new MC_CLASSRB(
                    this.mcAA.MC_FIELDEA,
                    this.mcAA.MC_FIELDFA,
                    vec32.MC_FIELDuA,
                    vec32.MC_FIELDvA,
                    vec32.MC_FIELDwA,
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
      MC_CLASSkA vec3,
      MC_CLASSjA axisAlignedBB,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    double quotient = 1.0 / ((axisAlignedBB.MC_FIELD$B - axisAlignedBB.MC_FIELD_B) * 2.0 + 1.0);
    double quotient2 = 1.0 / ((axisAlignedBB.MC_FIELDAC - axisAlignedBB.MC_FIELDBC) * 2.0 + 1.0);
    double quotient3 = 1.0 / ((axisAlignedBB.MC_FIELDCC - axisAlignedBB.MC_FIELDDC) * 2.0 + 1.0);
    double quotient4 = (1.0 - MathHelper.getDouble4(1.0 / quotient) * quotient) / 2.0;
    double quotient5 = (1.0 - MathHelper.getDouble4(1.0 / quotient3) * quotient3) / 2.0;
    if (quotient >= 0.0 && quotient2 >= 0.0 && quotient3 >= 0.0) {
      int count = 0;
      int count2 = 0;

      for (float index = 0.0F; index <= 1.0F; index = (float) (index + quotient)) {
        for (float index2 = 0.0F; index2 <= 1.0F; index2 = (float) (index2 + quotient2)) {
          for (float index3 = 0.0F; index3 <= 1.0F; index3 = (float) (index3 + quotient3)) {
            double sum =
                axisAlignedBB.MC_FIELD_B
                    + (axisAlignedBB.MC_FIELD$B - axisAlignedBB.MC_FIELD_B) * index;
            double sum2 =
                axisAlignedBB.MC_FIELDBC
                    + (axisAlignedBB.MC_FIELDAC - axisAlignedBB.MC_FIELDBC) * index2;
            double sum3 =
                axisAlignedBB.MC_FIELDDC
                    + (axisAlignedBB.MC_FIELDCC - axisAlignedBB.MC_FIELDDC) * index3;
            if (this.createMcDA(
                    new MC_CLASSkA(sum + quotient4, sum2, sum3 + quotient5),
                    vec3,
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

  private MC_CLASSDA createMcDA(
      MC_CLASSkA vec3,
      MC_CLASSkA vec32,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    return this.createMcDA(vec3, vec32, false, false, false, fastArrayList3, fastArrayList4);
  }

  private MC_CLASSDA createMcDA(
      MC_CLASSkA vec3,
      MC_CLASSkA vec32,
      boolean flag,
      boolean flag2,
      boolean flag3,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    if (Double.isNaN(vec3.MC_FIELDuA)
        || Double.isNaN(vec3.MC_FIELDvA)
        || Double.isNaN(vec3.MC_FIELDwA)) {
      return null;
    } else if (!Double.isNaN(vec32.MC_FIELDuA)
        && !Double.isNaN(vec32.MC_FIELDvA)
        && !Double.isNaN(vec32.MC_FIELDwA)) {
      int intValue = MC_CLASSUB.MC_METHODcC(vec32.MC_FIELDuA);
      int intValue2 = MC_CLASSUB.MC_METHODcC(vec32.MC_FIELDvA);
      int intValue3 = MC_CLASSUB.MC_METHODcC(vec32.MC_FIELDwA);
      int intValue4 = MC_CLASSUB.MC_METHODcC(vec3.MC_FIELDuA);
      int intValue5 = MC_CLASSUB.MC_METHODcC(vec3.MC_FIELDvA);
      int intValue6 = MC_CLASSUB.MC_METHODcC(vec3.MC_FIELDwA);
      MC_CLASSFA blockPos = new MC_CLASSFA(intValue4, intValue5, intValue6);
      MC_CLASSJA blockState;
      MC_CLASSOA air = (blockState = this.mcAA.MC_FIELDEA.MC_METHODGA(blockPos)).MC_METHODIA();
      if (fastArrayList3 != null && fastArrayList3.supportsObject(air)) {
        air = MC_CLASShA.MC_FIELDEC;
        blockState = MC_CLASShA.MC_FIELDEC.MC_METHODdC().MC_METHODeC();
      }

      if (fastArrayList4 != null && !fastArrayList4.supportsObject(air)) {
        air = MC_CLASShA.MC_FIELDEC;
        blockState = MC_CLASShA.MC_FIELDEC.MC_METHODdC().MC_METHODeC();
      }

      ItemDamageCalculation itemDamageCalculation = super.minecraftBridge.itemDamageCalculation;
      MC_CLASSDA mcDA;
      if ((!flag2
              || super.minecraftBridge.hitResultRayTraceAccess.createObject(
                      this.mcAA.MC_FIELDEA, blockPos, blockState)
                  != null)
          && air.MC_METHODfC(blockState, flag)
          && (mcDA =
                  (MC_CLASSDA)
                      itemDamageCalculation.createObject(
                          blockState, this.mcAA.MC_FIELDEA, blockPos, vec3, vec32))
              != null) {
        return mcDA;
      } else {
        MC_CLASSDA mcDA2 = null;
        short count = 200;

        while (count-- >= 0) {

          if (Double.isNaN(vec3.MC_FIELDuA)
              || Double.isNaN(vec3.MC_FIELDvA)
              || Double.isNaN(vec3.MC_FIELDwA)) {
            return null;
          }

          if (intValue4 == intValue && intValue5 == intValue2 && intValue6 == intValue3) {
            if (flag3) {
              return mcDA2;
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
          double difference = vec32.MC_FIELDuA - vec3.MC_FIELDuA;
          double difference2 = vec32.MC_FIELDvA - vec3.MC_FIELDvA;
          double difference3 = vec32.MC_FIELDwA - vec3.MC_FIELDwA;
          if (byteValue != 0) {
            doubleValue4 = (doubleValue - vec3.MC_FIELDuA) / difference;
          }

          if (byteValue2 != 0) {
            doubleValue5 = (doubleValue2 - vec3.MC_FIELDvA) / difference2;
          }

          if (byteValue3 != 0) {
            doubleValue6 = (doubleValue3 - vec3.MC_FIELDwA) / difference3;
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

          MC_CLASSaA enumFacing;
          if (doubleValue4 < doubleValue5 && doubleValue4 < doubleValue6) {
            enumFacing = intValue > intValue4 ? MC_CLASSaA.MC_FIELDFC : MC_CLASSaA.MC_FIELDGC;
            vec3 =
                new MC_CLASSkA(
                    doubleValue,
                    vec3.MC_FIELDvA + difference2 * doubleValue4,
                    vec3.MC_FIELDwA + difference3 * doubleValue4);
          } else if (doubleValue5 < doubleValue6) {
            enumFacing = intValue2 > intValue5 ? MC_CLASSaA.MC_FIELDbA : MC_CLASSaA.MC_FIELDHC;
            vec3 =
                new MC_CLASSkA(
                    vec3.MC_FIELDuA + difference * doubleValue5,
                    doubleValue2,
                    vec3.MC_FIELDwA + difference3 * doubleValue5);
          } else {
            enumFacing = intValue3 > intValue6 ? MC_CLASSaA.MC_FIELDIC : MC_CLASSaA.MC_FIELDJC;
            vec3 =
                new MC_CLASSkA(
                    vec3.MC_FIELDuA + difference * doubleValue6,
                    vec3.MC_FIELDvA + difference2 * doubleValue6,
                    doubleValue3);
          }

          intValue4 =
              MC_CLASSUB.MC_METHODcC(vec3.MC_FIELDuA)
                  - (enumFacing == MC_CLASSaA.MC_FIELDGC ? 1 : 0);
          intValue5 =
              MC_CLASSUB.MC_METHODcC(vec3.MC_FIELDvA)
                  - (enumFacing == MC_CLASSaA.MC_FIELDHC ? 1 : 0);
          intValue6 =
              MC_CLASSUB.MC_METHODcC(vec3.MC_FIELDwA)
                  - (enumFacing == MC_CLASSaA.MC_FIELDJC ? 1 : 0);
          blockPos = new MC_CLASSFA(intValue4, intValue5, intValue6);
          MC_CLASSJA blockState2;
          MC_CLASSOA air2 =
              (blockState2 = this.mcAA.MC_FIELDEA.MC_METHODGA(blockPos)).MC_METHODIA();
          if (fastArrayList4 != null && !fastArrayList4.supportsObject(air2)) {
            air2 = MC_CLASShA.MC_FIELDEC;
            blockState2 = MC_CLASShA.MC_FIELDEC.MC_METHODdC().MC_METHODeC();
          }

          if (fastArrayList3 != null && fastArrayList3.supportsObject(air2)) {
            air2 = MC_CLASShA.MC_FIELDEC;
            blockState2 = MC_CLASShA.MC_FIELDEC.MC_METHODdC().MC_METHODeC();
          }

          if (!flag2 || air2.MC_METHODgC(this.mcAA.MC_FIELDEA, blockPos, blockState2) != null) {
            if (air2.MC_METHODfC(blockState2, flag)) {
              MC_CLASSDA mcDA3;
              if ((mcDA3 =
                      (MC_CLASSDA)
                          itemDamageCalculation.createObject(
                              blockState, this.mcAA.MC_FIELDEA, blockPos, vec3, vec32))
                  != null) {
                return mcDA3;
              }
            } else {
              mcDA2 = new MC_CLASSDA(MC_CLASSpA.MC_FIELDKC, vec3, enumFacing, blockPos);
            }
          }
        }

        if (flag3) {
          return mcDA2;
        }

        return null;
      }
    } else {
      return null;
    }
  }

  private float createFloat(MC_CLASSUA entityPlayer, float floatValue, MC_CLASSRB explosion) {
    if (entityPlayer instanceof MC_CLASSLA) {
      MC_CLASSLA entityPlayer2 = (MC_CLASSLA) entityPlayer;
      MC_CLASSMB damageSource = MC_CLASSMB.MC_METHODGC(explosion);
      floatValue =
          super.minecraftBridge.weaponSwingSpeedHelper.createFloat(
              floatValue,
              entityPlayer2.MC_METHODOC(),
              super.moduleManager.enchantmentHelper.getFloat(entityPlayer2));
      int intValue = 0;

      try {
        this.arrayList.clear();
        this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODPC(0));
        this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODPC(1));
        this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODPC(2));
        this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODPC(3));
        intValue = super.minecraftBridge.itemCooldownQuery.createInt(this.arrayList, damageSource);
      } catch (Exception exception) {
        ClientLog.applyThrowable(exception);
      }

      float floatValue2 = MC_CLASSUB.MC_METHODQC(intValue, 0.0F, 20.0F);
      floatValue *= 1.0F - floatValue2 / 25.0F;
      if (entityPlayer.MC_METHODRC(MC_CLASSTA.MC_FIELD4B)) {
        floatValue -= floatValue / 4.0F;
      }

      return MathHelper.computeFloat(floatValue, 0.0F);
    } else {
      return super.minecraftBridge.weaponSwingSpeedHelper.createFloat(
          floatValue,
          entityPlayer.MC_METHODSC(),
          super.moduleManager.enchantmentHelper.getFloat(entityPlayer));
    }
  }

  private float getFloat(float floatValue) {
    int difficultyId = MC_CLASSAA.MC_METHODAA().MC_FIELDEA.MC_METHODTC().MC_METHODUC();
    return floatValue
        * (difficultyId == 0
            ? 0.0F
            : (difficultyId == 2 ? 1.0F : (difficultyId == 1 ? 0.5F : 1.5F)));
  }

  private double createDouble(MC_CLASSLA entityPlayer, double doubleValue) {
    if (entityPlayer.MC_METHODWC(MC_CLASSTA.MC_FIELD4B)) {
      int sum = entityPlayer.MC_METHODXC(MC_CLASSTA.MC_FIELD4B).MC_METHODRA() + 1;
      doubleValue *= 1.0 - sum * 0.2;
    }

    return doubleValue < 0.0 ? 0.0 : doubleValue;
  }
}
