package com.doomsdayclient.mc.combat;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastArrayListFunction;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBF;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSFG;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSGG;
import net.minecraft.obf.MC_CLASSHG;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSXD;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScD;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASSfE;
import net.minecraft.obf.MC_CLASSgE;
import net.minecraft.obf.MC_CLASShE;
import net.minecraft.obf.MC_CLASSiE;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlE;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;

public class AttackDamageEvaluator1_14 extends AttackDamageEvaluator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private FastArrayList fastArrayList = new FastArrayList();
  private FastArrayList fastArrayList2 = new FastArrayList();
  public ArrayList arrayList = new ArrayList();

  public AttackDamageEvaluator1_14() {
    this.fastArrayList.matchesObject(MC_CLASS0A.MC_FIELDZH);
    this.fastArrayList.matchesObject(MC_CLASS0A.MC_FIELDaH);
    this.fastArrayList.matchesObject(MC_CLASS0A.MC_FIELDbH);
    this.fastArrayList.matchesObject(MC_CLASS0A.MC_FIELDcH);
    this.fastArrayList2.matchesObject(MC_CLASSfE.class);
  }

  @Override
  public double findDouble(Object minecraftValue2) {
    MC_CLASSpA minecraftValue = (MC_CLASSpA) minecraftValue2;
    double doubleValue = 4.0;
    Multimap attributeModifiers;
    Collection items;
    Iterator iterator;
    if ((attributeModifiers = minecraftValue.MC_METHODVB().MC_METHOD0K(MC_CLASScD.MC_FIELD0H))
            != null
        && (items = attributeModifiers.get(MC_CLASSBF.MC_FIELD_H)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSCF item = (MC_CLASSCF) iterator.next();
      doubleValue = 4.0 + item.MC_METHOD9K();
    }

    return doubleValue;
  }

  @Override
  public double fromObject(Object item) {
    if ((item = ((MC_CLASSpA) item).MC_METHODVB()) instanceof MC_CLASSeC) {
      return 1.6F;
    } else if (item == MC_CLASS5B.MC_FIELDpJ || item == MC_CLASS5B.MC_FIELDqJ) {
      return 0.8F;
    } else if (item == MC_CLASS5B.MC_FIELDzI) {
      return 0.9F;
    } else if (item instanceof MC_CLASSfC) {
      return 1.0;
    } else if (item instanceof MC_CLASSFG) {
      return 1.1F;
    } else if (item instanceof MC_CLASSGG) {
      return 1.0;
    } else if (item instanceof MC_CLASSRF) {
      return 1.2F;
    } else if (item == MC_CLASS5B.MC_FIELDrJ || item == MC_CLASS5B.MC_FIELDsJ) {
      return 1.0;
    } else if (item == MC_CLASS5B.MC_FIELDtJ) {
      return 2.0;
    } else if (item == MC_CLASS5B.MC_FIELDuJ) {
      return 3.0;
    } else {
      return item instanceof MC_CLASSHG ? 4.0 : 4.0;
    }
  }

  @Override
  public double getDouble(Object itemStack) {
    MC_CLASSpA itemStack2 = (MC_CLASSpA) itemStack;
    double total = 1.0;
    Multimap attributeModifiers;
    Collection items;
    Iterator iterator;
    if ((attributeModifiers = itemStack2.MC_METHODVB().MC_METHOD0K(MC_CLASScD.MC_FIELD0H)) != null
        && (items = attributeModifiers.get(MC_CLASSBF.MC_FIELD$H)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSCF item = (MC_CLASSCF) iterator.next();
      total = 1.0 + item.MC_METHOD9K();
    }

    int enchantmentLevel;
    if (itemStack2.MC_METHODsJ() != null
        && (enchantmentLevel = MC_CLASSsA.MC_METHOD7A(MC_CLASSqA.MC_FIELDdH, itemStack2)) > 0) {
      total += 0.5 * enchantmentLevel + 0.5;
    }

    return total;
  }

  @Override
  public double createDouble(boolean flag, boolean flag2) {
    double doubleValue = 0.0;
    if (flag) {
      Iterator iterator = this.mcAA.MC_FIELDjA.MC_METHODlD().iterator();

      while (iterator.hasNext()) {
        MC_CLASSPA item;
        if ((item = (MC_CLASSPA) iterator.next()) instanceof MC_CLASSVC
            && this.mcAA.MC_FIELDFA.MC_METHODXE(item) < 16.0F) {
          MC_CLASSFA player = this.mcAA.MC_FIELDFA;
          MC_CLASSMA positionVec = item.MC_METHODmD();

          double doubleValue2 = this.computeDouble(player, positionVec, false);
          if (doubleValue < doubleValue2) {
            doubleValue = doubleValue2;
          }
        } else if (item instanceof MC_CLASSGA) {
          MC_CLASSGA playerEntity = (MC_CLASSGA) item;
          if (!super.moduleManager.matchesObject(playerEntity)
              && this.mcAA.MC_FIELDFA.MC_METHODYF(item) < 25.0
              && this.mcAA.MC_FIELDFA != playerEntity) {
            double doubleValue3 = this.createDouble(item, true);
            if (doubleValue < doubleValue3) {
              doubleValue = doubleValue3;
            }
          }
        } else if (item instanceof MC_CLASSlE && this.mcAA.MC_FIELDFA.MC_METHODXE(item) < 16.0F) {
          MC_CLASSMA vector3d = item.MC_METHODmD();
          vector3d =
              new MC_CLASSMA(
                  vector3d.MC_FIELDSA,
                  vector3d.MC_FIELDTA + item.MC_METHODoD() * 0.0625,
                  vector3d.MC_FIELDUA);
          MC_CLASSFA player2 = this.mcAA.MC_FIELDFA;
          double doubleValue4 = this.findDouble(player2, vector3d, false);
          if (doubleValue < doubleValue4) {
            doubleValue = doubleValue4;
          }
        }
      }

      if (this.mcAA.MC_FIELDFA != null && !super.minecraftBridge.minecraftGameBridge.isReady()) {
        iterator = this.mcAA.MC_FIELDjA.MC_FIELD$F.iterator();

        while (iterator.hasNext()) {
          MC_CLASSUB item2;
          MC_CLASSkA pos = (item2 = (MC_CLASSUB) iterator.next()).MC_METHODHI();
          if (!(this.mcAA.MC_FIELDFA.MC_METHODSD(
                  pos.MC_METHOD1A(), pos.MC_METHOD2A(), pos.MC_METHOD3A())
              > 900.0)) {
            try {
              if (item2 instanceof MC_CLASSgE) {
                MC_CLASSFA player3 = this.mcAA.MC_FIELDFA;
                double doubleValue5 = this.createDouble(player3, pos, true);
                if (doubleValue < doubleValue5) {
                  doubleValue = doubleValue5;
                }
              }
            } catch (Exception exception) {
              ClientLog.applyThrowable(exception);
            }
          }
        }
      }
    }

    double doubleValue6;
    if (flag2
        && this.mcAA.MC_FIELDFA.MC_FIELDpB > 3.0F
        && (doubleValue6 = this.mcAA.MC_FIELDFA.MC_FIELDpB * 0.5) > doubleValue) {
      doubleValue = doubleValue6;
    }

    return doubleValue;
  }

  @Override
  public double createDouble(Object minecraftValue2, boolean flag) {
    MC_CLASSGA minecraftValue = (MC_CLASSGA) minecraftValue2;
    double total = 0.0;
    MC_CLASSpA heldItemMainhand = minecraftValue.MC_METHODCG();
    if (flag) {
      if (heldItemMainhand.MC_METHODVB() instanceof MC_CLASSeC) {
        total = 0.0 + (((MC_CLASSeC) heldItemMainhand.MC_METHODVB()).MC_METHODrJ() + 1.0F);
      }

      total *= 1.5;
    }

    int enchantmentLevel;

    if (heldItemMainhand.MC_METHODsJ() != null
        && (enchantmentLevel = MC_CLASSsA.MC_METHOD7A(MC_CLASSqA.MC_FIELDdH, heldItemMainhand))
            > 0) {

      total += 0.5 * enchantmentLevel + 0.5;
    }

    MC_CLASSxA activePotionEffect;
    if (minecraftValue.MC_METHODtJ(MC_CLASSbB.MC_FIELDaG)
        && (activePotionEffect = minecraftValue.MC_METHODuJ(MC_CLASSbB.MC_FIELDaG)) != null) {
      int sum = activePotionEffect.MC_METHODDB() + 1;
      total += 3 * sum;
    }

    total = this.createDouble(this.mcAA.MC_FIELDFA, total);
    this.arrayList.clear();
    this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_METHODIH(0));
    this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_METHODIH(1));
    this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_METHODIH(2));
    this.arrayList.add(this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_METHODIH(3));
    float floatValue = (float) total;
    MC_CLASSXD cactus = MC_CLASSXD.MC_FIELDkE;

    ArrayList arrayList2 = this.arrayList;
    return (total =
                super.moduleManager.enchantmentHelper.createFloat(
                    (Iterable) arrayList2, floatValue, cactus))
            < 0.0
        ? 0.0
        : total;
  }

  public double createDouble(Object entity, Object minecraftValue2, boolean flag) {
    MC_CLASSPA livingEntity = (MC_CLASSPA) entity;
    MC_CLASSkA minecraftValue = (MC_CLASSkA) minecraftValue2;
    MC_CLASSMA vector3d =
        new MC_CLASSMA(
            minecraftValue.MC_METHOD1A() + 0.5,
            minecraftValue.MC_METHOD2A() + 0.5,
            minecraftValue.MC_METHOD3A() + 0.5);
    MC_CLASSMA positionVec;
    double difference = (positionVec = livingEntity.MC_METHODmD()).MC_FIELDSA - vector3d.MC_FIELDSA;
    double difference2 = positionVec.MC_FIELDTA + livingEntity.MC_METHODCH() - vector3d.MC_FIELDTA;
    double difference3 = positionVec.MC_FIELDUA - vector3d.MC_FIELDUA;
    double doubleValue =
        MC_CLASSkB.MC_METHODvJ(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient = MC_CLASSkB.MC_METHODvJ(livingEntity.MC_METHODwJ(vector3d)) / 10.0F;
    if (doubleValue != 0.0) {
      double blockDensity;
      if (flag) {
        blockDensity = this.createFloat(vector3d, livingEntity, this.fastArrayList2, null);
      } else {
        blockDensity = MC_CLASSYD.MC_METHODxJ(vector3d, livingEntity);
      }

      double product = (1.0 - quotient) * blockDensity;
      float floatValue;
      double doubleValue2 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 10.0 + 1.0);
      if (livingEntity instanceof MC_CLASSwA) {
        doubleValue2 =
            this.createFloat(
                (MC_CLASSwA) livingEntity,
                floatValue,
                new MC_CLASSYD(
                    this.mcAA.MC_FIELDjA,
                    this.mcAA.MC_FIELDFA,
                    vector3d.MC_FIELDSA,
                    vector3d.MC_FIELDTA,
                    vector3d.MC_FIELDUA,
                    6.0F,
                    false,
                    MC_CLASShE.MC_FIELDeH));
      }

      return doubleValue2;
    } else {
      return 0.0;
    }
  }

  public double computeDouble(Object entity, Object vector3d, boolean flag) {
    MC_CLASSPA livingEntity = (MC_CLASSPA) entity;
    MC_CLASSMA vector3d2 = (MC_CLASSMA) vector3d;
    MC_CLASSMA positionVec;
    double difference =
        (positionVec = livingEntity.MC_METHODmD()).MC_FIELDSA - vector3d2.MC_FIELDSA;
    double difference2 = positionVec.MC_FIELDTA + livingEntity.MC_METHODCH() - vector3d2.MC_FIELDTA;
    double difference3 = positionVec.MC_FIELDUA - vector3d2.MC_FIELDUA;
    double doubleValue =
        MC_CLASSkB.MC_METHODvJ(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient = MC_CLASSkB.MC_METHODvJ(livingEntity.MC_METHODwJ(vector3d2)) / 12.0F;
    if (doubleValue != 0.0) {
      double blockDensity;
      if (flag) {
        blockDensity = this.createFloat(vector3d2, livingEntity, null, this.fastArrayList);
      } else {
        blockDensity = MC_CLASSYD.MC_METHODxJ(vector3d2, livingEntity);
      }

      double product = (1.0 - quotient) * blockDensity;
      float floatValue;
      double doubleValue2 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 12.0 + 1.0);
      if (livingEntity instanceof MC_CLASSwA) {
        doubleValue2 =
            this.createFloat(
                (MC_CLASSwA) livingEntity,
                floatValue,
                new MC_CLASSYD(
                    this.mcAA.MC_FIELDjA,
                    this.mcAA.MC_FIELDFA,
                    vector3d2.MC_FIELDSA,
                    vector3d2.MC_FIELDTA,
                    vector3d2.MC_FIELDUA,
                    6.0F,
                    false,
                    MC_CLASShE.MC_FIELDeH));
      }

      return doubleValue2;
    } else {
      return 0.0;
    }
  }

  public double findDouble(Object entity, Object vector3d, boolean flag) {
    MC_CLASSPA livingEntity = (MC_CLASSPA) entity;
    MC_CLASSMA vector3d2 = (MC_CLASSMA) vector3d;
    MC_CLASSMA positionVec;
    double difference =
        (positionVec = livingEntity.MC_METHODmD()).MC_FIELDSA - vector3d2.MC_FIELDSA;
    double difference2 = positionVec.MC_FIELDTA - vector3d2.MC_FIELDTA;
    double difference3 = positionVec.MC_FIELDUA - vector3d2.MC_FIELDUA;
    double doubleValue =
        MC_CLASSkB.MC_METHODvJ(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient = MC_CLASSkB.MC_METHODvJ(livingEntity.MC_METHODwJ(vector3d2)) / 8.0F;
    if (doubleValue != 0.0) {
      double blockDensity;
      if (flag) {
        blockDensity = this.createFloat(vector3d2, livingEntity, null, this.fastArrayList);
      } else {
        blockDensity = MC_CLASSYD.MC_METHODxJ(vector3d2, livingEntity);
      }

      double product = (1.0 - quotient) * blockDensity;
      float floatValue;
      double doubleValue2 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 8.0 + 1.0);
      if (livingEntity instanceof MC_CLASSwA) {
        doubleValue2 =
            this.createFloat(
                (MC_CLASSwA) livingEntity,
                floatValue,
                new MC_CLASSYD(
                    this.mcAA.MC_FIELDjA,
                    this.mcAA.MC_FIELDFA,
                    vector3d2.MC_FIELDSA,
                    vector3d2.MC_FIELDTA,
                    vector3d2.MC_FIELDUA,
                    6.0F,
                    false,
                    MC_CLASShE.MC_FIELDeH));
      }

      return doubleValue2;
    } else {
      return 0.0;
    }
  }

  public float createFloat(
      MC_CLASSMA vector3d,
      MC_CLASSPA entity,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    MC_CLASSaB boundingBox = entity.MC_METHODQE();
    double quotient = 1.0 / ((boundingBox.MC_FIELDbB - boundingBox.MC_FIELDcB) * 2.0 + 1.0);
    double quotient2 = 1.0 / ((boundingBox.MC_FIELDfB - boundingBox.MC_FIELDgB) * 2.0 + 1.0);
    double quotient3 = 1.0 / ((boundingBox.MC_FIELDdB - boundingBox.MC_FIELDeB) * 2.0 + 1.0);
    double quotient4 = (1.0 - MathHelper.getDouble4(1.0 / quotient) * quotient) / 2.0;
    double quotient5 = (1.0 - MathHelper.getDouble4(1.0 / quotient3) * quotient3) / 2.0;
    if (!(quotient < 0.0) && !(quotient2 < 0.0) && !(quotient3 < 0.0)) {
      int count = 0;
      int count2 = 0;

      for (float index = 0.0F; index <= 1.0F; index = (float) (index + quotient)) {
        for (float index2 = 0.0F; index2 <= 1.0F; index2 = (float) (index2 + quotient2)) {
          for (float index3 = 0.0F; index3 <= 1.0F; index3 = (float) (index3 + quotient3)) {
            double doubleValue =
                MC_CLASSkB.MC_METHOD5G(index, boundingBox.MC_FIELDcB, boundingBox.MC_FIELDbB);
            double doubleValue2 =
                MC_CLASSkB.MC_METHOD5G(index2, boundingBox.MC_FIELDgB, boundingBox.MC_FIELDfB);
            double doubleValue3 =
                MC_CLASSkB.MC_METHOD5G(index3, boundingBox.MC_FIELDeB, boundingBox.MC_FIELDdB);
            MC_CLASSMA vector3d2 =
                new MC_CLASSMA(doubleValue + quotient4, doubleValue2, doubleValue3 + quotient5);
            if (this.createMcjA(
                        new MC_CLASS6B(
                            vector3d2,
                            vector3d,
                            MC_CLASS7B.MC_FIELDfH,
                            MC_CLASS8B.MC_FIELDgC,
                            entity),
                        fastArrayList3,
                        fastArrayList4)
                    .MC_METHODfD()
                == MC_CLASSuB.MC_FIELDCC) {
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

  private MC_CLASSjA createMcjA(
      MC_CLASS6B rayTraceContext, FastArrayList fastArrayList3, FastArrayList fastArrayList4) {
    FastArrayListFunction fastArrayListFunction =
        new FastArrayListFunction(super.moduleManager, fastArrayList3, fastArrayList4);
    AttackDamageEvaluatorFunction1_14 attackDamageEvaluatorFunction1_14 =
        new AttackDamageEvaluatorFunction1_14();
    return (MC_CLASSjA)
        MC_CLASSrB.MC_METHODyJ(
            rayTraceContext, fastArrayListFunction, attackDamageEvaluatorFunction1_14);
  }

  private float createFloat(MC_CLASSwA playerEntity, float floatValue, MC_CLASSYD explosion) {
    MC_CLASSXD damageSource = MC_CLASSXD.MC_METHODFH(explosion);
    floatValue = this.createFloat(floatValue, damageSource);
    if (playerEntity instanceof MC_CLASSGA) {
      MC_CLASSGA playerEntity2 = (MC_CLASSGA) playerEntity;
      this.arrayList.clear();
      this.arrayList.add(playerEntity2.MC_FIELDZD.MC_METHODIH(0));
      this.arrayList.add(playerEntity2.MC_FIELDZD.MC_METHODIH(1));
      this.arrayList.add(playerEntity2.MC_FIELDZD.MC_METHODIH(2));
      this.arrayList.add(playerEntity2.MC_FIELDZD.MC_METHODIH(3));
      ArrayList arrayList2 = this.arrayList;
      floatValue =
          super.moduleManager.enchantmentHelper.createFloat(
              (Iterable) arrayList2, floatValue, damageSource);
      return MathHelper.computeFloat((float) this.createDouble(playerEntity2, floatValue), 0.0F);
    } else {
      ArrayList arrayList3 = this.arrayList;
      return super.moduleManager.enchantmentHelper.createFloat(
          (Iterable) arrayList3, floatValue, damageSource);
    }
  }

  private float createFloat(float floatValue, MC_CLASSXD damageSource) {
    if (this.mcAA.MC_FIELDjA.MC_METHODzJ() == MC_CLASSiE.MC_FIELDgH) {
      floatValue = 0.0F;
    }

    if (this.mcAA.MC_FIELDjA.MC_METHODzJ() == MC_CLASSiE.MC_FIELDhH) {
      floatValue = MathHelper.createFloat(floatValue / 2.0F + 1.0F, floatValue);
    }

    if (this.mcAA.MC_FIELDjA.MC_METHODzJ() == MC_CLASSiE.MC_FIELDiH) {
      floatValue = floatValue * 3.0F / 2.0F;
    }

    return floatValue;
  }

  private double createDouble(MC_CLASSGA playerEntity, double doubleValue) {
    if (playerEntity.MC_METHODtJ(MC_CLASSbB.MC_FIELDfG)) {
      int sum = playerEntity.MC_METHODuJ(MC_CLASSbB.MC_FIELDfG).MC_METHODDB() + 1;
      doubleValue *= 1.0 - sum * 0.2;
    }

    return doubleValue < 0.0 ? 0.0 : doubleValue;
  }
}
