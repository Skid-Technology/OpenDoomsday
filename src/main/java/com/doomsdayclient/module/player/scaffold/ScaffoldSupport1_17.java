package com.doomsdayclient.module.player.scaffold;

import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAD;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSoB;

public class ScaffoldSupport1_17 {
  public ScaffoldMode1_17 scaffoldMode1_17;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public float x;
  public float y;
  public float z;
  public int index;
  public float width;
  public int count;
  public float height;
  public int size;
  private C c = null;
  public boolean enabled;
  public boolean active;
  public boolean visible;
  public boolean initialized;
  public int length;
  public float yaw;
  public boolean running;
  public boolean loaded;
  public int capacity;
  public float pitch;

  public ScaffoldSupport1_17(ScaffoldMode1_17 scaffoldMode1_172) {
    this.scaffoldMode1_17 = scaffoldMode1_172;
  }

  public boolean matchesBoolean(boolean flag) {
    if (this.scaffoldMode1_17.noSprint.isActive()) {
      return false;
    } else if (this.scaffoldMode1_17.diagonalNoSprint.isActive()
        && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDWA.MC_METHODfB())) > 30.0F) {
      return false;
    } else {
      return ((this.height == 0.0F && this.scaffoldMode1_17.isActive7()) && (flag));
    }
  }

  public boolean isActive() {
    MC_CLASSoB input = this.mcAA.MC_FIELDWA.MC_FIELDmB;
    float yRot = this.mcAA.MC_FIELDWA.MC_METHODfB();
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(input, yRot))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    return (this.getMcDA(new MC_CLASSDA(doubleValue, doubleValue2, doubleValue3)) != null);
  }

  public MC_CLASSDA getMcDA(MC_CLASSDA vec3) {
    if (!this.scaffoldMode1_17.isActive7()) {
      return null;
    } else {
      double x2 = vec3.MC_FIELDlA;
      double y2 = vec3.MC_FIELDmA;
      double z2 = vec3.MC_FIELDnA;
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
          z2 != 0.0
              && !this.matchesMcVA(
                  this.mcAA.MC_FIELDWA,
                  this.mcAA.MC_FIELDWA.MC_METHOD7F().MC_METHODOE(0.0, -1.25, z2));
          byteValue2 = 1) {
        if (z2 < 0.05 && z2 >= -0.05) {
          z2 = 0.0;
        } else if (z2 > 0.0) {
          z2 -= 0.05;
        } else {
          z2 += 0.05;
        }
      }

      while (x2 != 0.0
          && z2 != 0.0
          && !this.matchesMcVA(
              this.mcAA.MC_FIELDWA,
              this.mcAA.MC_FIELDWA.MC_METHOD7F().MC_METHODOE(x2, -1.25, z2))) {
        if (x2 < 0.05 && x2 >= -0.05) {
          x2 = 0.0;
        } else if (x2 > 0.0) {
          x2 -= 0.05;
        } else {
          x2 += 0.05;
        }

        if (z2 < 0.05 && z2 >= -0.05) {
          z2 = 0.0;
        } else if (z2 > 0.0) {
          z2 -= 0.05;
        } else {
          z2 += 0.05;
        }

        byteValue = 1;
        byteValue2 = 1;
      }

      return byteValue == 0 && byteValue2 == 0 ? null : new MC_CLASSDA(x2, y2, z2);
    }
  }

  public Object createObject(Object mcDA, Object vec3) {
    if (mcDA != this.mcAA.MC_FIELDWA) {
      return vec3;
    } else if ((mcDA = this.getMcDA((MC_CLASSDA) vec3)) != null) {
      this.initialized = true;
      return mcDA;
    } else {
      return vec3;
    }
  }

  public void execute() {
    if (this.mcAA.MC_FIELDWA.MC_METHODRE()) {
      this.scaffoldMode1_17.writeBoolean(false);
    }
  }

  public boolean isValid() {
    if (this.scaffoldMode1_17.noSprint.isActive()) {
      return true;
    } else {
      return (this.scaffoldMode1_17.diagonalNoSprint.isActive()
          && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDWA.MC_METHODfB())) > 30.0F);
    }
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDWA.MC_FIELDmB == object) {
      if (this.isValid()) {
        this.scaffoldMode1_17.writeBoolean(false);
      }

      var playerPosition = this.mcAA.MC_FIELDWA.MC_METHODxB();
      MC_CLASSBD.MC_METHODXC(playerPosition.MC_FIELDlA);
      MC_CLASSBD.MC_METHODXC(playerPosition.MC_FIELDmA - 1.0);
      MC_CLASSBD.MC_METHODXC(playerPosition.MC_FIELDnA);
      if (this.initialized) {
        this.length++;
      } else {
        this.length = 0;
      }

      if (this.c != null
          && (this.length > 0
                  && this.scaffoldMode1_17.ticks > this.scaffoldMode1_17.placeDelay.getIndex()
              || !this.scaffoldMode1_17.isActive7())) {
        this.scaffoldMode1_17.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
            this.scaffoldMode1_17, this.c);
      }

      this.scaffoldMode1_17.ticks++;
      this.clearState();
      this.refresh();
      this.initialized = false;
      if (this.height != 0.0F) {
        this.scaffoldMode1_17.writeBoolean(false);
      }

      this.scaffoldMode1_17.writeBoolean(this.matchesBoolean(this.mcAA.MC_FIELDWA.MC_METHODRE()));
    }
  }

  public void update() {
    ProbeUtil probeUtil = new ProbeUtil();
    this.z = (probeUtil.getFloat() - 0.5F) * 3.5F;
    this.index++;
    if (this.index >= 5) {
      this.z = -this.width;
      this.index = 0;
    }

    this.width = this.width + this.z;
    this.mcAA.MC_FIELDWA.MC_METHODpB(this.mcAA.MC_FIELDWA.MC_METHODfB() + this.z);
  }

  public boolean matchesMcMA(
      MC_CLASSMA blockPos, double doubleValue, double doubleValue2, double doubleValue3) {
    if (this.isValid()) {
      this.height = 180.0F;
      return true;
    } else {
      float floatValue;
      if ((floatValue = ClientWorldEntitiesAccess.fromObject(this.mcAA.MC_FIELDWA.MC_FIELDmB))
          >= 0.0F) {
        this.height = 180.0F;
        if (this.createScaffoldPlaceResul(
                        doubleValue,
                        doubleValue2 + this.mcAA.MC_FIELDWA.MC_METHODrB(),
                        doubleValue3,
                        this.mcAA.MC_FIELDWA.MC_METHODfB() - this.height,
                        this.mcAA.MC_FIELDWA.MC_METHODgB(),
                        blockPos)
                    .object
                != null
            && floatValue != 0.0F) {
          return true;
        } else if (this.createScaffoldPlaceResul(
                        doubleValue,
                        doubleValue2 + this.mcAA.MC_FIELDWA.MC_METHODrB(),
                        doubleValue3,
                        this.mcAA.MC_FIELDWA.MC_METHODfB() - this.height,
                        this.mcAA.MC_FIELDWA.MC_METHODgB(),
                        blockPos)
                    .object
                != null
            && floatValue != 0.0F) {
          return true;
        } else {
          this.height = 0.0F;
          return false;
        }
      } else {
        this.height = 0.0F;
        return false;
      }
    }
  }

  public void refresh() {
    MC_CLASSoB input = this.mcAA.MC_FIELDWA.MC_FIELDmB;
    float yRot = this.mcAA.MC_FIELDWA.MC_METHODfB();
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(input, yRot))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    if (this.getMcDA(new MC_CLASSDA(doubleValue, doubleValue2, doubleValue3)) != null) {
      if (!ClientWorldEntitiesAccess.matchesObject4(this.mcAA.MC_FIELDWA.MC_FIELDmB)) {
        ClientWorldEntitiesAccess.applyObject4(this.mcAA.MC_FIELDWA.MC_FIELDmB, true);
        if (this.scaffoldMode1_17.fastSneak.isActive()) {
          MC_CLASSoB input2 = this.mcAA.MC_FIELDWA.MC_FIELDmB;
          float product =
              ClientWorldEntitiesAccess.parseFloat(this.mcAA.MC_FIELDWA.MC_FIELDmB) * 0.52F;
          float product2 =
              ClientWorldEntitiesAccess.fromObject(this.mcAA.MC_FIELDWA.MC_FIELDmB) * 0.52F;
          ClientWorldEntitiesAccess.updateObject(input2, product2, product);
        } else {
          MC_CLASSoB input3 = this.mcAA.MC_FIELDWA.MC_FIELDmB;
          float product3 =
              ClientWorldEntitiesAccess.parseFloat(this.mcAA.MC_FIELDWA.MC_FIELDmB) * 0.3F;
          float product4 =
              ClientWorldEntitiesAccess.fromObject(this.mcAA.MC_FIELDWA.MC_FIELDmB) * 0.3F;
          ClientWorldEntitiesAccess.updateObject(input3, product4, product3);
        }
      }

      if (this.scaffoldMode1_17.doubleSneak.isActive()) {
        this.loaded = true;
      } else {
        this.loaded = false;
      }
    } else {
      if (this.loaded
          && !ClientWorldEntitiesAccess.matchesObject4(this.mcAA.MC_FIELDWA.MC_FIELDmB)) {
        ClientWorldEntitiesAccess.applyObject4(this.mcAA.MC_FIELDWA.MC_FIELDmB, true);
        MC_CLASSoB input4 = this.mcAA.MC_FIELDWA.MC_FIELDmB;
        float product5 =
            ClientWorldEntitiesAccess.parseFloat(this.mcAA.MC_FIELDWA.MC_FIELDmB) * 0.3F;
        float product6 =
            ClientWorldEntitiesAccess.fromObject(this.mcAA.MC_FIELDWA.MC_FIELDmB) * 0.3F;
        ClientWorldEntitiesAccess.updateObject(input4, product6, product5);
        this.loaded = false;
      }
    }
  }

  public void clearState() {
    this.yaw = 0.0F;
    MC_CLASSoB clientInput = this.mcAA.MC_FIELDWA.MC_FIELDmB;
    float yRot = this.mcAA.MC_FIELDWA.MC_METHODfB();

    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(clientInput, yRot))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    MC_CLASSDA position;
    double sum = (position = this.mcAA.MC_FIELDWA.MC_METHODxB()).MC_FIELDlA + doubleValue;
    double y2 = position.MC_FIELDmA;
    double sum2 = position.MC_FIELDnA + doubleValue3;
    MC_CLASSoB input = this.mcAA.MC_FIELDWA.MC_FIELDmB;
    float yRot2 = this.mcAA.MC_FIELDWA.MC_METHODfB();
    this.createDoubleArray(input, yRot2, sum, y2, sum2, doubleValue, doubleValue2, doubleValue3);
    double doubleValue4 = doubleArray[0];
    double doubleValue5 = doubleArray[1];
    double doubleValue6 = doubleArray[2];
    double sum3 = sum + doubleValue4;
    double y3 = position.MC_FIELDmA;
    double sum4 = sum2 + doubleValue6;
    int intValue = MC_CLASSBD.MC_METHODXC(sum);
    int intValue2 = (int) MathHelper.getLong(y2 - 1.0);
    int intValue3 = MC_CLASSBD.MC_METHODXC(sum2);
    MC_CLASSMA blockPos = new MC_CLASSMA(intValue, intValue2, intValue3);
    int intValue4 = MC_CLASSBD.MC_METHODXC(sum3);
    int intValue5 = (int) MathHelper.getLong(y3 - 1.0);
    int intValue6 = MC_CLASSBD.MC_METHODXC(sum4);
    MC_CLASSMA blockPos2 = new MC_CLASSMA(intValue4, intValue5, intValue6);
    this.height = 0.0F;
    this.z = 0.0F;
    byte byteValue = 1;
    if (this.running) {
      if ((this.scaffoldMode1_17.matchesInt(intValue, intValue2, intValue3) || this.isValid())
          && this.matchesMcMA(blockPos, sum, y2, sum2)) {
        this.update();
        byteValue = 0;
      }

      if (byteValue != 0
          && this.scaffoldMode1_17.doublePredict.isActive()
          && this.scaffoldMode1_17.matchesInt(intValue4, intValue5, intValue6)
          && this.matchesMcMA(blockPos2, sum3, y3, sum4)) {
        this.update();
        byteValue = 0;
      }
    }

    if (byteValue != 0) {
      MC_CLASSDA deltaMovement;
      MathHelper.getDouble7(
          (deltaMovement = this.mcAA.MC_FIELDWA.MC_METHODDC()).MC_FIELDlA * deltaMovement.MC_FIELDlA
              + deltaMovement.MC_FIELDnA * deltaMovement.MC_FIELDnA);
      if (ClientWorldEntitiesAccess.fromObject(this.mcAA.MC_FIELDWA.MC_FIELDmB) >= 0.0F
          && ClientWorldEntitiesAccess.parseFloat(this.mcAA.MC_FIELDWA.MC_FIELDmB) == 0.0F) {
        this.yaw = -45.0F;
        this.mcAA.MC_FIELDWA.MC_METHODpB(this.mcAA.MC_FIELDWA.MC_METHODfB() - 45.0F);
        MC_CLASSoB input2 = this.mcAA.MC_FIELDWA.MC_FIELDmB;
        float floatValue = -ClientWorldEntitiesAccess.parseFloat(this.mcAA.MC_FIELDWA.MC_FIELDmB);
        float floatValue2 = ClientWorldEntitiesAccess.fromObject(this.mcAA.MC_FIELDWA.MC_FIELDmB);
        ClientWorldEntitiesAccess.updateObject(input2, floatValue2, floatValue);
        byteValue = 0;
        this.update();
      }
    }

    this.running = false;
    if (byteValue == 0) {
      this.running = true;
    }
  }

  public boolean matchesDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      MC_CLASSMA blockPos,
      boolean flag) {
    float[] floatValues;
    ScaffoldPlaceResult[] scaffoldPlaceResults =
        new ScaffoldPlaceResult
            [(floatValues =
                    new float[] {0.0F, 90.0F, -90.0F, -180.0F, 45.0F, -45.0F, 135.0F, -135.0F})
                .length];

    for (int floatValueIndex = 0; floatValueIndex < floatValues.length; floatValueIndex++) {
      float height2 = this.height + floatValues[floatValueIndex];
      ScaffoldPlaceResult scaffoldPlaceResul;
      if ((scaffoldPlaceResul = scaffoldPlaceResults[floatValueIndex]) == null) {
        scaffoldPlaceResul =
            this.createScaffoldPlaceResul(
                doubleValue,
                doubleValue2 + this.mcAA.MC_FIELDWA.MC_METHODrB(),
                doubleValue3,
                this.mcAA.MC_FIELDWA.MC_METHODfB() - height2,
                this.mcAA.MC_FIELDWA.MC_METHODgB(),
                blockPos);
        scaffoldPlaceResults[floatValueIndex] = scaffoldPlaceResul;
      }

      if (scaffoldPlaceResul.object != null) {
        if (!flag) {
          this.height = height2;
          return true;
        }

        if (((C) scaffoldPlaceResul.object)
            .MC_METHODpC()
                .MC_METHODdB(((C) scaffoldPlaceResul.object).MC_METHODtC())
                .MC_METHODyC(blockPos)) {
          this.height = height2;
          return true;
        }
      }
    }

    return false;
  }

  public void reset2() {
    MC_CLASSDA position;
    double difference =
        (position = this.mcAA.MC_FIELDWA.MC_METHODxB()).MC_FIELDlA
            - this.mcAA.MC_FIELDWA.MC_FIELDxC;
    double difference2 = position.MC_FIELDnA - this.mcAA.MC_FIELDWA.MC_FIELDyC;
    MathHelper.getDouble7(difference * difference + difference2 * difference2);
    this.x = this.mcAA.MC_FIELDWA.MC_METHODfB();
    this.y = this.mcAA.MC_FIELDWA.MC_METHODgB();
    this.mcAA.MC_FIELDWA.MC_METHODqB(83.51223F);
    this.c = null;
    int intValue = MC_CLASSBD.MC_METHODXC(position.MC_FIELDlA);
    int intValue2 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDnA);
    int intValue3 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDmA - 1.0);
    MC_CLASS_A itemStack;
    if ((itemStack =
                (MC_CLASS_A)
                    this.scaffoldMode1_17.moduleManager.minecraftBridge.minecraftGameBridge
                        .createObject())
            != null
        && itemStack.MC_METHODlB() != null
        && itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELD7D) {
      int intValue4 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDmA);
      if (this.mcAA.MC_FIELDiB.MC_METHODqC(new MC_CLASSMA(intValue, intValue4, intValue2))
          == MC_CLASSWD.MC_FIELD$C.MC_METHODVG()) {
        intValue3 = intValue4;
      }
    }

    MC_CLASSMA blockPos = new MC_CLASSMA(intValue, intValue3, intValue2);
    MC_CLASSDA deltaMovement;
    MathHelper.getDouble7(
        (deltaMovement = this.mcAA.MC_FIELDWA.MC_METHODDC()).MC_FIELDlA * deltaMovement.MC_FIELDlA
            + deltaMovement.MC_FIELDnA * deltaMovement.MC_FIELDnA);
    this.mcAA.MC_FIELDWA.MC_METHODpB(this.mcAA.MC_FIELDWA.MC_METHODfB() - this.height);
    ScaffoldPlaceResult scaffoldPlaceResul;
    if ((scaffoldPlaceResul =
                this.createScaffoldPlaceResul(
                    position.MC_FIELDlA,
                    position.MC_FIELDmA + this.mcAA.MC_FIELDWA.MC_METHODrB(),
                    position.MC_FIELDnA,
                    this.mcAA.MC_FIELDWA.MC_METHODfB(),
                    this.mcAA.MC_FIELDWA.MC_METHODgB(),
                    blockPos))
            .object
        != null) {
      this.mcAA.MC_FIELDWA.MC_METHODqB(scaffoldPlaceResul.y);
      this.c = (C) scaffoldPlaceResul.object;
    }

    this.pitch = this.mcAA.MC_FIELDWA.MC_METHODfB();
    this.mcAA.MC_FIELDWA.MC_METHOD8C(this.mcAA.MC_FIELDWA.MC_METHODfB());
  }

  public void reset3() {
    this.mcAA.MC_FIELDWA.MC_METHODpB(this.x);
    this.mcAA.MC_FIELDWA.MC_METHODpB(this.mcAA.MC_FIELDWA.MC_METHODfB() - this.z);
    this.mcAA.MC_FIELDWA.MC_METHODpB(this.mcAA.MC_FIELDWA.MC_METHODfB() - this.yaw);
    this.mcAA.MC_FIELDWA.MC_FIELDJC = this.mcAA.MC_FIELDWA.MC_METHODfB();
    this.mcAA.MC_FIELDWA.MC_METHODqB(this.y);
  }

  public ScaffoldPlaceResult createScaffoldPlaceResul(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      MC_CLASSMA blockPos) {
    C c2 = null;
    double doubleValue4 = 4.5;
    float floatValue3 = floatValue2;
    MC_CLASSDA vec3 = new MC_CLASSDA(doubleValue, doubleValue2, doubleValue3);
    MC_CLASSDA vec32 = new MC_CLASSDA(doubleValue, blockPos.MC_METHODmC() + 0.5, doubleValue3);
    ProbeUtil probeUtil = new ProbeUtil();
    float total = 60.0F + probeUtil.getFloat();

    while (total < 90.0F) {
      if (total > 89.0F) {
        total += 0.025F;
      } else if (total > 87.0F) {
        total += 0.05F;
      } else {
        total++;
      }

      C c3;
      C c4;
      if ((c4 = this.createC(floatValue, total, doubleValue, doubleValue2, doubleValue3))
                  .MC_METHODzB()
              != MC_CLASS_C.MC_FIELDtB
          && c4.MC_METHODzB() == MC_CLASS_C.MC_FIELDlB
          && ((c3 =
                          this.mcAA.MC_FIELDiB.MC_METHODnB(
                              new MC_CLASS8C(
                                  vec3,
                                  c4.MC_METHOD7C(),
                                  MC_CLASS9C.MC_FIELDGC,
                                  MC_CLASS0C.MC_FIELDkB,
                                  this.mcAA.MC_FIELDWA)))
                      .MC_METHODzB()
                  == MC_CLASS_C.MC_FIELDtB
              || c3.MC_METHODtC() == c4.MC_METHODtC())
          && this.mcAA
                  .MC_FIELDiB
                  .MC_METHODnB(
                      new MC_CLASS8C(
                          vec32,
                          c4.MC_METHOD7C(),
                          MC_CLASS9C.MC_FIELDGC,
                          MC_CLASS0C.MC_FIELDkB,
                          this.mcAA.MC_FIELDWA))
                  .MC_METHODzB()
              == MC_CLASS_C.MC_FIELDtB) {
        if (c4.MC_METHODtC() != MC_CLASSaA.MC_FIELDEC) {
          int y2 = (int) c4.MC_METHOD7C().MC_FIELDmA;
          if (c4.MC_METHOD7C().MC_FIELDmA - y2 < 0.15 || c4.MC_METHOD7C().MC_FIELDmA - y2 > 0.85) {
            continue;
          }
        }

        if (c4.MC_METHODpC().MC_METHODdB(c4.MC_METHODtC()).MC_METHODyC(blockPos)) {
          c2 = c4;
          floatValue3 = total;
          break;
        }

        double doubleValue5;
        if ((doubleValue5 =
                MathHelper.getDouble7(this.mcAA.MC_FIELDWA.MC_METHOD5C(c4.MC_METHOD7C())))
            < doubleValue4) {
          c2 = c4;
          floatValue3 = total;
          doubleValue4 = doubleValue5;
        }
      }
    }

    return new ScaffoldPlaceResult(c2, floatValue, floatValue3);
  }

  public double[] createDoubleArray(MC_CLASSoB clientInput, float floatValue) {
    MC_CLASSDA position = this.mcAA.MC_FIELDWA.MC_METHODxB();
    MC_CLASSDA deltaMovement = this.mcAA.MC_FIELDWA.MC_METHODDC();
    float product = ClientWorldEntitiesAccess.parseFloat(clientInput) * 0.98F;
    float product2 = ClientWorldEntitiesAccess.fromObject(clientInput) * 0.98F;
    double z2 = deltaMovement.MC_FIELDnA;
    double y2 = deltaMovement.MC_FIELDmA;
    double x2 = deltaMovement.MC_FIELDlA;
    double z3 = position.MC_FIELDnA;
    double y3 = position.MC_FIELDmA;
    double x3 = position.MC_FIELDlA;
    float floatValue2 = 0.0F;
    return this.createDoubleArray(
        product, floatValue2, product2, floatValue, x3, y3, z3, x2, y2, z2);
  }

  public double[] createDoubleArray(
      MC_CLASSoB clientInput,
      float floatValue,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    float product = ClientWorldEntitiesAccess.parseFloat(clientInput) * 0.98F;
    float product2 = ClientWorldEntitiesAccess.fromObject(clientInput) * 0.98F;
    float floatValue2 = 0.0F;
    return this.createDoubleArray(
        product,
        floatValue2,
        product2,
        floatValue,
        doubleValue,
        doubleValue2,
        doubleValue3,
        doubleValue4,
        doubleValue5,
        doubleValue6);
  }

  public double[] createDoubleArray(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    float floatValue5 = 0.91F;
    MC_CLASSMA blockPos =
        new MC_CLASSMA(
            MC_CLASSBD.MC_METHODXC(doubleValue),
            MC_CLASSBD.MC_METHODXC(doubleValue2 - 1.0),
            MC_CLASSBD.MC_METHODXC(doubleValue3));
    if (this.scaffoldMode1_17.isActive7()) {
      floatValue5 = this.mcAA.MC_FIELDiB.MC_METHODqC(blockPos).MC_METHODiC().MC_METHODzG() * 0.91F;
    }

    float quotient = 0.16277136F / (floatValue5 * floatValue5 * floatValue5);
    float floatValue6;
    if (this.scaffoldMode1_17.isActive7()) {
      floatValue6 = this.mcAA.MC_FIELDWA.MC_METHOD1G() * quotient;
    } else {
      floatValue6 = this.getFloat(this.mcAA.MC_FIELDWA);
    }

    return this.createDoubleArray(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue6,
        floatValue4,
        doubleValue4,
        doubleValue5,
        doubleValue6);
  }

  public float getFloat(MC_CLASSeA livingEntity) {
    MC_CLASSVA firstPassenger;
    if ((firstPassenger = livingEntity.MC_METHODxG()) == null) {
      return 0.02F;
    } else {
      return firstPassenger instanceof MC_CLASSkA ? livingEntity.MC_METHODyG() * 0.1F : 0.02F;
    }
  }

  public double[] createDoubleArray(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      double doubleValue,
      double doubleValue2,
      double doubleValue3) {
    float sum = floatValue * floatValue + floatValue2 * floatValue2 + floatValue3 * floatValue3;
    double[] doubleArray = new double[] {doubleValue, doubleValue2, doubleValue3};
    if (sum >= 1.0E-4F) {
      if ((sum = (float) MathHelper.getDouble7(sum)) < 1.0F) {
        sum = 1.0F;
      }

      sum = floatValue4 / sum;
      floatValue *= sum;
      floatValue2 *= sum;
      floatValue3 *= sum;
      floatValue4 = (float) MathHelper.getDouble13(floatValue5 * (float) (Math.PI / 180.0));
      floatValue5 = (float) MathHelper.getDouble14(floatValue5 * (float) (Math.PI / 180.0));
      doubleArray[0] += floatValue * floatValue5 - floatValue3 * floatValue4;
      doubleArray[1] += floatValue2;
      doubleArray[2] += floatValue3 * floatValue5 + floatValue * floatValue4;
    }

    return doubleArray;
  }

  public float getFloat(float floatValue) {
    if ((floatValue = MathHelper.parseFloat(floatValue % 360.0F)) >= 0.0F && floatValue < 45.0F) {
      return floatValue;
    } else if (floatValue >= 315.0F && floatValue <= 360.0F) {
      return floatValue - 360.0F;
    } else if (floatValue >= 45.0F && floatValue < 135.0F) {
      return floatValue - 90.0F;
    } else if (floatValue >= 135.0F && floatValue < 225.0F) {
      return floatValue - 180.0F;
    } else {
      return floatValue >= 225.0F && floatValue < 315.0F ? floatValue - 270.0F : 0.0F;
    }
  }

  public final MC_CLASSDA createMcDA(float floatValue, float floatValue2) {
    float floatValue3 =
        (float) MathHelper.getDouble14(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    floatValue =
        (float) MathHelper.getDouble13(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    float floatValue4 = (float) (-MathHelper.getDouble14(-floatValue2 * (float) (Math.PI / 180.0)));
    floatValue2 = (float) MathHelper.getDouble13(-floatValue2 * (float) (Math.PI / 180.0));
    return new MC_CLASSDA(floatValue * floatValue4, floatValue2, floatValue3 * floatValue4);
  }

  public MC_CLASSAD createMcAD(float floatValue, float floatValue2) {
    MC_CLASSDA position = this.mcAA.MC_FIELDWA.MC_METHODxB();
    double x2 = position.MC_FIELDlA;
    double sum = position.MC_FIELDmA + this.mcAA.MC_FIELDWA.MC_METHODrB();
    double z2 = position.MC_FIELDnA;
    return this.createC(floatValue, floatValue2, x2, sum, z2);
  }

  public C createC(
      float floatValue,
      float floatValue2,
      double doubleValue,
      double doubleValue2,
      double doubleValue3) {
    MC_CLASSDA vec3 = new MC_CLASSDA(doubleValue, doubleValue2, doubleValue3);
    MC_CLASSDA mcDA = this.createMcDA(floatValue, floatValue2);
    floatValue2 =
        this.scaffoldMode1_17.moduleManager.minecraftBridge.minecraftGameBridge.readFloat();
    MC_CLASSDA mcDA2 =
        this.createMcDA(
            vec3,
            mcDA.MC_FIELDlA * floatValue2,
            mcDA.MC_FIELDmA * floatValue2,
            mcDA.MC_FIELDnA * floatValue2);
    return this.mcAA.MC_FIELDiB.MC_METHODnB(
        new MC_CLASS8C(
            vec3, mcDA2, MC_CLASS9C.MC_FIELDGC, MC_CLASS0C.MC_FIELDkB, this.mcAA.MC_FIELDWA));
  }

  public MC_CLASSDA createMcDA(
      MC_CLASSDA vec3, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSDA(
        vec3.MC_FIELDlA + doubleValue,
        vec3.MC_FIELDmA + doubleValue2,
        vec3.MC_FIELDnA + doubleValue3);
  }

  public void reset4() {
    this.scaffoldMode1_17.color = 0;
    this.running = false;
  }

  public boolean matchesMcVA(MC_CLASSVA entity, MC_CLASSmB aabb) {
    return this.scaffoldMode1_17.moduleManager.minecraftBridge.attackInteractionHandler
        .matchesObject(entity, aabb);
  }
}
