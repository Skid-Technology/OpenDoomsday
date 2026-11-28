package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASSAD;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSCD;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSDG;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSmB;

public class TargetBoundingHelperProvider extends TargetBoundingHelper {
  public final FastArrayList fastArrayList = new FastArrayList();
  public MC_CLASSAD mcAD;
  private boolean enabled;
  private boolean active;
  public boolean visible;
  private MC_CLASSVA mcVA;
  public MC_CLASSDA mcDA;
  public MC_CLASSDA mcDA2;
  public MC_CLASSaA mcaA = MC_CLASSaA.MC_FIELDEC;

  @Override
  public void update() {
    this.mcAD = null;
    this.fastArrayList.update();
    this.enabled = false;
    this.mcVA = null;
    this.mcDA = null;
    this.mcDA2 = null;
  }

  public void setLatestTargetFilter(LatestTargetFilter latestTargetFilter) {
    latestTargetFilter.index = 0;
    if (latestTargetFilter.getMcCG() == MC_CLASSDG.MC_FIELDCF) {
      this.setMcDA(
          new MC_CLASSDA(
              latestTargetFilter.vec3d3.x,
              latestTargetFilter.vec3d3.y,
              latestTargetFilter.vec3d3.z));
    } else {
      this.applyLatestTargetFilter(latestTargetFilter);
    }

    short count = 512;
    if (latestTargetFilter.getMcCG() == MC_CLASSDG.MC_FIELDCF) {
      count = 83;
    }

    for (int index = 0; index < count; index++) {
      MC_CLASSAD mcAD2;
      if ((mcAD2 = latestTargetFilter.getMcAD()) != null) {
        this.setMcAD(mcAD2);
        break;
      }

      this.applyLatestTargetFilter(latestTargetFilter);
    }

    this.visible = true;
  }

  public double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    return this.mcDA == null
        ? Double.NaN
        : MathHelper.getDouble7(this.mcDA.MC_METHODuK(doubleValue, doubleValue2, doubleValue3));
  }

  public double getDouble(Vec3d vec3d) {
    double positiveInfinity = Double.POSITIVE_INFINITY;

    for (int index = 1; index < this.fastArrayList.getIndex(); index++) {
      MC_CLASSDA vec3 = (MC_CLASSDA) this.fastArrayList.getObject(index - 1);
      MC_CLASSDA vec32 = (MC_CLASSDA) this.fastArrayList.getObject(index);
      double doubleValue;
      if ((doubleValue =
              vec3d.createDouble(
                  vec3.MC_FIELDlA,
                  vec3.MC_FIELDmA,
                  vec3.MC_FIELDnA,
                  vec32.MC_FIELDlA,
                  vec32.MC_FIELDmA,
                  vec32.MC_FIELDnA))
          < positiveInfinity) {
        positiveInfinity = doubleValue;
      }
    }

    return positiveInfinity;
  }

  public TargetBoundingHelperProvider append(MC_CLASSVA entity, double doubleValue) {
    this.mcDA2 = this.mcDA;
    this.mcDA =
        new MC_CLASSDA(
            MC_CLASSBD.MC_METHODJE(doubleValue, entity.MC_FIELDnB, entity.MC_METHODIE()),
            MC_CLASSBD.MC_METHODJE(doubleValue, entity.MC_FIELDoB, entity.MC_METHODKE()),
            MC_CLASSBD.MC_METHODJE(doubleValue, entity.MC_FIELDpB, entity.MC_METHODLE()));
    return this;
  }

  private void applyLatestTargetFilter(LatestTargetFilter latestTargetFilter) {
    this.setMcDA(
        new MC_CLASSDA(
            latestTargetFilter.vec3d.x, latestTargetFilter.vec3d.y, latestTargetFilter.vec3d.z));
  }

  private void setMcDA(MC_CLASSDA mcDA3) {
    this.mcDA2 = this.mcDA;
    this.mcDA = mcDA3;
    this.fastArrayList.matchesObject(mcDA3);
  }

  private void setMcAD(MC_CLASSAD mcAD2) {
    if (mcAD2.MC_METHODoB() == MC_CLASS_C.MC_FIELDlB) {
      C mcAD3 = (C) mcAD2;
      this.enabled = true;
      MC_CLASSDA location = mcAD3.MC_METHOD7C();
      MC_CLASSaA hitDirection = mcAD3.MC_METHODtC();
      this.active = hitDirection == MC_CLASSaA.MC_FIELDEC || hitDirection == MC_CLASSaA.MC_FIELDFC;

      this.mcAD = mcAD3;
      this.setMcDA(location);
    } else {
      if (mcAD2.MC_METHODoB() == MC_CLASS_C.MC_FIELDwC) {
        this.mcVA = ((MC_CLASSCD) mcAD2).MC_METHODyB();
        MC_CLASSDA location2 = mcAD2.MC_METHODTE();
        this.setMcDA(location2);
        this.mcAD = mcAD2;
        MC_CLASSmB boundingBox;
        double quotient =
            ((boundingBox = this.mcVA.MC_METHODmB()).MC_FIELDgB - boundingBox.MC_FIELDhB) / 2.0;
        double quotient2 = (boundingBox.MC_FIELDeB - boundingBox.MC_FIELDfB) / 2.0;
        double quotient3 = (boundingBox.MC_FIELDqB - boundingBox.MC_FIELDrB) / 2.0;
        double doubleValue =
            location2.MC_METHODuK(
                boundingBox.MC_FIELDhB + quotient,
                boundingBox.MC_FIELDfB + quotient2,
                boundingBox.MC_FIELDrB);
        double doubleValue2 =
            location2.MC_METHODuK(
                boundingBox.MC_FIELDhB + quotient,
                boundingBox.MC_FIELDfB + quotient2,
                boundingBox.MC_FIELDqB);
        double doubleValue3 =
            location2.MC_METHODuK(
                boundingBox.MC_FIELDhB,
                boundingBox.MC_FIELDfB + quotient2,
                boundingBox.MC_FIELDrB + quotient3);
        double doubleValue4 =
            location2.MC_METHODuK(
                boundingBox.MC_FIELDgB,
                boundingBox.MC_FIELDfB + quotient2,
                boundingBox.MC_FIELDrB + quotient3);
        double doubleValue5 =
            location2.MC_METHODuK(
                boundingBox.MC_FIELDhB + quotient,
                boundingBox.MC_FIELDfB,
                boundingBox.MC_FIELDrB + quotient3);
        double doubleValue6 =
            location2.MC_METHODuK(
                boundingBox.MC_FIELDhB + quotient,
                boundingBox.MC_FIELDeB,
                boundingBox.MC_FIELDrB + quotient3);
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
          this.mcaA = MC_CLASSaA.MC_FIELDDC;
        } else if (doubleValue7 == doubleValue2) {
          this.mcaA = MC_CLASSaA.MC_FIELDCC;
        } else if (doubleValue7 == doubleValue3) {
          this.mcaA = MC_CLASSaA.MC_FIELDBC;
        } else if (doubleValue7 == doubleValue4) {
          this.mcaA = MC_CLASSaA.MC_FIELDAC;
        } else if (doubleValue7 == doubleValue6) {
          this.mcaA = MC_CLASSaA.MC_FIELDEC;
        } else if (doubleValue7 == doubleValue5) {
          this.mcaA = MC_CLASSaA.MC_FIELDFC;
        }

        this.active = (!(this.mcaA != MC_CLASSaA.MC_FIELDFC && this.mcaA != MC_CLASSaA.MC_FIELDEC));
      }
    }
  }

  public void applyRenderHelper(RenderHelper renderHelper, int count, int intValue) {
    double x = RenderHelper.x;
    double z = RenderHelper.z;
    count++;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      MC_CLASSDA vec3 = (MC_CLASSDA) this.fastArrayList.getObject(count - 1);
      MC_CLASSDA vec32 = (MC_CLASSDA) this.fastArrayList.getObject(count);
      float floatValue = (float) (vec3.MC_FIELDlA - x);
      float y = (float) vec3.MC_FIELDmA;
      float floatValue2 = (float) (vec3.MC_FIELDnA - z);
      float floatValue3 = (float) (vec32.MC_FIELDlA - x);
      float y2 = (float) vec32.MC_FIELDmA;
      float floatValue4 = (float) (vec32.MC_FIELDnA - z);
      renderHelper.applyFloat(floatValue, y, floatValue2, floatValue3, y2, floatValue4, intValue);
    }
  }

  public void applyRenderHelper(RenderHelper renderHelper, int intValue) {
    this.applyRenderHelper(renderHelper, 0, intValue);
  }

  public void applyRenderHelper(RenderHelper renderHelper, int count, int intValue, int intValue2) {
    double x = RenderHelper.x;
    double z = RenderHelper.z;
    float floatValue = 0.045F;
    count++;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      MC_CLASSDA vec3;
      float floatValue2 =
          (float) ((vec3 = (MC_CLASSDA) this.fastArrayList.getObject(count)).MC_FIELDlA - x);
      float y = (float) vec3.MC_FIELDmA;
      float floatValue3 = (float) (vec3.MC_FIELDnA - z);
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

  public void updateRenderHelper(RenderHelper renderHelper, int intValue, int intValue2) {
    this.applyRenderHelper(renderHelper, 0, intValue, intValue2);
  }

  public void applyRenderHelper(
      RenderHelper renderHelper, float floatValue, int intValue, int intValue2) {
    double x = RenderHelper.x;
    double z = RenderHelper.z;
    if (this.mcAD != null && intValue2 != 0) {
      if (this.active) {
        MC_CLASSDA location;
        float floatValue2 = (float) ((location = this.mcAD.MC_METHODTE()).MC_FIELDlA - x);
        float y = (float) location.MC_FIELDmA;
        floatValue = (float) (location.MC_FIELDnA - z);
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

      MC_CLASSDA location2;
      float floatValue9 = (float) ((location2 = this.mcAD.MC_METHODTE()).MC_FIELDlA - x);
      float y2 = (float) location2.MC_FIELDmA;
      floatValue = (float) (location2.MC_FIELDnA - z);
      MC_CLASSaA direction;
      if (this.mcAD instanceof C) {
        direction = ((C) this.mcAD).MC_METHODtC();
      } else {
        direction = this.mcaA;
      }

      if (direction == MC_CLASSaA.MC_FIELDBC || direction == MC_CLASSaA.MC_FIELDAC) {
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

      if (direction == MC_CLASSaA.MC_FIELDCC || direction == MC_CLASSaA.MC_FIELDDC) {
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
    if (this.mcVA != null) {
      MC_CLASSDA position = this.mcVA.MC_METHODjB();
      double x = position.MC_FIELDlA;
      double xo = this.mcVA.MC_FIELDnB;
      double doubleValue = ModuleFactory.createDouble(xo, x, floatValue);
      double y = position.MC_FIELDmA;
      double yo = this.mcVA.MC_FIELDoB;
      double floatValue2 = ModuleFactory.createDouble(yo, y, floatValue);
      double z = position.MC_FIELDnA;
      double zo = this.mcVA.MC_FIELDpB;
      double doubleValue2 = ModuleFactory.createDouble(zo, z, floatValue);
      floatValue = (float) (doubleValue - RenderHelper.x);
      float floatValue3 = (float) floatValue2;
      float floatValue4 = (float) (doubleValue2 - RenderHelper.z);
      MC_CLASSmB boundingBox;
      float floatValue5 =
          (float)
              (((boundingBox = this.mcVA.MC_METHODmB()).MC_FIELDgB - boundingBox.MC_FIELDhB) / 2.0);
      float floatValue6 = (float) ((boundingBox.MC_FIELDqB - boundingBox.MC_FIELDrB) / 2.0);
      float floatValue7 = (float) (position.MC_FIELDmA - boundingBox.MC_FIELDfB);
      float floatValue8 = (float) (boundingBox.MC_FIELDeB - position.MC_FIELDmA);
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

  @Override
  public double getDouble() {
    return this.mcDA.MC_FIELDlA;
  }

  @Override
  public double readDouble() {
    return this.mcDA.MC_FIELDmA;
  }

  @Override
  public double buildDouble() {
    return this.mcDA.MC_FIELDnA;
  }

  @Override
  public void setObject(Object object) {
    this.setLatestTargetFilter((LatestTargetFilter) object);
  }
}
