package com.doomsdayclient.module.player.scaffold;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import java.util.stream.Stream;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSpA;
import org.lwjgl.opengl.GL11;

public class ScaffoldSupportAdapter1_14 {
  public ScaffoldMode1_14 scaffoldMode1_14;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private MC_CLASSjA mcjA = null;
  public float x;
  public float y;
  public MC_CLASSaB mcaB;
  public MC_CLASSkA mckA;
  public boolean enabled;
  public boolean active;
  public int index;
  public boolean visible;
  public int count = -1;
  public long address;

  public ScaffoldSupportAdapter1_14(ScaffoldMode1_14 scaffoldMode1_142) {
    this.scaffoldMode1_14 = scaffoldMode1_142;
    this.enabled =
        MinecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_14,
            scaffoldMode1_142.moduleManager.doomsDay.clientState.minecraftVersion,
            MinecraftVersion.V1_14_4);
  }

  public void update() {
    this.index = 0;
  }

  public void refresh() {
    if (this.active && this.index == 0) {
      this.index = 1;
    }

    if (this.mcAA.MC_FIELDFA.MC_METHOD_A() && this.scaffoldMode1_14.noSprintJump.isActive()) {
      this.scaffoldMode1_14.writeBoolean(false);
    }
  }

  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDFA.MC_FIELDGA == object) {
      var movementInput = this.mcAA.MC_FIELDFA.MC_FIELDGA;
      this.visible = false;
      if (this.scaffoldMode1_14.sneakDown.isActive() && movementInput.MC_FIELDQA) {
        this.visible = true;
        movementInput.MC_FIELDQA = false;
        movementInput.MC_FIELDIA *= 3.3333333F;
        movementInput.MC_FIELDHA *= 3.3333333F;
      }

      if (movementInput.MC_FIELDOA
          && movementInput.MC_FIELDIA == 0.0F
          && movementInput.MC_FIELDHA == 0.0F
          && this.scaffoldMode1_14.jumpTower.isActive()) {
        this.active = true;
      } else {
        this.active = false;
      }

      if (this.index >= 4) {
        this.index = 0;
        if (this.active && this.matchesMcMA(this.mcAA.MC_FIELDFA.MC_METHODHC())) {
          this.mcAA.MC_FIELDFA.MC_METHODnC();
        }
      }
    }
  }

  public void setDouble(double doubleValue) {
    MC_CLASSMA motion = this.mcAA.MC_FIELDFA.MC_METHODeA();
    this.mcAA.MC_FIELDFA.MC_METHODUC(motion.MC_FIELDSA, doubleValue, motion.MC_FIELDUA);
  }

  public void clearState() {
    if (this.index > 0) {
      this.index++;
    }

    if (this.index == 2) {
      this.setDouble(0.33);
    }

    if (this.index == 3) {
      this.setDouble(0.25);
    }

    this.mckA = null;
    double x2 = this.mcAA.MC_FIELDFA.MC_METHODeA().MC_FIELDSA;
    double z = this.mcAA.MC_FIELDFA.MC_METHODeA().MC_FIELDUA;
    double doubleValue;
    if ((doubleValue = MathHelper.getDouble7(x2 * x2 + z * z))
            != this.scaffoldMode1_14.distance2.getX()
        && doubleValue != 0.0) {
      x2 *= this.scaffoldMode1_14.distance2.getX() / doubleValue;
      z *= this.scaffoldMode1_14.distance2.getX() / doubleValue;
    }

    double doubleValue2;
    MC_CLASSMA positionVec;
    if ((int) (positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC()).MC_FIELDTA
        == positionVec.MC_FIELDTA) {
      if (this.visible && this.scaffoldMode1_14.isActive7()) {
        doubleValue2 = 2.0;
      } else {
        doubleValue2 = 1.0;
      }
    } else if (this.scaffoldMode1_14.isActive7()) {
      if (this.visible) {
        doubleValue2 = 2.0;
      } else {
        doubleValue2 = positionVec.MC_FIELDTA - (int) positionVec.MC_FIELDTA;
      }
    } else {
      doubleValue2 = positionVec.MC_FIELDTA - (int) positionVec.MC_FIELDTA + 0.03125;
    }

    int intValue = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDSA);
    int intValue2 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDTA - doubleValue2);
    int intValue3 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDUA);
    int y2;
    int intValue4;
    int intValue5;
    if (this.scaffoldMode1_14.matchesInt(intValue, intValue2, intValue3)) {
      intValue4 = intValue;
      y2 = intValue2;
      intValue5 = intValue3;
    } else {
      intValue4 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDSA + x2);
      y2 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDTA - doubleValue2);
      intValue5 = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDUA + z);
    }

    MC_CLASSkA mckA2;
    if (this.scaffoldMode1_14.jumpHorizontal.isActive()
        && doubleValue > 0.05
        && (mckA2 =
                this.createMckA(
                    positionVec.MC_FIELDSA, positionVec.MC_FIELDTA + 1.0, positionVec.MC_FIELDUA))
            != null) {
      y2 = mckA2.MC_METHOD2A();
    }

    MC_CLASSpA itemStack;
    if ((itemStack =
                (MC_CLASSpA)
                    this.scaffoldMode1_14.moduleManager.minecraftBridge.minecraftGameBridge
                        .createObject())
            != null
        && itemStack.MC_METHODVB() != null
        && itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDeC) {
      y2 = (int) MathHelper.getLong(positionVec.MC_FIELDTA);
    }

    this.mcjA = null;
    this.mckA = null;
    this.mcaB = this.getMcaB();
    if (this.mcaB != null) {
      MC_CLASSMA mcMA = this.getMcMA(this.mcaB);
      if (this.visible && this.scaffoldMode1_14.isActive7()) {
        MC_CLASSMA mcMA2 = this.createMcMA(mcMA, 0.0, -1.0, 0.0);
        if (this.mcAA.MC_FIELDjA.MC_METHOD4A(new MC_CLASSkA(mcMA2))
            != MC_CLASS0A.MC_FIELDPB.MC_METHODJD()) {
          mcMA = mcMA2;
        }
      }

      double difference = intValue4 + 0.5 - mcMA.MC_FIELDSA;
      double difference2 = intValue5 + 0.5 - mcMA.MC_FIELDUA;
      double doubleValue3;
      if ((doubleValue3 =
              MathHelper.getDouble7(difference * difference + difference2 * difference2))
          != 0.0) {
        double quotient = difference / doubleValue3;
        double quotient2 = difference2 / doubleValue3;
        double total = mcMA.MC_FIELDSA;
        double total2 = mcMA.MC_FIELDUA;

        while (true) {
          total += quotient;
          total2 += quotient2;
          double difference3 = total - mcMA.MC_FIELDSA;
          double difference4 = total2 - mcMA.MC_FIELDUA;
          if (MathHelper.getDouble7(difference3 * difference3 + difference4 * difference4)
              > doubleValue3) {
            break;
          }

          int intValue6 = MC_CLASSkB.MC_METHODVC(total);
          int intValue7 = MC_CLASSkB.MC_METHODVC(total2);
          if (this.scaffoldMode1_14.matchesInt(intValue6, y2, intValue7)) {
            this.mcjA = this.createMcjA(intValue6, y2, intValue7, mcMA);
            if (this.mcjA != null) {
              MC_CLASSkA offset = this.mcjA.MC_METHODzA().MC_METHOD5B(this.mcjA.MC_METHODZB());
              if (this.scaffoldMode1_14.matchesInt(
                  offset.MC_METHOD1A(), offset.MC_METHOD2A(), offset.MC_METHOD3A())) {
                this.mckA = new MC_CLASSkA(intValue6, y2, intValue7);
                break;
              }
            }
          }
        }
      } else {
        this.mcjA = this.createMcjA(intValue4, y2, intValue5, mcMA);
        if (this.mcjA != null) {
          this.mckA = new MC_CLASSkA(intValue4, y2, intValue5);
        }
      }
    } else if (this.scaffoldMode1_14.matchesInt(intValue4, y2, intValue5)) {
      this.mcjA = this.createMcjA(intValue4, y2, intValue5, null);
      if (this.mcjA != null) {
        this.mckA = new MC_CLASSkA(intValue4, y2, intValue5);
      }
    }

    this.x = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    this.y = this.mcAA.MC_FIELDFA.MC_FIELDyA;
    if (this.mcjA != null) {
      MC_CLASSMA mcMA3 = this.getMcMA(this.mcjA);
      MC_CLASSMA vector3d =
          new MC_CLASSMA(
              positionVec.MC_FIELDSA,
              positionVec.MC_FIELDTA + this.mcAA.MC_FIELDFA.MC_METHOD_C(),
              positionVec.MC_FIELDUA);
      this.mcAA.MC_FIELDjA.MC_METHODKD(
          new MC_CLASS6B(
              vector3d, mcMA3, MC_CLASS7B.MC_FIELDfC, MC_CLASS8B.MC_FIELDgC, this.mcAA.MC_FIELDFA));
      float[] floatArray = this.getFloatArray(mcMA3);
      this.mcAA.MC_FIELDFA.MC_FIELDXA = floatArray[0];
      this.mcAA.MC_FIELDFA.MC_FIELDyA = floatArray[1];
    }
  }

  public Object createObject(Object value, Object motionVector2) {
    if (value != this.mcAA.MC_FIELDFA) {
      return motionVector2;
    } else if (!this.scaffoldMode1_14.safeWalk.isActive()) {
      return motionVector2;
    } else if (!this.scaffoldMode1_14.isActive7()) {
      return motionVector2;
    } else {
      MC_CLASSMA motionVector = (MC_CLASSMA) motionVector2;
      double total = motionVector.MC_FIELDSA;
      double y2 = motionVector.MC_FIELDTA;
      double total2 = motionVector.MC_FIELDUA;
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

      return byteValue == 0 && byteValue2 == 0 ? motionVector2 : new MC_CLASSMA(total, y2, total2);
    }
  }

  public static void render(MC_CLASSaB axisAlignedBB) {
    GL11.glBegin(1);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDgB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDeB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDbB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDdB);
    GL11.glVertex3d(axisAlignedBB.MC_FIELDcB, axisAlignedBB.MC_FIELDfB, axisAlignedBB.MC_FIELDeB);
    GL11.glEnd();
  }

  public MC_CLASSMA getMcMA() {
    return MC_CLASSQB.MC_FIELDrC.MC_FIELDsC.MC_METHODMD();
  }

  public MC_CLASSkA getMckA() {
    return MC_CLASSQB.MC_FIELDrC.MC_FIELDsC.MC_METHODZD();
  }

  public void render() {
    if (!this.enabled) {
      this.draw();
    }

    MC_CLASSMA mcMA;
    GL11.glTranslated(-(mcMA = this.getMcMA()).MC_FIELDSA, -mcMA.MC_FIELDTA, -mcMA.MC_FIELDUA);
  }

  public void draw() {
    MC_CLASS1B renderInfo = MC_CLASSQB.MC_FIELDrC.MC_FIELDsC;
    GL11.glRotated(
        MC_CLASSkB.MC_METHODbD(MC_CLASSQB.MC_FIELDrC.MC_FIELDsC.MC_METHODaD()), 1.0, 0.0, 0.0);
    GL11.glRotated(MC_CLASSkB.MC_METHODdD(renderInfo.MC_METHODcD() + 180.0), 0.0, 1.0, 0.0);
  }

  public void bind() {
    if (this.count == -1) {
      this.count = GL11.glGenLists(1);
      GL11.glNewList(this.count, 4864);
      render(new MC_CLASSaB(-0.5, 0.0, -0.5, 0.5, 1.0, 0.5));
      GL11.glEndList();
    }

    GL11.glEnable(3042);
    GL11.glBlendFunc(770, 771);
    GL11.glEnable(2848);
    GL11.glLineWidth(2.0F);
    GL11.glDisable(3553);
    GL11.glDisable(2929);
    GL11.glDisable(2896);
    GL11.glPushMatrix();
    this.render();
    this.getMckA();
    MC_CLASSkA pos = null;
    MC_CLASSkA offset = null;
    if (this.mcjA != null) {
      pos = this.mcjA.MC_METHODzA();
      offset = this.mcjA.MC_METHODzA().MC_METHOD5B(this.mcjA.MC_METHODZB());
    }

    boolean flag = this.mckA != null && this.mckA.MC_METHODLD(offset);
    if (this.mckA != null) {
      if (flag) {
        this.render(
            this.mckA.MC_METHOD1A(),
            this.mckA.MC_METHOD2A(),
            this.mckA.MC_METHOD3A(),
            1.0F,
            1.0F,
            0.0F,
            1.0F);
      } else {
        this.render(
            this.mckA.MC_METHOD1A(),
            this.mckA.MC_METHOD2A(),
            this.mckA.MC_METHOD3A(),
            0.0F,
            1.0F,
            0.0F,
            1.0F);
      }
    }

    if (this.mcjA != null) {
      this.render(pos.MC_METHOD1A(), pos.MC_METHOD2A(), pos.MC_METHOD3A(), 1.0F, 0.0F, 0.0F, 1.0F);
      if (!flag) {
        this.render(
            offset.MC_METHOD1A(),
            offset.MC_METHOD2A(),
            offset.MC_METHOD3A(),
            0.0F,
            0.0F,
            1.0F,
            1.0F);
      }
    }

    GL11.glPopMatrix();
    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glEnable(2929);
    GL11.glEnable(3553);
    GL11.glDisable(3042);
    GL11.glDisable(2848);
  }

  public void render(
      int intValue,
      int y2,
      int intValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    GL11.glPushMatrix();
    GL11.glTranslated(intValue + 0.5, y2, intValue2 + 0.5);
    GL11.glColor4f(floatValue, floatValue2, floatValue3, floatValue4);
    GL11.glCallList(this.count);
    GL11.glPopMatrix();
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

  public void reset2() {
    this.mcAA.MC_FIELDFA.MC_FIELDXA = this.x;
    this.mcAA.MC_FIELDFA.MC_FIELDyA = this.y;
    if (this.mcjA != null
        && (DoomsDay.getLong() - this.address > this.scaffoldMode1_14.delay.getIndex()
            || this.scaffoldMode1_14.delay.getIndex() <= 40)) {
      this.address = DoomsDay.getLong();
      this.scaffoldMode1_14.moduleManager.minecraftBridge.blockPlaceCheckAccess.matchesScaffold(
          this.scaffoldMode1_14, this.mcjA);
    }
  }

  private float[] getFloatArray(MC_CLASSMA vector3d) {
    double z = vector3d.MC_FIELDUA;
    double y2 = vector3d.MC_FIELDTA;
    double x2 = vector3d.MC_FIELDSA;
    return this.createFloatArray(x2, y2, z);
  }

  private float[] createFloatArray(double doubleValue, double doubleValue2, double doubleValue3) {
    MC_CLASSMA positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC();
    double difference = doubleValue - positionVec.MC_FIELDSA;
    double difference2 =
        doubleValue2 - (positionVec.MC_FIELDTA + this.mcAA.MC_FIELDFA.MC_METHOD_C());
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

  public MC_CLASSMA getMcMA(MC_CLASShA blockRayTraceResult) {
    MC_CLASSjA blockRayTraceResult2;
    MC_CLASSDB face = (blockRayTraceResult2 = (MC_CLASSjA) blockRayTraceResult).MC_METHODZB();
    int x2 = blockRayTraceResult2.MC_METHODzA().MC_METHOD1A();
    int y2 = blockRayTraceResult2.MC_METHODzA().MC_METHOD2A();
    int z = blockRayTraceResult2.MC_METHODzA().MC_METHOD3A();
    if (face == MC_CLASSDB.MC_FIELDhC) {
      return new MC_CLASSMA(x2 + 0.5, y2 + 0.99, z + 0.5);
    } else if (face == MC_CLASSDB.MC_FIELDiC) {
      return new MC_CLASSMA(x2 + 0.5, y2 + 0.99, (double) z);
    } else if (face == MC_CLASSDB.MC_FIELDjC) {
      return new MC_CLASSMA(x2 + 0.5, y2 + 0.99, (double) (z + 1));
    } else if (face == MC_CLASSDB.MC_FIELDkC) {
      return new MC_CLASSMA((double) x2, y2 + 0.99, z + 0.5);
    } else if (face == MC_CLASSDB.MC_FIELDlC) {
      return new MC_CLASSMA((double) (x2 + 1), y2 + 0.99, z + 0.5);
    } else {
      return face == MC_CLASSDB.MC_FIELDmC ? new MC_CLASSMA(x2 + 0.5, (double) y2, z + 0.5) : null;
    }
  }

  private MC_CLASSjA createMcjA(int intValue, int intValue2, int intValue3, MC_CLASSMA vector3d) {
    MC_CLASSMA vector3d2 = new MC_CLASSMA(intValue + 0.5, intValue2 + 0.75, intValue3 + 0.5);
    if (vector3d == null) {
      MC_CLASSkA mckA2;
      if ((mckA2 = this.readMckA()) == null) {
        return null;
      }

      MC_CLASSaB axisAlignedBB;
      if ((axisAlignedBB =
              (MC_CLASSaB)
                  this.scaffoldMode1_14.moduleManager.minecraftBridge.minecraftGameBridge
                      .getObject5(mckA2))
          != null) {
        double difference = axisAlignedBB.MC_FIELDbB - axisAlignedBB.MC_FIELDcB;
        double difference2 = axisAlignedBB.MC_FIELDfB - axisAlignedBB.MC_FIELDgB;
        double difference3 = axisAlignedBB.MC_FIELDdB - axisAlignedBB.MC_FIELDeB;
        double sum = mckA2.MC_METHOD1A() + difference / 2.0;
        double sum2 = mckA2.MC_METHOD2A() + difference2 / 2.0;
        double sum3 = mckA2.MC_METHOD3A() + difference3 / 2.0;
        MC_CLASSMA vector3d3 = new MC_CLASSMA(sum, sum2, sum3);
        return this.mcAA.MC_FIELDjA.MC_METHODKD(
            new MC_CLASS6B(
                vector3d2,
                vector3d3,
                MC_CLASS7B.MC_FIELDfC,
                MC_CLASS8B.MC_FIELDgC,
                this.mcAA.MC_FIELDFA));
      }
    }

    if (MC_CLASSkB.MC_METHODND(intValue2) == MC_CLASSkB.MC_METHODVC(vector3d.MC_FIELDTA)) {
      vector3d2 = new MC_CLASSMA(intValue + 0.5, vector3d.MC_FIELDTA + 0.03125, intValue3 + 0.5);
    }

    return vector3d2.MC_METHODOD(vector3d) < 0.25
        ? null
        : this.mcAA.MC_FIELDjA.MC_METHODKD(
            new MC_CLASS6B(
                vector3d2,
                vector3d,
                MC_CLASS7B.MC_FIELDfC,
                MC_CLASS8B.MC_FIELDgC,
                this.mcAA.MC_FIELDFA));
  }

  public MC_CLASSaB getMcaB() {
    Object[] arguments =
        this.createStream(
                this.mcAA.MC_FIELDFA,
                this.mcAA.MC_FIELDFA.MC_METHOD0B().MC_METHODBC(0.0, -0.999, 0.0))
            .toArray();
    ArrayList<MC_CLASSaB> items = new ArrayList();

    int count2 = arguments.length;

    MC_CLASSaB boundingBox;
    for (int argumentIndex = 0; argumentIndex < count2; argumentIndex++) {
      for (int index2 =
              (int)
                  (boundingBox = ((MC_CLASSYA) arguments[argumentIndex]).MC_METHODGC()).MC_FIELDcB;
          index2 <= boundingBox.MC_FIELDbB;
          index2++) {
        for (int index3 = (int) boundingBox.MC_FIELDeB;
            index3 <= boundingBox.MC_FIELDdB;
            index3++) {
          for (int index4 = (int) boundingBox.MC_FIELDgB;
              index4 <= boundingBox.MC_FIELDfB;
              index4++) {
            MC_CLASSkA blockPos = new MC_CLASSkA(index2, index4, index3);
            MC_CLASSYA collisionShape;
            if ((collisionShape =
                    this.mcAA
                        .MC_FIELDjA
                        .MC_METHOD4A(blockPos)
                        .MC_METHODPD(this.mcAA.MC_FIELDjA, blockPos))
                != MC_CLASSGB.MC_METHODQD()) {
              items.add(collisionShape.MC_METHODGC().MC_METHODRD(blockPos));
            }
          }
        }
      }
    }

    MC_CLASSaB mcaB2 = null;
    double doubleValue = 100.0;

    for (MC_CLASSaB axisAlignedBB : items) {
      A block;
      double doubleValue2;
      double doubleValue3;
      double doubleValue4;
      if ((block =
                  this.mcAA
                      .MC_FIELDjA
                      .MC_METHOD4A(
                          new MC_CLASSkA(
                              axisAlignedBB.MC_FIELDcB,
                              axisAlignedBB.MC_FIELDgB,
                              axisAlignedBB.MC_FIELDeB))
                      .MC_METHODuB())
              == null
          || !(block instanceof MC_CLASS9B) && !(block instanceof MC_CLASS0B)) {
        double difference = axisAlignedBB.MC_FIELDbB - axisAlignedBB.MC_FIELDcB;
        double difference2 = axisAlignedBB.MC_FIELDfB - axisAlignedBB.MC_FIELDgB;
        double difference3 = axisAlignedBB.MC_FIELDdB - axisAlignedBB.MC_FIELDeB;
        doubleValue2 = axisAlignedBB.MC_FIELDcB + difference / 2.0;
        doubleValue3 = axisAlignedBB.MC_FIELDgB + difference2 / 2.0;
        doubleValue4 = axisAlignedBB.MC_FIELDeB + difference3 / 2.0;
      } else {
        doubleValue2 = MC_CLASSkB.MC_METHODVC(axisAlignedBB.MC_FIELDcB) + 0.5;
        doubleValue3 = MC_CLASSkB.MC_METHODVC(axisAlignedBB.MC_FIELDgB) + 0.5;
        doubleValue4 = MC_CLASSkB.MC_METHODVC(axisAlignedBB.MC_FIELDeB) + 0.5;
      }

      double doubleValue5;
      if ((doubleValue5 =
              MathHelper.getDouble7(
                  this.mcAA.MC_FIELDFA.MC_METHODSD(doubleValue2, doubleValue3, doubleValue4)))
          < doubleValue) {
        doubleValue = doubleValue5;
        if (!(block instanceof MC_CLASS9B) && !(block instanceof MC_CLASS0B)) {
          mcaB2 = axisAlignedBB;
        } else {
          mcaB2 =
              new MC_CLASSaB(
                  axisAlignedBB.MC_FIELDcB,
                  axisAlignedBB.MC_FIELDgB,
                  axisAlignedBB.MC_FIELDeB,
                  axisAlignedBB.MC_FIELDcB + 1.0,
                  axisAlignedBB.MC_FIELDgB + 1.0,
                  axisAlignedBB.MC_FIELDeB + 1.0);
        }
      }
    }

    return mcaB2;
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

  private MC_CLASSkA readMckA() {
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

  public MC_CLASSMA getMcMA(MC_CLASSaB axisAlignedBB) {
    return new MC_CLASSMA(
        axisAlignedBB.MC_FIELDcB + (axisAlignedBB.MC_FIELDbB - axisAlignedBB.MC_FIELDcB) * 0.5,
        axisAlignedBB.MC_FIELDgB + (axisAlignedBB.MC_FIELDfB - axisAlignedBB.MC_FIELDgB) * 0.5,
        axisAlignedBB.MC_FIELDeB + (axisAlignedBB.MC_FIELDdB - axisAlignedBB.MC_FIELDeB) * 0.5);
  }

  public MC_CLASSMA createMcMA(
      MC_CLASSMA vector3d, double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSMA(
        vector3d.MC_FIELDSA + doubleValue,
        vector3d.MC_FIELDTA + doubleValue2,
        vector3d.MC_FIELDUA + doubleValue3);
  }

  public boolean matchesMcMA(MC_CLASSMA vector3d) {
    return this.matchesDouble(vector3d.MC_FIELDSA, vector3d.MC_FIELDTA, vector3d.MC_FIELDUA);
  }

  public boolean matchesDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    MC_CLASSMA positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC();
    double difference = doubleValue - positionVec.MC_FIELDSA;
    double difference2 = doubleValue2 - positionVec.MC_FIELDTA;
    double difference3 = doubleValue3 - positionVec.MC_FIELDUA;
    return (this.createStream(
                this.mcAA.MC_FIELDFA,
                this.mcAA
                    .MC_FIELDFA
                    .MC_METHOD0B()
                    .MC_METHODBC(difference, difference2 - 1.0E-4, difference3))
            .count()
        > 0L);
  }

  public Stream createStream(MC_CLASSPA entity, MC_CLASSaB axisAlignedBB) {
    return (Stream)
        this.scaffoldMode1_14.moduleManager.minecraftBridge.attackInteractionHandler.createObject(
            entity, axisAlignedBB);
  }
}
