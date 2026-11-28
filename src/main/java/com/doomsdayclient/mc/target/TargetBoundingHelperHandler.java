package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSlF;
import net.minecraft.obf.MC_CLASSoB;

public class TargetBoundingHelperHandler extends TargetBoundingHelper {
  public final FastArrayList fastArrayList = new FastArrayList();
  public MC_CLASSfA mcfA;
  private boolean enabled;
  private boolean active;
  private MC_CLASSHA mcHA;
  public MC_CLASS4A mc4A;
  public MC_CLASSBB mcBB = MC_CLASSBB.MC_FIELDeC;

  @Override
  public void update() {
    this.mcfA = null;
    this.fastArrayList.update();
    this.enabled = false;
    this.mcHA = null;
    this.mc4A = null;
  }

  public void setMidTargetFilter(MidTargetFilter midTargetFilter) {
    midTargetFilter.index = 0;
    if (midTargetFilter.getMclF() == MC_CLASSlF.MC_FIELDwJ) {
      this.setMc4A(
          new MC_CLASS4A(
              midTargetFilter.vec3d3.x, midTargetFilter.vec3d3.y, midTargetFilter.vec3d3.z));
    } else {
      this.applyMidTargetFilter(midTargetFilter);
    }

    short count = 512;
    if (midTargetFilter.getMclF() == MC_CLASSlF.MC_FIELDwJ) {
      count = 83;
    }

    for (int index = 0; index < count; index++) {
      MC_CLASSfA mcfA2;
      if ((mcfA2 = midTargetFilter.getMcfA()) != null) {
        this.setMcfA(mcfA2);
        return;
      }

      this.applyMidTargetFilter(midTargetFilter);
    }
  }

  public TargetBoundingHelperHandler append(MC_CLASSHA entity, double doubleValue) {
    this.mc4A =
        new MC_CLASS4A(
            MidTargetFilter.createDouble(doubleValue, entity.MC_FIELDtC, entity.MC_FIELDoC),
            MidTargetFilter.createDouble(doubleValue, entity.MC_FIELDuC, entity.MC_FIELDpC),
            MidTargetFilter.createDouble(doubleValue, entity.MC_FIELDvC, entity.MC_FIELDqC));
    return this;
  }

  private void applyMidTargetFilter(MidTargetFilter midTargetFilter) {
    this.setMc4A(
        new MC_CLASS4A(midTargetFilter.vec3d.x, midTargetFilter.vec3d.y, midTargetFilter.vec3d.z));
  }

  private void setMc4A(MC_CLASS4A mc4A2) {
    this.mc4A = mc4A2;
    this.fastArrayList.matchesObject(mc4A2);
  }

  private void setMcfA(MC_CLASSfA mcfA2) {
    if (mcfA2.MC_FIELD8B == MC_CLASSoB.MC_FIELDmC) {
      this.enabled = true;
      MC_CLASS4A hitVec = mcfA2.MC_FIELD0B;
      if (mcfA2.MC_FIELDEB != MC_CLASSBB.MC_FIELDZC && mcfA2.MC_FIELDEB != MC_CLASSBB.MC_FIELDeC) {
        this.active = false;
      } else {
        this.active = true;
      }

      this.mcfA = mcfA2;
      this.setMc4A(hitVec);
    } else {
      if (mcfA2.MC_FIELD8B == MC_CLASSoB.MC_FIELDwC) {
        this.mcHA = mcfA2.MC_FIELDiA;
        MC_CLASS4A hitVec2 = mcfA2.MC_FIELD0B;
        this.setMc4A(hitVec2);
        this.mcfA = mcfA2;
        MC_CLASSXB boundingBox;
        double quotient =
            ((boundingBox = this.mcHA.MC_METHOD2D()).MC_FIELDgB - boundingBox.MC_FIELDhB) / 2.0;
        double quotient2 = (boundingBox.MC_FIELDkB - boundingBox.MC_FIELDlB) / 2.0;
        double quotient3 = (boundingBox.MC_FIELDiB - boundingBox.MC_FIELDjB) / 2.0;
        double doubleValue =
            hitVec2.MC_METHODRF(
                boundingBox.MC_FIELDhB + quotient,
                boundingBox.MC_FIELDlB + quotient2,
                boundingBox.MC_FIELDjB);
        double doubleValue2 =
            hitVec2.MC_METHODRF(
                boundingBox.MC_FIELDhB + quotient,
                boundingBox.MC_FIELDlB + quotient2,
                boundingBox.MC_FIELDiB);
        double doubleValue3 =
            hitVec2.MC_METHODRF(
                boundingBox.MC_FIELDhB,
                boundingBox.MC_FIELDlB + quotient2,
                boundingBox.MC_FIELDjB + quotient3);
        double doubleValue4 =
            hitVec2.MC_METHODRF(
                boundingBox.MC_FIELDgB,
                boundingBox.MC_FIELDlB + quotient2,
                boundingBox.MC_FIELDjB + quotient3);
        double doubleValue5 =
            hitVec2.MC_METHODRF(
                boundingBox.MC_FIELDhB + quotient,
                boundingBox.MC_FIELDlB,
                boundingBox.MC_FIELDjB + quotient3);
        double doubleValue6 =
            hitVec2.MC_METHODRF(
                boundingBox.MC_FIELDhB + quotient,
                boundingBox.MC_FIELDkB,
                boundingBox.MC_FIELDjB + quotient3);
        double doubleValue7 = doubleValue;
        if (doubleValue2 < doubleValue) {
          doubleValue7 = doubleValue2;
        }

        if (doubleValue3 < doubleValue7) {
          doubleValue7 = doubleValue3;
        }

        if (doubleValue4 < doubleValue7) {
          doubleValue7 = doubleValue4;
        }

        if (doubleValue6 < doubleValue7) {
          doubleValue7 = doubleValue6;
        }

        if (doubleValue5 < doubleValue7) {
          doubleValue7 = doubleValue5;
        }

        if (doubleValue7 == doubleValue) {
          this.mcBB = MC_CLASSBB.MC_FIELDaC;
        } else if (doubleValue7 == doubleValue2) {
          this.mcBB = MC_CLASSBB.MC_FIELDbC;
        } else if (doubleValue7 == doubleValue3) {
          this.mcBB = MC_CLASSBB.MC_FIELDcC;
        } else if (doubleValue7 == doubleValue4) {
          this.mcBB = MC_CLASSBB.MC_FIELDdC;
        } else if (doubleValue7 == doubleValue6) {
          this.mcBB = MC_CLASSBB.MC_FIELDZC;
        } else if (doubleValue7 == doubleValue5) {
          this.mcBB = MC_CLASSBB.MC_FIELDeC;
        }

        this.active = (!(this.mcBB != MC_CLASSBB.MC_FIELDeC && this.mcBB != MC_CLASSBB.MC_FIELDZC));
      }
    }
  }

  public void applyRenderHelper(RenderHelper renderHelper, int intValue) {
    this.applyRenderHelper(renderHelper, 0, intValue);
  }

  public void applyRenderHelper(RenderHelper renderHelper, int count, int intValue) {
    double x = RenderHelper.x;
    double z = RenderHelper.z;
    count++;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      MC_CLASS4A vec3d = (MC_CLASS4A) this.fastArrayList.getObject(count - 1);
      MC_CLASS4A vec3d2 = (MC_CLASS4A) this.fastArrayList.getObject(count);
      float floatValue = (float) (vec3d.MC_FIELDDC - x);
      float y = (float) vec3d.MC_FIELDEC;
      float floatValue2 = (float) (vec3d.MC_FIELDFC - z);
      float floatValue3 = (float) (vec3d2.MC_FIELDDC - x);
      float y2 = (float) vec3d2.MC_FIELDEC;
      float floatValue4 = (float) (vec3d2.MC_FIELDFC - z);
      renderHelper.applyFloat(floatValue, y, floatValue2, floatValue3, y2, floatValue4, intValue);
    }
  }

  public void updateRenderHelper(RenderHelper renderHelper, int intValue, int intValue2) {
    this.applyRenderHelper(renderHelper, 0, intValue, intValue2);
  }

  public void applyRenderHelper(RenderHelper renderHelper, int count, int intValue, int intValue2) {
    double x = RenderHelper.x;
    double z = RenderHelper.z;
    float floatValue = 0.045F;
    count++;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      MC_CLASS4A vec3d;
      float floatValue2 =
          (float) ((vec3d = (MC_CLASS4A) this.fastArrayList.getObject(count)).MC_FIELDDC - x);
      float y = (float) vec3d.MC_FIELDEC;
      float floatValue3 = (float) (vec3d.MC_FIELDFC - z);
      float difference = floatValue2 - floatValue;
      float difference2 = y - floatValue;
      float difference3 = floatValue3 - floatValue;
      float sum = floatValue2 + floatValue;
      float sum2 = y + floatValue;
      float sum3 = floatValue3 + floatValue;

      renderHelper.updateFloat(difference, difference2, difference3, sum, sum2, sum3, intValue);
      float difference4 = floatValue2 - floatValue;
      float difference5 = y - floatValue;
      float difference6 = floatValue3 - floatValue;
      float sum4 = floatValue2 + floatValue;
      float sum5 = y + floatValue;
      float sum6 = floatValue3 + floatValue;

      renderHelper.dispatch(difference4, difference5, difference6, sum4, sum5, sum6, intValue2);
      floatValue = 0.075F;
    }
  }

  public void applyRenderHelper(
      RenderHelper renderHelper, float floatValue, int intValue, int intValue2) {
    double x = RenderHelper.x;
    double z = RenderHelper.z;
    if (this.enabled && intValue2 != 0) {
      if (this.active) {
        MC_CLASS4A hitVec = this.mcfA.MC_FIELD0B;
        float floatValue2 = (float) (this.mcfA.MC_FIELD0B.MC_FIELDDC - x);
        float y = (float) hitVec.MC_FIELDEC;
        floatValue = (float) (hitVec.MC_FIELDFC - z);
        float difference = floatValue2 - 0.45F;
        float difference2 = floatValue - 0.45F;
        float sum = floatValue2 + 0.45F;
        float sum2 = floatValue + 0.45F;
        float floatValue3 = sum;
        float floatValue4 = difference2;
        float floatValue5 = difference;
        renderHelper.applyFloat(floatValue5, y, floatValue4, floatValue3, sum2, intValue2);
        difference = floatValue2 - 0.45F;
        difference2 = floatValue - 0.45F;
        sum = floatValue2 + 0.45F;
        float sum3 = floatValue + 0.45F;
        float floatValue6 = sum;
        float floatValue7 = difference2;
        float floatValue8 = difference;
        renderHelper.updateFloat(floatValue8, y, floatValue7, floatValue6, sum3, intValue2);
        return;
      }

      MC_CLASS4A hitVec2 = this.mcfA.MC_FIELD0B;
      float floatValue9 = (float) (this.mcfA.MC_FIELD0B.MC_FIELDDC - x);
      float y2 = (float) hitVec2.MC_FIELDEC;
      floatValue = (float) (hitVec2.MC_FIELDFC - z);
      MC_CLASSBB mcBB2;
      if (this.mcfA.MC_FIELDiA != null) {
        mcBB2 = this.mcBB;
      } else {
        mcBB2 = this.mcfA.MC_FIELDEB;
      }

      if (mcBB2 == MC_CLASSBB.MC_FIELDcC || mcBB2 == MC_CLASSBB.MC_FIELDdC) {
        float difference3 = y2 - 0.45F;
        float difference4 = floatValue - 0.45F;
        float sum4 = y2 + 0.45F;
        float sum5 = floatValue + 0.45F;

        float floatValue10 = difference3;
        renderHelper.processFloat(
            floatValue9, floatValue10, difference4, floatValue9, sum4, sum5, intValue2);
        difference3 = y2 - 0.45F;
        float difference5 = floatValue - 0.45F;
        float sum6 = y2 + 0.45F;
        float sum7 = floatValue + 0.45F;

        float floatValue11 = difference3;
        renderHelper.writeFloat(
            floatValue9, floatValue11, difference5, floatValue9, sum6, sum7, intValue2);
        return;
      }

      if (mcBB2 == MC_CLASSBB.MC_FIELDbC || mcBB2 == MC_CLASSBB.MC_FIELDaC) {
        float difference6 = floatValue9 - 0.45F;
        float difference7 = y2 - 0.45F;
        float sum8 = floatValue9 + 0.45F;
        float sum9 = y2 + 0.45F;

        renderHelper.processFloat(
            difference6, difference7, floatValue, sum8, sum9, floatValue, intValue2);
        float difference8 = floatValue9 - 0.45F;
        float difference9 = y2 - 0.45F;
        float sum10 = floatValue9 + 0.45F;
        float sum11 = y2 + 0.45F;

        renderHelper.writeFloat(
            difference8, difference9, floatValue, sum10, sum11, floatValue, intValue2);
      }
    }
  }

  public void updateRenderHelper(
      RenderHelper renderHelper, float floatValue, int intValue, int intValue2) {
    if (this.mcHA != null) {
      double posX = this.mcHA.MC_FIELDoC;
      double prevPosX = this.mcHA.MC_FIELDtC;
      double doubleValue = ModuleFactory.createDouble(prevPosX, posX, floatValue);
      double posY = this.mcHA.MC_FIELDpC;
      double prevPosY = this.mcHA.MC_FIELDuC;
      double floatValue2 = ModuleFactory.createDouble(prevPosY, posY, floatValue);
      double posZ = this.mcHA.MC_FIELDqC;
      double prevPosZ = this.mcHA.MC_FIELDvC;
      double doubleValue2 = ModuleFactory.createDouble(prevPosZ, posZ, floatValue);
      floatValue = (float) (doubleValue - RenderHelper.x);
      float floatValue3 = (float) floatValue2;
      float floatValue4 = (float) (doubleValue2 - RenderHelper.z);
      MC_CLASSXB boundingBox;
      float floatValue5 =
          (float)
              (((boundingBox = this.mcHA.MC_METHOD2D()).MC_FIELDgB - boundingBox.MC_FIELDhB) / 2.0);
      float floatValue6 = (float) ((boundingBox.MC_FIELDiB - boundingBox.MC_FIELDjB) / 2.0);
      float floatValue7 = (float) (this.mcHA.MC_FIELDpC - boundingBox.MC_FIELDlB);
      float floatValue8 = (float) (boundingBox.MC_FIELDkB - this.mcHA.MC_FIELDpC);
      float difference = floatValue - floatValue5;
      float difference2 = floatValue3 - floatValue7;
      float difference3 = floatValue4 - floatValue6;
      float sum = floatValue + floatValue5;
      float sum2 = floatValue3 + floatValue8;
      float sum3 = floatValue4 + floatValue6;

      renderHelper.updateFloat(difference, difference2, difference3, sum, sum2, sum3, intValue);
      float difference4 = floatValue - floatValue5;
      float difference5 = floatValue3 - floatValue7;
      float difference6 = floatValue4 - floatValue6;
      float sum4 = floatValue + floatValue5;
      float sum5 = floatValue3 + floatValue8;
      float sum6 = floatValue4 + floatValue6;

      renderHelper.dispatch(difference4, difference5, difference6, sum4, sum5, sum6, intValue2);
    }
  }

  public double getDouble(Vec3d vec3d) {
    double positiveInfinity = Double.POSITIVE_INFINITY;

    for (int index = 1; index < this.fastArrayList.getIndex(); index++) {
      MC_CLASS4A vec3d2 = (MC_CLASS4A) this.fastArrayList.getObject(index - 1);
      MC_CLASS4A vec3d3 = (MC_CLASS4A) this.fastArrayList.getObject(index);
      double doubleValue;
      if ((doubleValue =
              vec3d.createDouble(
                  vec3d2.MC_FIELDDC,
                  vec3d2.MC_FIELDEC,
                  vec3d2.MC_FIELDFC,
                  vec3d3.MC_FIELDDC,
                  vec3d3.MC_FIELDEC,
                  vec3d3.MC_FIELDFC))
          < positiveInfinity) {
        positiveInfinity = doubleValue;
      }
    }

    return positiveInfinity;
  }

  @Override
  public double getDouble() {
    return this.mc4A.MC_FIELDDC;
  }

  @Override
  public double readDouble() {
    return this.mc4A.MC_FIELDEC;
  }

  @Override
  public double buildDouble() {
    return this.mc4A.MC_FIELDFC;
  }

  @Override
  public void setObject(Object object) {
    this.setMidTargetFilter((MidTargetFilter) object);
  }
}
