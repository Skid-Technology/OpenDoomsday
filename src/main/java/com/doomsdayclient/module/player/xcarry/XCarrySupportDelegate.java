package com.doomsdayclient.module.player.xcarry;

import com.doomsdayclient.module.player.scaffold.ScaffoldMode1_13_1;
import com.doomsdayclient.module.player.scaffold.ScaffoldPlaceResult;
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
import net.minecraft.obf.MC_CLASSoB;

public class XCarrySupportDelegate {
  public ScaffoldMode1_13_1 scaffoldMode1_13_1;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public float x;
  public float y;
  public int index;
  private MC_CLASSfA mcfA;
  private MC_CLASS4A mc4A;
  public float z;
  public int count;
  public float width;
  public boolean enabled;
  private MC_CLASSfA mcfA2;
  public float height;
  public float yaw;
  public float pitch;
  public float scale;
  public float alpha;
  public boolean active;
  public boolean visible;
  public boolean initialized;
  public boolean running;
  public int size;
  public long address;
  public float red;
  public boolean loaded;

  public XCarrySupportDelegate(ScaffoldMode1_13_1 scaffoldMode1_13_12) {
    this.scaffoldMode1_13_1 = scaffoldMode1_13_12;
  }

  public void update() {
    this.mcfA = null;
    this.index = 0;
    this.pitch = 0.0F;
  }

  public void refresh() {
    if (!this.initialized && this.mcAA.MC_FIELDAA.MC_METHOD_A()) {
      this.scaffoldMode1_13_1.writeBoolean(false);
    }

    this.initialized = false;
    this.visible = true;
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDAA.MC_FIELDBA == object) {
      if (this.scaffoldMode1_13_1.noSprint.isActive()) {
        this.scaffoldMode1_13_1.writeBoolean(false);
      }

      if (this.scaffoldMode1_13_1.diagonalNoSprint.isActive()
          && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDAA.MC_FIELDVA)) > 30.0F) {
        this.scaffoldMode1_13_1.writeBoolean(false);
      }

      this.reset2();
      MC_CLASSCA movementInput;
      if ((movementInput = (MC_CLASSCA) object).MC_FIELDCA == 0.0F
          && movementInput.MC_FIELDDA == 0.0F) {
        this.enabled = false;
      }

      int intValue = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD2A);
      MC_CLASSgA mcgA;
      int y2;
      if ((mcgA = this.getMcgA()) != null) {
        y2 = mcgA.MC_METHOD2A();
      } else {
        y2 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD3A - 1.0);
      }

      int intValue2 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD4A);
      if (this.index > 0) {
        this.index++;
      }

      if (this.size > 0) {
        this.size++;
      }

      if (this.size > this.scaffoldMode1_13_1.sneakTicks.getIndex()) {
        this.size = 0;
      }

      if (this.running && this.scaffoldMode1_13_1.scaffold.getInt() == ScaffoldMode1_13_1.index) {
        this.size = 1;
      }

      if (this.size > 0) {
        movementInput.MC_FIELDCA = (float) (movementInput.MC_FIELDCA * 0.3);
        movementInput.MC_FIELDDA = (float) (movementInput.MC_FIELDDA * 0.3);
        movementInput.MC_FIELDQA = true;
      }

      if (this.scaffoldMode1_13_1.matchesInt(intValue, y2, intValue2)
          && this.mcAA.MC_FIELDAA.MC_FIELDrA
          && this.mcAA.MC_FIELDAA.MC_FIELDWA <= 0.0
          && this.size == 0) {
        this.index = 1;
      }

      this.running = false;
      if (this.mcAA.MC_FIELDAA.MC_FIELDrA
          && this.enabled
          && this.scaffoldMode1_13_1.scaffold.getInt() == ScaffoldMode1_13_1.count) {
        this.index = 1;
      }

      if (!this.mcAA.MC_FIELDAA.MC_FIELDrA && this.index == 0) {
        this.index = 2;
        float moveForward = movementInput.MC_FIELDDA;
        float moveStrafe = movementInput.MC_FIELDCA;
        if (moveForward >= 0.0F) {
          this.scale = 180.0F;
        } else {
          this.scale = 0.0F;
        }

        if (moveForward == 0.0F) {
          if (moveStrafe > 0.0F) {
            this.scale = -90.0F;
          } else if (moveStrafe < 0.0F) {
            this.scale = 90.0F;
          }
        }

        this.active = this.mcAA.MC_FIELDAA.MC_METHOD_A();
        if (!this.active) {
          this.pitch = this.scale;
        }
      }

      if (this.index == 1) {
        this.enabled = true;
        this.initialized = true;
        this.mcAA.MC_FIELDAA.MC_METHODgC();
        this.visible = false;
        this.active = this.mcAA.MC_FIELDAA.MC_METHOD_A();
        float moveForward2 = movementInput.MC_FIELDDA;
        float moveStrafe2 = movementInput.MC_FIELDCA;
        if (moveForward2 >= 0.0F) {
          this.scale = 180.0F;
        } else {
          this.scale = 0.0F;
        }

        if (moveForward2 == 0.0F) {
          if (moveStrafe2 > 0.0F) {
            this.scale = -90.0F;
          } else if (moveStrafe2 < 0.0F) {
            this.scale = 90.0F;
          }
        }

        if (!this.active) {
          this.pitch = this.scale;
        }
      }

      if (this.index == 3 && this.active) {
        this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDDA = 0.0F;
        this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDCA = 0.0F;
        this.pitch = this.scale;
      }

      if (this.loaded) {
        this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDDA = 0.0F;
        this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDCA = 0.0F;
      }

      if (this.index > 2) {
        this.scaffoldMode1_13_1.writeBoolean(false);
      }

      this.clearState();
      if (this.mcfA != null) {
        this.scaffoldMode1_13_1.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
            this.scaffoldMode1_13_1, this.mcfA);
      }

      if (this.scaffoldMode1_13_1.timerSlow.isActive() && this.index > 0) {
        float floatValue = MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDAA.MC_FIELDVA));
        float x2 = this.scaffoldMode1_13_1.diagonalTimer.getX();
        float difference = this.scaffoldMode1_13_1.straightTimer.getX() - x2;
        float sum = difference - difference * (floatValue / 45.0F) + x2;
        this.red =
            this.scaffoldMode1_13_1.moduleManager.minecraftBridge.tickDeltaTimerAccess.getFloat();
        this.scaffoldMode1_13_1.moduleManager.minecraftBridge.tickDeltaTimerAccess.setFloat(sum);
      } else if (this.red != 0.0F) {
        this.scaffoldMode1_13_1.moduleManager.minecraftBridge.tickDeltaTimerAccess.setFloat(
            this.red);
        this.red = 0.0F;
      }

      this.scaffoldMode1_13_1.writeBoolean(this.matchesBoolean(this.mcAA.MC_FIELDAA.MC_METHOD_A()));
    }
  }

  public void clearState() {
    float rotationYaw = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    MC_CLASSCA movementInput = this.mcAA.MC_FIELDAA.MC_FIELDBA;
    double[] doubleArray;
    double doubleValue =
        (doubleArray =
                this.scaffoldMode1_13_1.createDoubleArray(
                    null, movementInput, null, rotationYaw, null))
            [0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    double sum = this.mcAA.MC_FIELDAA.MC_FIELD2A + doubleValue;
    double sum2 = this.mcAA.MC_FIELDAA.MC_FIELD3A + doubleValue2;
    double sum3 = this.mcAA.MC_FIELDAA.MC_FIELD4A + doubleValue3;
    int intValue = MC_CLASSgB.MC_METHODMC(sum);
    MC_CLASSgA mcgA;
    int y2;
    if ((mcgA = this.getMcgA()) != null) {
      y2 = mcgA.MC_METHOD2A();
    } else {
      y2 = MC_CLASSgB.MC_METHODMC(sum2 - 1.0);
    }

    int intValue2 = MC_CLASSgB.MC_METHODMC(sum3);
    MC_CLASSgA blockPos = new MC_CLASSgA(intValue, y2, intValue2);
    if (this.scaffoldMode1_13_1.matchesInt(intValue, y2, intValue2)
        && this.pitch != 0.0F
        && (this.createScaffoldPlaceResul(
                        sum,
                        sum2 + this.mcAA.MC_FIELDAA.MC_METHOD2C(),
                        sum3,
                        this.mcAA.MC_FIELDAA.MC_FIELDVA - this.pitch,
                        this.mcAA.MC_FIELDAA.MC_FIELD5A,
                        blockPos,
                        false)
                    .object
                == null
            || this.loaded)) {
      MC_CLASSgA mcgA2 = this.getMcgA();
      double sum4 = sum2 + this.mcAA.MC_FIELDAA.MC_METHOD2C();
      double sum5 = mcgA2.MC_METHOD1A() + 0.5;
      double sum6 = mcgA2.MC_METHOD3A() + 0.5;
      double sum7 = mcgA2.MC_METHOD2A() + 0.5;
      float floatValue = this.createFloatArray(sum, sum4, sum3, sum5, sum7, sum6)[0];
      this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDDA = 0.0F;
      this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDCA = 0.0F;
      this.pitch = this.mcAA.MC_FIELDAA.MC_FIELDVA % 360.0F - floatValue;
      this.loaded = true;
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
      float pitch2 = this.pitch + floatValues[floatValueIndex];
      ScaffoldPlaceResult scaffoldPlaceResul;
      if ((scaffoldPlaceResul = scaffoldPlaceResults[floatValueIndex]) == null) {
        scaffoldPlaceResul =
            this.createScaffoldPlaceResul(
                doubleValue,
                doubleValue2,
                doubleValue3,
                this.mcAA.MC_FIELDAA.MC_FIELDVA - pitch2,
                this.mcAA.MC_FIELDAA.MC_FIELD5A,
                blockPos,
                false);
        scaffoldPlaceResults[floatValueIndex] = scaffoldPlaceResul;
      }

      if (scaffoldPlaceResul.object != null) {
        if (!flag) {
          this.pitch = pitch2;
          return true;
        }

        if (((MC_CLASSfA) scaffoldPlaceResul.object)
            .MC_METHODzA()
                .MC_METHOD6B(((MC_CLASSfA) scaffoldPlaceResul.object).MC_FIELDEB)
                .MC_METHODDD(blockPos)) {
          this.pitch = pitch2;
          return true;
        }
      }
    }

    return false;
  }

  public void reset2() {
    if (this.index > 2) {
      ProbeUtil probeUtil = new ProbeUtil();
      this.z = (probeUtil.getFloat() - 0.5F) * 2.5F;
      this.count++;
      if (this.count >= 5) {
        this.z = -this.width;
        this.count = 0;
      }

      this.width = this.width + this.z;
      this.mcAA.MC_FIELDAA.MC_FIELDVA = this.mcAA.MC_FIELDAA.MC_FIELDVA + this.z;
    } else {
      this.z = 0.0F;
    }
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

  public boolean matchesBoolean(boolean flag) {
    if (this.pitch != 0.0F) {
      return false;
    } else if (this.scaffoldMode1_13_1.noSprint.isActive()) {
      return false;
    } else {
      return (!(this.scaffoldMode1_13_1.diagonalNoSprint.isActive()
              && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDAA.MC_FIELDVA)) > 30.0F)
          && (flag));
    }
  }

  public void reset3() {
    this.x = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    this.y = this.mcAA.MC_FIELDAA.MC_FIELD5A;
    this.mcAA.MC_FIELDAA.MC_FIELDVA = this.mcAA.MC_FIELDAA.MC_FIELDVA - this.pitch;
    this.mcAA.MC_FIELDAA.MC_FIELD5A = 83.51223F;
    int intValue = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD2A);
    MC_CLASSgA mcgA;
    int y2;
    if ((mcgA = this.getMcgA()) != null) {
      y2 = mcgA.MC_METHOD2A();
    } else {
      y2 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD3A - 1.0);
    }

    int intValue2 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD4A);
    MC_CLASSgA blockPos = new MC_CLASSgA(intValue, y2, intValue2);
    this.mcfA = null;
    if (this.index
        > (this.scaffoldMode1_13_1.scaffold.getInt() == ScaffoldMode1_13_1.index ? 3 : 2)) {
      ScaffoldPlaceResult scaffoldPlaceResul;
      if ((scaffoldPlaceResul =
                  this.createScaffoldPlaceResul(
                      this.mcAA.MC_FIELDAA.MC_FIELD2A,
                      this.mcAA.MC_FIELDAA.MC_FIELD3A + this.mcAA.MC_FIELDAA.MC_METHOD2C(),
                      this.mcAA.MC_FIELDAA.MC_FIELD4A,
                      this.mcAA.MC_FIELDAA.MC_FIELDVA,
                      this.mcAA.MC_FIELDAA.MC_FIELD5A,
                      blockPos,
                      this.visible))
              .object
          != null) {
        this.mcAA.MC_FIELDAA.MC_FIELD5A = scaffoldPlaceResul.y;
      }

      this.mcfA = (MC_CLASSfA) scaffoldPlaceResul.object;
    }

    if (this.mcAA.MC_FIELDAA.MC_FIELDrA) {
      this.loaded = false;
      this.pitch = 0.0F;
      if (this.index != 0) {
        this.running = true;
      }

      this.index = 0;
      this.visible = false;
    }

    this.mcAA.MC_FIELDAA.MC_FIELD_B = this.mcAA.MC_FIELDAA.MC_FIELDVA;
  }

  private float[] createFloatArray(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    double difference = doubleValue4 - doubleValue;
    double difference2 = doubleValue5 - doubleValue2;
    double doubleValue7;
    float floatValue =
        (float)
            (MathHelper.findDouble(doubleValue7 = doubleValue6 - doubleValue3, difference)
                    * 180.0
                    / Math.PI
                - 90.0);
    float floatValue2 =
        (float)
            (-MathHelper.lookupDouble(
                MathHelper.getDouble8(
                    difference2
                        / MathHelper.getDouble7(
                            doubleValue7 * doubleValue7 + difference * difference))));
    return new float[] {floatValue, floatValue2};
  }

  private float[] createFloatArray(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = doubleValue - this.mcAA.MC_FIELDAA.MC_FIELD2A;
    double difference2 =
        doubleValue2 - this.mcAA.MC_FIELDAA.MC_FIELD3A - this.mcAA.MC_FIELDAA.MC_METHOD2C();
    double doubleValue4;
    float floatValue =
        (float)
            (MathHelper.findDouble(
                        doubleValue4 = doubleValue3 - this.mcAA.MC_FIELDAA.MC_FIELD4A, difference)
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

  public ScaffoldPlaceResult createScaffoldPlaceResul(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      MC_CLASSgA blockPos,
      boolean flag) {
    MC_CLASSfA rayTraceResult = null;
    double doubleValue4 = 4.5;
    float floatValue3 = floatValue2;
    MC_CLASS4A vec3d = new MC_CLASS4A(doubleValue, doubleValue2, doubleValue3);
    MC_CLASS4A vec3d2 = new MC_CLASS4A(doubleValue, blockPos.MC_METHOD2A() + 0.5, doubleValue3);
    float total = 40.0F;

    while (total < 90.0F) {
      if (total > 89.0F) {
        total += 0.05F;
      } else if (total > 87.0F) {
        total += 0.05F;
      } else {
        total++;
      }

      MC_CLASSfA rayTraceResult2;
      MC_CLASSfA mcfA3;
      if ((mcfA3 = this.createMcfA(floatValue, total, doubleValue, doubleValue2, doubleValue3))
              != null
          && mcfA3.MC_FIELD8B == MC_CLASSoB.MC_FIELDmC
          && ((rayTraceResult2 = this.mcAA.MC_FIELDjA.MC_METHODCD(vec3d, mcfA3.MC_FIELD0B)) == null
              || rayTraceResult2.MC_FIELDEB == mcfA3.MC_FIELDEB)
          && (flag
              || mcfA3.MC_FIELDEB != MC_CLASSBB.MC_FIELDZC
                  && this.mcAA.MC_FIELDjA.MC_METHODCD(vec3d2, mcfA3.MC_FIELD0B) == null)
          && !(mcfA3.MC_METHODzA().MC_METHOD2A()
              >= doubleValue2 - this.mcAA.MC_FIELDAA.MC_METHOD2C() - 0.1)) {
        if (mcfA3.MC_METHODzA().MC_METHOD6B(mcfA3.MC_FIELDEB).MC_METHODDD(blockPos)) {
          rayTraceResult = mcfA3;
          floatValue3 = total;
          break;
        }

        double doubleValue5;
        if ((doubleValue5 =
                MathHelper.getDouble7(
                    this.mcAA.MC_FIELDAA.MC_METHODHD(
                        mcfA3.MC_FIELD0B.MC_FIELDDC,
                        mcfA3.MC_FIELD0B.MC_FIELDEC,
                        mcfA3.MC_FIELD0B.MC_FIELDFC)))
            < doubleValue4) {
          rayTraceResult = mcfA3;
          floatValue3 = total;
          doubleValue4 = doubleValue5;
        }
      }
    }

    return new ScaffoldPlaceResult(rayTraceResult, floatValue, floatValue3);
  }

  public void reset4() {
    this.height = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    this.yaw = this.mcAA.MC_FIELDAA.MC_FIELD5A;
    this.mcAA.MC_FIELDAA.MC_FIELDVA = this.x;
    this.mcAA.MC_FIELDAA.MC_FIELDVA = this.mcAA.MC_FIELDAA.MC_FIELDVA - this.z;
    this.mcAA.MC_FIELDAA.MC_FIELD5A = this.y;
  }

  private MC_CLASSfA createMcfA(int intValue, int intValue2, int intValue3) {
    MC_CLASS4A vec3d = new MC_CLASS4A(intValue + 0.5, intValue2 + 0.5, intValue3 + 0.5);
    if (this.mc4A == null) {
      MC_CLASSgA mcgA;
      if ((mcgA = this.getMcgA()) == null) {
        return null;
      } else {
        MC_CLASS4A vec3d2 =
            new MC_CLASS4A(
                mcgA.MC_METHOD1A() + 0.5, mcgA.MC_METHOD2A() + 0.5, mcgA.MC_METHOD3A() + 0.5);
        return this.mcAA.MC_FIELDjA.MC_METHODCD(vec3d, vec3d2);
      }
    } else {
      return this.mcAA.MC_FIELDjA.MC_METHODCD(vec3d, this.mc4A);
    }
  }

  private MC_CLASSgA getMcgA() {
    double difference = this.mcAA.MC_FIELDAA.MC_FIELD2A - 5.0;
    double count2 = this.mcAA.MC_FIELDAA.MC_FIELD2A + 5.0;
    double difference2 = this.mcAA.MC_FIELDAA.MC_FIELD3A - 5.0;
    double count3 = this.mcAA.MC_FIELDAA.MC_FIELD3A - 1.0;
    double difference3 = this.mcAA.MC_FIELDAA.MC_FIELD4A - 5.0;
    double count4 = this.mcAA.MC_FIELDAA.MC_FIELD4A + 5.0;
    double doubleValue = 6.0;
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    byte byteValue = 0;

    for (double index2 = difference; index2 <= count2; index2++) {
      for (double index3 = difference2; index3 <= count3; index3++) {
        for (double index4 = difference3; index4 <= count4; index4++) {
          int intValue4 = MC_CLASSgB.MC_METHODMC(index2);
          int intValue5 = MC_CLASSgB.MC_METHODMC(index3);
          int intValue6 = MC_CLASSgB.MC_METHODMC(index4);
          if (this.mcAA.MC_FIELDjA.MC_METHOD4A(new MC_CLASSgA(intValue4, intValue5, intValue6))
              != MC_CLASSFB.MC_FIELDUB.MC_METHODBD()) {
            double doubleValue2 = this.createDouble(index2, index3, index4);
            if (doubleValue >= doubleValue2) {
              byteValue = 1;
              doubleValue = doubleValue2;
              intValue = intValue4;
              intValue2 = intValue5;
              intValue3 = intValue6;
            }
          }
        }
      }
    }

    return byteValue != 0 ? new MC_CLASSgA(intValue, intValue2, intValue3) : null;
  }

  public double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = this.mcAA.MC_FIELDAA.MC_FIELD2A - doubleValue;
    double difference2 = this.mcAA.MC_FIELDAA.MC_FIELD3A - doubleValue2;
    double difference3 = this.mcAA.MC_FIELDAA.MC_FIELD4A - doubleValue3;
    return MathHelper.getDouble7(
        difference * difference + difference2 * difference2 + difference3 * difference3);
  }

  public float findFloat(float floatValue) {
    return -360.0F + floatValue % 360.0F;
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
    MC_CLASS4A mc4A2 = this.createMc4A(floatValue, blockReachDistance);
    blockReachDistance = this.mcAA.MC_FIELDnA.MC_METHODRD();
    MC_CLASS4A mc4A3 =
        this.createMc4A(
            vec3d,
            mc4A2.MC_FIELDDC * blockReachDistance,
            mc4A2.MC_FIELDEC * blockReachDistance,
            mc4A2.MC_FIELDFC * blockReachDistance);
    return this.mcAA.MC_FIELDjA.MC_METHODFD(vec3d, mc4A3, MC_CLASS1B.MC_FIELDfC, false, true);
  }

  public MC_CLASS4A createMc4A(
      MC_CLASS4A vec3d, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASS4A(
        vec3d.MC_FIELDDC + doubleValue,
        vec3d.MC_FIELDEC + doubleValue2,
        vec3d.MC_FIELDFC + doubleValue3);
  }
}
