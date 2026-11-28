package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSFE;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSuB;

public class TargetBoundingHelperDelegate extends TargetBoundingHelper {
  public final FastArrayList fastArrayList = new FastArrayList();
  public MC_CLASShA mchA;
  private boolean enabled;
  private boolean active;
  private MC_CLASSPA mcPA;
  public MC_CLASSMA mcMA;
  public MC_CLASSDB mcDB = MC_CLASSDB.MC_FIELDmC;

  @Override
  public void update() {
    this.mchA = null;
    this.fastArrayList.update();
    this.enabled = false;
    this.mcPA = null;
    this.mcMA = null;
  }

  public void setModernTargetFilter(ModernTargetFilter modernTargetFilter) {
    modernTargetFilter.index = 0;
    if (modernTargetFilter.getMcFE() == MC_CLASSFE.MC_FIELDiK) {
      this.setMcMA(
          new MC_CLASSMA(
              modernTargetFilter.vec3d3.x,
              modernTargetFilter.vec3d3.y,
              modernTargetFilter.vec3d3.z));
    } else {
      this.applyModernTargetFilter(modernTargetFilter);
    }

    short count = 512;
    if (modernTargetFilter.getMcFE() == MC_CLASSFE.MC_FIELDiK) {
      count = 83;
    }

    for (int index = 0; index < count; index++) {
      MC_CLASShA mchA2;
      if ((mchA2 = modernTargetFilter.getMchA()) != null) {
        this.setMchA(mchA2);
        return;
      }

      this.applyModernTargetFilter(modernTargetFilter);
    }
  }

  public TargetBoundingHelperDelegate append(MC_CLASSPA entity, double doubleValue) {
    MC_CLASSMA positionVec = entity.MC_METHODmD();
    this.mcMA =
        new MC_CLASSMA(
            MC_CLASSkB.MC_METHOD5G(doubleValue, entity.MC_FIELDvC, positionVec.MC_FIELDSA),
            MC_CLASSkB.MC_METHOD5G(doubleValue, entity.MC_FIELDwC, positionVec.MC_FIELDTA),
            MC_CLASSkB.MC_METHOD5G(doubleValue, entity.MC_FIELDxC, positionVec.MC_FIELDUA));
    return this;
  }

  private void applyModernTargetFilter(ModernTargetFilter modernTargetFilter) {
    this.setMcMA(
        new MC_CLASSMA(
            modernTargetFilter.vec3d.x, modernTargetFilter.vec3d.y, modernTargetFilter.vec3d.z));
  }

  private void setMcMA(MC_CLASSMA mcMA2) {
    this.mcMA = mcMA2;
    this.fastArrayList.matchesObject(mcMA2);
  }

  private void setMchA(MC_CLASShA mchA2) {
    if (mchA2.MC_METHOD5C() == MC_CLASSuB.MC_FIELDtC) {
      MC_CLASSjA mchA3 = (MC_CLASSjA) mchA2;
      this.enabled = true;
      MC_CLASSMA hitVec = mchA3.MC_METHODYD();
      if (mchA3.MC_METHODZB() != MC_CLASSDB.MC_FIELDhC
          && mchA3.MC_METHODZB() != MC_CLASSDB.MC_FIELDmC) {
        this.active = false;
      } else {
        this.active = true;
      }

      this.mchA = mchA3;
      this.setMcMA(hitVec);
    } else {
      if (mchA2.MC_METHOD5C() == MC_CLASSuB.MC_FIELDyC) {
        this.mcPA = ((MC_CLASSiA) mchA2).MC_METHODuD();
        MC_CLASSMA hitVec2 = mchA2.MC_METHOD6C();
        this.setMcMA(hitVec2);
        this.mchA = mchA2;
        MC_CLASSaB boundingBox;
        double quotient =
            ((boundingBox = this.mcPA.MC_METHODQE()).MC_FIELDbB - boundingBox.MC_FIELDcB) / 2.0;
        double quotient2 = (boundingBox.MC_FIELDfB - boundingBox.MC_FIELDgB) / 2.0;
        double quotient3 = (boundingBox.MC_FIELDdB - boundingBox.MC_FIELDeB) / 2.0;
        double doubleValue =
            hitVec2.MC_METHODjR(
                boundingBox.MC_FIELDcB + quotient,
                boundingBox.MC_FIELDgB + quotient2,
                boundingBox.MC_FIELDeB);
        double doubleValue2 =
            hitVec2.MC_METHODjR(
                boundingBox.MC_FIELDcB + quotient,
                boundingBox.MC_FIELDgB + quotient2,
                boundingBox.MC_FIELDdB);
        double doubleValue3 =
            hitVec2.MC_METHODjR(
                boundingBox.MC_FIELDcB,
                boundingBox.MC_FIELDgB + quotient2,
                boundingBox.MC_FIELDeB + quotient3);
        double doubleValue4 =
            hitVec2.MC_METHODjR(
                boundingBox.MC_FIELDbB,
                boundingBox.MC_FIELDgB + quotient2,
                boundingBox.MC_FIELDeB + quotient3);
        double doubleValue5 =
            hitVec2.MC_METHODjR(
                boundingBox.MC_FIELDcB + quotient,
                boundingBox.MC_FIELDgB,
                boundingBox.MC_FIELDeB + quotient3);
        double doubleValue6 =
            hitVec2.MC_METHODjR(
                boundingBox.MC_FIELDcB + quotient,
                boundingBox.MC_FIELDfB,
                boundingBox.MC_FIELDeB + quotient3);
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
          this.mcDB = MC_CLASSDB.MC_FIELDiC;
        } else if (doubleValue7 == doubleValue2) {
          this.mcDB = MC_CLASSDB.MC_FIELDjC;
        } else if (doubleValue7 == doubleValue3) {
          this.mcDB = MC_CLASSDB.MC_FIELDkC;
        } else if (doubleValue7 == doubleValue4) {
          this.mcDB = MC_CLASSDB.MC_FIELDlC;
        } else if (doubleValue7 == doubleValue6) {
          this.mcDB = MC_CLASSDB.MC_FIELDhC;
        } else if (doubleValue7 == doubleValue5) {
          this.mcDB = MC_CLASSDB.MC_FIELDmC;
        }

        this.active = (!(this.mcDB != MC_CLASSDB.MC_FIELDmC && this.mcDB != MC_CLASSDB.MC_FIELDhC));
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
      MC_CLASSMA vector3d = (MC_CLASSMA) this.fastArrayList.getObject(count - 1);
      MC_CLASSMA vector3d2 = (MC_CLASSMA) this.fastArrayList.getObject(count);
      float floatValue = (float) (vector3d.MC_FIELDSA - x);
      float y = (float) vector3d.MC_FIELDTA;
      float floatValue2 = (float) (vector3d.MC_FIELDUA - z);
      float floatValue3 = (float) (vector3d2.MC_FIELDSA - x);
      float y2 = (float) vector3d2.MC_FIELDTA;
      float floatValue4 = (float) (vector3d2.MC_FIELDUA - z);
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
      MC_CLASSMA vector3d;
      float floatValue2 =
          (float) ((vector3d = (MC_CLASSMA) this.fastArrayList.getObject(count)).MC_FIELDSA - x);
      float y = (float) vector3d.MC_FIELDTA;
      float floatValue3 = (float) (vector3d.MC_FIELDUA - z);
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
        MC_CLASSMA hitVec;
        float floatValue2 = (float) ((hitVec = this.mchA.MC_METHOD6C()).MC_FIELDSA - x);
        float y = (float) hitVec.MC_FIELDTA;
        floatValue = (float) (hitVec.MC_FIELDUA - z);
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

      MC_CLASSMA hitVec2;
      float floatValue9 = (float) ((hitVec2 = this.mchA.MC_METHOD6C()).MC_FIELDSA - x);
      float y2 = (float) hitVec2.MC_FIELDTA;
      floatValue = (float) (hitVec2.MC_FIELDUA - z);
      MC_CLASSDB face;
      if (this.mchA instanceof MC_CLASSjA) {
        face = ((MC_CLASSjA) this.mchA).MC_METHODZB();
      } else {
        face = this.mcDB;
      }

      if (face == MC_CLASSDB.MC_FIELDkC || face == MC_CLASSDB.MC_FIELDlC) {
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

      if (face == MC_CLASSDB.MC_FIELDjC || face == MC_CLASSDB.MC_FIELDiC) {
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
    if (this.mcPA != null) {
      MC_CLASSMA positionVec = this.mcPA.MC_METHODmD();
      double x = positionVec.MC_FIELDSA;
      double prevPosX = this.mcPA.MC_FIELDvC;
      double doubleValue = ModuleFactory.createDouble(prevPosX, x, floatValue);
      double y = positionVec.MC_FIELDTA;
      double prevPosY = this.mcPA.MC_FIELDwC;
      double floatValue2 = ModuleFactory.createDouble(prevPosY, y, floatValue);
      double z = positionVec.MC_FIELDUA;
      double prevPosZ = this.mcPA.MC_FIELDxC;
      double doubleValue2 = ModuleFactory.createDouble(prevPosZ, z, floatValue);
      floatValue = (float) (doubleValue - RenderHelper.x);
      float floatValue3 = (float) floatValue2;
      float floatValue4 = (float) (doubleValue2 - RenderHelper.z);
      MC_CLASSaB boundingBox;
      float floatValue5 =
          (float)
              (((boundingBox = this.mcPA.MC_METHODQE()).MC_FIELDbB - boundingBox.MC_FIELDcB) / 2.0);
      float floatValue6 = (float) ((boundingBox.MC_FIELDdB - boundingBox.MC_FIELDeB) / 2.0);
      float floatValue7 = (float) (positionVec.MC_FIELDTA - boundingBox.MC_FIELDgB);
      float floatValue8 = (float) (boundingBox.MC_FIELDfB - positionVec.MC_FIELDTA);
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
      MC_CLASSMA vector3d = (MC_CLASSMA) this.fastArrayList.getObject(index - 1);
      MC_CLASSMA vector3d2 = (MC_CLASSMA) this.fastArrayList.getObject(index);
      double doubleValue;
      if ((doubleValue =
              vec3d.createDouble(
                  vector3d.MC_FIELDSA,
                  vector3d.MC_FIELDTA,
                  vector3d.MC_FIELDUA,
                  vector3d2.MC_FIELDSA,
                  vector3d2.MC_FIELDTA,
                  vector3d2.MC_FIELDUA))
          < positiveInfinity) {
        positiveInfinity = doubleValue;
      }
    }

    return positiveInfinity;
  }

  @Override
  public double getDouble() {
    return this.mcMA.MC_FIELDSA;
  }

  @Override
  public double readDouble() {
    return this.mcMA.MC_FIELDTA;
  }

  @Override
  public double buildDouble() {
    return this.mcMA.MC_FIELDUA;
  }

  @Override
  public void setObject(Object object) {
    this.setModernTargetFilter((ModernTargetFilter) object);
  }
}
