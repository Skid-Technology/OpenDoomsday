package com.doomsdayclient.mc.target;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.blockesp.BlockESPAdapter1_21;
import com.doomsdayclient.module.render.blockesp.BlockESPHandler1_21;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCG;
import net.minecraft.obf.MC_CLASSDG;
import net.minecraft.obf.MC_CLASSEE;
import net.minecraft.obf.MC_CLASSGF;
import net.minecraft.obf.MC_CLASSHF;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSUG;
import net.minecraft.obf.MC_CLASSVG;
import net.minecraft.obf.MC_CLASSXG;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSiD;
import net.minecraft.obf.MC_CLASSjD;

public class RayTraceTarget1_21 {
  private static final MC_CLASSYD MC_YD = new MC_CLASSYD();
  public final Vec3d vec3d = new Vec3d();
  public final Vec3d vec3d2 = new Vec3d();
  public final Vec3d vec3d3 = new Vec3d();
  public double x;
  public double y;
  private MC_CLASSCG mcCG;
  private double z;
  private double minX;
  private double minY;
  private double minZ;
  private double maxX;
  private double maxY;
  public boolean enabled;
  private boolean active;
  private int index;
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
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public float width = -1.0F;
  public BlockESPHandler1_21 blockESPHandler1_21 = new BlockESPHandler1_21();
  public MC_CLASS_A mc_A;

  public int createInt(
      double doubleValue,
      double doubleValue2,
      BlockESPAdapter1_21[] blockESPAdapter1_21s3,
      MC_CLASS_A mc_A2) {
    this.mc_A = mc_A2;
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
    this.blockESPHandler1_21.update();
    return this.createBlockESPAdapter1_2Array(floatValue, floatValue2, 8, false);
  }

  private BlockESPAdapter1_21[] createBlockESPAdapter1_2Array(
      float floatValue, float floatValue2, int index2, boolean flag) {
    while (true) {
      float quotient = (floatValue2 - floatValue) / index2;
      int quotient2 = this.blockESPHandler1_21.blockESPAdapter1_21s.length / index2;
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
        if (this.blockESPHandler1_21.blockESPAdapter1_21s2[blockESPAdapter1_21s2Index] != null) {
          x3 = this.blockESPHandler1_21.blockESPAdapter1_21s2[blockESPAdapter1_21s2Index].x;
          index3 = this.blockESPHandler1_21.blockESPAdapter1_21s2[blockESPAdapter1_21s2Index].index;
        } else {
          this.setFloat(y2);
          x3 = this.maxZ;
          index3 = this.index;
          BlockESPAdapter1_21 blockESPAdapter1_218;
          (blockESPAdapter1_218 =
                      this.blockESPHandler1_21.blockESPAdapter1_21s[blockESPAdapter1_21s2Index])
                  .x =
              x3;
          blockESPAdapter1_218.y = y2;
          blockESPAdapter1_218.index = index3;
          this.blockESPHandler1_21.blockESPAdapter1_21s2[blockESPAdapter1_21s2Index] =
              blockESPAdapter1_218;
          if (x3 < this.blockESPHandler1_21.x) {
            this.blockESPHandler1_21.x = x3;
            this.blockESPHandler1_21.y = y2;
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
        if (count != 2 && index2 < this.blockESPHandler1_21.blockESPAdapter1_21s.length - 1) {
          index2 <<= 1;
          continue;
        }

        if (count == 1
            && index2 == this.blockESPHandler1_21.blockESPAdapter1_21s.length - 1
            && this.blockESPHandler1_21.x < 1.0) {
          y3 = this.blockESPHandler1_21.y - quotient * 3.0F;
          float sum = this.blockESPHandler1_21.y + quotient * 3.0F;
          this.blockESPHandler1_21.update();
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

  public float createFloat(float floatValue, int count, double doubleValue, MC_CLASS_A itemStack) {
    this.execute();
    this.matchesFloat(floatValue, itemStack);
    if (itemStack.MC_METHODlB() != MC_CLASSRD.MC_FIELDKF) {
      this.vec3d3.x += doubleValue;
    }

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
    this.matchesFloat(floatValue, this.mc_A);
    if (this.maxY < this.vec3d3.readDouble()) {
      this.maxZ = 0.0;
    } else {
      this.maxZ = Double.POSITIVE_INFINITY;
      this.minZ = Double.POSITIVE_INFINITY;

      for (int index2 = 0; index2 < 175; index2++) {
        this.index = index2;
        if (this.getRayTraceTargetMode() != RayTraceTargetMode1_21.PASS) {
          return;
        }
      }
    }
  }

  private boolean matchesFloat(float floatValue, MC_CLASS_A itemStack) {
    MC_CLASS6C item;
    if ((item = itemStack.MC_METHODlB()) instanceof MC_CLASSiD) {
      double width2 = 1.0;
      if (this.width >= 0.0F) {
        width2 = this.width;
      }

      double product = width2 * 3.0;
      MC_CLASSCG arrow = MC_CLASSDG.MC_FIELDzE;
      double doubleValue = 0.6;
      double doubleValue2 = 0.05;

      double doubleValue3 = 0.0;
      this.applyFloat(floatValue, doubleValue3, product, doubleValue2, doubleValue, arrow);
    } else if (item instanceof MC_CLASSjD) {
      this.x = 0.0;
      this.y = 0.0;
      if (MinecraftGameBridge.matchesObject31(itemStack)) {
        MC_CLASSCG fireworkRocket = MC_CLASSDG.MC_FIELDDF;
        double doubleValue4 = 0.6;
        double doubleValue5 = 0.0;
        double doubleValue6 = 1.6F;
        double doubleValue7 = 0.0;
        this.applyFloat(
            floatValue, doubleValue7, doubleValue6, doubleValue5, doubleValue4, fireworkRocket);
      } else {
        MC_CLASSCG arrow2 = MC_CLASSDG.MC_FIELDzE;
        double doubleValue8 = 0.6;
        double doubleValue9 = 0.05;
        double doubleValue10 = 3.15F;
        double doubleValue11 = 0.0;
        this.applyFloat(
            floatValue, doubleValue11, doubleValue10, doubleValue9, doubleValue8, arrow2);
      }
    } else if (item instanceof MC_CLASS7C) {
      MC_CLASSCG trident = MC_CLASSDG.MC_FIELD2E;
      double doubleValue12 = 0.99;
      double doubleValue13 = 0.05;
      double doubleValue14 = 2.5;
      double doubleValue15 = 0.0;
      this.applyFloat(
          floatValue, doubleValue15, doubleValue14, doubleValue13, doubleValue12, trident);
    } else if (item instanceof MC_CLASSGF) {
      MC_CLASSCG snowball = MC_CLASSDG.MC_FIELD3E;
      double doubleValue16 = 0.8;
      double doubleValue17 = 0.03;
      double doubleValue18 = 1.5;
      double doubleValue19 = 0.0;
      this.applyFloat(
          floatValue, doubleValue19, doubleValue18, doubleValue17, doubleValue16, snowball);
    } else if (item instanceof MC_CLASSHF) {
      MC_CLASSCG egg = MC_CLASSDG.MC_FIELD4E;
      double doubleValue20 = 0.8;
      double doubleValue21 = 0.03;
      double doubleValue22 = 1.5;
      double doubleValue23 = 0.0;
      this.applyFloat(floatValue, doubleValue23, doubleValue22, doubleValue21, doubleValue20, egg);
    } else if (item instanceof MC_CLASSEE) {
      MC_CLASSCG enderPearl = MC_CLASSDG.MC_FIELD5E;
      double doubleValue24 = 0.8;
      double doubleValue25 = 0.03;
      double doubleValue26 = 1.5;
      double doubleValue27 = 0.0;
      this.applyFloat(
          floatValue, doubleValue27, doubleValue26, doubleValue25, doubleValue24, enderPearl);
    } else if (item instanceof MC_CLASSUG) {
      MC_CLASSCG experienceBottle = MC_CLASSDG.MC_FIELD6E;
      double doubleValue28 = 0.8;
      double doubleValue29 = 0.07;
      double doubleValue30 = 0.7;
      double doubleValue31 = -20.0;
      this.applyFloat(
          floatValue, doubleValue31, doubleValue30, doubleValue29, doubleValue28, experienceBottle);
    } else {
      if (!(item instanceof MC_CLASSVG)) {
        return false;
      }

      MC_CLASSCG splashPotion = MC_CLASSDG.MC_FIELDEF;
      double doubleValue32 = 0.8;
      double doubleValue33 = 0.05;
      double doubleValue34 = 0.5;
      double doubleValue35 = -20.0;
      this.applyFloat(
          floatValue, doubleValue35, doubleValue34, doubleValue33, doubleValue32, splashPotion);
    }

    return true;
  }

  private void applyFloat(
      float floatValue,
      double doubleValue,
      double doubleValue2,
      double z2,
      double minY2,
      MC_CLASSCG mcCG2) {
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
    this.mcCG = mcCG2;
    this.active =
        (!(!this.enabled
            || this.mcCG != MC_CLASSDG.MC_FIELD3E
                && this.mcCG != MC_CLASSDG.MC_FIELD4E
                && this.mcCG != MC_CLASSDG.MC_FIELD5E
                && this.mcCG != MC_CLASSDG.MC_FIELD6E
                && !BlockPosAccess.matchesObject2(this.mcCG)));
  }

  private RayTraceTargetMode1_21 getRayTraceTargetMode() {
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
      return RayTraceTargetMode1_21.EQUALS;
    } else {
      if (!Double.isNaN(this.vec3d2.x)) {
        double maxZ2;
        if ((maxZ2 = this.vec3d4.createDouble(this.vec3d2, this.vec3d)) < this.maxZ) {
          this.maxZ = maxZ2;
        }

        if (this.vec3d.y - this.vec3d2.y < 0.0 && this.vec3d.y < this.vec3d4.y) {
          return RayTraceTargetMode1_21.Y;
        }

        this.minZ = maxZ2;
      }

      this.vec3d2.append(this.vec3d.x, this.vec3d.y, this.vec3d.z);
      return RayTraceTargetMode1_21.PASS;
    }
  }

  private boolean isActive() {
    MC_CLASSZA fluidState;
    if ((fluidState =
                    mcAA.MC_FIELDiB.MC_METHODvE(
                        MC_YD.MC_METHODZI(this.vec3d.x, this.vec3d.y, this.vec3d.z)))
                .MC_METHODvC()
            != MC_CLASSXG.MC_FIELDIF
        && fluidState.MC_METHODvC() != MC_CLASSXG.MC_FIELDLF) {
      return false;
    } else {
      return (this.vec3d.y - (int) this.vec3d.y <= fluidState.MC_METHODHL());
    }
  }
}
