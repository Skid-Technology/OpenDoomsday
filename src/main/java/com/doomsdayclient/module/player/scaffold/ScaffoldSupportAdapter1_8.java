package com.doomsdayclient.module.player.scaffold;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.util.math.MathHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSyA;
import org.lwjgl.opengl.GL11;

public class ScaffoldSupportAdapter1_8 {
  public ScaffoldMode1_8 scaffoldMode1_8;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private MC_CLASSnA mcnA = null;
  public float x;
  public float y;
  public MC_CLASSWA mcWA;
  public MC_CLASSoA mcoA;
  public boolean enabled;
  public int index;
  public boolean active;
  public long address;

  public ScaffoldSupportAdapter1_8(ScaffoldMode1_8 scaffoldMode1_82) {
    this.scaffoldMode1_8 = scaffoldMode1_82;
  }

  public void update() {
    this.index = 0;
  }

  public void refresh() {
    if (this.enabled && this.index == 0) {
      this.index = 1;
    }

    if (this.mcAA.MC_FIELDDA.MC_METHODDB() && this.scaffoldMode1_8.noSprintJump.isActive()) {
      this.scaffoldMode1_8.writeBoolean(false);
    }
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDDA.MC_FIELDEA == object) {
      var movementInput = this.mcAA.MC_FIELDDA.MC_FIELDEA;
      this.active = false;
      if (this.scaffoldMode1_8.sneakDown.isActive() && movementInput.MC_FIELDSA) {
        this.active = true;
        movementInput.MC_FIELDSA = false;
        movementInput.MC_FIELDFA *= 3.3333333F;
        movementInput.MC_FIELDGA *= 3.3333333F;
      }

      if (movementInput.MC_FIELDRA
          && movementInput.MC_FIELDFA == 0.0F
          && movementInput.MC_FIELDGA == 0.0F
          && this.scaffoldMode1_8.jumpTower.isActive()) {
        this.enabled = true;
      } else {
        this.enabled = false;
      }

      if (this.index >= 4) {
        this.index = 0;
        if (this.enabled
            && this.matchesDouble(
                this.mcAA.MC_FIELDDA.MC_FIELDoA,
                this.mcAA.MC_FIELDDA.MC_FIELDpA,
                this.mcAA.MC_FIELDDA.MC_FIELDqA)) {
          this.mcAA.MC_FIELDDA.MC_METHODTC();
        }
      }
    }
  }

  public void clearState() {
    if (this.index > 0) {
      this.index++;
    }

    if (this.index == 2) {
      this.mcAA.MC_FIELDDA.MC_FIELDIA = 0.33;
    }

    if (this.index == 3) {
      this.mcAA.MC_FIELDDA.MC_FIELDIA = 0.25;
    }

    this.mcoA = null;
    double motionX = this.mcAA.MC_FIELDDA.MC_FIELD4A;
    double motionZ = this.mcAA.MC_FIELDDA.MC_FIELD5A;
    double doubleValue;
    if ((doubleValue = MathHelper.getDouble7(motionX * motionX + motionZ * motionZ))
            != this.scaffoldMode1_8.distance2.getX()
        && doubleValue != 0.0) {
      motionX *= this.scaffoldMode1_8.distance2.getX() / doubleValue;
      motionZ *= this.scaffoldMode1_8.distance2.getX() / doubleValue;
    }

    double doubleValue2;
    if ((int) this.mcAA.MC_FIELDDA.MC_FIELDpA == this.mcAA.MC_FIELDDA.MC_FIELDpA) {
      if (this.active && this.mcAA.MC_FIELDDA.MC_FIELD3A) {
        doubleValue2 = 2.0;
      } else {
        doubleValue2 = 1.0;
      }
    } else if (this.mcAA.MC_FIELDDA.MC_FIELD3A) {
      if (this.active) {
        doubleValue2 = 2.0;
      } else {
        doubleValue2 = this.mcAA.MC_FIELDDA.MC_FIELDpA - (int) this.mcAA.MC_FIELDDA.MC_FIELDpA;
      }
    } else {
      doubleValue2 =
          this.mcAA.MC_FIELDDA.MC_FIELDpA - (int) this.mcAA.MC_FIELDDA.MC_FIELDpA + 0.03125;
    }

    int intValue = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDoA);
    int intValue2 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDpA - doubleValue2);
    int intValue3 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDqA);
    int y2;
    int intValue4;
    int intValue5;
    if (this.scaffoldMode1_8.matchesInt(intValue, intValue2, intValue3)) {
      intValue4 = intValue;
      y2 = intValue2;
      intValue5 = intValue3;
    } else {
      intValue4 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDoA + motionX);
      y2 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDpA - doubleValue2);
      intValue5 = MC_CLASSRA.MC_METHODGC(this.mcAA.MC_FIELDDA.MC_FIELDqA + motionZ);
    }

    MC_CLASSoA mcoA2;
    if (this.scaffoldMode1_8.jumpHorizontal.isActive()
        && doubleValue > 0.05
        && (mcoA2 =
                this.createMcoA(
                    this.mcAA.MC_FIELDDA.MC_FIELDoA,
                    this.mcAA.MC_FIELDDA.MC_FIELDpA + 1.0,
                    this.mcAA.MC_FIELDDA.MC_FIELDqA))
            != null) {
      y2 = mcoA2.MC_METHOD7A();
    }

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
      y2 = (int) MathHelper.getLong(this.mcAA.MC_FIELDDA.MC_FIELDpA);
    }

    this.mcnA = null;
    this.mcoA = null;
    this.mcWA = this.getMcWA();
    if (this.mcWA != null) {
      MC_CLASSyA mcyA = this.getMcyA(this.mcWA);
      if (this.active && this.mcAA.MC_FIELDDA.MC_FIELD3A) {
        MC_CLASSyA mcyA2 = this.createMcyA(mcyA, 0.0, -1.0, 0.0);
        if (this.mcAA.MC_FIELDlA.MC_METHOD9A(new MC_CLASSoA(mcyA2))
            != MC_CLASSDB.MC_FIELD2B.MC_METHOD1C()) {
          mcyA = mcyA2;
        }
      }

      double difference = intValue4 + 0.5 - mcyA.MC_FIELDGC;
      double difference2 = intValue5 + 0.5 - mcyA.MC_FIELDIC;
      double doubleValue3;
      if ((doubleValue3 =
              MathHelper.getDouble7(difference * difference + difference2 * difference2))
          != 0.0) {
        double quotient = difference / doubleValue3;
        double quotient2 = difference2 / doubleValue3;
        double total = mcyA.MC_FIELDGC;
        double total2 = mcyA.MC_FIELDIC;

        while (true) {
          total += quotient;
          total2 += quotient2;
          double difference3 = total - mcyA.MC_FIELDGC;
          double difference4 = total2 - mcyA.MC_FIELDIC;
          if (MathHelper.getDouble7(difference3 * difference3 + difference4 * difference4)
              > doubleValue3) {
            break;
          }

          int intValue6 = MC_CLASSRA.MC_METHODGC(total);
          int intValue7 = MC_CLASSRA.MC_METHODGC(total2);
          if (this.scaffoldMode1_8.matchesInt(intValue6, y2, intValue7)) {
            this.mcnA = this.createMcnA(intValue6, y2, intValue7, mcyA);
            if (this.mcnA != null) {
              MC_CLASSoA offset = this.mcnA.MC_METHOD5A().MC_METHODpB(this.mcnA.MC_FIELDKB);
              if (this.scaffoldMode1_8.matchesInt(
                  offset.MC_METHOD6A(), offset.MC_METHOD7A(), offset.MC_METHOD8A())) {
                this.mcoA = new MC_CLASSoA(intValue6, y2, intValue7);
                break;
              }
            }
          }
        }
      } else {
        this.mcnA = this.createMcnA(intValue4, y2, intValue5, mcyA);
        this.mcoA = new MC_CLASSoA(intValue4, y2, intValue5);
      }
    } else if (this.scaffoldMode1_8.matchesInt(intValue4, y2, intValue5)) {
      this.mcnA = this.createMcnA(intValue4, y2, intValue5, null);
      this.mcoA = new MC_CLASSoA(intValue4, y2, intValue5);
    }

    this.x = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    this.y = this.mcAA.MC_FIELDDA.MC_FIELDrA;
    if (this.mcnA != null) {
      MC_CLASSyA mcyA3 = this.getMcyA(this.mcnA);
      MC_CLASSyA vec3d =
          new MC_CLASSyA(
              this.mcAA.MC_FIELDDA.MC_FIELDoA,
              this.mcAA.MC_FIELDDA.MC_FIELDpA + this.mcAA.MC_FIELDDA.MC_METHODsC(),
              this.mcAA.MC_FIELDDA.MC_FIELDqA);
      MC_CLASSnA rayTraceResult;
      if ((rayTraceResult = this.mcAA.MC_FIELDlA.MC_METHOD2C(vec3d, mcyA3)) == null
          || rayTraceResult.MC_METHOD5A().MC_METHOD3C(this.mcnA.MC_METHOD5A())) {
        float[] floatArray = this.getFloatArray(mcyA3);
        this.mcAA.MC_FIELDDA.MC_FIELDHA = floatArray[0];
        this.mcAA.MC_FIELDDA.MC_FIELDrA = floatArray[1];
        return;
      }

      this.mcoA = null;
      this.mcnA = null;
    }
  }

  public Object createObject(Object vec3d, Object value, double total, double y2, double total2) {
    if (value != this.mcAA.MC_FIELDDA) {
      return vec3d;
    } else if (!this.scaffoldMode1_8.safeWalk.isActive()) {
      return vec3d;
    } else if (!this.mcAA.MC_FIELDDA.MC_FIELD3A) {
      return vec3d;
    } else {
      if (vec3d != null) {
        MC_CLASSyA vec3d2;
        total = (vec3d2 = (MC_CLASSyA) vec3d).MC_FIELDGC;
        y2 = vec3d2.MC_FIELDHC;
        total2 = vec3d2.MC_FIELDIC;
      }

      double doubleValue = total;
      double doubleValue2 = total2;
      byte byteValue = 0;

      int intValue = 0;
      for (;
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
          intValue = 1) {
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
        intValue = 1;
      }

      if (byteValue != 0) {
        doubleValue = total;
      }

      if (intValue != 0) {
        doubleValue2 = total2;
      }

      return new MC_CLASSyA(doubleValue, y2, doubleValue2);
    }
  }

  public void render() {
    GL11.glPushMatrix();
    GL11.glEnable(3042);
    GL11.glDisable(3553);
    GL11.glDisable(2929);
    GL11.glDepthMask(false);
    GL11.glLineWidth(1.8F);
    GL11.glBlendFunc(770, 771);
    GL11.glEnable(2848);
    MC_CLASSoA blockPos = null;
    MC_CLASSoA offset = null;
    if (this.mcnA != null) {
      blockPos = this.mcnA.MC_METHOD5A();
      offset = this.mcnA.MC_METHOD5A().MC_METHODpB(this.mcnA.MC_FIELDKB);
    }

    boolean flag = this.mcoA != null && this.mcoA.MC_METHOD3C(offset);
    if (this.mcoA != null) {
      if (flag) {
        this.applyInt(
            this.mcoA.MC_METHOD6A(),
            this.mcoA.MC_METHOD7A(),
            this.mcoA.MC_METHOD8A(),
            1.0F,
            1.0F,
            0.0F,
            1.0F);
      } else {
        this.applyInt(
            this.mcoA.MC_METHOD6A(),
            this.mcoA.MC_METHOD7A(),
            this.mcoA.MC_METHOD8A(),
            0.0F,
            1.0F,
            0.0F,
            1.0F);
      }
    }

    if (this.mcnA != null) {
      this.applyInt(
          blockPos.MC_METHOD6A(),
          blockPos.MC_METHOD7A(),
          blockPos.MC_METHOD8A(),
          1.0F,
          0.0F,
          0.0F,
          1.0F);
      if (!flag) {
        this.applyInt(
            offset.MC_METHOD6A(),
            offset.MC_METHOD7A(),
            offset.MC_METHOD8A(),
            0.0F,
            0.0F,
            1.0F,
            1.0F);
      }
    }

    GL11.glDepthMask(true);
    GL11.glEnable(2929);
    GL11.glEnable(3553);
    GL11.glDisable(2848);
    GL11.glDisable(3042);
    GL11.glPopMatrix();
  }

  public void applyInt(
      int intValue,
      int intValue2,
      int intValue3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double x2 = intValue - this.mcAA.MC_METHOD4C().MC_FIELDRC;
    double y2 = intValue2 - this.mcAA.MC_METHOD4C().MC_FIELDSC;
    double z = intValue3 - this.mcAA.MC_METHOD4C().MC_FIELDTC;
    render(
        x2, y2, z, x2 + 1.0, y2 + 1.0, z + 1.0, floatValue, floatValue2, floatValue3, floatValue4);
  }

  public static void render(
      double x2,
      double y2,
      double z,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    GL11.glColor4f(floatValue, floatValue2, floatValue3, floatValue4);
    render(x2, y2, z, doubleValue, doubleValue2, doubleValue3);
  }

  public static void render(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    GL11.glBegin(1);
    GL11.glVertex3d(doubleValue, doubleValue2, doubleValue3);
    GL11.glVertex3d(doubleValue4, doubleValue2, doubleValue3);
    GL11.glVertex3d(doubleValue4, doubleValue2, doubleValue3);
    GL11.glVertex3d(doubleValue4, doubleValue2, doubleValue6);
    GL11.glVertex3d(doubleValue4, doubleValue2, doubleValue6);
    GL11.glVertex3d(doubleValue, doubleValue2, doubleValue6);
    GL11.glVertex3d(doubleValue, doubleValue2, doubleValue6);
    GL11.glVertex3d(doubleValue, doubleValue2, doubleValue3);
    GL11.glVertex3d(doubleValue, doubleValue5, doubleValue3);
    GL11.glVertex3d(doubleValue4, doubleValue5, doubleValue3);
    GL11.glVertex3d(doubleValue4, doubleValue5, doubleValue3);
    GL11.glVertex3d(doubleValue4, doubleValue5, doubleValue6);
    GL11.glVertex3d(doubleValue4, doubleValue5, doubleValue6);
    GL11.glVertex3d(doubleValue, doubleValue5, doubleValue6);
    GL11.glVertex3d(doubleValue, doubleValue5, doubleValue6);
    GL11.glVertex3d(doubleValue, doubleValue5, doubleValue3);
    GL11.glVertex3d(doubleValue, doubleValue2, doubleValue3);
    GL11.glVertex3d(doubleValue, doubleValue5, doubleValue3);
    GL11.glVertex3d(doubleValue4, doubleValue2, doubleValue3);
    GL11.glVertex3d(doubleValue4, doubleValue5, doubleValue3);
    GL11.glVertex3d(doubleValue4, doubleValue2, doubleValue6);
    GL11.glVertex3d(doubleValue4, doubleValue5, doubleValue6);
    GL11.glVertex3d(doubleValue, doubleValue2, doubleValue6);
    GL11.glVertex3d(doubleValue, doubleValue5, doubleValue6);
    GL11.glEnd();
  }

  public boolean matchesMcaA(MC_CLASSaA itemStack) {
    if (itemStack == null) {
      return false;
    } else {
      MC_CLASSbA item;
      if ((item = itemStack.MC_METHODvA()) == null) {
        return false;
      } else {
        return (!(!(item instanceof MC_CLASSAB) && !(item instanceof MC_CLASSoB)));
      }
    }
  }

  public void reset2() {
    this.mcAA.MC_FIELDDA.MC_FIELDHA = this.x;
    this.mcAA.MC_FIELDDA.MC_FIELDrA = this.y;
    if (this.mcnA != null
        && (DoomsDay.getLong() - this.address > this.scaffoldMode1_8.delay.getIndex()
            || this.scaffoldMode1_8.delay.getIndex() <= 40)) {
      this.address = DoomsDay.getLong();
      this.scaffoldMode1_8.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
          this.scaffoldMode1_8, this.mcnA);
    }
  }

  private float[] getFloatArray(MC_CLASSyA vec3d) {
    double z = vec3d.MC_FIELDIC;
    double y2 = vec3d.MC_FIELDHC;
    double x2 = vec3d.MC_FIELDGC;
    return this.createFloatArray(x2, y2, z);
  }

  private float[] createFloatArray(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = doubleValue - this.mcAA.MC_FIELDDA.MC_FIELDoA;
    double difference2 =
        doubleValue2 - (this.mcAA.MC_FIELDDA.MC_FIELDpA + this.mcAA.MC_FIELDDA.MC_METHODsC());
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

  public MC_CLASSyA getMcyA(MC_CLASSnA rayTraceResult) {
    MC_CLASS_A sideHit = rayTraceResult.MC_FIELDKB;
    int x2 = rayTraceResult.MC_METHOD5A().MC_METHOD6A();
    int y2 = rayTraceResult.MC_METHOD5A().MC_METHOD7A();
    int z = rayTraceResult.MC_METHOD5A().MC_METHOD8A();
    if (sideHit == MC_CLASS_A.MC_FIELDYC) {
      return new MC_CLASSyA(x2 + 0.5, y2 + 1, z + 0.5);
    } else if (sideHit == MC_CLASS_A.MC_FIELDZC) {
      return new MC_CLASSyA(x2 + 0.5, y2 + 1, z);
    } else if (sideHit == MC_CLASS_A.MC_FIELDaC) {
      return new MC_CLASSyA(x2 + 0.5, y2 + 1, z + 1);
    } else if (sideHit == MC_CLASS_A.MC_FIELDbC) {
      return new MC_CLASSyA(x2, y2 + 1, z + 0.5);
    } else if (sideHit == MC_CLASS_A.MC_FIELDcC) {
      return new MC_CLASSyA(x2 + 1, y2 + 1, z + 0.5);
    } else {
      return sideHit == MC_CLASS_A.MC_FIELDdC ? new MC_CLASSyA(x2 + 0.5, y2, z + 0.5) : null;
    }
  }

  public MC_CLASSyA findMcyA(MC_CLASSnA rayTraceResult) {
    MC_CLASS_A sideHit = rayTraceResult.MC_FIELDKB;
    int x2 = rayTraceResult.MC_METHOD5A().MC_METHOD6A();
    int y2 = rayTraceResult.MC_METHOD5A().MC_METHOD7A();
    int z = rayTraceResult.MC_METHOD5A().MC_METHOD8A();
    if (sideHit == MC_CLASS_A.MC_FIELDYC) {
      return new MC_CLASSyA(x2 + 0.5, y2 + 1, z + 0.5);
    } else if (sideHit == MC_CLASS_A.MC_FIELDZC) {
      return new MC_CLASSyA(x2 + 0.5, y2 + 0.5, z);
    } else if (sideHit == MC_CLASS_A.MC_FIELDaC) {
      return new MC_CLASSyA(x2 + 0.5, y2 + 0.5, z + 1);
    } else if (sideHit == MC_CLASS_A.MC_FIELDbC) {
      return new MC_CLASSyA(x2, y2 + 0.5, z + 0.5);
    } else if (sideHit == MC_CLASS_A.MC_FIELDcC) {
      return new MC_CLASSyA(x2 + 1, y2 + 0.5, z + 0.5);
    } else {
      return sideHit == MC_CLASS_A.MC_FIELDdC ? new MC_CLASSyA(x2 + 0.5, y2, z + 0.5) : null;
    }
  }

  private MC_CLASSnA createMcnA(int intValue, int intValue2, int intValue3, MC_CLASSyA vec3d) {
    MC_CLASSyA vec3d2 = new MC_CLASSyA(intValue + 0.5, intValue2 + 0.75, intValue3 + 0.5);
    if (vec3d == null) {
      MC_CLASSoA mcoA2;
      if ((mcoA2 = this.getMcoA()) == null) {
        return null;
      } else {
        MC_CLASSWA axisAlignedBB;
        double difference =
            (axisAlignedBB =
                        (MC_CLASSWA)
                            this.scaffoldMode1_8.moduleManager.minecraftBridge.minecraftGameBridge
                                .getObject5(mcoA2))
                    .MC_FIELDgB
                - axisAlignedBB.MC_FIELDhB;
        double difference2 = axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB;
        double difference3 = axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB;
        double sum = mcoA2.MC_METHOD6A() + difference / 2.0;
        double sum2 = mcoA2.MC_METHOD7A() + difference2 / 2.0;
        double sum3 = mcoA2.MC_METHOD8A() + difference3 / 2.0;
        MC_CLASSyA vec3d3 = new MC_CLASSyA(sum, sum2, sum3);
        return this.mcAA.MC_FIELDlA.MC_METHOD0C(vec3d2, vec3d3, false, true, false);
      }
    } else {
      if (MC_CLASSRA.MC_METHOD$C(intValue2) == MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDHC)) {
        vec3d2 = new MC_CLASSyA(intValue + 0.5, vec3d.MC_FIELDHC + 0.03125, intValue3 + 0.5);
      }

      return this.mcAA.MC_FIELDlA.MC_METHOD0C(vec3d2, vec3d, false, true, false);
    }
  }

  public MC_CLASSWA getMcWA() {
    List<MC_CLASSWA> collisionBoxes =
        this.mcAA.MC_FIELDlA.MC_METHOD9B(
            this.mcAA.MC_FIELDDA, this.mcAA.MC_FIELDDA.MC_METHOD4B().MC_METHOD8B(0.0, -1.0, 0.0));
    MC_CLASSWA mcWA2 = null;
    double doubleValue = 100.0;

    for (MC_CLASSWA axisAlignedBB : collisionBoxes) {
      MC_CLASS8A block;
      double doubleValue2;
      double doubleValue3;
      double doubleValue4;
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
          && (block instanceof MC_CLASSwB || block instanceof MC_CLASSxB)) {
        doubleValue2 = MC_CLASSRA.MC_METHODGC(axisAlignedBB.MC_FIELDhB) + 0.5;
        doubleValue3 = MC_CLASSRA.MC_METHODGC(axisAlignedBB.MC_FIELDlB) + 0.5;
        doubleValue4 = MC_CLASSRA.MC_METHODGC(axisAlignedBB.MC_FIELDjB) + 0.5;
      } else {
        double difference = axisAlignedBB.MC_FIELDgB - axisAlignedBB.MC_FIELDhB;
        double difference2 = axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB;
        double difference3 = axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB;
        doubleValue2 = axisAlignedBB.MC_FIELDhB + difference / 2.0;
        doubleValue3 = axisAlignedBB.MC_FIELDlB + difference2 / 2.0;
        doubleValue4 = axisAlignedBB.MC_FIELDjB + difference3 / 2.0;
      }

      double distance;
      if ((distance = this.mcAA.MC_FIELDDA.MC_METHOD_C(doubleValue2, doubleValue3, doubleValue4))
          < doubleValue) {
        doubleValue = distance;
        if (!(block instanceof MC_CLASSwB) && !(block instanceof MC_CLASSxB)) {
          mcWA2 = axisAlignedBB;
        } else {
          mcWA2 =
              new MC_CLASSWA(
                  axisAlignedBB.MC_FIELDhB,
                  axisAlignedBB.MC_FIELDlB,
                  axisAlignedBB.MC_FIELDjB,
                  axisAlignedBB.MC_FIELDhB + 1.0,
                  axisAlignedBB.MC_FIELDlB + 1.0,
                  axisAlignedBB.MC_FIELDjB + 1.0);
        }
      }
    }

    return mcWA2;
  }

  private MC_CLASSoA createMcoA(double doubleValue, double doubleValue2, double doubleValue3) {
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
          int intValue4 = MC_CLASSRA.MC_METHODGC(index2);
          int intValue5 = MC_CLASSRA.MC_METHODGC(index3);
          int intValue6 = MC_CLASSRA.MC_METHODGC(index4);
          double doubleValue5;
          if (this.mcAA.MC_FIELDlA.MC_METHOD9A(new MC_CLASSoA(intValue4, intValue5, intValue6))
                  != MC_CLASSDB.MC_FIELD2B.MC_METHOD1C()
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

    return byteValue != 0 ? new MC_CLASSoA(intValue, intValue2, intValue3) : null;
  }

  private MC_CLASSoA getMcoA() {
    return this.createMcoA(
        this.mcAA.MC_FIELDDA.MC_FIELDoA,
        this.mcAA.MC_FIELDDA.MC_FIELDpA,
        this.mcAA.MC_FIELDDA.MC_FIELDqA);
  }

  public double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = this.mcAA.MC_FIELDDA.MC_FIELDoA - doubleValue;
    double difference2 = this.mcAA.MC_FIELDDA.MC_FIELDpA - doubleValue2;
    double difference3 = this.mcAA.MC_FIELDDA.MC_FIELDqA - doubleValue3;
    return MathHelper.getDouble7(
        difference * difference + difference2 * difference2 + difference3 * difference3);
  }

  public MC_CLASSyA getMcyA(MC_CLASSWA axisAlignedBB) {
    return new MC_CLASSyA(
        axisAlignedBB.MC_FIELDhB + (axisAlignedBB.MC_FIELDgB - axisAlignedBB.MC_FIELDhB) * 0.5,
        axisAlignedBB.MC_FIELDlB + (axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB) * 0.5,
        axisAlignedBB.MC_FIELDjB + (axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB) * 0.5);
  }

  public MC_CLASSyA createMcyA(
      MC_CLASSyA vec3d, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSyA(
        vec3d.MC_FIELDGC + doubleValue,
        vec3d.MC_FIELDHC + doubleValue2,
        vec3d.MC_FIELDIC + doubleValue3);
  }

  public boolean matchesDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = doubleValue - this.mcAA.MC_FIELDDA.MC_FIELDoA;
    double difference2 = doubleValue2 - this.mcAA.MC_FIELDDA.MC_FIELDpA;
    double difference3 = doubleValue3 - this.mcAA.MC_FIELDDA.MC_FIELDqA;
    return (this.mcAA
            .MC_FIELDlA
            .MC_METHOD9B(
                this.mcAA.MC_FIELDDA,
                this.mcAA
                    .MC_FIELDDA
                    .MC_METHOD4B()
                    .MC_METHOD8B(difference, difference2 - 1.0E-6, difference3))
            .size()
        > 0);
  }
}
