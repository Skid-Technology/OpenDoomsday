package com.doomsdayclient.module.player.xcarry;

import com.doomsdayclient.module.player.scaffold.ScaffoldMode1_8;
import com.doomsdayclient.module.player.scaffold.ScaffoldPlaceResult;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSyA;

public class XCarrySupportAdapter {
  public ScaffoldMode1_8 scaffoldMode1_8;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public float x;
  public float y;
  public int index;
  private MC_CLASSnA mcnA;
  private MC_CLASSyA mcyA;
  public float z;
  public int count;
  public float width;
  public boolean enabled;
  private MC_CLASSnA mcnA2;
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

  public XCarrySupportAdapter(ScaffoldMode1_8 scaffoldMode1_82) {
    this.scaffoldMode1_8 = scaffoldMode1_82;
  }

  public void update() {
    this.mcnA = null;
    this.index = 0;
    this.pitch = 0.0F;
  }

  public void refresh() {
    if (!this.initialized && this.mcAA.MC_FIELDDA.MC_METHODDB()) {
      this.scaffoldMode1_8.writeBoolean(false);
    }

    this.initialized = false;
    this.visible = true;
  }

  public boolean matchesMcaA(MC_CLASSaA itemStack) {
    MC_CLASSbA item;
    if ((item = itemStack.MC_METHODvA()) == null) {
      return false;
    } else {
      return (!(!(item instanceof MC_CLASSAB) && !(item instanceof MC_CLASSoB)));
    }
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDDA.MC_FIELDEA == object) {
      if (this.scaffoldMode1_8.noSprint.isActive()) {
        this.scaffoldMode1_8.writeBoolean(false);
      }

      if (this.scaffoldMode1_8.diagonalNoSprint.isActive()
          && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDDA.MC_FIELDHA)) > 30.0F) {
        this.scaffoldMode1_8.writeBoolean(false);
      }

      this.reset2();
      MC_CLASSHA movementInput;
      if ((movementInput = (MC_CLASSHA) object).MC_FIELDGA == 0.0F
          && movementInput.MC_FIELDFA == 0.0F) {
        this.enabled = false;
      }

      int intValue = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDoA);
      MC_CLASSoA mcoA;
      int y2;
      if ((mcoA = this.getMcoA()) != null) {
        y2 = mcoA.MC_METHOD7A();
      } else {
        y2 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDpA - 1.0);
      }

      int intValue2 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDqA);
      if (this.index > 0) {
        this.index++;
      }

      if (this.size > 0) {
        this.size++;
      }

      if (this.size > this.scaffoldMode1_8.sneakTicks.getIndex()) {
        this.size = 0;
      }

      if (this.running && this.scaffoldMode1_8.scaffold.getInt() == ScaffoldMode1_8.index) {
        this.size = 1;
      }

      if (this.size > 0) {
        movementInput.MC_FIELDGA = (float) (movementInput.MC_FIELDGA * 0.3);
        movementInput.MC_FIELDFA = (float) (movementInput.MC_FIELDFA * 0.3);
        movementInput.MC_FIELDSA = true;
      }

      if (this.scaffoldMode1_8.matchesInt(intValue, y2, intValue2)
          && this.mcAA.MC_FIELDDA.MC_FIELD3A
          && this.mcAA.MC_FIELDDA.MC_FIELDIA <= 0.0
          && this.size == 0) {
        this.index = 1;
      }

      this.running = false;
      if (this.mcAA.MC_FIELDDA.MC_FIELD3A
          && this.enabled
          && this.scaffoldMode1_8.scaffold.getInt() == ScaffoldMode1_8.count) {
        this.index = 1;
      }

      if (!this.mcAA.MC_FIELDDA.MC_FIELD3A && this.index == 0) {
        this.index = 2;
        float moveForward = movementInput.MC_FIELDFA;
        float moveStrafe = movementInput.MC_FIELDGA;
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

        this.active = this.mcAA.MC_FIELDDA.MC_METHODDB();
        if (!this.active) {
          this.pitch = this.scale;
        }
      }

      if (this.index == 1) {
        this.enabled = true;
        this.initialized = true;
        this.mcAA.MC_FIELDDA.MC_METHODTC();
        this.visible = false;
        this.active = this.mcAA.MC_FIELDDA.MC_METHODDB();
        float moveForward2 = movementInput.MC_FIELDFA;
        float moveStrafe2 = movementInput.MC_FIELDGA;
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
        this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDFA = 0.0F;
        this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDGA = 0.0F;
        this.pitch = this.scale;
      }

      if (this.loaded) {
        this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDFA = 0.0F;
        this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDGA = 0.0F;
      }

      if (this.index > 2) {
        this.scaffoldMode1_8.writeBoolean(false);
      }

      this.clearState();
      if (this.mcnA != null) {
        this.scaffoldMode1_8.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
            this.scaffoldMode1_8, this.mcnA);
      }

      if (this.scaffoldMode1_8.timerSlow.isActive() && this.index > 0) {
        float floatValue = MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDDA.MC_FIELDHA));
        float x2 = this.scaffoldMode1_8.diagonalTimer.getX();
        float difference = this.scaffoldMode1_8.straightTimer.getX() - x2;
        float sum = difference - difference * (floatValue / 45.0F) + x2;
        this.red =
            this.scaffoldMode1_8.moduleManager.minecraftBridge.tickDeltaTimerAccess.getFloat();
        this.scaffoldMode1_8.moduleManager.minecraftBridge.tickDeltaTimerAccess.setFloat(sum);
      } else if (this.red != 0.0F) {
        this.scaffoldMode1_8.moduleManager.minecraftBridge.tickDeltaTimerAccess.setFloat(this.red);
        this.red = 0.0F;
      }

      this.scaffoldMode1_8.writeBoolean(this.matchesBoolean(this.mcAA.MC_FIELDDA.MC_METHODDB()));
    }
  }

  public void clearState() {
    float rotationYaw = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    MC_CLASSHA movementInput = this.mcAA.MC_FIELDDA.MC_FIELDEA;
    double[] doubleArray;
    double doubleValue =
        (doubleArray =
                this.scaffoldMode1_8.createDoubleArray(
                    null, movementInput, null, rotationYaw, null))
            [0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    double sum = this.mcAA.MC_FIELDDA.MC_FIELDoA + doubleValue;
    double sum2 = this.mcAA.MC_FIELDDA.MC_FIELDpA + doubleValue2;
    double sum3 = this.mcAA.MC_FIELDDA.MC_FIELDqA + doubleValue3;
    int intValue = MC_CLASSRA.MC_METHODGC(sum);
    MC_CLASSoA mcoA;
    int y2;
    if ((mcoA = this.getMcoA()) != null) {
      y2 = mcoA.MC_METHOD7A();
    } else {
      y2 = MC_CLASSRA.MC_METHODGC(sum2 - 1.0);
    }

    int intValue2 = MC_CLASSRA.MC_METHODGC(sum3);
    MC_CLASSoA blockPos = new MC_CLASSoA(intValue, y2, intValue2);
    if (this.scaffoldMode1_8.matchesInt(intValue, y2, intValue2)
        && this.pitch != 0.0F
        && (this.createScaffoldPlaceResul(
                        sum,
                        sum2 + this.mcAA.MC_FIELDDA.MC_METHODsC(),
                        sum3,
                        this.mcAA.MC_FIELDDA.MC_FIELDHA - this.pitch,
                        this.mcAA.MC_FIELDDA.MC_FIELDrA,
                        blockPos,
                        false)
                    .object
                == null
            || this.loaded)) {
      MC_CLASSoA mcoA2 = this.getMcoA();
      double sum4 = sum2 + this.mcAA.MC_FIELDDA.MC_METHODsC();
      double sum5 = mcoA2.MC_METHOD6A() + 0.5;
      double sum6 = mcoA2.MC_METHOD8A() + 0.5;
      double sum7 = mcoA2.MC_METHOD7A() + 0.5;
      float floatValue = this.createFloatArray(sum, sum4, sum3, sum5, sum7, sum6)[0];
      this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDFA = 0.0F;
      this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDGA = 0.0F;
      this.pitch = this.mcAA.MC_FIELDDA.MC_FIELDHA % 360.0F - floatValue;
      this.loaded = true;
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
      float pitch2 = this.pitch + floatValues[floatValueIndex];
      ScaffoldPlaceResult scaffoldPlaceResul;
      if ((scaffoldPlaceResul = scaffoldPlaceResults[floatValueIndex]) == null) {
        scaffoldPlaceResul =
            this.createScaffoldPlaceResul(
                doubleValue,
                doubleValue2,
                doubleValue3,
                this.mcAA.MC_FIELDDA.MC_FIELDHA - pitch2,
                this.mcAA.MC_FIELDDA.MC_FIELDrA,
                blockPos,
                false);
        scaffoldPlaceResults[floatValueIndex] = scaffoldPlaceResul;
      }

      if (scaffoldPlaceResul.object != null) {
        if (!flag) {
          this.pitch = pitch2;
          return true;
        }

        if (((MC_CLASSnA) scaffoldPlaceResul.object)
            .MC_METHOD5A()
            .MC_METHODpB(((MC_CLASSnA) scaffoldPlaceResul.object).MC_FIELDKB)
            .MC_METHOD3C(blockPos)) {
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
      this.mcAA.MC_FIELDDA.MC_FIELDHA = this.mcAA.MC_FIELDDA.MC_FIELDHA + this.z;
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
    } else if (this.scaffoldMode1_8.noSprint.isActive()) {
      return false;
    } else {
      return (!(this.scaffoldMode1_8.diagonalNoSprint.isActive()
              && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDDA.MC_FIELDHA)) > 30.0F)
          && (flag));
    }
  }

  public void reset3() {
    this.x = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    this.y = this.mcAA.MC_FIELDDA.MC_FIELDrA;
    this.mcAA.MC_FIELDDA.MC_FIELDHA = this.mcAA.MC_FIELDDA.MC_FIELDHA - this.pitch;
    this.mcAA.MC_FIELDDA.MC_FIELDrA = 83.51223F;
    int intValue = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDoA);
    MC_CLASSoA mcoA;
    int y2;
    if ((mcoA = this.getMcoA()) != null) {
      y2 = mcoA.MC_METHOD7A();
    } else {
      y2 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDpA - 1.0);
    }

    int intValue2 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDqA);
    MC_CLASSoA blockPos = new MC_CLASSoA(intValue, y2, intValue2);
    this.mcnA = null;
    if (this.index > (this.scaffoldMode1_8.scaffold.getInt() == ScaffoldMode1_8.index ? 3 : 2)) {
      ScaffoldPlaceResult scaffoldPlaceResul;
      if ((scaffoldPlaceResul =
                  this.createScaffoldPlaceResul(
                      this.mcAA.MC_FIELDDA.MC_FIELDoA,
                      this.mcAA.MC_FIELDDA.MC_FIELDpA + this.mcAA.MC_FIELDDA.MC_METHODsC(),
                      this.mcAA.MC_FIELDDA.MC_FIELDqA,
                      this.mcAA.MC_FIELDDA.MC_FIELDHA,
                      this.mcAA.MC_FIELDDA.MC_FIELDrA,
                      blockPos,
                      this.visible))
              .object
          != null) {
        this.mcAA.MC_FIELDDA.MC_FIELDrA = scaffoldPlaceResul.y;
      }

      this.mcnA = (MC_CLASSnA) scaffoldPlaceResul.object;
    }

    if (this.mcAA.MC_FIELDDA.MC_FIELD3A) {
      this.loaded = false;
      this.pitch = 0.0F;
      if (this.index != 0) {
        this.running = true;
      }

      this.index = 0;
      this.visible = false;
    }

    this.mcAA.MC_FIELDDA.MC_FIELDDC = this.mcAA.MC_FIELDDA.MC_FIELDHA;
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
    double difference = doubleValue - this.mcAA.MC_FIELDDA.MC_FIELDoA;
    double difference2 =
        doubleValue2 - this.mcAA.MC_FIELDDA.MC_FIELDpA - this.mcAA.MC_FIELDDA.MC_METHODsC();
    double doubleValue4;
    float floatValue =
        (float)
            (MathHelper.findDouble(
                        doubleValue4 = doubleValue3 - this.mcAA.MC_FIELDDA.MC_FIELDqA, difference)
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
      MC_CLASSoA blockPos,
      boolean flag) {
    MC_CLASSnA rayTraceResult = null;
    double doubleValue4 = 4.5;
    float floatValue3 = floatValue2;
    MC_CLASSyA vec3d = new MC_CLASSyA(doubleValue, doubleValue2, doubleValue3);
    MC_CLASSyA vec3d2 = new MC_CLASSyA(doubleValue, blockPos.MC_METHOD7A() + 0.5, doubleValue3);
    float total = 40.0F;

    while (total < 90.0F) {
      if (total > 89.0F) {
        total += 0.05F;
      } else if (total > 87.0F) {
        total += 0.05F;
      } else {
        total++;
      }

      MC_CLASSnA rayTraceResult2;
      MC_CLASSnA mcnA3;
      if ((mcnA3 = this.createMcnA(floatValue, total, doubleValue, doubleValue2, doubleValue3))
              != null
          && mcnA3.MC_FIELD_B == MC_CLASSiB.MC_FIELDjC
          && ((rayTraceResult2 = this.mcAA.MC_FIELDlA.MC_METHOD2C(vec3d, mcnA3.MC_FIELDBC)) == null
              || rayTraceResult2.MC_FIELDKB == mcnA3.MC_FIELDKB)
          && (flag
              || mcnA3.MC_FIELDKB != MC_CLASS_A.MC_FIELDYC
                  && this.mcAA.MC_FIELDlA.MC_METHOD2C(vec3d2, mcnA3.MC_FIELDBC) == null)
          && !(mcnA3.MC_METHOD5A().MC_METHOD7A()
              >= doubleValue2 - this.mcAA.MC_FIELDDA.MC_METHODsC() - 0.1)) {
        if (mcnA3.MC_METHOD5A().MC_METHODpB(mcnA3.MC_FIELDKB).MC_METHOD3C(blockPos)) {
          rayTraceResult = mcnA3;
          floatValue3 = total;
          break;
        }

        double doubleValue5;
        if ((doubleValue5 =
                MathHelper.getDouble7(
                    this.mcAA.MC_FIELDDA.MC_METHOD_C(
                        mcnA3.MC_FIELDBC.MC_FIELDGC,
                        mcnA3.MC_FIELDBC.MC_FIELDHC,
                        mcnA3.MC_FIELDBC.MC_FIELDIC)))
            < doubleValue4) {
          rayTraceResult = mcnA3;
          floatValue3 = total;
          doubleValue4 = doubleValue5;
        }
      }
    }

    return new ScaffoldPlaceResult(rayTraceResult, floatValue, floatValue3);
  }

  public void reset4() {
    this.height = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    this.yaw = this.mcAA.MC_FIELDDA.MC_FIELDrA;
    this.mcAA.MC_FIELDDA.MC_FIELDHA = this.x;
    this.mcAA.MC_FIELDDA.MC_FIELDHA = this.mcAA.MC_FIELDDA.MC_FIELDHA - this.z;
    this.mcAA.MC_FIELDDA.MC_FIELDrA = this.y;
  }

  private MC_CLASSnA createMcnA(int intValue, int intValue2, int intValue3) {
    MC_CLASSyA vec3d = new MC_CLASSyA(intValue + 0.5, intValue2 + 0.5, intValue3 + 0.5);
    if (this.mcyA == null) {
      MC_CLASSoA mcoA;
      if ((mcoA = this.getMcoA()) == null) {
        return null;
      } else {
        MC_CLASSyA vec3d2 =
            new MC_CLASSyA(
                mcoA.MC_METHOD6A() + 0.5, mcoA.MC_METHOD7A() + 0.5, mcoA.MC_METHOD8A() + 0.5);
        return this.mcAA.MC_FIELDlA.MC_METHOD2C(vec3d, vec3d2);
      }
    } else {
      return this.mcAA.MC_FIELDlA.MC_METHOD2C(vec3d, this.mcyA);
    }
  }

  private MC_CLASSoA getMcoA() {
    double difference = this.mcAA.MC_FIELDDA.MC_FIELDoA - 5.0;
    double count2 = this.mcAA.MC_FIELDDA.MC_FIELDoA + 5.0;
    double difference2 = this.mcAA.MC_FIELDDA.MC_FIELDpA - 5.0;
    double count3 = this.mcAA.MC_FIELDDA.MC_FIELDpA - 1.0;
    double difference3 = this.mcAA.MC_FIELDDA.MC_FIELDqA - 5.0;
    double count4 = this.mcAA.MC_FIELDDA.MC_FIELDqA + 5.0;
    double doubleValue = 6.0;
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    byte byteValue = 0;

    for (double index2 = difference; index2 <= count2; index2++) {
      for (double index3 = difference2; index3 <= count3; index3++) {
        for (double index4 = difference3; index4 <= count4; index4++) {
          int intValue4 = MC_CLASSRA.MC_METHODGC(index2);
          int intValue5 = MC_CLASSRA.MC_METHODGC(index3);
          int intValue6 = MC_CLASSRA.MC_METHODGC(index4);
          if (this.mcAA.MC_FIELDlA.MC_METHOD9A(new MC_CLASSoA(intValue4, intValue5, intValue6))
              != MC_CLASSDB.MC_FIELD2B.MC_METHOD1C()) {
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

    return byteValue != 0 ? new MC_CLASSoA(intValue, intValue2, intValue3) : null;
  }

  public double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = this.mcAA.MC_FIELDDA.MC_FIELDoA - doubleValue;
    double difference2 = this.mcAA.MC_FIELDDA.MC_FIELDpA - doubleValue2;
    double difference3 = this.mcAA.MC_FIELDDA.MC_FIELDqA - doubleValue3;
    return MathHelper.getDouble7(
        difference * difference + difference2 * difference2 + difference3 * difference3);
  }

  public MC_CLASSyA getMcyA() {
    List<MC_CLASSWA> collisionBoxes =
        this.mcAA.MC_FIELDlA.MC_METHOD9B(
            this.mcAA.MC_FIELDDA, this.mcAA.MC_FIELDDA.MC_METHOD4B().MC_METHOD8B(0.0, -1.0, 0.0));
    double doubleValue = 5.0;
    double doubleValue2 = 0.0;
    double doubleValue3 = 0.0;
    double doubleValue4 = 0.0;
    byte byteValue = 0;

    for (MC_CLASSWA axisAlignedBB : collisionBoxes) {
      MC_CLASS8A block;
      double doubleValue5;
      double doubleValue6;
      double doubleValue7;
      if ((block =
                  this.mcAA
                      .MC_FIELDlA
                      .MC_METHOD9A(
                          new MC_CLASSoA(
                              axisAlignedBB.MC_FIELDhB,
                              axisAlignedBB.MC_FIELDlB,
                              axisAlignedBB.MC_FIELDjB))
                      .MC_METHODkB())
              != null
          && block instanceof MC_CLASSwB) {
        doubleValue5 = MC_CLASSRA.MC_METHODGC(axisAlignedBB.MC_FIELDhB) + 0.5;
        doubleValue6 = MC_CLASSRA.MC_METHODGC(axisAlignedBB.MC_FIELDlB) + 0.5;
        doubleValue7 = MC_CLASSRA.MC_METHODGC(axisAlignedBB.MC_FIELDjB) + 0.5;
      } else {
        double difference = axisAlignedBB.MC_FIELDgB - axisAlignedBB.MC_FIELDhB;
        double difference2 = axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB;
        double difference3 = axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB;
        doubleValue5 = axisAlignedBB.MC_FIELDhB + difference / 2.0;
        doubleValue6 = axisAlignedBB.MC_FIELDlB + difference2 / 2.0;
        doubleValue7 = axisAlignedBB.MC_FIELDjB + difference3 / 2.0;
      }

      double distance;
      if ((distance = this.mcAA.MC_FIELDDA.MC_METHOD_C(doubleValue5, doubleValue6, doubleValue7))
          < doubleValue) {
        doubleValue = distance;
        byteValue = 1;
        doubleValue2 = doubleValue5;
        doubleValue3 = doubleValue6;
        doubleValue4 = doubleValue7;
      }
    }

    return byteValue != 0 ? new MC_CLASSyA(doubleValue2, doubleValue3, doubleValue4) : null;
  }

  public float findFloat(float floatValue) {
    return -360.0F + floatValue % 360.0F;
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
    MC_CLASSyA mcyA2 = this.createMcyA(floatValue, blockReachDistance);
    blockReachDistance = this.mcAA.MC_FIELDkA.MC_METHODBD();
    MC_CLASSyA mcyA3 =
        this.createMcyA(
            vec3d,
            mcyA2.MC_FIELDGC * blockReachDistance,
            mcyA2.MC_FIELDHC * blockReachDistance,
            mcyA2.MC_FIELDIC * blockReachDistance);
    return this.mcAA.MC_FIELDlA.MC_METHOD0C(vec3d, mcyA3, false, false, true);
  }

  public MC_CLASSyA createMcyA(
      MC_CLASSyA vec3d, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSyA(
        vec3d.MC_FIELDGC + doubleValue,
        vec3d.MC_FIELDHC + doubleValue2,
        vec3d.MC_FIELDIC + doubleValue3);
  }
}
