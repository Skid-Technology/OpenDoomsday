package com.doomsdayclient.module.player.scaffold;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSyB;

public class ScaffoldSupport1_13_1 {
  public ScaffoldMode1_13_1 scaffoldMode1_13_1;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public float x;
  public float y;
  public float z;
  public int index;
  public float width;
  public int count;
  public float height;
  public int size;
  private MC_CLASSfA mcfA = null;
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

  public ScaffoldSupport1_13_1(ScaffoldMode1_13_1 scaffoldMode1_13_12) {
    this.scaffoldMode1_13_1 = scaffoldMode1_13_12;
  }

  public boolean matchesBoolean(boolean flag) {
    if (this.scaffoldMode1_13_1.noSprint.isActive()) {
      return false;
    } else if (this.scaffoldMode1_13_1.diagonalNoSprint.isActive()
        && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDAA.MC_FIELDVA)) > 30.0F) {
      return false;
    } else {
      return ((this.height == 0.0F && this.mcAA.MC_FIELDAA.MC_FIELDrA) && (flag));
    }
  }

  public boolean isActive() {
    float rotationYaw = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    MC_CLASSCA movementInput = this.mcAA.MC_FIELDAA.MC_FIELDBA;
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(movementInput, rotationYaw))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    return (this.createObject(doubleValue, doubleValue2, doubleValue3) != null);
  }

  public Object createObject(double total, double doubleValue, double total2) {
    if (!this.mcAA.MC_FIELDAA.MC_FIELDrA) {
      return null;
    } else {
      byte byteValue = 0;

      byte byteValue2;
      for (byteValue2 = 0;
          total != 0.0
              && this.mcAA
                      .MC_FIELDjA
                      .MC_METHODDC(
                          this.mcAA.MC_FIELDAA,
                          this.mcAA.MC_FIELDAA.MC_METHOD$B().MC_METHODCC(total, -1.25, 0.0))
                      .count()
                  == 0L;
          byteValue = 1) {
        if (total < 0.05 && total >= -0.05) {
          total = 0.0;
        } else if (total > 0.0) {
          total -= 0.05;
        } else {
          total += 0.05;
        }
      }

      for (;
          total2 != 0.0
              && this.mcAA
                      .MC_FIELDjA
                      .MC_METHODDC(
                          this.mcAA.MC_FIELDAA,
                          this.mcAA.MC_FIELDAA.MC_METHOD$B().MC_METHODCC(0.0, -1.25, total2))
                      .count()
                  == 0L;
          byteValue2 = 1) {
        if (total2 < 0.05 && total2 >= -0.05) {
          total2 = 0.0;
        } else if (total2 > 0.0) {
          total2 -= 0.05;
        } else {
          total2 += 0.05;
        }
      }

      while (total != 0.0
          && total2 != 0.0
          && this.mcAA
                  .MC_FIELDjA
                  .MC_METHODDC(
                      this.mcAA.MC_FIELDAA,
                      this.mcAA.MC_FIELDAA.MC_METHOD$B().MC_METHODCC(total, -1.25, total2))
                  .count()
              == 0L) {
        if (total < 0.05 && total >= -0.05) {
          total = 0.0;
        } else if (total > 0.0) {
          total -= 0.05;
        } else {
          total += 0.05;
        }

        if (total2 < 0.05 && total2 >= -0.05) {
          total2 = 0.0;
        } else if (total2 > 0.0) {
          total2 -= 0.05;
        } else {
          total2 += 0.05;
        }

        byteValue = 1;
        byteValue2 = 1;
      }

      return byteValue == 0 && byteValue2 == 0 ? null : new MC_CLASS4A(total, doubleValue, total2);
    }
  }

  public Object createObject(Object motionVector2, Object value, double x2, double y2, double z2) {
    if (value != this.mcAA.MC_FIELDAA) {
      return motionVector2;
    } else {
      if (motionVector2 != null) {
        MC_CLASS4A motionVector = (MC_CLASS4A) motionVector2;
        x2 = motionVector.MC_FIELDDC;
        y2 = motionVector.MC_FIELDEC;
        z2 = motionVector.MC_FIELDFC;
      }

      if ((value = this.createObject(x2, y2, z2)) != null) {
        this.initialized = true;
        return value;
      } else {
        return motionVector2;
      }
    }
  }

  public void execute() {
    if (this.mcAA.MC_FIELDAA.MC_METHOD_A()) {
      this.scaffoldMode1_13_1.writeBoolean(false);
    }
  }

  public boolean isValid() {
    if (this.scaffoldMode1_13_1.noSprint.isActive()) {
      return true;
    } else {
      return (this.scaffoldMode1_13_1.diagonalNoSprint.isActive()
          && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDAA.MC_FIELDVA)) > 30.0F);
    }
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDAA.MC_FIELDBA == object) {
      if (this.isValid()) {
        this.scaffoldMode1_13_1.writeBoolean(false);
      }

      MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD2A);
      MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD3A - 1.0);
      MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD4A);
      if (this.initialized) {
        this.length++;
      } else {
        this.length = 0;
      }

      if (this.mcfA != null
          && (this.length > 0
                  && this.scaffoldMode1_13_1.ticks > this.scaffoldMode1_13_1.placeDelay.getIndex()
              || !this.mcAA.MC_FIELDAA.MC_FIELDrA)) {
        this.scaffoldMode1_13_1.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
            this.scaffoldMode1_13_1, this.mcfA);
      }

      this.scaffoldMode1_13_1.ticks++;
      this.clearState();
      this.refresh();
      this.initialized = false;
      if (this.height != 0.0F) {
        this.scaffoldMode1_13_1.writeBoolean(false);
      }

      this.scaffoldMode1_13_1.writeBoolean(this.matchesBoolean(this.mcAA.MC_FIELDAA.MC_METHOD_A()));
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
    this.mcAA.MC_FIELDAA.MC_FIELDVA = this.mcAA.MC_FIELDAA.MC_FIELDVA + this.z;
  }

  public boolean matchesMcgA(
      MC_CLASSgA blockPos, double doubleValue, double doubleValue2, double doubleValue3) {
    if (this.isValid()) {
      this.height = 180.0F;
      return true;
    } else {
      MC_CLASSCA movementInput = this.mcAA.MC_FIELDAA.MC_FIELDBA;
      float moveForward = this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDDA;
      if (moveForward >= 0.0F) {
        this.height = 180.0F;
        if (this.createScaffoldPlaceResul(
                        doubleValue,
                        doubleValue2 + this.mcAA.MC_FIELDAA.MC_METHOD2C(),
                        doubleValue3,
                        this.mcAA.MC_FIELDAA.MC_FIELDVA - this.height,
                        this.mcAA.MC_FIELDAA.MC_FIELD5A,
                        blockPos)
                    .object
                != null
            && moveForward != 0.0F) {
          return true;
        } else if (this.createScaffoldPlaceResul(
                        doubleValue,
                        doubleValue2 + this.mcAA.MC_FIELDAA.MC_METHOD2C(),
                        doubleValue3,
                        this.mcAA.MC_FIELDAA.MC_FIELDVA - this.height,
                        this.mcAA.MC_FIELDAA.MC_FIELD5A,
                        blockPos)
                    .object
                != null
            && moveForward != 0.0F) {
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
    float rotationYaw = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    MC_CLASSCA movementInput = this.mcAA.MC_FIELDAA.MC_FIELDBA;
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(movementInput, rotationYaw))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    if (this.createObject(doubleValue, doubleValue2, doubleValue3) != null) {
      if (!this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDQA) {
        this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDQA = true;
        if (this.scaffoldMode1_13_1.fastSneak.isActive()) {
          this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDDA *= 0.52F;
          this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDCA *= 0.52F;
        } else {
          this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDDA *= 0.3F;
          this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDCA *= 0.3F;
        }
      }

      if (this.scaffoldMode1_13_1.doubleSneak.isActive()) {
        this.loaded = true;
      } else {
        this.loaded = false;
      }
    } else {
      if (this.loaded && !this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDQA) {
        this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDQA = true;
        this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDDA *= 0.3F;
        this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDCA *= 0.3F;
        this.loaded = false;
      }
    }
  }

  public void clearState() {
    this.yaw = 0.0F;
    float rotationYaw = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    MC_CLASSCA movementInput = this.mcAA.MC_FIELDAA.MC_FIELDBA;
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(movementInput, rotationYaw))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    double sum = this.mcAA.MC_FIELDAA.MC_FIELD2A + doubleValue;
    double posY = this.mcAA.MC_FIELDAA.MC_FIELD3A;
    double sum2 = this.mcAA.MC_FIELDAA.MC_FIELD4A + doubleValue3;
    float rotationYaw2 = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    MC_CLASSCA movementInput2 = this.mcAA.MC_FIELDAA.MC_FIELDBA;
    this.createDoubleArray(
        movementInput2, rotationYaw2, sum, posY, sum2, doubleValue, doubleValue2, doubleValue3);
    double doubleValue4 = doubleArray[0];
    double doubleValue5 = doubleArray[1];
    double doubleValue6 = doubleArray[2];
    double sum3 = sum + doubleValue4;
    double posY2 = this.mcAA.MC_FIELDAA.MC_FIELD3A;
    double sum4 = sum2 + doubleValue6;
    int intValue = MC_CLASSgB.MC_METHODMC(sum);
    int intValue2 = (int) MathHelper.getLong(posY - 1.0);
    int intValue3 = MC_CLASSgB.MC_METHODMC(sum2);
    MC_CLASSgA blockPos = new MC_CLASSgA(intValue, intValue2, intValue3);
    int intValue4 = MC_CLASSgB.MC_METHODMC(sum3);
    int intValue5 = (int) MathHelper.getLong(posY2 - 1.0);
    int intValue6 = MC_CLASSgB.MC_METHODMC(sum4);
    MC_CLASSgA blockPos2 = new MC_CLASSgA(intValue4, intValue5, intValue6);
    this.height = 0.0F;
    this.z = 0.0F;
    byte byteValue = 1;
    if (this.running) {
      if ((this.scaffoldMode1_13_1.matchesInt(intValue, intValue2, intValue3) || this.isValid())
          && this.matchesMcgA(blockPos, sum, posY, sum2)) {
        this.update();
        byteValue = 0;
      }

      if (byteValue != 0
          && this.scaffoldMode1_13_1.doublePredict.isActive()
          && this.scaffoldMode1_13_1.matchesInt(intValue4, intValue5, intValue6)
          && this.matchesMcgA(blockPos2, sum3, posY2, sum4)) {
        this.update();
        byteValue = 0;
      }
    }

    if (byteValue != 0) {
      MathHelper.getDouble7(
          this.mcAA.MC_FIELDAA.MC_FIELDsA * this.mcAA.MC_FIELDAA.MC_FIELDsA
              + this.mcAA.MC_FIELDAA.MC_FIELDtA * this.mcAA.MC_FIELDAA.MC_FIELDtA);
      if (this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDDA >= 0.0F
          && this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDCA == 0.0F) {
        this.yaw = -45.0F;
        this.mcAA.MC_FIELDAA.MC_FIELDVA -= 45.0F;
        this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDCA = -this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDDA;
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
      MC_CLASSgA blockPos,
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
                doubleValue2 + this.mcAA.MC_FIELDAA.MC_METHOD2C(),
                doubleValue3,
                this.mcAA.MC_FIELDAA.MC_FIELDVA - height2,
                this.mcAA.MC_FIELDAA.MC_FIELD5A,
                blockPos);
        scaffoldPlaceResults[floatValueIndex] = scaffoldPlaceResul;
      }

      if (scaffoldPlaceResul.object != null) {
        if (!flag) {
          this.height = height2;
          return true;
        }

        if (((MC_CLASSfA) scaffoldPlaceResul.object)
            .MC_METHODzA()
                .MC_METHOD6B(((MC_CLASSfA) scaffoldPlaceResul.object).MC_FIELDEB)
                .MC_METHODDD(blockPos)) {
          this.height = height2;
          return true;
        }
      }
    }

    return false;
  }

  public void reset2() {
    double difference = this.mcAA.MC_FIELDAA.MC_FIELD2A - this.mcAA.MC_FIELDAA.MC_FIELDpB;
    double difference2 = this.mcAA.MC_FIELDAA.MC_FIELD4A - this.mcAA.MC_FIELDAA.MC_FIELDqB;
    MathHelper.getDouble7(difference * difference + difference2 * difference2);
    this.x = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    this.y = this.mcAA.MC_FIELDAA.MC_FIELD5A;
    this.mcAA.MC_FIELDAA.MC_FIELD5A = 83.51223F;
    this.mcfA = null;
    int intValue = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD2A);
    int intValue2 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD4A);
    int intValue3 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD3A - 1.0);
    MC_CLASSmA itemStack;
    if ((itemStack =
                (MC_CLASSmA)
                    this.scaffoldMode1_13_1.moduleManager.minecraftBridge.minecraftGameBridge
                        .createObject())
            != null
        && itemStack.MC_METHODXB() != null
        && itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDVC) {
      int intValue4 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD3A);
      if (this.mcAA.MC_FIELDjA.MC_METHOD4A(new MC_CLASSgA(intValue, intValue4, intValue2))
          == MC_CLASSFB.MC_FIELDUB.MC_METHODBD()) {
        intValue3 = intValue4;
      }
    }

    MC_CLASSgA blockPos = new MC_CLASSgA(intValue, intValue3, intValue2);
    MathHelper.getDouble7(
        this.mcAA.MC_FIELDAA.MC_FIELDsA * this.mcAA.MC_FIELDAA.MC_FIELDsA
            + this.mcAA.MC_FIELDAA.MC_FIELDtA * this.mcAA.MC_FIELDAA.MC_FIELDtA);
    this.mcAA.MC_FIELDAA.MC_FIELDVA = this.mcAA.MC_FIELDAA.MC_FIELDVA - this.height;
    ScaffoldPlaceResult scaffoldPlaceResul;
    if ((scaffoldPlaceResul =
                this.createScaffoldPlaceResul(
                    this.mcAA.MC_FIELDAA.MC_FIELD2A,
                    this.mcAA.MC_FIELDAA.MC_FIELD3A + this.mcAA.MC_FIELDAA.MC_METHOD2C(),
                    this.mcAA.MC_FIELDAA.MC_FIELD4A,
                    this.mcAA.MC_FIELDAA.MC_FIELDVA,
                    this.mcAA.MC_FIELDAA.MC_FIELD5A,
                    blockPos))
            .object
        != null) {
      this.mcAA.MC_FIELDAA.MC_FIELD5A = scaffoldPlaceResul.y;
      this.mcfA = (MC_CLASSfA) scaffoldPlaceResul.object;
    }

    this.pitch = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    this.mcAA.MC_FIELDAA.MC_FIELD_B = this.mcAA.MC_FIELDAA.MC_FIELDVA;
  }

  public void reset3() {
    this.mcAA.MC_FIELDAA.MC_FIELDVA = this.x;
    this.mcAA.MC_FIELDAA.MC_FIELDVA = this.mcAA.MC_FIELDAA.MC_FIELDVA - this.z;
    this.mcAA.MC_FIELDAA.MC_FIELDVA = this.mcAA.MC_FIELDAA.MC_FIELDVA - this.yaw;
    this.mcAA.MC_FIELDAA.MC_FIELDlC = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    this.mcAA.MC_FIELDAA.MC_FIELD5A = this.y;
  }

  public ScaffoldPlaceResult createScaffoldPlaceResul(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      MC_CLASSgA blockPos) {
    MC_CLASSfA rayTraceResult = null;
    double doubleValue4 = 4.5;
    float floatValue3 = floatValue2;
    MC_CLASS4A vec3d = new MC_CLASS4A(doubleValue, doubleValue2, doubleValue3);
    MC_CLASS4A vec3d2 = new MC_CLASS4A(doubleValue, blockPos.MC_METHOD2A() + 0.5, doubleValue3);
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

      MC_CLASSfA rayTraceResult2;
      MC_CLASSfA mcfA2;
      if ((mcfA2 = this.createMcfA(floatValue, total, doubleValue, doubleValue2, doubleValue3))
              != null
          && mcfA2.MC_FIELD8B == MC_CLASSoB.MC_FIELDmC
          && ((rayTraceResult2 = this.mcAA.MC_FIELDjA.MC_METHODCD(vec3d, mcfA2.MC_FIELD0B)) == null
              || rayTraceResult2.MC_FIELDEB == mcfA2.MC_FIELDEB)
          && this.mcAA.MC_FIELDjA.MC_METHODCD(vec3d2, mcfA2.MC_FIELD0B) == null) {
        if (mcfA2.MC_FIELDEB != MC_CLASSBB.MC_FIELDZC) {
          int y2 = (int) mcfA2.MC_FIELD0B.MC_FIELDEC;
          if (mcfA2.MC_FIELD0B.MC_FIELDEC - y2 < 0.15 || mcfA2.MC_FIELD0B.MC_FIELDEC - y2 > 0.85) {
            continue;
          }
        }

        if (mcfA2.MC_METHODzA().MC_METHOD6B(mcfA2.MC_FIELDEB).MC_METHODDD(blockPos)) {
          rayTraceResult = mcfA2;
          floatValue3 = total;
          break;
        }

        double doubleValue5;
        if ((doubleValue5 =
                MathHelper.getDouble7(
                    this.mcAA.MC_FIELDAA.MC_METHODHD(
                        mcfA2.MC_FIELD0B.MC_FIELDDC,
                        mcfA2.MC_FIELD0B.MC_FIELDEC,
                        mcfA2.MC_FIELD0B.MC_FIELDFC)))
            < doubleValue4) {
          rayTraceResult = mcfA2;
          floatValue3 = total;
          doubleValue4 = doubleValue5;
        }
      }
    }

    return new ScaffoldPlaceResult(rayTraceResult, floatValue, floatValue3);
  }

  public double[] createDoubleArray(MC_CLASSCA movementInput, float floatValue) {
    float product = movementInput.MC_FIELDCA * 0.98F;
    float product2 = movementInput.MC_FIELDDA * 0.98F;
    double motionZ = this.mcAA.MC_FIELDAA.MC_FIELDtA;
    double motionY = this.mcAA.MC_FIELDAA.MC_FIELDWA;
    double motionX = this.mcAA.MC_FIELDAA.MC_FIELDsA;
    double posZ = this.mcAA.MC_FIELDAA.MC_FIELD4A;
    double posY = this.mcAA.MC_FIELDAA.MC_FIELD3A;
    double posX = this.mcAA.MC_FIELDAA.MC_FIELD2A;
    float floatValue2 = 0.0F;
    return this.createDoubleArray(
        product, floatValue2, product2, floatValue, posX, posY, posZ, motionX, motionY, motionZ);
  }

  public double[] createDoubleArray(
      MC_CLASSCA movementInput,
      float floatValue,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    float product = movementInput.MC_FIELDCA * 0.98F;
    float product2 = movementInput.MC_FIELDDA * 0.98F;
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
    MC_CLASSgA blockPos = new MC_CLASSgA(doubleValue, doubleValue2 - 1.0, doubleValue3);
    if (this.mcAA.MC_FIELDAA.MC_FIELDrA) {
      floatValue5 = this.mcAA.MC_FIELDjA.MC_METHOD4A(blockPos).MC_METHODuB().MC_METHOD$C() * 0.91F;
    }

    float quotient = 0.16277136F / (floatValue5 * floatValue5 * floatValue5);
    float jumpMovementFactor;
    if (this.mcAA.MC_FIELDAA.MC_FIELDrA) {
      jumpMovementFactor = this.mcAA.MC_FIELDAA.MC_METHOD_C() * quotient;
    } else {
      jumpMovementFactor = this.mcAA.MC_FIELDAA.MC_FIELDOC;
    }

    return this.createDoubleArray(
        floatValue,
        floatValue2,
        floatValue3,
        jumpMovementFactor,
        floatValue4,
        doubleValue4,
        doubleValue5,
        doubleValue6);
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
      if ((sum = MC_CLASSgB.MC_METHODAD(sum)) < 1.0F) {
        sum = 1.0F;
      }

      sum = floatValue4 / sum;
      floatValue *= sum;
      floatValue2 *= sum;
      floatValue3 *= sum;
      floatValue4 = MC_CLASSgB.MC_METHODKC(floatValue5 * (float) (Math.PI / 180.0));
      floatValue5 = MC_CLASSgB.MC_METHODLC(floatValue5 * (float) (Math.PI / 180.0));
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

  public final MC_CLASS4A createMc4A(float floatValue, float floatValue2) {
    float floatValue3 =
        MC_CLASSgB.MC_METHODLC(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    floatValue = MC_CLASSgB.MC_METHODKC(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    float floatValue4 = -MC_CLASSgB.MC_METHODLC(-floatValue2 * (float) (Math.PI / 180.0));
    floatValue2 = MC_CLASSgB.MC_METHODKC(-floatValue2 * (float) (Math.PI / 180.0));
    return new MC_CLASS4A(floatValue * floatValue4, floatValue2, floatValue3 * floatValue4);
  }

  public MC_CLASSfA createMcfA(float floatValue, float floatValue2) {
    double posX = this.mcAA.MC_FIELDAA.MC_FIELD2A;
    double sum = this.mcAA.MC_FIELDAA.MC_FIELD3A + this.mcAA.MC_FIELDAA.MC_METHOD2C();
    double posZ = this.mcAA.MC_FIELDAA.MC_FIELD4A;
    return this.createMcfA(floatValue, floatValue2, posX, sum, posZ);
  }

  public MC_CLASSfA createMcfA(
      float floatValue,
      float blockReachDistance,
      double doubleValue,
      double doubleValue2,
      double doubleValue3) {
    MC_CLASS4A vec3d = new MC_CLASS4A(doubleValue, doubleValue2, doubleValue3);
    MC_CLASS4A mc4A = this.createMc4A(floatValue, blockReachDistance);
    blockReachDistance = this.mcAA.MC_FIELDnA.MC_METHODRD();
    MC_CLASS4A mc4A2 =
        this.createMc4A(
            vec3d,
            mc4A.MC_FIELDDC * blockReachDistance,
            mc4A.MC_FIELDEC * blockReachDistance,
            mc4A.MC_FIELDFC * blockReachDistance);
    return this.mcAA.MC_FIELDjA.MC_METHODFD(vec3d, mc4A2, MC_CLASS1B.MC_FIELDfC, false, true);
  }

  public MC_CLASS4A createMc4A(
      MC_CLASS4A vec3d, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASS4A(
        vec3d.MC_FIELDDC + doubleValue,
        vec3d.MC_FIELDEC + doubleValue2,
        vec3d.MC_FIELDFC + doubleValue3);
  }

  public void reset4() {
    this.scaffoldMode1_13_1.color = 0;
    this.running = false;
  }
}
