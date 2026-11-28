package com.doomsdayclient.module.player.xcarry;

import com.doomsdayclient.module.player.scaffold.ScaffoldMode1_14;
import com.doomsdayclient.module.player.scaffold.ScaffoldPlaceResult;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSuB;

public class XCarrySupportResolver {
  public ScaffoldMode1_14 scaffoldMode1_14;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public float x;
  public float y;
  public int index;
  private MC_CLASSjA mcjA;
  private MC_CLASSMA mcMA;
  public float z;
  public int count;
  public float width;
  public boolean enabled;
  private MC_CLASShA mchA;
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

  public XCarrySupportResolver(ScaffoldMode1_14 scaffoldMode1_142) {
    this.scaffoldMode1_14 = scaffoldMode1_142;
  }

  public void update() {
    this.mcjA = null;
    this.index = 0;
    this.pitch = 0.0F;
  }

  public void refresh() {
    if (!this.initialized && this.mcAA.MC_FIELDFA.MC_METHOD_A()) {
      this.scaffoldMode1_14.writeBoolean(false);
    }

    this.initialized = false;
    this.visible = true;
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDFA.MC_FIELDGA == object) {
      if (this.scaffoldMode1_14.noSprint.isActive()) {
        this.scaffoldMode1_14.writeBoolean(false);
      }

      if (this.scaffoldMode1_14.diagonalNoSprint.isActive()
          && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDFA.MC_FIELDXA)) > 30.0F) {
        this.scaffoldMode1_14.writeBoolean(false);
      }

      this.reset2();
      MC_CLASSJA movementInput;
      if ((movementInput = (MC_CLASSJA) object).MC_FIELDHA == 0.0F
          && movementInput.MC_FIELDIA == 0.0F) {
        this.enabled = false;
      }

      var playerPosition = this.mcAA.MC_FIELDFA.MC_METHODHC();
      int intValue = MC_CLASSkB.MC_METHODVC(playerPosition.MC_FIELDSA);
      MC_CLASSkA mckA;
      int y2;
      if ((mckA = this.getMckA()) != null) {
        y2 = mckA.MC_METHOD2A();
      } else {
        y2 = MC_CLASSkB.MC_METHODVC(playerPosition.MC_FIELDTA - 1.0);
      }

      int intValue2 = MC_CLASSkB.MC_METHODVC(playerPosition.MC_FIELDUA);
      if (this.index > 0) {
        this.index++;
      }

      if (this.size > 0) {
        this.size++;
      }

      if (this.size > this.scaffoldMode1_14.sneakTicks.getIndex()) {
        this.size = 0;
      }

      if (this.running && this.scaffoldMode1_14.scaffold.getInt() == ScaffoldMode1_14.index) {
        this.size = 1;
      }

      if (this.size > 0) {
        movementInput.MC_FIELDHA = (float) (movementInput.MC_FIELDHA * 0.3);
        movementInput.MC_FIELDIA = (float) (movementInput.MC_FIELDIA * 0.3);
        movementInput.MC_FIELDQA = true;
      }

      if (this.scaffoldMode1_14.matchesInt(intValue, y2, intValue2)
          && this.scaffoldMode1_14.isActive7()
          && this.mcAA.MC_FIELDFA.MC_METHODeA().MC_FIELDTA <= 0.0
          && this.size == 0) {
        this.index = 1;
      }

      this.running = false;
      if (this.scaffoldMode1_14.isActive7()
          && this.enabled
          && this.scaffoldMode1_14.scaffold.getInt() == ScaffoldMode1_14.count) {
        this.index = 1;
      }

      if (!this.scaffoldMode1_14.isActive7() && this.index == 0) {
        this.index = 2;
        float moveForward = movementInput.MC_FIELDIA;
        float moveStrafe = movementInput.MC_FIELDHA;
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

        this.active = this.mcAA.MC_FIELDFA.MC_METHOD_A();
        if (!this.active) {
          this.pitch = this.scale;
        }
      }

      if (this.index == 1) {
        this.enabled = true;
        this.initialized = true;
        this.mcAA.MC_FIELDFA.MC_METHODnC();
        this.visible = false;
        this.active = this.mcAA.MC_FIELDFA.MC_METHOD_A();
        float moveForward2 = movementInput.MC_FIELDIA;
        float moveStrafe2 = movementInput.MC_FIELDHA;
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
        this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDIA = 0.0F;
        this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDHA = 0.0F;
        this.pitch = this.scale;
      }

      if (this.loaded) {
        this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDIA = 0.0F;
        this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDHA = 0.0F;
      }

      if (this.index > 2) {
        this.scaffoldMode1_14.writeBoolean(false);
      }

      this.clearState();
      if (this.mcjA != null) {
        this.scaffoldMode1_14.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
            this.scaffoldMode1_14, this.mcjA);
      }

      if (this.scaffoldMode1_14.timerSlow.isActive() && this.index > 0) {
        float floatValue = MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDFA.MC_FIELDXA));
        float x2 = this.scaffoldMode1_14.diagonalTimer.getX();
        float difference = this.scaffoldMode1_14.straightTimer.getX() - x2;
        float sum = difference - difference * (floatValue / 45.0F) + x2;
        this.red =
            this.scaffoldMode1_14.moduleManager.minecraftBridge.tickDeltaTimerAccess.getFloat();
        this.scaffoldMode1_14.moduleManager.minecraftBridge.tickDeltaTimerAccess.setFloat(sum);
      } else if (this.red != 0.0F) {
        this.scaffoldMode1_14.moduleManager.minecraftBridge.tickDeltaTimerAccess.setFloat(this.red);
        this.red = 0.0F;
      }

      this.scaffoldMode1_14.writeBoolean(this.matchesBoolean(this.mcAA.MC_FIELDFA.MC_METHOD_A()));
    }
  }

  public void clearState() {
    float rotationYaw = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    MC_CLASSJA movementInput = this.mcAA.MC_FIELDFA.MC_FIELDGA;
    double[] doubleArray;
    double doubleValue =
        (doubleArray =
                this.scaffoldMode1_14.createDoubleArray(
                    null, movementInput, null, rotationYaw, null))
            [0];
    double doubleValue2 = doubleArray[1];
    double doubleValue3 = doubleArray[2];
    MC_CLASSMA positionVec;
    double sum = (positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC()).MC_FIELDSA + doubleValue;
    double sum2 = positionVec.MC_FIELDTA + doubleValue2;
    double sum3 = positionVec.MC_FIELDUA + doubleValue3;
    int intValue = MC_CLASSkB.MC_METHODVC(sum);
    MC_CLASSkA mckA;
    int y2;
    if ((mckA = this.getMckA()) != null) {
      y2 = mckA.MC_METHOD2A();
    } else {
      y2 = MC_CLASSkB.MC_METHODVC(sum2 - 1.0);
    }

    int intValue2 = MC_CLASSkB.MC_METHODVC(sum3);
    MC_CLASSkA blockPos = new MC_CLASSkA(intValue, y2, intValue2);
    MC_CLASSkA mckA2;
    if (this.scaffoldMode1_14.matchesInt(intValue, y2, intValue2)
        && this.pitch != 0.0F
        && (this.createScaffoldPlaceResul(
                        sum,
                        sum2 + this.mcAA.MC_FIELDFA.MC_METHOD_C(),
                        sum3,
                        this.mcAA.MC_FIELDFA.MC_FIELDXA - this.pitch,
                        this.mcAA.MC_FIELDFA.MC_FIELDyA,
                        blockPos,
                        false)
                    .object
                == null
            || this.loaded)
        && (mckA2 = this.getMckA()) != null) {
      double sum4 = sum2 + this.mcAA.MC_FIELDFA.MC_METHOD_C();
      double sum5 = mckA2.MC_METHOD1A() + 0.5;
      double sum6 = mckA2.MC_METHOD3A() + 0.5;
      double sum7 = mckA2.MC_METHOD2A() + 0.5;
      float floatValue = this.createFloatArray(sum, sum4, sum3, sum5, sum7, sum6)[0];
      this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDIA = 0.0F;
      this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDHA = 0.0F;
      this.pitch = this.mcAA.MC_FIELDFA.MC_FIELDXA % 360.0F - floatValue;
      this.loaded = true;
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
      float pitch2 = this.pitch + floatValues[floatValueIndex];
      ScaffoldPlaceResult scaffoldPlaceResul;
      if ((scaffoldPlaceResul = scaffoldPlaceResults[floatValueIndex]) == null) {
        scaffoldPlaceResul =
            this.createScaffoldPlaceResul(
                doubleValue,
                doubleValue2,
                doubleValue3,
                this.mcAA.MC_FIELDFA.MC_FIELDXA - pitch2,
                this.mcAA.MC_FIELDFA.MC_FIELDyA,
                blockPos,
                false);
        scaffoldPlaceResults[floatValueIndex] = scaffoldPlaceResul;
      }

      if (scaffoldPlaceResul.object != null) {
        if (!flag) {
          this.pitch = pitch2;
          return true;
        }

        if (((MC_CLASSjA) scaffoldPlaceResul.object)
            .MC_METHODzA()
                .MC_METHOD5B(((MC_CLASSjA) scaffoldPlaceResul.object).MC_METHODZB())
                .MC_METHODLD(blockPos)) {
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
      this.mcAA.MC_FIELDFA.MC_FIELDXA = this.mcAA.MC_FIELDFA.MC_FIELDXA + this.z;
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
    } else if (this.scaffoldMode1_14.noSprint.isActive()) {
      return false;
    } else {
      return (!(this.scaffoldMode1_14.diagonalNoSprint.isActive()
              && MathHelper.parseFloat(this.getFloat(this.mcAA.MC_FIELDFA.MC_FIELDXA)) > 30.0F)
          && (flag));
    }
  }

  public void reset3() {
    this.x = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    this.y = this.mcAA.MC_FIELDFA.MC_FIELDyA;
    this.mcAA.MC_FIELDFA.MC_FIELDXA = this.mcAA.MC_FIELDFA.MC_FIELDXA - this.pitch;
    this.mcAA.MC_FIELDFA.MC_FIELDyA = 83.51223F;
    MC_CLASSMA positionVec;
    int intValue =
        MC_CLASSkB.MC_METHODVC((positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC()).MC_FIELDSA);
    MC_CLASSkA mckA;
    int y2;
    if ((mckA = this.getMckA()) != null) {
      y2 = mckA.MC_METHOD2A();
    } else {
      y2 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDTA - 1.0);
    }

    int intValue2 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDUA);
    MC_CLASSkA blockPos = new MC_CLASSkA(intValue, y2, intValue2);
    this.mcjA = null;
    if (this.index > (this.scaffoldMode1_14.scaffold.getInt() == ScaffoldMode1_14.index ? 3 : 2)) {
      ScaffoldPlaceResult scaffoldPlaceResul;
      if ((scaffoldPlaceResul =
                  this.createScaffoldPlaceResul(
                      positionVec.MC_FIELDSA,
                      positionVec.MC_FIELDTA + this.mcAA.MC_FIELDFA.MC_METHOD_C(),
                      positionVec.MC_FIELDUA,
                      this.mcAA.MC_FIELDFA.MC_FIELDXA,
                      this.mcAA.MC_FIELDFA.MC_FIELDyA,
                      blockPos,
                      this.visible))
              .object
          != null) {
        this.mcAA.MC_FIELDFA.MC_FIELDyA = scaffoldPlaceResul.y;
      }

      this.mcjA = (MC_CLASSjA) scaffoldPlaceResul.object;
    }

    if (this.scaffoldMode1_14.isActive7()) {
      this.loaded = false;
      this.pitch = 0.0F;
      if (this.index != 0) {
        this.running = true;
      }

      this.index = 0;
      this.visible = false;
    }

    this.mcAA.MC_FIELDFA.MC_FIELDEC = this.mcAA.MC_FIELDFA.MC_FIELDXA;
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
    MC_CLASSMA positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC();
    double difference = doubleValue - positionVec.MC_FIELDSA;
    double difference2 = doubleValue2 - positionVec.MC_FIELDTA - this.mcAA.MC_FIELDFA.MC_METHOD_C();
    double doubleValue4;
    float floatValue =
        (float)
            (MathHelper.findDouble(doubleValue4 = doubleValue3 - positionVec.MC_FIELDUA, difference)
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
      MC_CLASSkA blockPos,
      boolean flag) {
    MC_CLASSjA blockRayTraceResult = null;
    double doubleValue4 = 4.5;
    float floatValue3 = floatValue2;
    MC_CLASSMA vector3d = new MC_CLASSMA(doubleValue, doubleValue2, doubleValue3);
    MC_CLASSMA vector3d2 = new MC_CLASSMA(doubleValue, blockPos.MC_METHOD2A() + 0.5, doubleValue3);
    float total = 40.0F;

    while (total < 90.0F) {
      if (total > 89.0F) {
        total += 0.05F;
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
          && (flag
              || mcjA2.MC_METHODZB() != MC_CLASSDB.MC_FIELDhC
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
                      == MC_CLASSuB.MC_FIELDCC)
          && !(mcjA2.MC_METHODzA().MC_METHOD2A()
              >= doubleValue2 - this.mcAA.MC_FIELDFA.MC_METHOD_C() - 0.1)) {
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

  public void reset4() {
    this.height = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    this.yaw = this.mcAA.MC_FIELDFA.MC_FIELDyA;
    this.mcAA.MC_FIELDFA.MC_FIELDXA = this.x;
    this.mcAA.MC_FIELDFA.MC_FIELDXA = this.mcAA.MC_FIELDFA.MC_FIELDXA - this.z;
    this.mcAA.MC_FIELDFA.MC_FIELDyA = this.y;
  }

  private MC_CLASSkA createMckA(double doubleValue, double doubleValue2, double doubleValue3) {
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
          int intValue4 = MC_CLASSkB.MC_METHODVC(index2);
          int intValue5 = MC_CLASSkB.MC_METHODVC(index3);
          int intValue6 = MC_CLASSkB.MC_METHODVC(index4);
          double doubleValue5;
          if (this.mcAA.MC_FIELDjA.MC_METHOD4A(new MC_CLASSkA(intValue4, intValue5, intValue6))
                  != MC_CLASS0A.MC_FIELDPB.MC_METHODJD()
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

    return byteValue != 0 ? new MC_CLASSkA(intValue, intValue2, intValue3) : null;
  }

  private MC_CLASSkA getMckA() {
    MC_CLASSMA positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC();
    return this.createMckA(positionVec.MC_FIELDSA, positionVec.MC_FIELDTA, positionVec.MC_FIELDUA);
  }

  public double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    MC_CLASSMA positionVec;
    double difference = (positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC()).MC_FIELDSA - doubleValue;
    double difference2 = positionVec.MC_FIELDTA - doubleValue2;
    double difference3 = positionVec.MC_FIELDUA - doubleValue3;
    return MathHelper.getDouble7(
        difference * difference + difference2 * difference2 + difference3 * difference3);
  }

  public float findFloat(float floatValue) {
    return -360.0F + floatValue % 360.0F;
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
    MC_CLASSMA mcMA2 = this.createMcMA(floatValue, blockReachDistance);
    blockReachDistance = this.mcAA.MC_FIELDnA.MC_METHODgD();
    MC_CLASSMA mcMA3 =
        this.createMcMA(
            vector3d,
            mcMA2.MC_FIELDSA * blockReachDistance,
            mcMA2.MC_FIELDTA * blockReachDistance,
            mcMA2.MC_FIELDUA * blockReachDistance);
    return this.mcAA.MC_FIELDjA.MC_METHODKD(
        new MC_CLASS6B(
            vector3d, mcMA3, MC_CLASS7B.MC_FIELDfC, MC_CLASS8B.MC_FIELDgC, this.mcAA.MC_FIELDFA));
  }

  public MC_CLASSMA createMcMA(
      MC_CLASSMA vector3d, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSMA(
        vector3d.MC_FIELDSA + doubleValue,
        vector3d.MC_FIELDTA + doubleValue2,
        vector3d.MC_FIELDUA + doubleValue3);
  }
}
