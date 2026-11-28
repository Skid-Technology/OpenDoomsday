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
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSoB;

public class ScaffoldSupport {
  public ScaffoldMode1_17 scaffoldMode1_17;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public float x;
  public float y;
  public int index;
  private C c;
  private MC_CLASSDA mcDA;
  public float z;
  public int count;
  public float width;
  public boolean enabled;
  private MC_CLASSAD mcAD;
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

  public ScaffoldSupport(ScaffoldMode1_17 scaffoldMode1_172) {
    this.scaffoldMode1_17 = scaffoldMode1_172;
  }

  public void update() {
    this.c = null;
    this.index = 0;
    this.pitch = 0.0F;
  }

  public void refresh() {
    if (!this.initialized && this.mcAA.MC_FIELDWA.MC_METHODRE()) {
      this.scaffoldMode1_17.writeBoolean(false);
    }

    this.initialized = false;
    this.visible = true;
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDWA.MC_FIELDmB == object) {
      if (this.scaffoldMode1_17.noSprint.isActive()) {
        this.scaffoldMode1_17.writeBoolean(false);
      }

      if (this.scaffoldMode1_17.diagonalNoSprint.isActive()
          && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDWA.MC_METHODfB())) > 30.0F) {
        this.scaffoldMode1_17.writeBoolean(false);
      }

      this.reset2();
      MC_CLASSoB clientInput;
      if (ClientWorldEntitiesAccess.parseFloat(clientInput = (MC_CLASSoB) object) == 0.0F
          && ClientWorldEntitiesAccess.fromObject(clientInput) == 0.0F) {
        this.enabled = false;
      }

      var playerPosition = this.mcAA.MC_FIELDWA.MC_METHODxB();
      int intValue = MC_CLASSBD.MC_METHODXC(playerPosition.MC_FIELDlA);
      MC_CLASSMA mcMA;
      int y2;
      if ((mcMA = this.getMcMA()) != null) {
        y2 = mcMA.MC_METHODmC();
      } else {
        y2 = MC_CLASSBD.MC_METHODXC(playerPosition.MC_FIELDmA - 1.0);
      }

      int intValue2 = MC_CLASSBD.MC_METHODXC(playerPosition.MC_FIELDnA);
      if (this.index > 0) {
        this.index++;
      }

      if (this.size > 0) {
        this.size++;
      }

      if (this.size > this.scaffoldMode1_17.sneakTicks.getIndex()) {
        this.size = 0;
      }

      if (this.running && this.scaffoldMode1_17.scaffold.getInt() == ScaffoldMode1_17.index) {
        this.size = 1;
      }

      if (this.size > 0) {
        float product = ClientWorldEntitiesAccess.parseFloat(clientInput) * 0.3F;
        float product2 = ClientWorldEntitiesAccess.fromObject(clientInput) * 0.3F;
        ClientWorldEntitiesAccess.updateObject(clientInput, product2, product);
        ClientWorldEntitiesAccess.applyObject4(clientInput, true);
      }

      if (this.scaffoldMode1_17.matchesInt(intValue, y2, intValue2)
          && this.scaffoldMode1_17.isActive7()
          && this.mcAA.MC_FIELDWA.MC_METHODDC().MC_FIELDmA <= 0.0
          && this.size == 0) {
        this.index = 1;
      }

      this.running = false;
      if (this.scaffoldMode1_17.isActive7()
          && this.enabled
          && this.scaffoldMode1_17.scaffold.getInt() == ScaffoldMode1_17.count) {
        this.index = 1;
      }

      if (!this.scaffoldMode1_17.isActive7() && this.index == 0) {
        this.index = 2;
        float floatValue = ClientWorldEntitiesAccess.fromObject(clientInput);
        float floatValue2 = ClientWorldEntitiesAccess.parseFloat(clientInput);
        if (floatValue >= 0.0F) {
          this.scale = 180.0F;
        } else {
          this.scale = 0.0F;
        }

        if (floatValue == 0.0F) {
          if (floatValue2 > 0.0F) {
            this.scale = -90.0F;
          } else if (floatValue2 < 0.0F) {
            this.scale = 90.0F;
          }
        }

        this.active = this.mcAA.MC_FIELDWA.MC_METHODRE();
        if (!this.active) {
          this.pitch = this.scale;
        }
      }

      if (this.index == 1) {
        this.enabled = true;
        this.initialized = true;
        this.mcAA.MC_FIELDWA.MC_METHOD$C();
        this.visible = false;
        this.active = this.mcAA.MC_FIELDWA.MC_METHODRE();
        float floatValue3 = ClientWorldEntitiesAccess.fromObject(clientInput);
        float floatValue4 = ClientWorldEntitiesAccess.parseFloat(clientInput);
        if (floatValue3 >= 0.0F) {
          this.scale = 180.0F;
        } else {
          this.scale = 0.0F;
        }

        if (floatValue3 == 0.0F) {
          if (floatValue4 > 0.0F) {
            this.scale = -90.0F;
          } else if (floatValue4 < 0.0F) {
            this.scale = 90.0F;
          }
        }

        if (!this.active) {
          this.pitch = this.scale;
        }
      }

      if (this.index == 3 && this.active) {
        float floatValue5 = 0.0F;
        float floatValue6 = 0.0F;
        MC_CLASSoB input = this.mcAA.MC_FIELDWA.MC_FIELDmB;
        ClientWorldEntitiesAccess.updateObject(input, floatValue6, floatValue5);
        this.pitch = this.scale;
      }

      if (this.loaded) {
        float floatValue7 = 0.0F;
        float floatValue8 = 0.0F;
        MC_CLASSoB input2 = this.mcAA.MC_FIELDWA.MC_FIELDmB;
        ClientWorldEntitiesAccess.updateObject(input2, floatValue8, floatValue7);
      }

      if (this.index > 2) {
        this.scaffoldMode1_17.writeBoolean(false);
      }

      this.clearState();
      if (this.c != null) {
        this.scaffoldMode1_17.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
            this.scaffoldMode1_17, this.c);
      }

      if (this.scaffoldMode1_17.timerSlow.isActive() && this.index > 0) {
        float floatValue9 =
            MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDWA.MC_METHODfB()));
        float x2 = this.scaffoldMode1_17.diagonalTimer.getX();
        float difference = this.scaffoldMode1_17.straightTimer.getX() - x2;
        float sum = difference - difference * (floatValue9 / 45.0F) + x2;
        this.red =
            this.scaffoldMode1_17.moduleManager.minecraftBridge.tickDeltaTimerAccess.getFloat();
        this.scaffoldMode1_17.moduleManager.minecraftBridge.tickDeltaTimerAccess.setFloat(sum);
      } else if (this.red != 0.0F) {
        this.scaffoldMode1_17.moduleManager.minecraftBridge.tickDeltaTimerAccess.setFloat(this.red);
        this.red = 0.0F;
      }

      this.scaffoldMode1_17.writeBoolean(this.matchesBoolean(this.mcAA.MC_FIELDWA.MC_METHODRE()));
    }
  }

  public void clearState() {
    ScaffoldMode1_17 scaffoldMode1_172 = this.scaffoldMode1_17;
    MC_CLASSoB input = this.mcAA.MC_FIELDWA.MC_FIELDmB;
    float yRot = this.mcAA.MC_FIELDWA.MC_METHODfB();
    double[] doubleArray;
    double doubleValue =
        (doubleArray = scaffoldMode1_172.createDoubleArray(null, input, null, yRot, null))[0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    MC_CLASSDA position;
    double sum = (position = this.mcAA.MC_FIELDWA.MC_METHODxB()).MC_FIELDlA + doubleValue;
    double sum2 = position.MC_FIELDmA + doubleValue2;
    double sum3 = position.MC_FIELDnA + doubleValue3;
    int intValue = MC_CLASSBD.MC_METHODXC(sum);
    MC_CLASSMA mcMA;
    int y2;
    if ((mcMA = this.getMcMA()) != null) {
      y2 = mcMA.MC_METHODmC();
    } else {
      y2 = MC_CLASSBD.MC_METHODXC(sum2 - 1.0);
    }

    int intValue2 = MC_CLASSBD.MC_METHODXC(sum3);
    MC_CLASSMA blockPos = new MC_CLASSMA(intValue, y2, intValue2);
    MC_CLASSMA mcMA2;
    if (this.scaffoldMode1_17.matchesInt(intValue, y2, intValue2)
        && this.pitch != 0.0F
        && (this.createScaffoldPlaceResul(
                        sum,
                        sum2 + this.mcAA.MC_FIELDWA.MC_METHODrB(),
                        sum3,
                        this.mcAA.MC_FIELDWA.MC_METHODfB() - this.pitch,
                        this.mcAA.MC_FIELDWA.MC_METHODgB(),
                        blockPos,
                        false)
                    .object
                == null
            || this.loaded)
        && (mcMA2 = this.getMcMA()) != null) {
      double sum4 = sum2 + this.mcAA.MC_FIELDWA.MC_METHODrB();
      double sum5 = mcMA2.MC_METHODlC() + 0.5;
      double sum6 = mcMA2.MC_METHODnC() + 0.5;
      double sum7 = mcMA2.MC_METHODmC() + 0.5;
      float floatValue = this.createFloatArray(sum, sum4, sum3, sum5, sum7, sum6)[0];
      float floatValue2 = 0.0F;
      float floatValue3 = 0.0F;
      MC_CLASSoB input2 = this.mcAA.MC_FIELDWA.MC_FIELDmB;
      ClientWorldEntitiesAccess.updateObject(input2, floatValue3, floatValue2);
      this.pitch = this.mcAA.MC_FIELDWA.MC_METHODfB() % 360.0F - floatValue;
      this.loaded = true;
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
      float pitch2 = this.pitch + floatValues[floatValueIndex];
      ScaffoldPlaceResult scaffoldPlaceResul;
      if ((scaffoldPlaceResul = scaffoldPlaceResults[floatValueIndex]) == null) {
        scaffoldPlaceResul =
            this.createScaffoldPlaceResul(
                doubleValue,
                doubleValue2,
                doubleValue3,
                this.mcAA.MC_FIELDWA.MC_METHODfB() - pitch2,
                this.mcAA.MC_FIELDWA.MC_METHODgB(),
                blockPos,
                false);
        scaffoldPlaceResults[floatValueIndex] = scaffoldPlaceResul;
      }

      if (scaffoldPlaceResul.object != null) {
        if (!flag) {
          this.pitch = pitch2;
          return true;
        }

        if (((C) scaffoldPlaceResul.object)
            .MC_METHODpC()
                .MC_METHODdB(((C) scaffoldPlaceResul.object).MC_METHODtC())
                .MC_METHODyC(blockPos)) {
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
      this.mcAA.MC_FIELDWA.MC_METHODpB(this.mcAA.MC_FIELDWA.MC_METHODfB() + this.z);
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
    } else if (this.scaffoldMode1_17.noSprint.isActive()) {
      return false;
    } else {
      return (!(this.scaffoldMode1_17.diagonalNoSprint.isActive()
              && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDWA.MC_METHODfB())) > 30.0F)
          && (flag));
    }
  }

  public void reset3() {
    this.x = this.mcAA.MC_FIELDWA.MC_METHODfB();
    this.y = this.mcAA.MC_FIELDWA.MC_METHODgB();
    this.mcAA.MC_FIELDWA.MC_METHODpB(this.mcAA.MC_FIELDWA.MC_METHODfB() - this.pitch);
    this.mcAA.MC_FIELDWA.MC_METHODqB(83.51223F);
    MC_CLASSDA position;
    int intValue =
        MC_CLASSBD.MC_METHODXC((position = this.mcAA.MC_FIELDWA.MC_METHODxB()).MC_FIELDlA);
    MC_CLASSMA mcMA;
    int y2;
    if ((mcMA = this.getMcMA()) != null) {
      y2 = mcMA.MC_METHODmC();
    } else {
      y2 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDmA - 1.0);
    }

    int intValue2 = MC_CLASSBD.MC_METHODXC(position.MC_FIELDnA);
    MC_CLASSMA blockPos = new MC_CLASSMA(intValue, y2, intValue2);
    this.c = null;
    if (this.index > (this.scaffoldMode1_17.scaffold.getInt() == ScaffoldMode1_17.index ? 3 : 2)) {
      ScaffoldPlaceResult scaffoldPlaceResul;
      if ((scaffoldPlaceResul =
                  this.createScaffoldPlaceResul(
                      position.MC_FIELDlA,
                      position.MC_FIELDmA + this.mcAA.MC_FIELDWA.MC_METHODrB(),
                      position.MC_FIELDnA,
                      this.mcAA.MC_FIELDWA.MC_METHODfB(),
                      this.mcAA.MC_FIELDWA.MC_METHODgB(),
                      blockPos,
                      this.visible))
              .object
          != null) {
        this.mcAA.MC_FIELDWA.MC_METHODqB(scaffoldPlaceResul.y);
      }

      this.c = (C) scaffoldPlaceResul.object;
    }

    if (this.scaffoldMode1_17.isActive7()) {
      this.loaded = false;
      this.pitch = 0.0F;
      if (this.index != 0) {
        this.running = true;
      }

      this.index = 0;
      this.visible = false;
    }

    this.mcAA.MC_FIELDWA.MC_METHOD8C(this.mcAA.MC_FIELDWA.MC_METHODfB());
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
    MC_CLASSDA position = this.mcAA.MC_FIELDWA.MC_METHODxB();
    double difference = doubleValue - position.MC_FIELDlA;
    double difference2 = doubleValue2 - position.MC_FIELDmA - this.mcAA.MC_FIELDWA.MC_METHODrB();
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

  public ScaffoldPlaceResult createScaffoldPlaceResul(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      MC_CLASSMA blockPos,
      boolean flag) {
    C c2 = null;
    double doubleValue4 = 4.5;
    float floatValue3 = floatValue2;
    MC_CLASSDA vec3 = new MC_CLASSDA(doubleValue, doubleValue2, doubleValue3);
    MC_CLASSDA vec32 = new MC_CLASSDA(doubleValue, blockPos.MC_METHODmC() + 0.5, doubleValue3);
    float total = 40.0F;

    while (total < 90.0F) {
      if (total > 89.0F) {
        total += 0.05F;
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
          && (flag
              || c4.MC_METHODtC() != MC_CLASSaA.MC_FIELDEC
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
                      == MC_CLASS_C.MC_FIELDtB)
          && !(c4.MC_METHODpC().MC_METHODmC()
              >= doubleValue2 - this.mcAA.MC_FIELDWA.MC_METHODrB() - 0.1)) {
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

  public void reset4() {
    this.height = this.mcAA.MC_FIELDWA.MC_METHODfB();
    this.yaw = this.mcAA.MC_FIELDWA.MC_METHODgB();
    this.mcAA.MC_FIELDWA.MC_METHODpB(this.x);
    this.mcAA.MC_FIELDWA.MC_METHODpB(this.mcAA.MC_FIELDWA.MC_METHODfB() - this.z);
    this.mcAA.MC_FIELDWA.MC_FIELDJC = this.mcAA.MC_FIELDWA.MC_METHODfB();
    this.mcAA.MC_FIELDWA.MC_METHODqB(this.y);
  }

  private MC_CLASSMA createMcMA(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = doubleValue - 4.5;
    double count2 = doubleValue + 4.5;
    double difference2 = doubleValue2 - 4.5;
    double count3 = doubleValue2 - 1.0;
    double difference3 = doubleValue3 - 4.5;
    double count4 = doubleValue3 + 4.5;
    double doubleValue4 = 5.5;
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    byte byteValue = 0;

    for (double index2 = difference; index2 <= count2; index2++) {
      for (double index3 = difference2; index3 <= count3; index3++) {
        for (double index4 = difference3; index4 <= count4; index4++) {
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

  public float findFloat(float floatValue) {
    return -360.0F + floatValue % 360.0F;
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
    MC_CLASSDA mcDA2 = this.createMcDA(floatValue, floatValue2);
    floatValue2 =
        this.scaffoldMode1_17.moduleManager.minecraftBridge.minecraftGameBridge.readFloat();
    MC_CLASSDA mcDA3 =
        this.createMcDA(
            vec3,
            mcDA2.MC_FIELDlA * floatValue2,
            mcDA2.MC_FIELDmA * floatValue2,
            mcDA2.MC_FIELDnA * floatValue2);
    return this.mcAA.MC_FIELDiB.MC_METHODnB(
        new MC_CLASS8C(
            vec3, mcDA3, MC_CLASS9C.MC_FIELDGC, MC_CLASS0C.MC_FIELDkB, this.mcAA.MC_FIELDWA));
  }

  public MC_CLASSDA createMcDA(
      MC_CLASSDA vec3, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSDA(
        vec3.MC_FIELDlA + doubleValue,
        vec3.MC_FIELDmA + doubleValue2,
        vec3.MC_FIELDnA + doubleValue3);
  }
}
