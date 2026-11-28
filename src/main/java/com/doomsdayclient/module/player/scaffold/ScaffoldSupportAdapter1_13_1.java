package com.doomsdayclient.module.player.scaffold;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSyB;
import org.lwjgl.opengl.GL11;

public class ScaffoldSupportAdapter1_13_1 {
  public ScaffoldMode1_13_1 scaffoldMode1_13_1;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private MC_CLASSfA mcfA = null;
  public float x;
  public float y;
  public MC_CLASSXB mcXB;
  public MC_CLASSgA mcgA;
  public boolean enabled;
  public int index;
  public boolean active;
  public long address;

  public ScaffoldSupportAdapter1_13_1(ScaffoldMode1_13_1 scaffoldMode1_13_12) {
    this.scaffoldMode1_13_1 = scaffoldMode1_13_12;
  }

  public void update() {
    this.index = 0;
  }

  public void refresh() {
    if (this.enabled && this.index == 0) {
      this.index = 1;
    }

    if (this.mcAA.MC_FIELDAA.MC_METHOD_A() && this.scaffoldMode1_13_1.noSprintJump.isActive()) {
      this.scaffoldMode1_13_1.writeBoolean(false);
    }
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDAA.MC_FIELDBA == object) {
      var movementInput = this.mcAA.MC_FIELDAA.MC_FIELDBA;
      this.active = false;
      if (this.scaffoldMode1_13_1.sneakDown.isActive() && movementInput.MC_FIELDQA) {
        this.active = true;
        movementInput.MC_FIELDQA = false;
        movementInput.MC_FIELDDA *= 3.3333333F;
        movementInput.MC_FIELDCA *= 3.3333333F;
      }

      if (movementInput.MC_FIELDOA
          && movementInput.MC_FIELDDA == 0.0F
          && movementInput.MC_FIELDCA == 0.0F
          && this.scaffoldMode1_13_1.jumpTower.isActive()) {
        this.enabled = true;
      } else {
        this.enabled = false;
      }

      if (this.index >= 4) {
        this.index = 0;
        if (this.enabled
            && this.matchesDouble(
                this.mcAA.MC_FIELDAA.MC_FIELD2A,
                this.mcAA.MC_FIELDAA.MC_FIELD3A,
                this.mcAA.MC_FIELDAA.MC_FIELD4A)) {
          this.mcAA.MC_FIELDAA.MC_METHODgC();
        }
      }
    }
  }

  public void clearState() {
    if (this.index > 0) {
      this.index++;
    }

    if (this.index == 2) {
      this.mcAA.MC_FIELDAA.MC_FIELDWA = 0.33;
    }

    if (this.index == 3) {
      this.mcAA.MC_FIELDAA.MC_FIELDWA = 0.25;
    }

    this.mcgA = null;
    double motionX = this.mcAA.MC_FIELDAA.MC_FIELDsA;
    double motionZ = this.mcAA.MC_FIELDAA.MC_FIELDtA;
    double doubleValue;
    if ((doubleValue = MathHelper.getDouble7(motionX * motionX + motionZ * motionZ))
            != this.scaffoldMode1_13_1.distance2.getX()
        && doubleValue != 0.0) {
      motionX *= this.scaffoldMode1_13_1.distance2.getX() / doubleValue;
      motionZ *= this.scaffoldMode1_13_1.distance2.getX() / doubleValue;
    }

    double doubleValue2;
    if ((int) this.mcAA.MC_FIELDAA.MC_FIELD3A == this.mcAA.MC_FIELDAA.MC_FIELD3A) {
      if (this.active && this.mcAA.MC_FIELDAA.MC_FIELDrA) {
        doubleValue2 = 2.0;
      } else {
        doubleValue2 = 1.0;
      }
    } else if (this.mcAA.MC_FIELDAA.MC_FIELDrA) {
      if (this.active) {
        doubleValue2 = 2.0;
      } else {
        doubleValue2 = this.mcAA.MC_FIELDAA.MC_FIELD3A - (int) this.mcAA.MC_FIELDAA.MC_FIELD3A;
      }
    } else {
      doubleValue2 =
          this.mcAA.MC_FIELDAA.MC_FIELD3A - (int) this.mcAA.MC_FIELDAA.MC_FIELD3A + 0.03125;
    }

    int intValue = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD2A);
    int intValue2 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD3A - doubleValue2);
    int intValue3 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD4A);
    int y2;
    int intValue4;
    int intValue5;
    if (this.scaffoldMode1_13_1.matchesInt(intValue, intValue2, intValue3)) {
      intValue4 = intValue;
      y2 = intValue2;
      intValue5 = intValue3;
    } else {
      intValue4 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD2A + motionX);
      y2 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD3A - doubleValue2);
      intValue5 = MC_CLASSgB.MC_METHODMC(this.mcAA.MC_FIELDAA.MC_FIELD4A + motionZ);
    }

    MC_CLASSgA mcgA2;
    if (this.scaffoldMode1_13_1.jumpHorizontal.isActive()
        && doubleValue > 0.05
        && (mcgA2 =
                this.createMcgA(
                    this.mcAA.MC_FIELDAA.MC_FIELD2A,
                    this.mcAA.MC_FIELDAA.MC_FIELD3A + 1.0,
                    this.mcAA.MC_FIELDAA.MC_FIELD4A))
            != null) {
      y2 = mcgA2.MC_METHOD2A();
    }

    MC_CLASSmA itemStack;
    if ((itemStack =
                (MC_CLASSmA)
                    this.scaffoldMode1_13_1.moduleManager.minecraftBridge.minecraftGameBridge
                        .createObject())
            != null
        && itemStack.MC_METHODXB() != null
        && itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDVC) {
      y2 = (int) MathHelper.getLong(this.mcAA.MC_FIELDAA.MC_FIELD3A);
    }

    this.mcfA = null;
    this.mcgA = null;
    this.mcXB = this.getMcXB();
    if (this.mcXB != null) {
      MC_CLASS4A mc4A = this.getMc4A(this.mcXB);
      if (this.active && this.mcAA.MC_FIELDAA.MC_FIELDrA) {
        MC_CLASS4A mc4A2 = this.createMc4A(mc4A, 0.0, -1.0, 0.0);
        if (this.mcAA.MC_FIELDjA.MC_METHOD4A(new MC_CLASSgA(mc4A2))
            != MC_CLASSFB.MC_FIELDUB.MC_METHODBD()) {
          mc4A = mc4A2;
        }
      }

      double difference = intValue4 + 0.5 - mc4A.MC_FIELDDC;
      double difference2 = intValue5 + 0.5 - mc4A.MC_FIELDFC;
      double doubleValue3;
      if ((doubleValue3 =
              MathHelper.getDouble7(difference * difference + difference2 * difference2))
          != 0.0) {
        double quotient = difference / doubleValue3;
        double quotient2 = difference2 / doubleValue3;
        double total = mc4A.MC_FIELDDC;
        double total2 = mc4A.MC_FIELDFC;

        while (true) {
          total += quotient;
          total2 += quotient2;
          double difference3 = total - mc4A.MC_FIELDDC;
          double difference4 = total2 - mc4A.MC_FIELDFC;
          if (MathHelper.getDouble7(difference3 * difference3 + difference4 * difference4)
              > doubleValue3) {
            break;
          }

          int intValue6 = MC_CLASSgB.MC_METHODMC(total);
          int intValue7 = MC_CLASSgB.MC_METHODMC(total2);
          if (this.scaffoldMode1_13_1.matchesInt(intValue6, y2, intValue7)) {
            this.mcfA = this.createMcfA(intValue6, y2, intValue7, mc4A);
            if (this.mcfA != null) {
              MC_CLASSgA offset = this.mcfA.MC_METHODzA().MC_METHOD6B(this.mcfA.MC_FIELDEB);
              if (this.scaffoldMode1_13_1.matchesInt(
                  offset.MC_METHOD1A(), offset.MC_METHOD2A(), offset.MC_METHOD3A())) {
                this.mcgA = new MC_CLASSgA(intValue6, y2, intValue7);
                break;
              }
            }
          }
        }
      } else {
        this.mcfA = this.createMcfA(intValue4, y2, intValue5, mc4A);
        if (this.mcfA != null) {
          this.mcgA = new MC_CLASSgA(intValue4, y2, intValue5);
        }
      }
    } else if (this.scaffoldMode1_13_1.matchesInt(intValue4, y2, intValue5)) {
      this.mcfA = this.createMcfA(intValue4, y2, intValue5, null);
      if (this.mcfA != null) {
        this.mcgA = new MC_CLASSgA(intValue4, y2, intValue5);
      }
    }

    this.x = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    this.y = this.mcAA.MC_FIELDAA.MC_FIELD5A;
    if (this.mcfA != null) {
      MC_CLASS4A mc4A3 = this.getMc4A(this.mcfA);
      MC_CLASS4A vec3d =
          new MC_CLASS4A(
              this.mcAA.MC_FIELDAA.MC_FIELD2A,
              this.mcAA.MC_FIELDAA.MC_FIELD3A + this.mcAA.MC_FIELDAA.MC_METHOD2C(),
              this.mcAA.MC_FIELDAA.MC_FIELD4A);
      MC_CLASSfA rayTraceResult;
      if ((rayTraceResult = this.mcAA.MC_FIELDjA.MC_METHODCD(vec3d, mc4A3)) == null
          || rayTraceResult.MC_METHODzA().MC_METHODDD(this.mcfA.MC_METHODzA())) {
        float[] floatArray = this.getFloatArray(mc4A3);
        this.mcAA.MC_FIELDAA.MC_FIELDVA = floatArray[0];
        this.mcAA.MC_FIELDAA.MC_FIELD5A = floatArray[1];
        return;
      }

      this.mcgA = null;
      this.mcfA = null;
    }
  }

  public Object createObject(Object vec3d, Object value, double total, double y2, double total2) {
    if (value != this.mcAA.MC_FIELDAA) {
      return vec3d;
    } else if (!this.scaffoldMode1_13_1.safeWalk.isActive()) {
      return vec3d;
    } else if (!this.mcAA.MC_FIELDAA.MC_FIELDrA) {
      return vec3d;
    } else {
      if (vec3d != null) {
        MC_CLASS4A vec3d2;
        total = (vec3d2 = (MC_CLASS4A) vec3d).MC_FIELDDC;
        y2 = vec3d2.MC_FIELDEC;
        total2 = vec3d2.MC_FIELDFC;
      }

      double doubleValue = total;
      double doubleValue2 = total2;
      byte byteValue = 0;

      int intValue = 0;
      for (;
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
        intValue = 1;
      }

      if (byteValue != 0) {
        doubleValue = total;
      }

      if (intValue != 0) {
        doubleValue2 = total2;
      }

      return new MC_CLASS4A(doubleValue, y2, doubleValue2);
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
    MC_CLASSgA blockPos = null;
    MC_CLASSgA offset = null;
    if (this.mcfA != null) {
      blockPos = this.mcfA.MC_METHODzA();
      offset = this.mcfA.MC_METHODzA().MC_METHOD6B(this.mcfA.MC_FIELDEB);
    }

    boolean flag = this.mcgA != null && this.mcgA.MC_METHODDD(offset);
    if (this.mcgA != null) {
      if (flag) {
        this.applyInt(
            this.mcgA.MC_METHOD1A(),
            this.mcgA.MC_METHOD2A(),
            this.mcgA.MC_METHOD3A(),
            1.0F,
            1.0F,
            0.0F,
            1.0F);
      } else {
        this.applyInt(
            this.mcgA.MC_METHOD1A(),
            this.mcgA.MC_METHOD2A(),
            this.mcgA.MC_METHOD3A(),
            0.0F,
            1.0F,
            0.0F,
            1.0F);
      }
    }

    if (this.mcfA != null) {
      this.applyInt(
          blockPos.MC_METHOD1A(),
          blockPos.MC_METHOD2A(),
          blockPos.MC_METHOD3A(),
          1.0F,
          0.0F,
          0.0F,
          1.0F);
      if (!flag) {
        this.applyInt(
            offset.MC_METHOD1A(),
            offset.MC_METHOD2A(),
            offset.MC_METHOD3A(),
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
    double x2 = intValue - this.mcAA.MC_METHODED().MC_FIELDWC;
    double y2 = intValue2 - this.mcAA.MC_METHODED().MC_FIELDXC;
    double z = intValue3 - this.mcAA.MC_METHODED().MC_FIELDYC;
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

  public boolean matchesMcmA(MC_CLASSmA itemStack) {
    if (itemStack == null) {
      return false;
    } else {
      MC_CLASS0A item;
      if ((item = itemStack.MC_METHODXB()) == null) {
        return false;
      } else {
        return (!(!(item instanceof MC_CLASSCB) && item != MC_CLASSyB.MC_FIELDVC));
      }
    }
  }

  public void reset2() {
    this.mcAA.MC_FIELDAA.MC_FIELDVA = this.x;
    this.mcAA.MC_FIELDAA.MC_FIELD5A = this.y;
    if (this.mcfA != null
        && (DoomsDay.getLong() - this.address > this.scaffoldMode1_13_1.delay.getIndex()
            || this.scaffoldMode1_13_1.delay.getIndex() <= 40)) {
      this.address = DoomsDay.getLong();
      this.scaffoldMode1_13_1.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
          this.scaffoldMode1_13_1, this.mcfA);
    }
  }

  private float[] getFloatArray(MC_CLASS4A vec3d) {
    double z = vec3d.MC_FIELDFC;
    double y2 = vec3d.MC_FIELDEC;
    double x2 = vec3d.MC_FIELDDC;
    return this.createFloatArray(x2, y2, z);
  }

  private float[] createFloatArray(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = doubleValue - this.mcAA.MC_FIELDAA.MC_FIELD2A;
    double difference2 =
        doubleValue2 - (this.mcAA.MC_FIELDAA.MC_FIELD3A + this.mcAA.MC_FIELDAA.MC_METHOD2C());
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

  public MC_CLASS4A getMc4A(MC_CLASSfA rayTraceResult) {
    MC_CLASSBB sideHit = rayTraceResult.MC_FIELDEB;
    int x2 = rayTraceResult.MC_METHODzA().MC_METHOD1A();
    int y2 = rayTraceResult.MC_METHODzA().MC_METHOD2A();
    int z = rayTraceResult.MC_METHODzA().MC_METHOD3A();
    if (sideHit == MC_CLASSBB.MC_FIELDZC) {
      return new MC_CLASS4A(x2 + 0.5, y2 + 1, z + 0.5);
    } else if (sideHit == MC_CLASSBB.MC_FIELDaC) {
      return new MC_CLASS4A(x2 + 0.5, y2 + 1, z);
    } else if (sideHit == MC_CLASSBB.MC_FIELDbC) {
      return new MC_CLASS4A(x2 + 0.5, y2 + 1, z + 1);
    } else if (sideHit == MC_CLASSBB.MC_FIELDcC) {
      return new MC_CLASS4A(x2, y2 + 1, z + 0.5);
    } else if (sideHit == MC_CLASSBB.MC_FIELDdC) {
      return new MC_CLASS4A(x2 + 1, y2 + 1, z + 0.5);
    } else {
      return sideHit == MC_CLASSBB.MC_FIELDeC ? new MC_CLASS4A(x2 + 0.5, y2, z + 0.5) : null;
    }
  }

  private MC_CLASSfA createMcfA(int intValue, int intValue2, int intValue3, MC_CLASS4A vec3d) {
    MC_CLASS4A vec3d2 = new MC_CLASS4A(intValue + 0.5, intValue2 + 0.75, intValue3 + 0.5);
    if (vec3d == null) {
      MC_CLASSgA mcgA2;
      if ((mcgA2 = this.getMcgA()) == null) {
        return null;
      } else {
        MC_CLASSXB axisAlignedBB;
        double difference =
            (axisAlignedBB =
                        (MC_CLASSXB)
                            this.scaffoldMode1_13_1.moduleManager.minecraftBridge
                                .minecraftGameBridge.getObject5(mcgA2))
                    .MC_FIELDgB
                - axisAlignedBB.MC_FIELDhB;
        double difference2 = axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB;
        double difference3 = axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB;
        double sum = mcgA2.MC_METHOD1A() + difference / 2.0;
        double sum2 = mcgA2.MC_METHOD2A() + difference2 / 2.0;
        double sum3 = mcgA2.MC_METHOD3A() + difference3 / 2.0;
        MC_CLASS4A vec3d3 = new MC_CLASS4A(sum, sum2, sum3);
        return this.mcAA.MC_FIELDjA.MC_METHODFD(vec3d2, vec3d3, MC_CLASS1B.MC_FIELDfC, true, false);
      }
    } else {
      if (MC_CLASSgB.MC_METHODGD(intValue2) == MC_CLASSgB.MC_METHODMC(vec3d.MC_FIELDEC)) {
        vec3d2 = new MC_CLASS4A(intValue + 0.5, vec3d.MC_FIELDEC + 0.03125, intValue3 + 0.5);
      }

      return vec3d2.MC_METHODPD(vec3d) < 0.25
          ? null
          : this.mcAA.MC_FIELDjA.MC_METHODFD(vec3d2, vec3d, MC_CLASS1B.MC_FIELDfC, true, false);
    }
  }

  public MC_CLASSXB getMcXB() {
    Object[] arguments =
        this.mcAA
            .MC_FIELDjA
            .MC_METHODDC(
                this.mcAA.MC_FIELDAA,
                this.mcAA.MC_FIELDAA.MC_METHOD$B().MC_METHODCC(0.0, -0.999, 0.0))
            .toArray();
    ArrayList<MC_CLASSXB> items = new ArrayList();

    int count = arguments.length;

    MC_CLASSXB boundingBox;
    for (int argumentIndex = 0; argumentIndex < count; argumentIndex++) {
      for (int index2 =
              (int)
                  (boundingBox = ((MC_CLASSYA) arguments[argumentIndex]).MC_METHODIC()).MC_FIELDhB;
          index2 <= boundingBox.MC_FIELDgB;
          index2++) {
        for (int index3 = (int) boundingBox.MC_FIELDjB;
            index3 <= boundingBox.MC_FIELDiB;
            index3++) {
          for (int index4 = (int) boundingBox.MC_FIELDlB;
              index4 <= boundingBox.MC_FIELDkB;
              index4++) {
            MC_CLASSgA blockPos = new MC_CLASSgA(index2, index4, index3);
            MC_CLASSYA collisionShape;
            if ((collisionShape =
                    this.mcAA
                        .MC_FIELDjA
                        .MC_METHOD4A(blockPos)
                        .MC_METHODNC(this.mcAA.MC_FIELDjA, blockPos))
                != MC_CLASSEB.MC_METHODMD()) {
              items.add(collisionShape.MC_METHODIC().MC_METHODND(blockPos));
            }
          }
        }
      }
    }

    MC_CLASSXB mcXB2 = null;
    double doubleValue = 100.0;

    for (MC_CLASSXB axisAlignedBB : items) {
      MC_CLASSWA block;
      double doubleValue2;
      double doubleValue3;
      double doubleValue4;
      if ((block =
                  this.mcAA
                      .MC_FIELDjA
                      .MC_METHOD4A(
                          new MC_CLASSgA(
                              axisAlignedBB.MC_FIELDhB,
                              axisAlignedBB.MC_FIELDlB,
                              axisAlignedBB.MC_FIELDjB))
                      .MC_METHODuB())
              == null
          || !(block instanceof MC_CLASS2B) && !(block instanceof MC_CLASS3B)) {
        double difference = axisAlignedBB.MC_FIELDgB - axisAlignedBB.MC_FIELDhB;
        double difference2 = axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB;
        double difference3 = axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB;
        doubleValue2 = axisAlignedBB.MC_FIELDhB + difference / 2.0;
        doubleValue3 = axisAlignedBB.MC_FIELDlB + difference2 / 2.0;
        doubleValue4 = axisAlignedBB.MC_FIELDjB + difference3 / 2.0;
      } else {
        doubleValue2 = MC_CLASSgB.MC_METHODMC(axisAlignedBB.MC_FIELDhB) + 0.5;
        doubleValue3 = MC_CLASSgB.MC_METHODMC(axisAlignedBB.MC_FIELDlB) + 0.5;
        doubleValue4 = MC_CLASSgB.MC_METHODMC(axisAlignedBB.MC_FIELDjB) + 0.5;
      }

      double distance;
      if ((distance = this.mcAA.MC_FIELDAA.MC_METHODHD(doubleValue2, doubleValue3, doubleValue4))
          < doubleValue) {
        doubleValue = distance;
        if (!(block instanceof MC_CLASS2B) && !(block instanceof MC_CLASS3B)) {
          mcXB2 = axisAlignedBB;
        } else {
          mcXB2 =
              new MC_CLASSXB(
                  axisAlignedBB.MC_FIELDhB,
                  axisAlignedBB.MC_FIELDlB,
                  axisAlignedBB.MC_FIELDjB,
                  axisAlignedBB.MC_FIELDhB + 1.0,
                  axisAlignedBB.MC_FIELDlB + 1.0,
                  axisAlignedBB.MC_FIELDjB + 1.0);
        }
      }
    }

    return mcXB2;
  }

  private MC_CLASSgA createMcgA(double doubleValue, double doubleValue2, double doubleValue3) {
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
          int intValue4 = MC_CLASSgB.MC_METHODMC(index2);
          int intValue5 = MC_CLASSgB.MC_METHODMC(index3);
          int intValue6 = MC_CLASSgB.MC_METHODMC(index4);
          double doubleValue5;
          if (this.mcAA.MC_FIELDjA.MC_METHOD4A(new MC_CLASSgA(intValue4, intValue5, intValue6))
                  != MC_CLASSFB.MC_FIELDUB.MC_METHODBD()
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

    return byteValue != 0 ? new MC_CLASSgA(intValue, intValue2, intValue3) : null;
  }

  private MC_CLASSgA getMcgA() {
    return this.createMcgA(
        this.mcAA.MC_FIELDAA.MC_FIELD2A,
        this.mcAA.MC_FIELDAA.MC_FIELD3A,
        this.mcAA.MC_FIELDAA.MC_FIELD4A);
  }

  public double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = this.mcAA.MC_FIELDAA.MC_FIELD2A - doubleValue;
    double difference2 = this.mcAA.MC_FIELDAA.MC_FIELD3A - doubleValue2;
    double difference3 = this.mcAA.MC_FIELDAA.MC_FIELD4A - doubleValue3;
    return MathHelper.getDouble7(
        difference * difference + difference2 * difference2 + difference3 * difference3);
  }

  public MC_CLASS4A getMc4A(MC_CLASSXB axisAlignedBB) {
    return new MC_CLASS4A(
        axisAlignedBB.MC_FIELDhB + (axisAlignedBB.MC_FIELDgB - axisAlignedBB.MC_FIELDhB) * 0.5,
        axisAlignedBB.MC_FIELDlB + (axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB) * 0.5,
        axisAlignedBB.MC_FIELDjB + (axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB) * 0.5);
  }

  public MC_CLASS4A createMc4A(
      MC_CLASS4A vec3d, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASS4A(
        vec3d.MC_FIELDDC + doubleValue,
        vec3d.MC_FIELDEC + doubleValue2,
        vec3d.MC_FIELDFC + doubleValue3);
  }

  public boolean matchesDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = doubleValue - this.mcAA.MC_FIELDAA.MC_FIELD2A;
    double difference2 = doubleValue2 - this.mcAA.MC_FIELDAA.MC_FIELD3A;
    double difference3 = doubleValue3 - this.mcAA.MC_FIELDAA.MC_FIELD4A;
    return (this.mcAA
            .MC_FIELDjA
            .MC_METHODDC(
                this.mcAA.MC_FIELDAA,
                this.mcAA
                    .MC_FIELDAA
                    .MC_METHOD$B()
                    .MC_METHODCC(difference, difference2 - 1.0E-4, difference3))
            .count()
        > 0L);
  }
}
