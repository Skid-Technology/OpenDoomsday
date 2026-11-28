package com.doomsdayclient.module.player.scaffold;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;
import java.util.stream.Stream;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSuB;

public class ScaffoldSupport1_14 {
  public ScaffoldMode1_14 scaffoldMode1_14;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public float x;
  public float y;
  public float z;
  public int index;
  public float width;
  public int count;
  public float height;
  public int size;
  private MC_CLASSjA mcjA = null;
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

  public ScaffoldSupport1_14(ScaffoldMode1_14 scaffoldMode1_142) {
    this.scaffoldMode1_14 = scaffoldMode1_142;
  }

  public boolean matchesBoolean(boolean flag) {
    if (this.scaffoldMode1_14.noSprint.isActive()) {
      return false;
    } else if (this.scaffoldMode1_14.diagonalNoSprint.isActive()
        && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDFA.MC_FIELDXA)) > 30.0F) {
      return false;
    } else {
      return ((this.height == 0.0F && this.scaffoldMode1_14.isActive7()) && (flag));
    }
  }

  public boolean isActive() {
    float rotationYaw = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    MC_CLASSJA movementInput = this.mcAA.MC_FIELDFA.MC_FIELDGA;
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(movementInput, rotationYaw))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    return (this.getMcMA(new MC_CLASSMA(doubleValue, doubleValue2, doubleValue3)) != null);
  }

  public MC_CLASSMA getMcMA(MC_CLASSMA vector3d) {
    if (!this.scaffoldMode1_14.isActive7()) {
      return null;
    } else {
      double total = vector3d.MC_FIELDSA;
      double y2 = vector3d.MC_FIELDTA;
      double total2 = vector3d.MC_FIELDUA;
      byte byteValue = 0;

      byte byteValue2;
      for (byteValue2 = 0;
          total != 0.0
              && this.createStream(
                          this.mcAA.MC_FIELDFA,
                          this.mcAA.MC_FIELDFA.MC_METHOD0B().MC_METHODBC(total, -1.25, 0.0))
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
              && this.createStream(
                          this.mcAA.MC_FIELDFA,
                          this.mcAA.MC_FIELDFA.MC_METHOD0B().MC_METHODBC(0.0, -1.25, total2))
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
          && this.createStream(
                      this.mcAA.MC_FIELDFA,
                      this.mcAA.MC_FIELDFA.MC_METHOD0B().MC_METHODBC(total, -1.25, total2))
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

      return byteValue == 0 && byteValue2 == 0 ? null : new MC_CLASSMA(total, y2, total2);
    }
  }

  public Object createObject(Object mcMA, Object vector3d) {
    if (mcMA != this.mcAA.MC_FIELDFA) {
      return vector3d;
    } else if ((mcMA = this.getMcMA((MC_CLASSMA) vector3d)) != null) {
      this.initialized = true;
      return mcMA;
    } else {
      return vector3d;
    }
  }

  public void execute() {
    if (this.mcAA.MC_FIELDFA.MC_METHOD_A()) {
      this.scaffoldMode1_14.writeBoolean(false);
    }
  }

  public boolean isValid() {
    if (this.scaffoldMode1_14.noSprint.isActive()) {
      return true;
    } else {
      return (this.scaffoldMode1_14.diagonalNoSprint.isActive()
          && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDFA.MC_FIELDXA)) > 30.0F);
    }
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDFA.MC_FIELDGA == object) {
      if (this.isValid()) {
        this.scaffoldMode1_14.writeBoolean(false);
      }

      var playerPosition = this.mcAA.MC_FIELDFA.MC_METHODHC();
      MC_CLASSkB.MC_METHODVC(playerPosition.MC_FIELDSA);
      MC_CLASSkB.MC_METHODVC(playerPosition.MC_FIELDTA - 1.0);
      MC_CLASSkB.MC_METHODVC(playerPosition.MC_FIELDUA);
      if (this.initialized) {
        this.length++;
      } else {
        this.length = 0;
      }

      if (this.mcjA != null
          && (this.length > 0
                  && this.scaffoldMode1_14.ticks > this.scaffoldMode1_14.placeDelay.getIndex()
              || !this.scaffoldMode1_14.isActive7())) {
        this.scaffoldMode1_14.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
            this.scaffoldMode1_14, this.mcjA);
      }

      this.scaffoldMode1_14.ticks++;
      this.clearState();
      this.refresh();
      this.initialized = false;
      if (this.height != 0.0F) {
        this.scaffoldMode1_14.writeBoolean(false);
      }

      this.scaffoldMode1_14.writeBoolean(this.matchesBoolean(this.mcAA.MC_FIELDFA.MC_METHOD_A()));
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
    this.mcAA.MC_FIELDFA.MC_FIELDXA = this.mcAA.MC_FIELDFA.MC_FIELDXA + this.z;
  }

  public boolean matchesMckA(
      MC_CLASSkA blockPos, double doubleValue, double doubleValue2, double doubleValue3) {
    if (this.isValid()) {
      this.height = 180.0F;
      return true;
    } else {
      MC_CLASSJA movementInput = this.mcAA.MC_FIELDFA.MC_FIELDGA;
      float moveForward = this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDIA;
      if (moveForward >= 0.0F) {
        this.height = 180.0F;
        if (this.createScaffoldPlaceResul(
                        doubleValue,
                        doubleValue2 + this.mcAA.MC_FIELDFA.MC_METHOD_C(),
                        doubleValue3,
                        this.mcAA.MC_FIELDFA.MC_FIELDXA - this.height,
                        this.mcAA.MC_FIELDFA.MC_FIELDyA,
                        blockPos)
                    .object
                != null
            && moveForward != 0.0F) {
          return true;
        } else if (this.createScaffoldPlaceResul(
                        doubleValue,
                        doubleValue2 + this.mcAA.MC_FIELDFA.MC_METHOD_C(),
                        doubleValue3,
                        this.mcAA.MC_FIELDFA.MC_FIELDXA - this.height,
                        this.mcAA.MC_FIELDFA.MC_FIELDyA,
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
    float rotationYaw = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    MC_CLASSJA movementInput = this.mcAA.MC_FIELDFA.MC_FIELDGA;
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(movementInput, rotationYaw))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    if (this.getMcMA(new MC_CLASSMA(doubleValue, doubleValue2, doubleValue3)) != null) {
      if (!this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDQA) {
        this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDQA = true;
        if (this.scaffoldMode1_14.fastSneak.isActive()) {
          this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDIA *= 0.52F;
          this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDHA *= 0.52F;
        } else {
          this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDIA *= 0.3F;
          this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDHA *= 0.3F;
        }
      }

      if (this.scaffoldMode1_14.doubleSneak.isActive()) {
        this.loaded = true;
      } else {
        this.loaded = false;
      }
    } else {
      if (this.loaded && !this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDQA) {
        this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDQA = true;
        this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDIA *= 0.3F;
        this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDHA *= 0.3F;
        this.loaded = false;
      }
    }
  }

  public void clearState() {
    this.yaw = 0.0F;
    float rotationYaw = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    MC_CLASSJA movementInput = this.mcAA.MC_FIELDFA.MC_FIELDGA;
    double[] doubleArray;
    double doubleValue = (doubleArray = this.createDoubleArray(movementInput, rotationYaw))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    MC_CLASSMA positionVec;
    double sum = (positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC()).MC_FIELDSA + doubleValue;
    double y2 = positionVec.MC_FIELDTA;
    double sum2 = positionVec.MC_FIELDUA + doubleValue3;
    float rotationYaw2 = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    MC_CLASSJA movementInput2 = this.mcAA.MC_FIELDFA.MC_FIELDGA;
    this.createDoubleArray(
        movementInput2, rotationYaw2, sum, y2, sum2, doubleValue, doubleValue2, doubleValue3);
    double doubleValue4 = doubleArray[0];
    double doubleValue5 = doubleArray[1];
    double doubleValue6 = doubleArray[2];
    double sum3 = sum + doubleValue4;
    double y3 = positionVec.MC_FIELDTA;
    double sum4 = sum2 + doubleValue6;
    int intValue = MC_CLASSkB.MC_METHODVC(sum);
    int intValue2 = (int) MathHelper.getLong(y2 - 1.0);
    int intValue3 = MC_CLASSkB.MC_METHODVC(sum2);
    MC_CLASSkA blockPos = new MC_CLASSkA(intValue, intValue2, intValue3);
    int intValue4 = MC_CLASSkB.MC_METHODVC(sum3);
    int intValue5 = (int) MathHelper.getLong(y3 - 1.0);
    int intValue6 = MC_CLASSkB.MC_METHODVC(sum4);
    MC_CLASSkA blockPos2 = new MC_CLASSkA(intValue4, intValue5, intValue6);
    this.height = 0.0F;
    this.z = 0.0F;
    byte byteValue = 1;
    if (this.running) {
      if ((this.scaffoldMode1_14.matchesInt(intValue, intValue2, intValue3) || this.isValid())
          && this.matchesMckA(blockPos, sum, y2, sum2)) {
        this.update();
        byteValue = 0;
      }

      if (byteValue != 0
          && this.scaffoldMode1_14.doublePredict.isActive()
          && this.scaffoldMode1_14.matchesInt(intValue4, intValue5, intValue6)
          && this.matchesMckA(blockPos2, sum3, y3, sum4)) {
        this.update();
        byteValue = 0;
      }
    }

    if (byteValue != 0) {
      MC_CLASSMA motion;
      MathHelper.getDouble7(
          (motion = this.mcAA.MC_FIELDFA.MC_METHODeA()).MC_FIELDSA * motion.MC_FIELDSA
              + motion.MC_FIELDUA * motion.MC_FIELDUA);
      if (this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDIA >= 0.0F
          && this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDHA == 0.0F) {
        this.yaw = -45.0F;
        this.mcAA.MC_FIELDFA.MC_FIELDXA -= 45.0F;
        this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDHA = -this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDIA;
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
      MC_CLASSkA blockPos,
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
                doubleValue2 + this.mcAA.MC_FIELDFA.MC_METHOD_C(),
                doubleValue3,
                this.mcAA.MC_FIELDFA.MC_FIELDXA - height2,
                this.mcAA.MC_FIELDFA.MC_FIELDyA,
                blockPos);
        scaffoldPlaceResults[floatValueIndex] = scaffoldPlaceResul;
      }

      if (scaffoldPlaceResul.object != null) {
        if (!flag) {
          this.height = height2;
          return true;
        }

        if (((MC_CLASSjA) scaffoldPlaceResul.object)
            .MC_METHODzA()
                .MC_METHOD5B(((MC_CLASSjA) scaffoldPlaceResul.object).MC_METHODZB())
                .MC_METHODLD(blockPos)) {
          this.height = height2;
          return true;
        }
      }
    }

    return false;
  }

  public void reset2() {
    MC_CLASSMA positionVec;
    double difference =
        (positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC()).MC_FIELDSA
            - this.mcAA.MC_FIELDFA.MC_FIELDkB;
    double difference2 = positionVec.MC_FIELDUA - this.mcAA.MC_FIELDFA.MC_FIELDlB;
    MathHelper.getDouble7(difference * difference + difference2 * difference2);
    this.x = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    this.y = this.mcAA.MC_FIELDFA.MC_FIELDyA;
    this.mcAA.MC_FIELDFA.MC_FIELDyA = 83.51223F;
    this.mcjA = null;
    int intValue = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDSA);
    int intValue2 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDUA);
    int intValue3 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDTA - 1.0);
    MC_CLASSpA itemStack;
    if ((itemStack =
                (MC_CLASSpA)
                    this.scaffoldMode1_14.moduleManager.minecraftBridge.minecraftGameBridge
                        .createObject())
            != null
        && itemStack.MC_METHODVB() != null
        && itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDeC) {
      int intValue4 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDTA);
      if (this.mcAA.MC_FIELDjA.MC_METHOD4A(new MC_CLASSkA(intValue, intValue4, intValue2))
          == MC_CLASS0A.MC_FIELDPB.MC_METHODJD()) {
        intValue3 = intValue4;
      }
    }

    MC_CLASSkA blockPos = new MC_CLASSkA(intValue, intValue3, intValue2);
    MC_CLASSMA motion;
    MathHelper.getDouble7(
        (motion = this.mcAA.MC_FIELDFA.MC_METHODeA()).MC_FIELDSA * motion.MC_FIELDSA
            + motion.MC_FIELDUA * motion.MC_FIELDUA);
    this.mcAA.MC_FIELDFA.MC_FIELDXA = this.mcAA.MC_FIELDFA.MC_FIELDXA - this.height;
    ScaffoldPlaceResult scaffoldPlaceResul;
    if ((scaffoldPlaceResul =
                this.createScaffoldPlaceResul(
                    positionVec.MC_FIELDSA,
                    positionVec.MC_FIELDTA + this.mcAA.MC_FIELDFA.MC_METHOD_C(),
                    positionVec.MC_FIELDUA,
                    this.mcAA.MC_FIELDFA.MC_FIELDXA,
                    this.mcAA.MC_FIELDFA.MC_FIELDyA,
                    blockPos))
            .object
        != null) {
      this.mcAA.MC_FIELDFA.MC_FIELDyA = scaffoldPlaceResul.y;
      this.mcjA = (MC_CLASSjA) scaffoldPlaceResul.object;
    }

    this.pitch = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    this.mcAA.MC_FIELDFA.MC_FIELDEC = this.mcAA.MC_FIELDFA.MC_FIELDXA;
  }

  public void reset3() {
    this.mcAA.MC_FIELDFA.MC_FIELDXA = this.x;
    this.mcAA.MC_FIELDFA.MC_FIELDXA = this.mcAA.MC_FIELDFA.MC_FIELDXA - this.z;
    this.mcAA.MC_FIELDFA.MC_FIELDXA = this.mcAA.MC_FIELDFA.MC_FIELDXA - this.yaw;
    this.mcAA.MC_FIELDFA.MC_FIELDUC = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    this.mcAA.MC_FIELDFA.MC_FIELDyA = this.y;
  }

  public ScaffoldPlaceResult createScaffoldPlaceResul(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      MC_CLASSkA blockPos) {
    MC_CLASSjA blockRayTraceResult = null;
    double doubleValue4 = 4.5;
    float floatValue3 = floatValue2;
    MC_CLASSMA vector3d = new MC_CLASSMA(doubleValue, doubleValue2, doubleValue3);
    MC_CLASSMA vector3d2 = new MC_CLASSMA(doubleValue, blockPos.MC_METHOD2A() + 0.5, doubleValue3);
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

      MC_CLASSjA blockRayTraceResult2;
      MC_CLASSjA mcjA2;
      if ((mcjA2 = this.createMcjA(floatValue, total, doubleValue, doubleValue2, doubleValue3))
                  .MC_METHODfD()
              != MC_CLASSuB.MC_FIELDCC
          && mcjA2.MC_METHODfD() == MC_CLASSuB.MC_FIELDtC
          && ((blockRayTraceResult2 =
                          this.mcAA.MC_FIELDjA.MC_METHODKD(
                              new MC_CLASS6B(
                                  vector3d,
                                  mcjA2.MC_METHODYD(),
                                  MC_CLASS7B.MC_FIELDfC,
                                  MC_CLASS8B.MC_FIELDgC,
                                  this.mcAA.MC_FIELDFA)))
                      .MC_METHODfD()
                  == MC_CLASSuB.MC_FIELDCC
              || blockRayTraceResult2.MC_METHODZB() == mcjA2.MC_METHODZB())
          && this.mcAA
                  .MC_FIELDjA
                  .MC_METHODKD(
                      new MC_CLASS6B(
                          vector3d2,
                          mcjA2.MC_METHODYD(),
                          MC_CLASS7B.MC_FIELDfC,
                          MC_CLASS8B.MC_FIELDgC,
                          this.mcAA.MC_FIELDFA))
                  .MC_METHODfD()
              == MC_CLASSuB.MC_FIELDCC) {
        if (mcjA2.MC_METHODZB() != MC_CLASSDB.MC_FIELDhC) {
          int y2 = (int) mcjA2.MC_METHODYD().MC_FIELDTA;
          if (mcjA2.MC_METHODYD().MC_FIELDTA - y2 < 0.15
              || mcjA2.MC_METHODYD().MC_FIELDTA - y2 > 0.85) {
            continue;
          }
        }

        if (mcjA2.MC_METHODzA().MC_METHOD5B(mcjA2.MC_METHODZB()).MC_METHODLD(blockPos)) {
          blockRayTraceResult = mcjA2;
          floatValue3 = total;
          break;
        }

        double doubleValue5;
        if ((doubleValue5 =
                MathHelper.getDouble7(this.mcAA.MC_FIELDFA.MC_METHODhD(mcjA2.MC_METHODYD())))
            < doubleValue4) {
          blockRayTraceResult = mcjA2;
          floatValue3 = total;
          doubleValue4 = doubleValue5;
        }
      }
    }

    return new ScaffoldPlaceResult(blockRayTraceResult, floatValue, floatValue3);
  }

  public double[] createDoubleArray(MC_CLASSJA movementInput, float floatValue) {
    MC_CLASSMA positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC();
    MC_CLASSMA motion = this.mcAA.MC_FIELDFA.MC_METHODeA();
    float product = movementInput.MC_FIELDHA * 0.98F;
    float product2 = movementInput.MC_FIELDIA * 0.98F;
    double z2 = motion.MC_FIELDUA;
    double y2 = motion.MC_FIELDTA;
    double x2 = motion.MC_FIELDSA;
    double z3 = positionVec.MC_FIELDUA;
    double y3 = positionVec.MC_FIELDTA;
    double x3 = positionVec.MC_FIELDSA;
    float floatValue2 = 0.0F;
    return this.createDoubleArray(
        product, floatValue2, product2, floatValue, x3, y3, z3, x2, y2, z2);
  }

  public double[] createDoubleArray(
      MC_CLASSJA movementInput,
      float floatValue,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    float product = movementInput.MC_FIELDHA * 0.98F;
    float product2 = movementInput.MC_FIELDIA * 0.98F;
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
    MC_CLASSkA blockPos = new MC_CLASSkA(doubleValue, doubleValue2 - 1.0, doubleValue3);
    if (this.scaffoldMode1_14.isActive7()) {
      floatValue5 = this.mcAA.MC_FIELDjA.MC_METHOD4A(blockPos).MC_METHODuB().MC_METHODGD() * 0.91F;
    }

    float quotient = 0.16277136F / (floatValue5 * floatValue5 * floatValue5);
    float jumpMovementFactor;
    if (this.scaffoldMode1_14.isActive7()) {
      jumpMovementFactor = this.mcAA.MC_FIELDFA.MC_METHODHD() * quotient;
    } else {
      jumpMovementFactor = this.mcAA.MC_FIELDFA.MC_FIELDXC;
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
      if ((sum = MC_CLASSkB.MC_METHODID(sum)) < 1.0F) {
        sum = 1.0F;
      }

      sum = floatValue4 / sum;
      floatValue *= sum;
      floatValue2 *= sum;
      floatValue3 *= sum;
      floatValue4 = MC_CLASSkB.MC_METHODSC(floatValue5 * (float) (Math.PI / 180.0));
      floatValue5 = MC_CLASSkB.MC_METHODTC(floatValue5 * (float) (Math.PI / 180.0));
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

  public final MC_CLASSMA createMcMA(float floatValue, float doubleValue) {
    float floatValue2 =
        MC_CLASSkB.MC_METHODTC(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    floatValue = MC_CLASSkB.MC_METHODSC(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    float floatValue3 = -MC_CLASSkB.MC_METHODTC(-doubleValue * (float) (Math.PI / 180.0));
    doubleValue = MC_CLASSkB.MC_METHODSC(-doubleValue * (float) (Math.PI / 180.0));
    return new MC_CLASSMA(
        (double) (floatValue * floatValue3),
        (double) doubleValue,
        (double) (floatValue2 * floatValue3));
  }

  public MC_CLASShA createMchA(float floatValue, float floatValue2) {
    MC_CLASSMA positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC();
    double x2 = positionVec.MC_FIELDSA;
    double sum = positionVec.MC_FIELDTA + this.mcAA.MC_FIELDFA.MC_METHOD_C();
    double z2 = positionVec.MC_FIELDUA;
    return this.createMcjA(floatValue, floatValue2, x2, sum, z2);
  }

  public MC_CLASSjA createMcjA(
      float floatValue,
      float blockReachDistance,
      double doubleValue,
      double doubleValue2,
      double doubleValue3) {
    MC_CLASSMA vector3d = new MC_CLASSMA(doubleValue, doubleValue2, doubleValue3);
    MC_CLASSMA mcMA = this.createMcMA(floatValue, blockReachDistance);
    blockReachDistance = this.mcAA.MC_FIELDnA.MC_METHODgD();
    MC_CLASSMA mcMA2 =
        this.createMcMA(
            vector3d,
            mcMA.MC_FIELDSA * blockReachDistance,
            mcMA.MC_FIELDTA * blockReachDistance,
            mcMA.MC_FIELDUA * blockReachDistance);
    return this.mcAA.MC_FIELDjA.MC_METHODKD(
        new MC_CLASS6B(
            vector3d, mcMA2, MC_CLASS7B.MC_FIELDfC, MC_CLASS8B.MC_FIELDgC, this.mcAA.MC_FIELDFA));
  }

  public MC_CLASSMA createMcMA(
      MC_CLASSMA vector3d, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSMA(
        vector3d.MC_FIELDSA + doubleValue,
        vector3d.MC_FIELDTA + doubleValue2,
        vector3d.MC_FIELDUA + doubleValue3);
  }

  public void reset4() {
    this.scaffoldMode1_14.color = 0;
    this.running = false;
  }

  public Stream createStream(MC_CLASSPA entity, MC_CLASSaB axisAlignedBB) {
    return (Stream)
        this.scaffoldMode1_14.moduleManager.minecraftBridge.attackInteractionHandler.createObject(
            entity, axisAlignedBB);
  }
}
