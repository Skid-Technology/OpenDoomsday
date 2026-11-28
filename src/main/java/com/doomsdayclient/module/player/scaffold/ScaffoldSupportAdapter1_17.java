package com.doomsdayclient.module.player.scaffold;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS6E;
import net.minecraft.obf.MC_CLASS7E;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAD;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSZE;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSoB;

public class ScaffoldSupportAdapter1_17 {
  public ScaffoldMode1_17 scaffoldMode1_17;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private C c = null;
  public float x;
  public float y;
  public MC_CLASSmB mcmB;
  public MC_CLASSMA mcMA;
  public boolean enabled;
  public int index;
  public boolean active;
  public long address;

  public ScaffoldSupportAdapter1_17(ScaffoldMode1_17 scaffoldMode1_172) {
    this.scaffoldMode1_17 = scaffoldMode1_172;
  }

  public void update() {
    this.index = 0;
  }

  public void refresh() {
    if (this.enabled && this.index == 0) {
      this.index = 1;
    }

    if (this.mcAA.MC_FIELDWA.MC_METHODRE() && this.scaffoldMode1_17.noSprintJump.isActive()) {
      this.scaffoldMode1_17.writeBoolean(false);
    }
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDWA.MC_FIELDmB == object) {
      var movementInput = this.mcAA.MC_FIELDWA.MC_FIELDmB;
      this.active = false;
      if (this.scaffoldMode1_17.sneakDown.isActive()
          && ClientWorldEntitiesAccess.matchesObject4(movementInput)) {
        this.active = true;
        ClientWorldEntitiesAccess.applyObject4(movementInput, false);
        MC_CLASSoB input = this.mcAA.MC_FIELDWA.MC_FIELDmB;
        float product = ClientWorldEntitiesAccess.parseFloat(movementInput) * 3.3333333F;
        float product2 = ClientWorldEntitiesAccess.fromObject(movementInput) * 3.3333333F;
        ClientWorldEntitiesAccess.updateObject(input, product2, product);
      }

      if (ClientWorldEntitiesAccess.matchesObject9(movementInput)
          && ClientWorldEntitiesAccess.fromObject(movementInput) == 0.0F
          && ClientWorldEntitiesAccess.parseFloat(movementInput) == 0.0F
          && this.scaffoldMode1_17.jumpTower.isActive()) {
        this.enabled = true;
      } else {
        this.enabled = false;
      }

      if (this.index >= 4) {
        this.index = 0;
        if (this.enabled && this.matchesMcDA(this.mcAA.MC_FIELDWA.MC_METHODxB())) {
          this.mcAA.MC_FIELDWA.MC_METHOD$C();
        }
      }
    }
  }

  public void setDouble(double doubleValue) {
    MC_CLASSDA deltaMovement = this.mcAA.MC_FIELDWA.MC_METHODDC();
    this.mcAA.MC_FIELDWA.MC_METHODtG(
        deltaMovement.MC_FIELDlA, doubleValue, deltaMovement.MC_FIELDnA);
  }

  public void clearState() {
    if (this.index > 0) {
      this.index++;
    }

    if (this.index == 2) {
      this.setDouble(0.33);
    }

    if (this.index == 3) {
      this.setDouble(0.25);
    }

    this.mcMA = null;
    double x2 = this.mcAA.MC_FIELDWA.MC_METHODDC().MC_FIELDlA;
    double z = this.mcAA.MC_FIELDWA.MC_METHODDC().MC_FIELDnA;
    double doubleValue;
    if ((doubleValue = MathHelper.getDouble7(x2 * x2 + z * z))
            != this.scaffoldMode1_17.distance2.getX()
        && doubleValue != 0.0) {
      x2 *= this.scaffoldMode1_17.distance2.getX() / doubleValue;
      z *= this.scaffoldMode1_17.distance2.getX() / doubleValue;
    }

    double doubleValue2;
    MC_CLASSDA position;
    if ((int) (position = this.mcAA.MC_FIELDWA.MC_METHODxB()).MC_FIELDmA == position.MC_FIELDmA) {
      if (this.active && this.scaffoldMode1_17.isActive7()) {
        doubleValue2 = 2.0;
      } else {
        doubleValue2 = 1.0;
      }
    } else if (this.scaffoldMode1_17.isActive7()) {
      if (this.active) {
        doubleValue2 = 2.0;
      } else {
        doubleValue2 = position.MC_FIELDmA - (int) position.MC_FIELDmA;
      }
    } else {
      doubleValue2 = position.MC_FIELDmA - (int) position.MC_FIELDmA + 0.03125;
    }

    int intValue = MC_CLASSBD.MC_METHODXC(position.MC_FIELDlA);
    int intValue2 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDmA - doubleValue2);
    int intValue3 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDnA);
    int y2;
    int intValue4;
    int intValue5;
    if (this.scaffoldMode1_17.matchesInt(intValue, intValue2, intValue3)) {
      intValue4 = intValue;
      y2 = intValue2;
      intValue5 = intValue3;
    } else {
      intValue4 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDlA + x2);
      y2 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDmA - doubleValue2);
      intValue5 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDnA + z);
    }

    MC_CLASSMA mcMA2;
    if (this.scaffoldMode1_17.jumpHorizontal.isActive()
        && doubleValue > 0.05
        && (mcMA2 =
                this.createMcMA(
                    position.MC_FIELDlA, position.MC_FIELDmA + 1.0, position.MC_FIELDnA))
            != null) {
      y2 = mcMA2.MC_METHODmC();
    }

    MC_CLASS_A itemStack;
    if ((itemStack =
                (MC_CLASS_A)
                    this.scaffoldMode1_17.moduleManager.minecraftBridge.minecraftGameBridge
                        .createObject())
            != null
        && itemStack.MC_METHODlB() != null
        && itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELD7D) {
      y2 = (int) MathHelper.getLong(position.MC_FIELDmA);
    }

    this.c = null;
    this.mcMA = null;
    this.mcmB = this.getMcmB();
    if (this.mcmB != null) {
      MC_CLASSDA mcDA = this.getMcDA(this.mcmB);
      if (this.active && this.scaffoldMode1_17.isActive7()) {
        MC_CLASSDA mcDA2 = this.createMcDA(mcDA, 0.0, -1.0, 0.0);
        if (this.mcAA.MC_FIELDiB.MC_METHODqC(
                new MC_CLASSMA(
                    MC_CLASSBD.MC_METHODXC(mcDA2.MC_FIELDlA),
                    MC_CLASSBD.MC_METHODXC(mcDA2.MC_FIELDmA),
                    MC_CLASSBD.MC_METHODXC(mcDA2.MC_FIELDnA)))
            != MC_CLASSWD.MC_FIELD$C.MC_METHODVG()) {
          mcDA = mcDA2;
        }
      }

      double difference = intValue4 + 0.5 - mcDA.MC_FIELDlA;
      double difference2 = intValue5 + 0.5 - mcDA.MC_FIELDnA;
      double doubleValue3;
      if ((doubleValue3 =
              MathHelper.getDouble7(difference * difference + difference2 * difference2))
          != 0.0) {
        double quotient = difference / doubleValue3;
        double quotient2 = difference2 / doubleValue3;
        double total = mcDA.MC_FIELDlA;
        double total2 = mcDA.MC_FIELDnA;

        while (true) {
          total += quotient;
          total2 += quotient2;
          double difference3 = total - mcDA.MC_FIELDlA;
          double difference4 = total2 - mcDA.MC_FIELDnA;
          if (MathHelper.getDouble7(difference3 * difference3 + difference4 * difference4)
              > doubleValue3) {
            break;
          }

          int intValue6 = MC_CLASSBD.MC_METHODXC(total);
          int intValue7 = MC_CLASSBD.MC_METHODXC(total2);
          if (this.scaffoldMode1_17.matchesInt(intValue6, y2, intValue7)) {
            this.c = this.createC(intValue6, y2, intValue7, mcDA);
            if (this.c != null) {
              MC_CLASSMA blockPos = this.c.MC_METHODpC().MC_METHODdB(this.c.MC_METHODtC());
              if (this.scaffoldMode1_17.matchesInt(
                  blockPos.MC_METHODlC(), blockPos.MC_METHODmC(), blockPos.MC_METHODnC())) {
                this.mcMA = new MC_CLASSMA(intValue6, y2, intValue7);
                break;
              }
            }
          }
        }
      } else {
        this.c = this.createC(intValue4, y2, intValue5, mcDA);
        if (this.c != null) {
          this.mcMA = new MC_CLASSMA(intValue4, y2, intValue5);
        }
      }
    } else if (this.scaffoldMode1_17.matchesInt(intValue4, y2, intValue5)) {
      this.c = this.createC(intValue4, y2, intValue5, null);
      if (this.c != null) {
        this.mcMA = new MC_CLASSMA(intValue4, y2, intValue5);
      }
    }

    this.x = this.mcAA.MC_FIELDWA.MC_METHODfB();
    this.y = this.mcAA.MC_FIELDWA.MC_METHODgB();
    if (this.c != null) {
      MC_CLASSDA mcDA3 = this.getMcDA(this.c);
      MC_CLASSDA vec3 =
          new MC_CLASSDA(
              position.MC_FIELDlA,
              position.MC_FIELDmA + this.mcAA.MC_FIELDWA.MC_METHODrB(),
              position.MC_FIELDnA);
      this.mcAA.MC_FIELDiB.MC_METHODnB(
          new MC_CLASS8C(
              vec3, mcDA3, MC_CLASS9C.MC_FIELDGC, MC_CLASS0C.MC_FIELDkB, this.mcAA.MC_FIELDWA));
      float[] floatArray = this.getFloatArray(mcDA3);
      this.mcAA.MC_FIELDWA.MC_METHODpB(floatArray[0]);
      this.mcAA.MC_FIELDWA.MC_METHODqB(floatArray[1]);
    }
  }

  public Object createObject(Object value, Object motionVector2) {
    if (value != this.mcAA.MC_FIELDWA) {
      return motionVector2;
    } else if (!this.scaffoldMode1_17.safeWalk.isActive()) {
      return motionVector2;
    } else if (!this.scaffoldMode1_17.isActive7()) {
      return motionVector2;
    } else {
      MC_CLASSDA motionVector = (MC_CLASSDA) motionVector2;
      double x2 = motionVector.MC_FIELDlA;
      double y2 = motionVector.MC_FIELDmA;
      double z = motionVector.MC_FIELDnA;
      byte byteValue = 0;

      byte byteValue2;
      for (byteValue2 = 0;
          x2 != 0.0
              && !this.matchesMcVA(
                  this.mcAA.MC_FIELDWA,
                  this.mcAA.MC_FIELDWA.MC_METHOD7F().MC_METHODOE(x2, -1.25, 0.0));
          byteValue = 1) {
        if (x2 < 0.05 && x2 >= -0.05) {
          x2 = 0.0;
        } else if (x2 > 0.0) {
          x2 -= 0.05;
        } else {
          x2 += 0.05;
        }
      }

      for (;
          z != 0.0
              && !this.matchesMcVA(
                  this.mcAA.MC_FIELDWA,
                  this.mcAA.MC_FIELDWA.MC_METHOD7F().MC_METHODOE(0.0, -1.25, z));
          byteValue2 = 1) {
        if (z < 0.05 && z >= -0.05) {
          z = 0.0;
        } else if (z > 0.0) {
          z -= 0.05;
        } else {
          z += 0.05;
        }
      }

      while (x2 != 0.0
          && z != 0.0
          && !this.matchesMcVA(
              this.mcAA.MC_FIELDWA, this.mcAA.MC_FIELDWA.MC_METHOD7F().MC_METHODOE(x2, -1.25, z))) {
        if (x2 < 0.05 && x2 >= -0.05) {
          x2 = 0.0;
        } else if (x2 > 0.0) {
          x2 -= 0.05;
        } else {
          x2 += 0.05;
        }

        if (z < 0.05 && z >= -0.05) {
          z = 0.0;
        } else if (z > 0.0) {
          z -= 0.05;
        } else {
          z += 0.05;
        }

        byteValue = 1;
        byteValue2 = 1;
      }

      return byteValue == 0 && byteValue2 == 0 ? motionVector2 : new MC_CLASSDA(x2, y2, z);
    }
  }

  public void applyObject(Object poseStack) {
    DrawContextHelper.initialize3();
    DrawContextHelper.initialize4();
    DrawContextHelper.initialize6();
    MC_CLASSMA blockPos = null;
    MC_CLASSMA blockPos2 = null;
    if (this.c != null) {
      blockPos = this.c.MC_METHODpC();
      blockPos2 = this.c.MC_METHODpC().MC_METHODdB(this.c.MC_METHODtC());
    }

    MC_CLASSGA poseStack2 = (MC_CLASSGA) poseStack;
    boolean flag = this.mcMA != null && this.mcMA.MC_METHODyC(blockPos2);
    if (this.mcMA != null) {
      if (flag) {
        DrawContextHelper.updateFloat(1.0F, 1.0F, 0.0F, 1.0F);
        this.applyMcGA(
            poseStack2, this.mcMA.MC_METHODlC(), this.mcMA.MC_METHODmC(), this.mcMA.MC_METHODnC());
      } else {
        DrawContextHelper.updateFloat(0.0F, 1.0F, 0.0F, 1.0F);
        this.applyMcGA(
            poseStack2, this.mcMA.MC_METHODlC(), this.mcMA.MC_METHODmC(), this.mcMA.MC_METHODnC());
      }
    }

    if (this.c != null) {
      DrawContextHelper.updateFloat(1.0F, 0.0F, 0.0F, 1.0F);
      this.applyMcGA(
          poseStack2, blockPos.MC_METHODlC(), blockPos.MC_METHODmC(), blockPos.MC_METHODnC());
      if (!flag) {
        DrawContextHelper.updateFloat(0.0F, 0.0F, 1.0F, 1.0F);
        this.applyMcGA(
            poseStack2, blockPos2.MC_METHODlC(), blockPos2.MC_METHODmC(), blockPos2.MC_METHODnC());
      }
    }
  }

  public void applyMcGA(MC_CLASSGA poseStack, int intValue, int intValue2, int intValue3) {
    this.applyMcGA(
        poseStack, intValue, intValue2, intValue3, intValue + 1, intValue2 + 1, intValue3 + 1);
  }

  public void applyMcGA(
      MC_CLASSGA poseStack,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    MC_CLASSDA position = this.mcAA.MC_METHODDI().MC_FIELD8D.MC_METHODEI();
  }

  public void reset2() {
    this.mcAA.MC_FIELDWA.MC_METHODpB(this.x);
    this.mcAA.MC_FIELDWA.MC_METHODqB(this.y);
    if (this.c != null
        && (DoomsDay.getLong() - this.address > this.scaffoldMode1_17.delay.getIndex()
            || this.scaffoldMode1_17.delay.getIndex() <= 40)) {
      this.address = DoomsDay.getLong();
      this.scaffoldMode1_17.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
          this.scaffoldMode1_17, this.c);
    }
  }

  private float[] getFloatArray(MC_CLASSDA vec3) {
    double z = vec3.MC_FIELDnA;
    double y2 = vec3.MC_FIELDmA;
    double x2 = vec3.MC_FIELDlA;
    return this.createFloatArray(x2, y2, z);
  }

  private float[] createFloatArray(double doubleValue, double doubleValue2, double doubleValue3) {
    MC_CLASSDA position = this.mcAA.MC_FIELDWA.MC_METHODxB();
    double difference = doubleValue - position.MC_FIELDlA;
    double difference2 = doubleValue2 - (position.MC_FIELDmA + this.mcAA.MC_FIELDWA.MC_METHODrB());
    double doubleValue4;
    float floatValue =
        (float)
            (MathHelper.findDouble(doubleValue4 = doubleValue3 - position.MC_FIELDnA, difference)
                    * 180.0
                    / Math.PI
                - 90.0);
    float floatValue2 =
        (float)
            (-MathHelper.lookupDouble(
                MathHelper.getDouble8(
                    difference2
                        / MathHelper.getDouble7(
                            doubleValue4 * doubleValue4 + difference * difference))));
    return new float[] {floatValue, floatValue2};
  }

  public MC_CLASSDA getMcDA(MC_CLASSAD c2) {
    C c3;
    MC_CLASSaA direction = (c3 = (C) c2).MC_METHODtC();
    int x2 = c3.MC_METHODpC().MC_METHODlC();
    int y2 = c3.MC_METHODpC().MC_METHODmC();
    int z = c3.MC_METHODpC().MC_METHODnC();
    if (direction == MC_CLASSaA.MC_FIELDEC) {
      return new MC_CLASSDA(x2 + 0.5, y2 + 0.99, z + 0.5);
    } else if (direction == MC_CLASSaA.MC_FIELDDC) {
      return new MC_CLASSDA(x2 + 0.5, y2 + 0.99, z);
    } else if (direction == MC_CLASSaA.MC_FIELDCC) {
      return new MC_CLASSDA(x2 + 0.5, y2 + 0.99, z + 1);
    } else if (direction == MC_CLASSaA.MC_FIELDBC) {
      return new MC_CLASSDA(x2, y2 + 0.99, z + 0.5);
    } else if (direction == MC_CLASSaA.MC_FIELDAC) {
      return new MC_CLASSDA(x2 + 1, y2 + 0.99, z + 0.5);
    } else {
      return direction == MC_CLASSaA.MC_FIELDFC ? new MC_CLASSDA(x2 + 0.5, y2, z + 0.5) : null;
    }
  }

  private C createC(int intValue, int intValue2, int intValue3, MC_CLASSDA vec3) {
    MC_CLASSDA vec32 = new MC_CLASSDA(intValue + 0.5, intValue2 + 0.75, intValue3 + 0.5);
    if (vec3 == null) {
      MC_CLASSMA mcMA2;
      if ((mcMA2 = this.getMcMA()) == null) {
        return null;
      }

      MC_CLASSmB aabb;
      if ((aabb =
              (MC_CLASSmB)
                  this.scaffoldMode1_17.moduleManager.minecraftBridge.minecraftGameBridge
                      .getObject5(mcMA2))
          != null) {
        double difference = aabb.MC_FIELDgB - aabb.MC_FIELDhB;
        double difference2 = aabb.MC_FIELDeB - aabb.MC_FIELDfB;
        double difference3 = aabb.MC_FIELDqB - aabb.MC_FIELDrB;
        double sum = mcMA2.MC_METHODlC() + difference / 2.0;
        double sum2 = mcMA2.MC_METHODmC() + difference2 / 2.0;
        double sum3 = mcMA2.MC_METHODnC() + difference3 / 2.0;
        MC_CLASSDA vec33 = new MC_CLASSDA(sum, sum2, sum3);
        return this.mcAA.MC_FIELDiB.MC_METHODnB(
            new MC_CLASS8C(
                vec32, vec33, MC_CLASS9C.MC_FIELDGC, MC_CLASS0C.MC_FIELDkB, this.mcAA.MC_FIELDWA));
      }
    }

    if (MC_CLASSBD.MC_METHODFI(intValue2) == MC_CLASSBD.MC_METHODXC(vec3.MC_FIELDmA)) {
      vec32 = new MC_CLASSDA(intValue + 0.5, vec3.MC_FIELDmA + 0.03125, intValue3 + 0.5);
    }

    return vec32.MC_METHODQE(vec3) < 0.25
        ? null
        : this.mcAA.MC_FIELDiB.MC_METHODnB(
            new MC_CLASS8C(
                vec32, vec3, MC_CLASS9C.MC_FIELDGC, MC_CLASS0C.MC_FIELDkB, this.mcAA.MC_FIELDWA));
  }

  public MC_CLASSmB getMcmB() {
    Iterator iterator =
        this.createIterator(
            this.mcAA.MC_FIELDWA, this.mcAA.MC_FIELDWA.MC_METHOD7F().MC_METHODOE(0.0, -0.999, 0.0));
    ArrayList<MC_CLASSmB> items = new ArrayList();

    MC_CLASSmB aabb;
    while (iterator.hasNext()) {
      for (int index2 = (int) (aabb = ((MC_CLASSOA) iterator.next()).MC_METHOD7G()).MC_FIELDhB;
          index2 <= aabb.MC_FIELDgB;
          index2++) {
        for (int index3 = (int) aabb.MC_FIELDrB; index3 <= aabb.MC_FIELDqB; index3++) {
          for (int index4 = (int) aabb.MC_FIELDfB; index4 <= aabb.MC_FIELDeB; index4++) {
            MC_CLASSMA blockPos = new MC_CLASSMA(index2, index4, index3);
            MC_CLASSOA collisionShape;
            if ((collisionShape =
                    this.mcAA
                        .MC_FIELDiB
                        .MC_METHODqC(blockPos)
                        .MC_METHODGI(this.mcAA.MC_FIELDiB, blockPos))
                != MC_CLASSZE.MC_METHODHI()) {
              items.add(collisionShape.MC_METHOD7G().MC_METHODcE(blockPos));
            }
          }
        }
      }
    }

    MC_CLASSmB mcmB2 = null;
    double doubleValue = 100.0;

    for (MC_CLASSmB aabb2 : items) {
      double doubleValue2;
      double doubleValue3;
      MC_CLASSaB block;
      double doubleValue4;
      if ((block =
                  this.mcAA
                      .MC_FIELDiB
                      .MC_METHODqC(
                          new MC_CLASSMA(
                              MC_CLASSBD.MC_METHODXC(aabb2.MC_FIELDhB),
                              MC_CLASSBD.MC_METHODXC(aabb2.MC_FIELDfB),
                              MC_CLASSBD.MC_METHODXC(aabb2.MC_FIELDrB)))
                      .MC_METHODiC())
              == null
          || !(block instanceof MC_CLASS6E) && !(block instanceof MC_CLASS7E)) {
        double difference = aabb2.MC_FIELDgB - aabb2.MC_FIELDhB;
        double difference2 = aabb2.MC_FIELDeB - aabb2.MC_FIELDfB;
        double difference3 = aabb2.MC_FIELDqB - aabb2.MC_FIELDrB;
        doubleValue4 = aabb2.MC_FIELDhB + difference / 2.0;
        doubleValue2 = aabb2.MC_FIELDfB + difference2 / 2.0;
        doubleValue3 = aabb2.MC_FIELDrB + difference3 / 2.0;
      } else {
        doubleValue4 = MC_CLASSBD.MC_METHODXC(aabb2.MC_FIELDhB) + 0.5;
        doubleValue2 = MC_CLASSBD.MC_METHODXC(aabb2.MC_FIELDfB) + 0.5;
        doubleValue3 = MC_CLASSBD.MC_METHODXC(aabb2.MC_FIELDrB) + 0.5;
      }

      double doubleValue5;
      if ((doubleValue5 =
              MathHelper.getDouble7(
                  this.mcAA.MC_FIELDWA.MC_METHODJD(doubleValue4, doubleValue2, doubleValue3)))
          < doubleValue) {
        doubleValue = doubleValue5;
        if (!(block instanceof MC_CLASS6E) && !(block instanceof MC_CLASS7E)) {
          mcmB2 = aabb2;
        } else {
          mcmB2 =
              new MC_CLASSmB(
                  aabb2.MC_FIELDhB,
                  aabb2.MC_FIELDfB,
                  aabb2.MC_FIELDrB,
                  aabb2.MC_FIELDhB + 1.0,
                  aabb2.MC_FIELDfB + 1.0,
                  aabb2.MC_FIELDrB + 1.0);
        }
      }
    }

    return mcmB2;
  }

  private MC_CLASSMA createMcMA(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = doubleValue - 4.5;
    double count = doubleValue + 4.5;
    double difference2 = doubleValue2 - 4.5;
    double count2 = doubleValue2 - 1.0;
    double difference3 = doubleValue3 - 4.5;
    double count3 = doubleValue3 + 4.5;
    double doubleValue4 = 5.5;
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    byte byteValue = 0;

    for (double index2 = difference; index2 <= count; index2++) {
      for (double index3 = difference2; index3 <= count2; index3++) {
        for (double index4 = difference3; index4 <= count3; index4++) {
          int intValue4 = MC_CLASSBD.MC_METHODXC(index2);
          int intValue5 = MC_CLASSBD.MC_METHODXC(index3);
          int intValue6 = MC_CLASSBD.MC_METHODXC(index4);
          double doubleValue5;
          if (this.mcAA.MC_FIELDiB.MC_METHODqC(new MC_CLASSMA(intValue4, intValue5, intValue6))
                  != MC_CLASSWD.MC_FIELD$C.MC_METHODVG()
              && (doubleValue5 =
                      this.createDouble(intValue4 + 0.5, intValue5 + 0.5, intValue6 + 0.5))
                  <= doubleValue4) {
            byteValue = 1;
            doubleValue4 = doubleValue5;
            intValue = intValue4;
            intValue2 = intValue5;
            intValue3 = intValue6;
          }
        }
      }
    }

    return byteValue != 0 ? new MC_CLASSMA(intValue, intValue2, intValue3) : null;
  }

  private MC_CLASSMA getMcMA() {
    MC_CLASSDA position = this.mcAA.MC_FIELDWA.MC_METHODxB();
    return this.createMcMA(position.MC_FIELDlA, position.MC_FIELDmA, position.MC_FIELDnA);
  }

  public double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    MC_CLASSDA position;
    double difference = (position = this.mcAA.MC_FIELDWA.MC_METHODxB()).MC_FIELDlA - doubleValue;
    double difference2 = position.MC_FIELDmA - doubleValue2;
    double difference3 = position.MC_FIELDnA - doubleValue3;
    return MathHelper.getDouble7(
        difference * difference + difference2 * difference2 + difference3 * difference3);
  }

  public MC_CLASSDA getMcDA(MC_CLASSmB aabb) {
    return new MC_CLASSDA(
        aabb.MC_FIELDhB + (aabb.MC_FIELDgB - aabb.MC_FIELDhB) * 0.5,
        aabb.MC_FIELDfB + (aabb.MC_FIELDeB - aabb.MC_FIELDfB) * 0.5,
        aabb.MC_FIELDrB + (aabb.MC_FIELDqB - aabb.MC_FIELDrB) * 0.5);
  }

  public MC_CLASSDA createMcDA(
      MC_CLASSDA vec3, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSDA(
        vec3.MC_FIELDlA + doubleValue,
        vec3.MC_FIELDmA + doubleValue2,
        vec3.MC_FIELDnA + doubleValue3);
  }

  public boolean matchesMcDA(MC_CLASSDA vec3) {
    return this.matchesDouble(vec3.MC_FIELDlA, vec3.MC_FIELDmA, vec3.MC_FIELDnA);
  }

  public boolean matchesDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    MC_CLASSDA position = this.mcAA.MC_FIELDWA.MC_METHODxB();
    double x2 = doubleValue - position.MC_FIELDlA;
    double difference = doubleValue2 - position.MC_FIELDmA;
    double z = doubleValue3 - position.MC_FIELDnA;
    return this.scaffoldMode1_17.moduleManager.minecraftBridge.attackInteractionHandler
        .matchesObject(
            this.mcAA.MC_FIELDWA,
            this.mcAA.MC_FIELDWA.MC_METHOD7F().MC_METHODOE(x2, difference - 1.0E-4, z));
  }

  public boolean matchesMcVA(MC_CLASSVA entity, MC_CLASSmB aabb) {
    return this.scaffoldMode1_17.moduleManager.minecraftBridge.attackInteractionHandler
        .matchesObject(entity, aabb);
  }

  public Iterator createIterator(MC_CLASSVA entity, MC_CLASSmB aabb) {
    return ((Iterable)
            this.scaffoldMode1_17.moduleManager.minecraftBridge.attackInteractionHandler
                .createObject(entity, aabb))
        .iterator();
  }
}
