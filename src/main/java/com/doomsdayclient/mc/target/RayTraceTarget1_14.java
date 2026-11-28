package com.doomsdayclient.mc.target;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.blockesp.BlockESP1_14;
import com.doomsdayclient.module.render.blockesp.BlockESPAdapter1_21;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASS_E;
import net.minecraft.obf.MC_CLASSaE;
import net.minecraft.obf.MC_CLASSfF;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASShF;
import net.minecraft.obf.MC_CLASSiF;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSkF;
import net.minecraft.obf.MC_CLASSlF;
import net.minecraft.obf.MC_CLASSmA;

public class RayTraceTarget1_14 {
  private static final MC_CLASShB MCH_B = new MC_CLASShB();
  public final Vec3d vec3d = new Vec3d();
  public final Vec3d vec3d2 = new Vec3d();
  public final Vec3d vec3d3 = new Vec3d();
  public double x;
  public double y;
  private MC_CLASSlF mclF;
  private double z;
  private double minX;
  private double minY;
  private double minZ;
  private double maxX;
  private double maxY;
  public boolean enabled;
  private boolean active;
  private int index;
  private MC_CLASSmA mcmA;
  private double maxZ;
  private final Vec3d vec3d4 = new Vec3d();
  private final Vec3d vec3d5 = new Vec3d();
  private final BlockESPAdapter1_21 blockESPAdapter1_21 = new BlockESPAdapter1_21();
  private final BlockESPAdapter1_21 blockESPAdapter1_212 = new BlockESPAdapter1_21();
  private final BlockESPAdapter1_21 blockESPAdapter1_213 = new BlockESPAdapter1_21();
  private final BlockESPAdapter1_21 blockESPAdapter1_214 = new BlockESPAdapter1_21();
  private final BlockESPAdapter1_21 blockESPAdapter1_215 = new BlockESPAdapter1_21();
  public final BlockESPAdapter1_21 blockESPAdapter1_216 = new BlockESPAdapter1_21();
  public final BlockESPAdapter1_21 blockESPAdapter1_217 = new BlockESPAdapter1_21();
  public final BlockESPAdapter1_21[] blockESPAdapter1_21s =
      new BlockESPAdapter1_21[] {new BlockESPAdapter1_21()};
  public final BlockESPAdapter1_21[] blockESPAdapter1_21s2 =
      new BlockESPAdapter1_21[] {new BlockESPAdapter1_21(), new BlockESPAdapter1_21()};
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public BlockESP1_14 blockESP1_14 = new BlockESP1_14();

  public int createInt(
      double doubleValue,
      double doubleValue2,
      BlockESPAdapter1_21[] blockESPAdapter1_21s3,
      MC_CLASSmA mcmA2) {
    this.mcmA = mcmA2;
    BlockESPAdapter1_21[] blockESPAdapter1_2Array;
    if ((blockESPAdapter1_2Array = this.createBlockESPAdapter1_2Array(doubleValue, doubleValue2))
            .length
        == 0) {
      return 0;
    } else {
      blockESPAdapter1_21s3[0].applyBlockESPAdapter1_2(blockESPAdapter1_2Array[0]);
      if (blockESPAdapter1_2Array.length == 1) {
        return 1;
      } else {
        blockESPAdapter1_21s3[1].applyBlockESPAdapter1_2(blockESPAdapter1_2Array[1]);
        return 2;
      }
    }
  }

  public BlockESPAdapter1_21[] createBlockESPAdapter1_2Array(
      double doubleValue, double doubleValue2) {
    DoomsDay.buildLong();
    this.vec3d4.append(0.0, doubleValue, doubleValue2);
    double doubleValue3 = 0.0;
    double doubleValue4 = 0.0;
    double doubleValue5 = 0.0;
    double doubleValue6 = 0.0;
    float floatValue =
        ModuleFactory.createFloat(
            doubleValue6, doubleValue5, doubleValue4, doubleValue3, doubleValue, doubleValue2);
    if (this.x > 0.2) {
      floatValue = 90.0F;
    }

    float floatValue2 = -90.0F;
    BlockESPAdapter1_21[] blockESPAdapter1_2Array =
        this.createBlockESPAdapter1_2Array(floatValue2, floatValue);
    DoomsDay.buildLong();
    return blockESPAdapter1_2Array;
  }

  private BlockESPAdapter1_21[] createBlockESPAdapter1_2Array(float floatValue, float floatValue2) {
    this.blockESP1_14.update();
    return this.createBlockESPAdapter1_2Array(floatValue, floatValue2, 8, false);
  }

  private BlockESPAdapter1_21[] createBlockESPAdapter1_2Array(
      float floatValue, float floatValue2, int index2, boolean flag) {
    while (true) {
      float quotient = (floatValue2 - floatValue) / index2;
      int quotient2 = this.blockESP1_14.blockESPAdapter1_21s.length / index2;
      float y2 = floatValue2;
      int count = 0;
      byte byteValue = 0;
      this.blockESPAdapter1_21.update();
      this.blockESPAdapter1_212.update();
      this.blockESPAdapter1_214.update();
      this.blockESPAdapter1_215.update();
      float y3 = floatValue2 + quotient;
      this.blockESPAdapter1_213.update();
      this.setFloat(y3);
      this.blockESPAdapter1_213.x = this.maxZ;
      this.blockESPAdapter1_213.index = this.index;
      this.blockESPAdapter1_213.y = y3;
      double x2 = this.maxZ;
      int count2 = 0;

      for (int blockESPAdapter1_21s2Index = 0;
          count2 <= index2;
          blockESPAdapter1_21s2Index += quotient2) {
        double x3;
        int index3;
        if (this.blockESP1_14.blockESPAdapter1_21s2[blockESPAdapter1_21s2Index] != null) {
          x3 = this.blockESP1_14.blockESPAdapter1_21s2[blockESPAdapter1_21s2Index].x;
          index3 = this.blockESP1_14.blockESPAdapter1_21s2[blockESPAdapter1_21s2Index].index;
        } else {
          this.setFloat(y2);
          x3 = this.maxZ;
          index3 = this.index;
          BlockESPAdapter1_21 blockESPAdapter1_218;
          (blockESPAdapter1_218 =
                      this.blockESP1_14.blockESPAdapter1_21s[blockESPAdapter1_21s2Index])
                  .x =
              x3;
          blockESPAdapter1_218.y = y2;
          blockESPAdapter1_218.index = index3;
          this.blockESP1_14.blockESPAdapter1_21s2[blockESPAdapter1_21s2Index] =
              blockESPAdapter1_218;
          if (x3 < this.blockESP1_14.x) {
            this.blockESP1_14.x = x3;
            this.blockESP1_14.y = y2;
          }
        }

        if (count2 == 0) {
          this.blockESPAdapter1_214.x = x3;
          this.blockESPAdapter1_214.y = y2;
          this.blockESPAdapter1_214.index = index3;
        }

        this.blockESPAdapter1_215.x = x3;
        this.blockESPAdapter1_215.y = y2;
        this.blockESPAdapter1_215.index = index3;
        if (x3 < x2) {
          byteValue = 1;
        }

        if (x3 > x2 && byteValue != 0) {
          if (x2 < this.blockESPAdapter1_212.x) {
            this.blockESPAdapter1_212.x = x2;
            this.blockESPAdapter1_212.y = y2 + quotient;
            this.blockESPAdapter1_212.index = index3;
          }

          if (this.blockESPAdapter1_212.x < this.blockESPAdapter1_21.x) {
            this.blockESPAdapter1_212.setBlockESPAdapter1_2(this.blockESPAdapter1_21);
          }

          count++;
          byteValue = 0;
        }

        x2 = x3;
        if ((y2 -= quotient) < floatValue) {
          y2 = floatValue;
        }

        count2++;
      }

      y3 = floatValue - quotient;
      this.blockESPAdapter1_213.update();
      this.setFloat(y3);
      this.blockESPAdapter1_213.x = this.maxZ;
      this.blockESPAdapter1_213.index = this.index;
      this.blockESPAdapter1_213.y = y3;
      if (this.maxZ > x2 && byteValue != 0) {
        if (x2 < this.blockESPAdapter1_212.x) {
          this.blockESPAdapter1_212.x = x2;
          this.blockESPAdapter1_212.y = y2 + quotient;
          this.blockESPAdapter1_212.index = this.index;
        }

        if (this.blockESPAdapter1_212.x < this.blockESPAdapter1_21.x) {
          this.blockESPAdapter1_212.setBlockESPAdapter1_2(this.blockESPAdapter1_21);
        }

        count++;
      }

      if (count == 0) {
        this.blockESPAdapter1_21.applyBlockESPAdapter1_2(this.blockESPAdapter1_214);
        this.blockESPAdapter1_212.applyBlockESPAdapter1_2(this.blockESPAdapter1_215);
        count = 2;
      }

      if (!flag) {
        if (count != 2 && index2 < this.blockESP1_14.blockESPAdapter1_21s.length - 1) {
          index2 <<= 1;
          continue;
        }

        if (count == 1
            && index2 == this.blockESP1_14.blockESPAdapter1_21s.length - 1
            && this.blockESP1_14.x < 1.0) {
          y3 = this.blockESP1_14.y - quotient * 3.0F;
          float sum = this.blockESP1_14.y + quotient * 3.0F;
          this.blockESP1_14.update();
          flag = true;
          index2 = 16;
          floatValue2 = sum;
          floatValue = y3;
          continue;
        }
      }

      if (count == 1) {
        y3 = MathHelper.computeFloat(this.blockESPAdapter1_21.y - quotient * 0.51F, floatValue);
        float floatValue3 =
            MathHelper.createFloat(this.blockESPAdapter1_21.y + quotient * 0.51F, floatValue2);
        BlockESPAdapter1_21 blockESPAdapter1_219 = this.blockESPAdapter1_21;
        int index4 = this.blockESPAdapter1_21.index;
        double x4 = this.blockESPAdapter1_21.x;
        float y4 = this.blockESPAdapter1_21.y;
        this.matchesFloat(y3, floatValue3, y4, x4, index4, blockESPAdapter1_219);
        this.blockESPAdapter1_21s[0].x = this.blockESPAdapter1_21.x;
        this.blockESPAdapter1_21s[0].y = this.blockESPAdapter1_21.y;
        this.blockESPAdapter1_21s[0].index = this.blockESPAdapter1_21.index;
        return this.blockESPAdapter1_21s;
      }

      int secondTargetIndex;
      float y5;
      double x5;
      double x6;
      if (this.blockESPAdapter1_21.y < this.blockESPAdapter1_212.y) {
        y3 = this.blockESPAdapter1_212.y;
        x5 = this.blockESPAdapter1_212.x;
        index2 = this.blockESPAdapter1_212.index;
        y5 = this.blockESPAdapter1_21.y;
        x6 = this.blockESPAdapter1_21.x;
        secondTargetIndex = this.blockESPAdapter1_21.index;
      } else {
        y3 = this.blockESPAdapter1_21.y;
        x5 = this.blockESPAdapter1_21.x;
        index2 = this.blockESPAdapter1_21.index;
        y5 = this.blockESPAdapter1_212.y;
        x6 = this.blockESPAdapter1_212.x;
        secondTargetIndex = this.blockESPAdapter1_212.index;
      }

      float floatValue4 = MathHelper.computeFloat(y3 - quotient * 0.77F, floatValue);
      y2 = y3 + quotient * 0.77F;
      BlockESPAdapter1_21 blockESPAdapter1_2110 = this.blockESPAdapter1_21;
      boolean flag2 = this.matchesFloat(floatValue4, y2, y3, x5, index2, blockESPAdapter1_2110);
      float difference = y5 - quotient * 0.77F;
      y2 = MathHelper.createFloat(y5 + quotient * 0.77F, floatValue2);
      BlockESPAdapter1_21 blockESPAdapter1_2122 = this.blockESPAdapter1_212;
      boolean flag3 =
          this.matchesFloat(difference, y2, y5, x6, secondTargetIndex, blockESPAdapter1_2122);
      if ((!flag2 || !flag3)
          && (!(this.blockESPAdapter1_21.x < 0.5) || !(this.blockESPAdapter1_212.x < 0.5))) {
        if (this.blockESPAdapter1_21.x < this.blockESPAdapter1_212.x) {
          this.blockESPAdapter1_21s[0].x = this.blockESPAdapter1_21.x;
          this.blockESPAdapter1_21s[0].y = this.blockESPAdapter1_21.y;
          this.blockESPAdapter1_21s[0].index = this.blockESPAdapter1_21.index;
        } else {
          this.blockESPAdapter1_21s[0].x = this.blockESPAdapter1_212.x;
          this.blockESPAdapter1_21s[0].y = this.blockESPAdapter1_212.y;
          this.blockESPAdapter1_21s[0].index = this.blockESPAdapter1_212.index;
        }

        return this.blockESPAdapter1_21s;
      }

      this.blockESPAdapter1_21s2[0].x = this.blockESPAdapter1_21.x;
      this.blockESPAdapter1_21s2[0].y = this.blockESPAdapter1_21.y;
      this.blockESPAdapter1_21s2[0].index = this.blockESPAdapter1_21.index;
      this.blockESPAdapter1_21s2[1].x = this.blockESPAdapter1_212.x;
      this.blockESPAdapter1_21s2[1].y = this.blockESPAdapter1_212.y;
      this.blockESPAdapter1_21s2[1].index = this.blockESPAdapter1_212.index;
      return this.blockESPAdapter1_21s2;
    }
  }

  private boolean matchesFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      double doubleValue,
      int intValue,
      BlockESPAdapter1_21 blockESPAdapter1_218) {
    return this.matchesFloat(
        floatValue, floatValue2, floatValue3, doubleValue, intValue, 0, blockESPAdapter1_218);
  }

  private boolean matchesFloat(
      float nextLowerBound2,
      float y2,
      float y3,
      double x2,
      int index2,
      int count,
      BlockESPAdapter1_21 blockESPAdapter1_218) {
    while (!(x2 < 0.05F)) {
      nextLowerBound2 = (y2 - nextLowerBound2) / 3.0F;

      for (int index3 = 0; index3 < 4; index3++) {
        this.setFloat(y2);
        double x3 = this.maxZ;
        int index4 = this.index;
        if (x3 < 0.05F) {
          blockESPAdapter1_218.y = y2;
          blockESPAdapter1_218.x = x3;
          blockESPAdapter1_218.index = index4;
          return true;
        }

        if (x3 < x2) {
          x2 = x3;
          y3 = y2;
          index2 = index4;
        }

        y2 -= nextLowerBound2;
      }

      byte byteValue = 4;
      if (x2 < 3.0) {
        byteValue = 7;
      }

      if (count >= byteValue) {
        blockESPAdapter1_218.y = y3;
        blockESPAdapter1_218.x = x2;
        blockESPAdapter1_218.index = index2;
        if (x2 < 0.05F) {
          return true;
        }

        return false;
      }

      float nextLowerBound = y3 - nextLowerBound2 * 0.51F;
      float nextUpperBound = y3 + nextLowerBound2 * 0.51F;
      count++;
      y2 = nextUpperBound;
      nextLowerBound2 = nextLowerBound;
    }

    blockESPAdapter1_218.y = y3;
    blockESPAdapter1_218.x = x2;
    blockESPAdapter1_218.index = index2;
    return true;
  }

  private void execute() {
    this.vec3d.append(0.0, 0.0, 0.0);
    this.vec3d5.append(0.0, 0.0, 0.0);
    this.vec3d2.append();
  }

  public float createFloat(float floatValue, int count, double doubleValue, MC_CLASSmA itemStack) {
    this.execute();
    this.matchesFloat(floatValue, itemStack);
    this.vec3d3.x += doubleValue;

    for (int index2 = 0; index2 < count; index2++) {
      this.getRayTraceTargetMode();
    }

    float floatValue2 = 0.0F;
    double z2 = this.vec3d.z;
    double y2 = this.vec3d.y;
    double x2 = this.vec3d.x;
    double doubleValue2 = 0.0;
    double doubleValue3 = 0.0;
    double doubleValue4 = 0.0;
    return ModuleFactory.createFloat(
        doubleValue4, doubleValue3, doubleValue2, x2, y2, z2, floatValue2);
  }

  private void setFloat(float floatValue) {
    this.execute();
    this.maxX = this.vec3d5.findDouble(this.vec3d4);
    this.maxY = this.vec3d5.getDouble(this.vec3d4);
    this.matchesFloat(floatValue, this.mcmA);
    if (this.maxY < this.vec3d3.readDouble()) {
      this.maxZ = 0.0;
    } else {
      this.maxZ = Double.POSITIVE_INFINITY;
      this.minZ = Double.POSITIVE_INFINITY;

      for (int index2 = 0; index2 < 175; index2++) {
        this.index = index2;
        if (this.getRayTraceTargetMode() != RayTraceTargetMode1_14.PASS) {
          return;
        }
      }
    }
  }

  private boolean matchesFloat(float floatValue, MC_CLASSmA itemStack) {
    MC_CLASS0A item;
    if ((item = itemStack.MC_METHODXB()) instanceof MC_CLASSfF) {
      MC_CLASSlF arrow = MC_CLASSlF.MC_FIELDxJ;
      double doubleValue = 0.6;
      double doubleValue2 = 0.05;
      double doubleValue3 = 3.0;
      double doubleValue4 = 0.0;
      this.applyFloat(floatValue, doubleValue4, doubleValue3, doubleValue2, doubleValue, arrow);
    } else if (item instanceof MC_CLASS_E) {
      MC_CLASSlF trident = MC_CLASSlF.MC_FIELDyJ;
      double doubleValue5 = 0.99;
      double doubleValue6 = 0.05;
      double doubleValue7 = 2.5;
      double doubleValue8 = 0.0;
      this.applyFloat(floatValue, doubleValue8, doubleValue7, doubleValue6, doubleValue5, trident);
    } else if (item instanceof MC_CLASSgF) {
      MC_CLASSlF snowball = MC_CLASSlF.MC_FIELDzJ;
      double doubleValue9 = 0.8;
      double doubleValue10 = 0.03;
      double doubleValue11 = 1.5;
      double doubleValue12 = 0.0;
      this.applyFloat(
          floatValue, doubleValue12, doubleValue11, doubleValue10, doubleValue9, snowball);
    } else if (item instanceof MC_CLASShF) {
      MC_CLASSlF egg = MC_CLASSlF.MC_FIELD1J;
      double doubleValue13 = 0.8;
      double doubleValue14 = 0.03;
      double doubleValue15 = 1.5;
      double doubleValue16 = 0.0;
      this.applyFloat(floatValue, doubleValue16, doubleValue15, doubleValue14, doubleValue13, egg);
    } else if (item instanceof MC_CLASSaE) {
      MC_CLASSlF enderPearl = MC_CLASSlF.MC_FIELD2J;
      double doubleValue17 = 0.8;
      double doubleValue18 = 0.03;
      double doubleValue19 = 1.5;
      double doubleValue20 = 0.0;
      this.applyFloat(
          floatValue, doubleValue20, doubleValue19, doubleValue18, doubleValue17, enderPearl);
    } else if (item instanceof MC_CLASSiF) {
      MC_CLASSlF experienceBottle = MC_CLASSlF.MC_FIELD3J;
      double doubleValue21 = 0.8;
      double doubleValue22 = 0.07;
      double doubleValue23 = 0.7;
      double doubleValue24 = -20.0;
      this.applyFloat(
          floatValue, doubleValue24, doubleValue23, doubleValue22, doubleValue21, experienceBottle);
    } else {
      if (!(item instanceof MC_CLASSjF) && !(item instanceof MC_CLASSkF)) {
        return false;
      }

      MC_CLASSlF potion = MC_CLASSlF.MC_FIELD4J;
      double doubleValue25 = 0.8;
      double doubleValue26 = 0.05;
      double doubleValue27 = 0.5;
      double doubleValue28 = -20.0;
      this.applyFloat(
          floatValue, doubleValue28, doubleValue27, doubleValue26, doubleValue25, potion);
    }

    return true;
  }

  private void applyFloat(
      float floatValue,
      double doubleValue,
      double doubleValue2,
      double z2,
      double minY2,
      MC_CLASSlF mclF2) {
    double product =
        -MathHelper.getDouble13(0.0) * MathHelper.getDouble14(floatValue * 0.017453292);
    double doubleValue3 = -MathHelper.getDouble13((floatValue + doubleValue) * 0.017453292);
    double product2 =
        MathHelper.getDouble14(0.0) * MathHelper.getDouble14(floatValue * 0.017453292);
    this.vec3d3.append(product, doubleValue3, product2).configure().appendDouble(doubleValue2);
    this.vec3d3.y = this.vec3d3.y + this.x;
    this.vec3d3.z = this.vec3d3.z + this.y;
    this.z = z2;
    this.minX = 0.99;
    this.minY = minY2;
    this.mclF = mclF2;
    this.active =
        (!(!this.enabled
            || this.mclF != MC_CLASSlF.MC_FIELDzJ
                && this.mclF != MC_CLASSlF.MC_FIELD1J
                && this.mclF != MC_CLASSlF.MC_FIELD2J
                && this.mclF != MC_CLASSlF.MC_FIELD3J
                && this.mclF != MC_CLASSlF.MC_FIELD4J));
  }

  private RayTraceTargetMode1_14 getRayTraceTargetMode() {
    if (this.active) {
      this.vec3d3.build(0.0, this.z, 0.0);
      this.vec3d3.appendDouble(this.minX);
      this.vec3d.configure(this.vec3d3.x, this.vec3d3.y, this.vec3d3.z);
    } else {
      this.vec3d.configure(this.vec3d3.x, this.vec3d3.y, this.vec3d3.z);
      this.vec3d3.appendDouble(this.minX);
      this.vec3d3.build(0.0, this.z, 0.0);
    }

    if (this.vec3d.equals(this.vec3d2)) {
      return RayTraceTargetMode1_14.EQUALS;
    } else {
      if (!Double.isNaN(this.vec3d2.x)) {
        double maxZ2;
        if ((maxZ2 = this.vec3d4.createDouble(this.vec3d2, this.vec3d)) < this.maxZ) {
          this.maxZ = maxZ2;
        }

        if (this.vec3d.y - this.vec3d2.y < 0.0 && this.vec3d.y < this.vec3d4.y) {
          return RayTraceTargetMode1_14.Y;
        }

        this.minZ = maxZ2;
      }

      this.vec3d2.append(this.vec3d.x, this.vec3d.y, this.vec3d.z);
      return RayTraceTargetMode1_14.PASS;
    }
  }
}
