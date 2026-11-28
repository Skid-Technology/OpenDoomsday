package com.doomsdayclient.mc.combat;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.entity.TargetEntityIterator;
import com.doomsdayclient.mc.item.EnchantmentHelper;
import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastArrayListFunctionAdapter;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSED;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSND;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSjG;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkG;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnD;

public class AttackDamageEvaluator1_17 extends AttackDamageEvaluator {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private FastArrayList fastArrayList = new FastArrayList();
  private FastArrayList fastArrayList2 = new FastArrayList();
  public ArrayList arrayList = new ArrayList();

  public AttackDamageEvaluator1_17() {
    this.fastArrayList.matchesObject(MC_CLASSWD.MC_FIELD7B);
    this.fastArrayList.matchesObject(MC_CLASSWD.MC_FIELD8B);
    this.fastArrayList.matchesObject(MC_CLASSWD.MC_FIELD2F);
    this.fastArrayList.matchesObject(MC_CLASSWD.MC_FIELD3F);
    this.fastArrayList2.matchesObject(MC_CLASSjG.class);
  }

  @Override
  public double findDouble(Object value) {
    return MinecraftGameBridge.getDouble2(value);
  }

  @Override
  public double fromObject(Object itemStack) {
    MC_CLASS_A itemStack2;
    MC_CLASS6C item = (itemStack2 = (MC_CLASS_A) itemStack).MC_METHODlB();
    if (super.minecraftBridge.minecraftGameBridge.containsObject(itemStack2)) {
      return 1.6F;
    } else if (super.minecraftBridge.minecraftGameBridge.matchesObject22(itemStack2)) {
      return 0.66F;
    } else if (super.minecraftBridge.minecraftGameBridge.matchesObject23(itemStack2)) {
      return super.minecraftBridge.minecraftGameBridge.findFloat(itemStack2);
    } else if (item == MC_CLASSRD.MC_FIELD4F || item == MC_CLASSRD.MC_FIELD5F) {
      return 0.8F;
    } else if (item == MC_CLASSRD.MC_FIELD6F) {
      return 0.9F;
    } else if (BoundingBoxAccess.matchesObject6(item)) {
      return 1.0;
    } else if (item instanceof MC_CLASS7C) {
      return 1.1F;
    } else if (BoundingBoxAccess.matchesObject8(item)) {
      return 1.0;
    } else if (super.minecraftBridge.minecraftGameBridge.matchesObject2(itemStack2)) {
      return 1.2F;
    } else if (item == MC_CLASSRD.MC_FIELD7F || item == MC_CLASSRD.MC_FIELD8F) {
      return 1.0;
    } else if (item == MC_CLASSRD.MC_FIELD9F) {
      return 2.0;
    } else if (item == MC_CLASSRD.MC_FIELD0F) {
      return 3.0;
    } else {
      return BoundingBoxAccess.matchesObject7(item) ? 4.0 : 4.0;
    }
  }

  @Override
  public double getDouble(Object itemStack) {
    MC_CLASS_A itemStack2 = (MC_CLASS_A) itemStack;
    float floatValue = (float) MinecraftGameBridge.getDouble3(itemStack);
    int intValue;
    if (itemStack2.MC_METHODxA()
        && (intValue = MinecraftGameBridge.computeInt(13, itemStack2)) > 0) {
      floatValue = (float) (floatValue + (0.5 * intValue + 0.5));
    }

    return floatValue;
  }

  @Override
  public double createDouble(boolean flag, boolean flag2) {
    double doubleValue = 0.0;
    if (flag) {
      Iterator iterator = this.mcAA.MC_FIELDiB.MC_METHODtB().iterator();

      while (iterator.hasNext()) {
        MC_CLASSVA item;
        if ((item = (MC_CLASSVA) iterator.next()) instanceof MC_CLASSED) {
          MC_CLASSBA player = this.mcAA.MC_FIELDWA;
          MC_CLASSDA position = item.MC_METHODjB();

          double doubleValue2 = this.findDouble(player, position, false);
          if (doubleValue < doubleValue2) {
            doubleValue = doubleValue2;
          }
        } else if (item instanceof MC_CLASSkA) {
          MC_CLASSkA player2 = (MC_CLASSkA) item;
          if (!super.moduleManager.matchesObject(player2)
              && this.mcAA.MC_FIELDWA.MC_METHODsD(item) < 25.0
              && this.mcAA.MC_FIELDWA != player2) {
            double doubleValue3 = this.createDouble(item, true);
            if (doubleValue < doubleValue3) {
              doubleValue = doubleValue3;
            }
          }
        } else if (item instanceof MC_CLASSnD) {
          MC_CLASSDA vec3 = item.MC_METHODjB();
          vec3 =
              new MC_CLASSDA(
                  vec3.MC_FIELDlA, vec3.MC_FIELDmA + item.MC_METHODYE() * 0.0625, vec3.MC_FIELDnA);
          MC_CLASSBA player3 = this.mcAA.MC_FIELDWA;
          double doubleValue4 = this.computeDouble(player3, vec3, false);
          if (this.mcAA.MC_FIELDWA.MC_METHOD5C(vec3) < 225.0
              && this.mcAA.MC_METHODTB() != null
              && new ProtectedString(this.mcAA.MC_METHODTB().MC_FIELD3A)
                  .append()
                  .isValidProtectedString(StringTable.STR_HOLYWORLD)) {
            doubleValue4 = 40.0;
          }

          if (doubleValue < doubleValue4) {
            doubleValue = doubleValue4;
          }
        }
      }

      if (this.mcAA.MC_FIELDWA != null && !super.minecraftBridge.minecraftGameBridge.isReady()) {
        TargetEntityIterator targetEntityIterator =
            new TargetEntityIterator(super.moduleManager.clientSessionStateAdapter);

        while (targetEntityIterator.hasNext()) {
          MC_CLASSnA mcnA;
          MC_CLASSMA blockPos = (mcnA = targetEntityIterator.getMcnA()).MC_METHODID();
          if (!(this.mcAA.MC_FIELDWA.MC_METHODJD(
                  blockPos.MC_METHODlC(), blockPos.MC_METHODmC(), blockPos.MC_METHODnC())
              > 900.0)) {
            try {
              if (Vec3dAccess.supportsObject(mcnA)) {
                MC_CLASSBA player4 = this.mcAA.MC_FIELDWA;
                double doubleValue5 = this.createDouble(player4, blockPos, true);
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
        && BlockPosAccess.createFloat(this.mcAA.MC_FIELDWA) > 3.0F
        && (doubleValue6 = BlockPosAccess.createFloat(this.mcAA.MC_FIELDWA) * 0.5) > doubleValue) {
      doubleValue = doubleValue6;
    }

    return doubleValue;
  }

  @Override
  public double createDouble(Object minecraftValue2, boolean flag) {
    MC_CLASSkA minecraftValue = (MC_CLASSkA) minecraftValue2;
    double total = 0.0;
    MC_CLASS_A mainHandItem = minecraftValue.MC_METHOD3C();
    if (flag) {
      if (super.minecraftBridge.minecraftGameBridge.containsObject(mainHandItem)) {
        total = 0.0 + (MinecraftGameBridge.getDouble4(mainHandItem.MC_METHODlB()) + 1.0);
      }

      total *= 1.5;
    }

    int intValue;
    if (mainHandItem.MC_METHODxA()
        && (intValue = MinecraftGameBridge.computeInt(13, mainHandItem)) > 0) {
      total += 0.5 * intValue + 0.5;
    }

    A a;
    if (RegistryAccessor.containsObject(this.mcAA.MC_FIELDWA, 5)
        && (a = (A) RegistryAccessor.computeObject(this.mcAA.MC_FIELDWA, 5)) != null) {
      int sum = a.MC_METHOD_C() + 1;
      total += 3 * sum;
    }

    total = this.createDouble(this.mcAA.MC_FIELDWA, total);
    this.arrayList.clear();
    this.arrayList.add(
        (MC_CLASS_A) super.minecraftBridge.minecraftGameBridge.parseObject(this.mcAA.MC_FIELDWA));
    this.arrayList.add(
        (MC_CLASS_A) super.minecraftBridge.minecraftGameBridge.fromObject(this.mcAA.MC_FIELDWA));
    this.arrayList.add(
        (MC_CLASS_A) super.minecraftBridge.minecraftGameBridge.findObject(this.mcAA.MC_FIELDWA));
    this.arrayList.add(
        (MC_CLASS_A) super.minecraftBridge.minecraftGameBridge.getObject(this.mcAA.MC_FIELDWA));
    EnchantmentHelper enchantments = super.moduleManager.enchantmentHelper;
    ArrayList arrayList2 = this.arrayList;
    float floatValue = (float) total;
    Object value = super.minecraftBridge.equippedHandsAccess.getObject();

    return (total = enchantments.createFloat((Iterable) arrayList2, floatValue, value)) < 0.0
        ? 0.0
        : total;
  }

  public float createFloat(MC_CLASSDA vec3, MC_CLASSVA entity) {
    MC_CLASSmB boundingBox = entity.MC_METHODmB();
    double quotient = 1.0 / ((boundingBox.MC_FIELDgB - boundingBox.MC_FIELDhB) * 2.0 + 1.0);
    double quotient2 = 1.0 / ((boundingBox.MC_FIELDeB - boundingBox.MC_FIELDfB) * 2.0 + 1.0);
    double quotient3 = 1.0 / ((boundingBox.MC_FIELDqB - boundingBox.MC_FIELDrB) * 2.0 + 1.0);
    double quotient4 = (1.0 - MathHelper.getDouble4(1.0 / quotient) * quotient) / 2.0;
    double quotient5 = (1.0 - MathHelper.getDouble4(1.0 / quotient3) * quotient3) / 2.0;
    if (!(quotient < 0.0) && !(quotient2 < 0.0) && !(quotient3 < 0.0)) {
      int count = 0;
      int count2 = 0;

      for (double index = 0.0; index <= 1.0; index += quotient) {
        for (double index2 = 0.0; index2 <= 1.0; index2 += quotient2) {
          for (double index3 = 0.0; index3 <= 1.0; index3 += quotient3) {
            double doubleValue =
                MC_CLASSBD.MC_METHODJE(index, boundingBox.MC_FIELDhB, boundingBox.MC_FIELDgB);
            double doubleValue2 =
                MC_CLASSBD.MC_METHODJE(index2, boundingBox.MC_FIELDfB, boundingBox.MC_FIELDeB);
            double doubleValue3 =
                MC_CLASSBD.MC_METHODJE(index3, boundingBox.MC_FIELDrB, boundingBox.MC_FIELDqB);
            MC_CLASSDA vec32 =
                new MC_CLASSDA(doubleValue + quotient4, doubleValue2, doubleValue3 + quotient5);
            if (this.mcAA
                    .MC_FIELDiB
                    .MC_METHODnB(
                        new MC_CLASS8C(
                            vec32, vec3, MC_CLASS9C.MC_FIELDjB, MC_CLASS0C.MC_FIELDkB, entity))
                    .MC_METHODzB()
                == MC_CLASS_C.MC_FIELDtB) {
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

  public double createDouble(Object entity, Object minecraftValue2, boolean flag) {
    MC_CLASSVA livingEntity = (MC_CLASSVA) entity;
    MC_CLASSMA minecraftValue = (MC_CLASSMA) minecraftValue2;
    MC_CLASSDA vec3 =
        new MC_CLASSDA(
            minecraftValue.MC_METHODlC() + 0.5,
            minecraftValue.MC_METHODmC() + 0.5,
            minecraftValue.MC_METHODnC() + 0.5);
    MC_CLASSDA position;
    double difference = (position = livingEntity.MC_METHODjB()).MC_FIELDlA - vec3.MC_FIELDlA;
    double difference2 = position.MC_FIELDmA + livingEntity.MC_METHOD8F() - vec3.MC_FIELDmA;
    double difference3 = position.MC_FIELDnA - vec3.MC_FIELDnA;
    double doubleValue =
        MathHelper.getDouble7(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient = MathHelper.getDouble7(livingEntity.MC_METHOD7L(vec3)) / 10.0;
    if (doubleValue != 0.0) {
      double doubleValue2;
      if (flag) {
        doubleValue2 = this.createFloat(vec3, livingEntity, this.fastArrayList2, null);
      } else {
        doubleValue2 = this.createFloat(vec3, livingEntity);
      }

      double product = (1.0 - quotient) * doubleValue2;
      float floatValue;
      double doubleValue3 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 10.0 + 1.0);
      if (livingEntity instanceof MC_CLASSeA) {
        doubleValue3 = this.createFloat((MC_CLASSeA) livingEntity, floatValue, vec3);
      }

      return doubleValue3;
    } else {
      return 0.0;
    }
  }

  public double computeDouble(Object entity, Object vec3, boolean flag) {
    MC_CLASSVA livingEntity = (MC_CLASSVA) entity;
    MC_CLASSDA vec32 = (MC_CLASSDA) vec3;
    MC_CLASSDA position;
    double difference = (position = livingEntity.MC_METHODjB()).MC_FIELDlA - vec32.MC_FIELDlA;
    double difference2 = position.MC_FIELDmA - vec32.MC_FIELDmA;
    double difference3 = position.MC_FIELDnA - vec32.MC_FIELDnA;
    double doubleValue =
        MathHelper.getDouble7(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient = MathHelper.getDouble7(livingEntity.MC_METHOD7L(vec32)) / 8.0;
    if (doubleValue != 0.0) {
      double doubleValue2;
      if (flag) {
        doubleValue2 = this.createFloat(vec32, livingEntity, null, this.fastArrayList);
      } else {
        doubleValue2 = this.createFloat(vec32, livingEntity);
      }

      double product = (1.0 - quotient) * doubleValue2;
      float floatValue;
      double doubleValue3 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 8.0 + 1.0);
      if (livingEntity instanceof MC_CLASSeA) {
        doubleValue3 = this.createFloat((MC_CLASSeA) livingEntity, floatValue, vec32);
      }

      return doubleValue3;
    } else {
      return 0.0;
    }
  }

  public double findDouble(Object entity, Object vec3, boolean flag) {
    MC_CLASSVA livingEntity = (MC_CLASSVA) entity;
    MC_CLASSDA vec32 = (MC_CLASSDA) vec3;
    MC_CLASSDA position;
    double difference = (position = livingEntity.MC_METHODjB()).MC_FIELDlA - vec32.MC_FIELDlA;
    double difference2 = position.MC_FIELDmA + livingEntity.MC_METHOD8F() - vec32.MC_FIELDmA;
    double difference3 = position.MC_FIELDnA - vec32.MC_FIELDnA;
    double doubleValue =
        MathHelper.getDouble7(
            difference * difference + difference2 * difference2 + difference3 * difference3);
    double quotient = MathHelper.getDouble7(livingEntity.MC_METHOD7L(vec32)) / 12.0;
    if (doubleValue != 0.0) {
      double doubleValue2;
      if (flag) {
        doubleValue2 = this.createFloat(vec32, livingEntity, null, this.fastArrayList);
      } else {
        doubleValue2 = this.createFloat(vec32, livingEntity);
      }

      double product = (1.0 - quotient) * doubleValue2;
      float floatValue;
      double doubleValue3 =
          floatValue = (int) ((product * product + product) / 2.0 * 7.0 * 12.0 + 1.0);
      if (livingEntity instanceof MC_CLASSeA) {
        doubleValue3 = this.createFloat((MC_CLASSeA) livingEntity, floatValue, vec32);
      }

      return doubleValue3;
    } else {
      return 0.0;
    }
  }

  public float createFloat(
      MC_CLASSDA vec3,
      MC_CLASSVA entity,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList4) {
    MC_CLASSmB boundingBox = entity.MC_METHODmB();
    double quotient = 1.0 / ((boundingBox.MC_FIELDgB - boundingBox.MC_FIELDhB) * 2.0 + 1.0);
    double quotient2 = 1.0 / ((boundingBox.MC_FIELDeB - boundingBox.MC_FIELDfB) * 2.0 + 1.0);
    double quotient3 = 1.0 / ((boundingBox.MC_FIELDqB - boundingBox.MC_FIELDrB) * 2.0 + 1.0);
    double quotient4 = (1.0 - MathHelper.getDouble4(1.0 / quotient) * quotient) / 2.0;
    double quotient5 = (1.0 - MathHelper.getDouble4(1.0 / quotient3) * quotient3) / 2.0;
    if (!(quotient < 0.0) && !(quotient2 < 0.0) && !(quotient3 < 0.0)) {
      int count = 0;
      int count2 = 0;

      for (float index = 0.0F; index <= 1.0F; index = (float) (index + quotient)) {
        for (float index2 = 0.0F; index2 <= 1.0F; index2 = (float) (index2 + quotient2)) {
          for (float index3 = 0.0F; index3 <= 1.0F; index3 = (float) (index3 + quotient3)) {
            double doubleValue =
                MC_CLASSBD.MC_METHODJE(index, boundingBox.MC_FIELDhB, boundingBox.MC_FIELDgB);
            double doubleValue2 =
                MC_CLASSBD.MC_METHODJE(index2, boundingBox.MC_FIELDfB, boundingBox.MC_FIELDeB);
            double doubleValue3 =
                MC_CLASSBD.MC_METHODJE(index3, boundingBox.MC_FIELDrB, boundingBox.MC_FIELDqB);
            MC_CLASSDA vec32 =
                new MC_CLASSDA(doubleValue + quotient4, doubleValue2, doubleValue3 + quotient5);
            if (this.createC(
                        new MC_CLASS8C(
                            vec32, vec3, MC_CLASS9C.MC_FIELDjB, MC_CLASS0C.MC_FIELDkB, entity),
                        fastArrayList3,
                        fastArrayList4)
                    .MC_METHODzB()
                == MC_CLASS_C.MC_FIELDtB) {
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

  private C createC(
      MC_CLASS8C clipContext, FastArrayList fastArrayList3, FastArrayList fastArrayList4) {
    FastArrayListFunctionAdapter fastArrayListFunctionAdapter =
        new FastArrayListFunctionAdapter(super.moduleManager, fastArrayList3, fastArrayList4);
    AttackDamageEvaluatorFunction1_17 attackDamageEvaluatorFunction1_17 =
        new AttackDamageEvaluatorFunction1_17();
    return (C)
        MC_CLASSLA.MC_METHOD8L(
            clipContext.MC_METHOD1L(),
            clipContext.MC_METHOD2L(),
            clipContext,
            fastArrayListFunctionAdapter,
            attackDamageEvaluatorFunction1_17);
  }

  private float createFloat(MC_CLASSeA player, float floatValue, MC_CLASSDA vec3) {
    MC_CLASSND damageSource =
        (MC_CLASSND)
            super.moduleManager.minecraftBridge.equippedHandsAccess.createObject(
                new MC_CLASSnD(
                    this.mcAA.MC_FIELDiB, vec3.MC_FIELDlA, vec3.MC_FIELDmA, vec3.MC_FIELDnA, null),
                null);
    floatValue = this.getFloat(floatValue);
    if (player instanceof MC_CLASSkA) {
      MC_CLASSkA player2 = (MC_CLASSkA) player;
      floatValue = (float) this.createDouble(player2, floatValue);
      this.arrayList.clear();
      this.arrayList.add(
          (MC_CLASS_A) super.minecraftBridge.minecraftGameBridge.parseObject(player2));
      this.arrayList.add(
          (MC_CLASS_A) super.minecraftBridge.minecraftGameBridge.fromObject(player2));
      this.arrayList.add(
          (MC_CLASS_A) super.minecraftBridge.minecraftGameBridge.findObject(player2));
      this.arrayList.add((MC_CLASS_A) super.minecraftBridge.minecraftGameBridge.getObject(player2));
      ArrayList arrayList2 = this.arrayList;
      return MathHelper.computeFloat(
          super.moduleManager.enchantmentHelper.createFloat(
              (Iterable) arrayList2, floatValue, damageSource),
          0.0F);
    } else {
      ArrayList arrayList3 = this.arrayList;
      return super.moduleManager.enchantmentHelper.createFloat(
          (Iterable) arrayList3, floatValue, damageSource);
    }
  }

  private float getFloat(float floatValue) {
    if (this.mcAA.MC_FIELDiB.MC_METHOD9L() == MC_CLASSkG.MC_FIELD$F) {
      floatValue = 0.0F;
    }

    if (this.mcAA.MC_FIELDiB.MC_METHOD9L() == MC_CLASSkG.MC_FIELD_F) {
      floatValue = MathHelper.createFloat(floatValue / 2.0F + 1.0F, floatValue);
    }

    if (this.mcAA.MC_FIELDiB.MC_METHOD9L() == MC_CLASSkG.MC_FIELDAG) {
      floatValue = floatValue * 3.0F / 2.0F;
    }

    return floatValue;
  }

  private double createDouble(MC_CLASSkA player, double doubleValue) {
    if (RegistryAccessor.containsObject(this.mcAA.MC_FIELDWA, 11)) {
      int sum = ((A) RegistryAccessor.computeObject(this.mcAA.MC_FIELDWA, 11)).MC_METHOD_C() + 1;
      doubleValue *= 1.0 - sum * 0.2;
    }

    return doubleValue < 0.0 ? 0.0 : doubleValue;
  }
}
