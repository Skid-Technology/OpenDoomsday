package com.doomsdayclient.module.player.scaffold;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSyA;

public class ScaffoldSupport1_8 {
  public ScaffoldMode1_8 scaffoldMode1_8;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public float x;
  public float y;
  public float z;
  public int index;
  public float width;
  public int count;
  public float height;
  public int size;
  private MC_CLASSnA mcnA = null;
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

  public ScaffoldSupport1_8(ScaffoldMode1_8 scaffoldMode1_82) {
    this.scaffoldMode1_8 = scaffoldMode1_82;
  }

  public boolean matchesBoolean(boolean flag) {
    if (this.scaffoldMode1_8.noSprint.isActive()) {
      return false;
    } else if (this.scaffoldMode1_8.diagonalNoSprint.isActive()
        && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDDA.MC_FIELDHA)) > 30.0F) {
      return false;
    } else {
      return ((this.height == 0.0F && this.mcAA.MC_FIELDDA.MC_FIELD3A) && (flag));
    }
  }

  public boolean isActive() {
    float rotationYaw = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    MC_CLASSHA movementInput = this.mcAA.MC_FIELDDA.MC_FIELDEA;
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(movementInput, rotationYaw))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    return (this.createObject(doubleValue, doubleValue2, doubleValue3) != null);
  }

  public Object createObject(double total, double doubleValue, double total2) {
    if (!this.mcAA.MC_FIELDDA.MC_FIELD3A) {
      return null;
    } else {
      byte byteValue = 0;

      byte byteValue2;
      for (byteValue2 = 0;
          total != 0.0
              && this.mcAA
                  .MC_FIELDlA
                  .MC_METHOD9B(
                      this.mcAA.MC_FIELDDA,
                      this.mcAA.MC_FIELDDA.MC_METHOD4B().MC_METHOD8B(total, -1.25, 0.0))
                  .isEmpty();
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
                  .MC_FIELDlA
                  .MC_METHOD9B(
                      this.mcAA.MC_FIELDDA,
                      this.mcAA.MC_FIELDDA.MC_METHOD4B().MC_METHOD8B(0.0, -1.25, total2))
                  .isEmpty();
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
              .MC_FIELDlA
              .MC_METHOD9B(
                  this.mcAA.MC_FIELDDA,
                  this.mcAA.MC_FIELDDA.MC_METHOD4B().MC_METHOD8B(total, -1.25, total2))
              .isEmpty()) {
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

      return byteValue == 0 && byteValue2 == 0 ? null : new MC_CLASSyA(total, doubleValue, total2);
    }
  }

  public Object createObject(Object motionVector2, Object value, double x2, double y2, double z2) {
    if (value != this.mcAA.MC_FIELDDA) {
      return motionVector2;
    } else {
      if (motionVector2 != null) {
        MC_CLASSyA motionVector = (MC_CLASSyA) motionVector2;
        x2 = motionVector.MC_FIELDGC;
        y2 = motionVector.MC_FIELDHC;
        z2 = motionVector.MC_FIELDIC;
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
    if (this.mcAA.MC_FIELDDA.MC_METHODDB()) {
      this.scaffoldMode1_8.writeBoolean(false);
    }
  }

  public boolean matchesMcaA(MC_CLASSaA itemStack) {
    MC_CLASSbA item;
    if ((item = itemStack.MC_METHODvA()) == null) {
      return false;
    } else {
      return (!(!(item instanceof MC_CLASSAB) && !(item instanceof MC_CLASSoB)));
    }
  }

  public boolean isValid() {
    if (this.scaffoldMode1_8.noSprint.isActive()) {
      return true;
    } else {
      return (this.scaffoldMode1_8.diagonalNoSprint.isActive()
          && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDDA.MC_FIELDHA)) > 30.0F);
    }
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDDA.MC_FIELDEA == object) {
      if (this.isValid()) {
        this.scaffoldMode1_8.writeBoolean(false);
      }

      MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDoA);
      MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDpA - 1.0);
      MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDqA);
      if (this.initialized) {
        this.length++;
      } else {
        this.length = 0;
      }

      if (this.mcnA != null
          && (this.length > 0
                  && this.scaffoldMode1_8.ticks > this.scaffoldMode1_8.placeDelay.getIndex()
              || !this.mcAA.MC_FIELDDA.MC_FIELD3A)) {
        this.scaffoldMode1_8.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
            this.scaffoldMode1_8, this.mcnA);
      }

      this.scaffoldMode1_8.ticks++;
      this.clearState();
      this.refresh();
      this.initialized = false;
      if (this.height != 0.0F) {
        this.scaffoldMode1_8.writeBoolean(false);
      }

      this.scaffoldMode1_8.writeBoolean(this.matchesBoolean(this.mcAA.MC_FIELDDA.MC_METHODDB()));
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
    this.mcAA.MC_FIELDDA.MC_FIELDHA = this.mcAA.MC_FIELDDA.MC_FIELDHA + this.z;
  }

  public boolean matchesMcoA(
      MC_CLASSoA blockPos, double doubleValue, double doubleValue2, double doubleValue3) {
    if (this.isValid()) {
      this.height = 180.0F;
      return true;
    } else {
      MC_CLASSHA movementInput = this.mcAA.MC_FIELDDA.MC_FIELDEA;
      float moveForward = this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDFA;
      if (moveForward >= 0.0F) {
        this.height = 180.0F;
        if (this.createScaffoldPlaceResul(
                        doubleValue,
                        doubleValue2 + this.mcAA.MC_FIELDDA.MC_METHODsC(),
                        doubleValue3,
                        this.mcAA.MC_FIELDDA.MC_FIELDHA - this.height,
                        this.mcAA.MC_FIELDDA.MC_FIELDrA,
                        blockPos)
                    .object
                != null
            && moveForward != 0.0F) {
          return true;
        } else if (this.createScaffoldPlaceResul(
                        doubleValue,
                        doubleValue2 + this.mcAA.MC_FIELDDA.MC_METHODsC(),
                        doubleValue3,
                        this.mcAA.MC_FIELDDA.MC_FIELDHA - this.height,
                        this.mcAA.MC_FIELDDA.MC_FIELDrA,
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
    float rotationYaw = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    MC_CLASSHA movementInput = this.mcAA.MC_FIELDDA.MC_FIELDEA;
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(movementInput, rotationYaw))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    if (this.createObject(doubleValue, doubleValue2, doubleValue3) != null) {
      if (!this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDSA) {
        this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDSA = true;
        if (this.scaffoldMode1_8.fastSneak.isActive()) {
          this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDFA *= 0.52F;
          this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDGA *= 0.52F;
        } else {
          this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDFA *= 0.3F;
          this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDGA *= 0.3F;
        }
      }

      if (this.scaffoldMode1_8.doubleSneak.isActive()) {
        this.loaded = true;
      } else {
        this.loaded = false;
      }
    } else {
      if (this.loaded && !this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDSA) {
        this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDSA = true;
        this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDFA *= 0.3F;
        this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDGA *= 0.3F;
        this.loaded = false;
      }
    }
  }

  public void clearState() {
    this.yaw = 0.0F;
    float rotationYaw = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    MC_CLASSHA movementInput = this.mcAA.MC_FIELDDA.MC_FIELDEA;
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(movementInput, rotationYaw))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    double sum = this.mcAA.MC_FIELDDA.MC_FIELDoA + doubleValue;
    double posY = this.mcAA.MC_FIELDDA.MC_FIELDpA;
    double sum2 = this.mcAA.MC_FIELDDA.MC_FIELDqA + doubleValue3;
    float rotationYaw2 = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    MC_CLASSHA movementInput2 = this.mcAA.MC_FIELDDA.MC_FIELDEA;
    this.createDoubleArray(
        movementInput2, rotationYaw2, sum, posY, sum2, doubleValue, doubleValue2, doubleValue3);
    double doubleValue4 = doubleArray[0];
    double doubleValue5 = doubleArray[1];
    double doubleValue6 = doubleArray[2];
    double sum3 = sum + doubleValue4;
    double posY2 = this.mcAA.MC_FIELDDA.MC_FIELDpA;
    double sum4 = sum2 + doubleValue6;
    int intValue = MC_CLASSRA.MC_METHODGC(sum);
    int intValue2 = (int) MathHelper.getLong(posY - 1.0);
    int intValue3 = MC_CLASSRA.MC_METHODGC(sum2);
    MC_CLASSoA blockPos = new MC_CLASSoA(intValue, intValue2, intValue3);
    int intValue4 = MC_CLASSRA.MC_METHODGC(sum3);
    int intValue5 = (int) MathHelper.getLong(posY2 - 1.0);
    int intValue6 = MC_CLASSRA.MC_METHODGC(sum4);
    MC_CLASSoA blockPos2 = new MC_CLASSoA(intValue4, intValue5, intValue6);
    this.height = 0.0F;
    this.z = 0.0F;
    byte byteValue = 1;
    if (this.running) {
      if ((this.scaffoldMode1_8.matchesInt(intValue, intValue2, intValue3) || this.isValid())
          && this.matchesMcoA(blockPos, sum, posY, sum2)) {
        this.update();
        byteValue = 0;
      }

      if (byteValue != 0
          && this.scaffoldMode1_8.doublePredict.isActive()
          && this.scaffoldMode1_8.matchesInt(intValue4, intValue5, intValue6)
          && this.matchesMcoA(blockPos2, sum3, posY2, sum4)) {
        this.update();
        byteValue = 0;
      }
    }

    if (byteValue != 0) {
      MathHelper.getDouble7(
          this.mcAA.MC_FIELDDA.MC_FIELD4A * this.mcAA.MC_FIELDDA.MC_FIELD4A
              + this.mcAA.MC_FIELDDA.MC_FIELD5A * this.mcAA.MC_FIELDDA.MC_FIELD5A);
      if (this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDFA >= 0.0F
          && this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDGA == 0.0F) {
        this.yaw = -45.0F;
        this.mcAA.MC_FIELDDA.MC_FIELDHA -= 45.0F;
        this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDGA = -this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDFA;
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
      MC_CLASSoA blockPos,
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
                doubleValue2 + this.mcAA.MC_FIELDDA.MC_METHODsC(),
                doubleValue3,
                this.mcAA.MC_FIELDDA.MC_FIELDHA - height2,
                this.mcAA.MC_FIELDDA.MC_FIELDrA,
                blockPos);
        scaffoldPlaceResults[floatValueIndex] = scaffoldPlaceResul;
      }

      if (scaffoldPlaceResul.object != null) {
        if (!flag) {
          this.height = height2;
          return true;
        }

        if (((MC_CLASSnA) scaffoldPlaceResul.object)
            .MC_METHOD5A()
            .MC_METHODpB(((MC_CLASSnA) scaffoldPlaceResul.object).MC_FIELDKB)
            .MC_METHOD3C(blockPos)) {
          this.height = height2;
          return true;
        }
      }
    }

    return false;
  }

  public void reset2() {
    double difference = this.mcAA.MC_FIELDDA.MC_FIELDoA - this.mcAA.MC_FIELDDA.MC_FIELDpB;
    double difference2 = this.mcAA.MC_FIELDDA.MC_FIELDqA - this.mcAA.MC_FIELDDA.MC_FIELDqB;
    MathHelper.getDouble7(difference * difference + difference2 * difference2);
    this.x = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    this.y = this.mcAA.MC_FIELDDA.MC_FIELDrA;
    this.mcAA.MC_FIELDDA.MC_FIELDrA = 83.51223F;
    this.mcnA = null;
    int intValue = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDoA);
    int intValue2 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDqA);
    int intValue3 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDpA - 1.0);
    MC_CLASSaA itemStack;
    MC_CLASSbA item;
    if ((itemStack =
                (MC_CLASSaA)
                    this.scaffoldMode1_8.moduleManager.minecraftBridge.minecraftGameBridge
                        .createObject())
            != null
        && itemStack.MC_METHODvA() != null
        && ((item = itemStack.MC_METHODvA()) instanceof MC_CLASSoB
            || item == MC_CLASSbA.MC_METHODzC(MC_CLASSDB.MC_FIELDQC))) {
      int intValue4 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDpA);
      if (this.mcAA.MC_FIELDlA.MC_METHOD9A(new MC_CLASSoA(intValue, intValue4, intValue2))
          == MC_CLASSDB.MC_FIELD2B.MC_METHOD1C()) {
        intValue3 = intValue4;
      }
    }

    MC_CLASSoA blockPos = new MC_CLASSoA(intValue, intValue3, intValue2);
    MathHelper.getDouble7(
        this.mcAA.MC_FIELDDA.MC_FIELD4A * this.mcAA.MC_FIELDDA.MC_FIELD4A
            + this.mcAA.MC_FIELDDA.MC_FIELD5A * this.mcAA.MC_FIELDDA.MC_FIELD5A);
    this.mcAA.MC_FIELDDA.MC_FIELDHA = this.mcAA.MC_FIELDDA.MC_FIELDHA - this.height;
    ScaffoldPlaceResult scaffoldPlaceResul;
    if ((scaffoldPlaceResul =
                this.createScaffoldPlaceResul(
                    this.mcAA.MC_FIELDDA.MC_FIELDoA,
                    this.mcAA.MC_FIELDDA.MC_FIELDpA + this.mcAA.MC_FIELDDA.MC_METHODsC(),
                    this.mcAA.MC_FIELDDA.MC_FIELDqA,
                    this.mcAA.MC_FIELDDA.MC_FIELDHA,
                    this.mcAA.MC_FIELDDA.MC_FIELDrA,
                    blockPos))
            .object
        != null) {
      this.mcAA.MC_FIELDDA.MC_FIELDrA = scaffoldPlaceResul.y;
      this.mcnA = (MC_CLASSnA) scaffoldPlaceResul.object;
    }

    this.pitch = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    this.mcAA.MC_FIELDDA.MC_FIELDDC = this.mcAA.MC_FIELDDA.MC_FIELDHA;
  }

  public void reset3() {
    this.mcAA.MC_FIELDDA.MC_FIELDHA = this.x;
    this.mcAA.MC_FIELDDA.MC_FIELDHA = this.mcAA.MC_FIELDDA.MC_FIELDHA - this.z;
    this.mcAA.MC_FIELDDA.MC_FIELDHA = this.mcAA.MC_FIELDDA.MC_FIELDHA - this.yaw;
    this.mcAA.MC_FIELDDA.MC_FIELDiC = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    this.mcAA.MC_FIELDDA.MC_FIELDrA = this.y;
  }

  public ScaffoldPlaceResult createScaffoldPlaceResul(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      MC_CLASSoA blockPos) {
    MC_CLASSnA rayTraceResult = null;
    double doubleValue4 = 4.5;
    float floatValue3 = floatValue2;
    MC_CLASSyA vec3d = new MC_CLASSyA(doubleValue, doubleValue2, doubleValue3);
    MC_CLASSyA vec3d2 = new MC_CLASSyA(doubleValue, blockPos.MC_METHOD7A() + 0.5, doubleValue3);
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

      MC_CLASSnA rayTraceResult2;
      MC_CLASSnA mcnA2;
      if ((mcnA2 = this.createMcnA(floatValue, total, doubleValue, doubleValue2, doubleValue3))
              != null
          && mcnA2.MC_FIELD_B == MC_CLASSiB.MC_FIELDjC
          && ((rayTraceResult2 = this.mcAA.MC_FIELDlA.MC_METHOD2C(vec3d, mcnA2.MC_FIELDBC)) == null
              || rayTraceResult2.MC_FIELDKB == mcnA2.MC_FIELDKB)
          && this.mcAA.MC_FIELDlA.MC_METHOD2C(vec3d2, mcnA2.MC_FIELDBC) == null) {
        if (mcnA2.MC_FIELDKB != MC_CLASS_A.MC_FIELDYC) {
          int y2 = (int) mcnA2.MC_FIELDBC.MC_FIELDHC;
          if (mcnA2.MC_FIELDBC.MC_FIELDHC - y2 < 0.15 || mcnA2.MC_FIELDBC.MC_FIELDHC - y2 > 0.85) {
            continue;
          }
        }

        if (mcnA2.MC_METHOD5A().MC_METHODpB(mcnA2.MC_FIELDKB).MC_METHOD3C(blockPos)) {
          rayTraceResult = mcnA2;
          floatValue3 = total;
          break;
        }

        double doubleValue5;
        if ((doubleValue5 =
                MathHelper.getDouble7(
                    this.mcAA.MC_FIELDDA.MC_METHOD_C(
                        mcnA2.MC_FIELDBC.MC_FIELDGC,
                        mcnA2.MC_FIELDBC.MC_FIELDHC,
                        mcnA2.MC_FIELDBC.MC_FIELDIC)))
            < doubleValue4) {
          rayTraceResult = mcnA2;
          floatValue3 = total;
          doubleValue4 = doubleValue5;
        }
      }
    }

    return new ScaffoldPlaceResult(rayTraceResult, floatValue, floatValue3);
  }

  public double[] createDoubleArray(MC_CLASSHA movementInput, float floatValue) {
    float product = movementInput.MC_FIELDGA * 0.98F;
    float product2 = movementInput.MC_FIELDFA * 0.98F;
    double motionZ = this.mcAA.MC_FIELDDA.MC_FIELD5A;
    double motionY = this.mcAA.MC_FIELDDA.MC_FIELDIA;
    double motionX = this.mcAA.MC_FIELDDA.MC_FIELD4A;
    double posZ = this.mcAA.MC_FIELDDA.MC_FIELDqA;
    double posY = this.mcAA.MC_FIELDDA.MC_FIELDpA;
    double posX = this.mcAA.MC_FIELDDA.MC_FIELDoA;
    float floatValue2 = 0.0F;
    return this.createDoubleArray(
        product, floatValue2, product2, floatValue, posX, posY, posZ, motionX, motionY, motionZ);
  }

  public double[] createDoubleArray(
      MC_CLASSHA movementInput,
      float floatValue,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    float product = movementInput.MC_FIELDGA * 0.98F;
    float product2 = movementInput.MC_FIELDFA * 0.98F;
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
    MC_CLASSoA blockPos = new MC_CLASSoA(doubleValue, doubleValue2 - 1.0, doubleValue3);
    if (this.mcAA.MC_FIELDDA.MC_FIELD3A) {
      floatValue5 = this.mcAA.MC_FIELDlA.MC_METHOD9A(blockPos).MC_METHODkB().MC_FIELDOC * 0.91F;
    }

    float quotient = 0.16277136F / (floatValue5 * floatValue5 * floatValue5);
    float jumpMovementFactor;
    if (this.mcAA.MC_FIELDDA.MC_FIELD3A) {
      jumpMovementFactor = this.mcAA.MC_FIELDDA.MC_METHODxC() * quotient;
    } else {
      jumpMovementFactor = this.mcAA.MC_FIELDDA.MC_FIELDPC;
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
      if ((sum = MC_CLASSRA.MC_METHODyC(sum)) < 1.0F) {
        sum = 1.0F;
      }

      sum = floatValue4 / sum;
      floatValue *= sum;
      floatValue2 *= sum;
      floatValue3 *= sum;
      floatValue4 = MC_CLASSRA.MC_METHODEC(floatValue5 * (float) (Math.PI / 180.0));
      floatValue5 = MC_CLASSRA.MC_METHODFC(floatValue5 * (float) (Math.PI / 180.0));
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

  public final MC_CLASSyA createMcyA(float floatValue, float floatValue2) {
    float floatValue3 =
        MC_CLASSRA.MC_METHODFC(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    floatValue = MC_CLASSRA.MC_METHODEC(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    float floatValue4 = -MC_CLASSRA.MC_METHODFC(-floatValue2 * (float) (Math.PI / 180.0));
    floatValue2 = MC_CLASSRA.MC_METHODEC(-floatValue2 * (float) (Math.PI / 180.0));
    return new MC_CLASSyA(floatValue * floatValue4, floatValue2, floatValue3 * floatValue4);
  }

  public MC_CLASSnA createMcnA(float floatValue, float floatValue2) {
    double posX = this.mcAA.MC_FIELDDA.MC_FIELDoA;
    double sum = this.mcAA.MC_FIELDDA.MC_FIELDpA + this.mcAA.MC_FIELDDA.MC_METHODsC();
    double posZ = this.mcAA.MC_FIELDDA.MC_FIELDqA;
    return this.createMcnA(floatValue, floatValue2, posX, sum, posZ);
  }

  public MC_CLASSnA createMcnA(
      float floatValue,
      float blockReachDistance,
      double doubleValue,
      double doubleValue2,
      double doubleValue3) {
    MC_CLASSyA vec3d = new MC_CLASSyA(doubleValue, doubleValue2, doubleValue3);
    MC_CLASSyA mcyA = this.createMcyA(floatValue, blockReachDistance);
    blockReachDistance = this.mcAA.MC_FIELDkA.MC_METHODBD();
    MC_CLASSyA mcyA2 =
        this.createMcyA(
            vec3d,
            mcyA.MC_FIELDGC * blockReachDistance,
            mcyA.MC_FIELDHC * blockReachDistance,
            mcyA.MC_FIELDIC * blockReachDistance);
    return this.mcAA.MC_FIELDlA.MC_METHOD0C(vec3d, mcyA2, false, false, true);
  }

  public MC_CLASSyA createMcyA(
      MC_CLASSyA vec3d, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSyA(
        vec3d.MC_FIELDGC + doubleValue,
        vec3d.MC_FIELDHC + doubleValue2,
        vec3d.MC_FIELDIC + doubleValue3);
  }

  public void reset4() {
    this.scaffoldMode1_8.color = 0;
    this.running = false;
  }
}
