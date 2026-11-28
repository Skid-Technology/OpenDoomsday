package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSyA;

public class TargetBoundingHelperAdapter extends TargetBoundingHelper {
  public final FastArrayList fastArrayList = new FastArrayList();
  public MC_CLASSnA mcnA;
  private boolean enabled;
  private boolean active;
  private MC_CLASSJA mcJA;
  public MC_CLASSyA mcyA;
  public MC_CLASS_A mc_A = MC_CLASS_A.MC_FIELDdC;

  @Override
  public void update() {
    this.mcnA = null;
    this.fastArrayList.update();
    this.enabled = false;
    this.mcJA = null;
    this.mcyA = null;
  }

  public void setLegacyTargetFilter(LegacyTargetFilter legacyTargetFilter) {
    legacyTargetFilter.count = 0;
    if (legacyTargetFilter.getIndex() == 6) {
      this.setMcyA(
          new MC_CLASSyA(
              legacyTargetFilter.vec3d3.x,
              legacyTargetFilter.vec3d3.y,
              legacyTargetFilter.vec3d3.z));
    } else {
      this.applyLegacyTargetFilter(legacyTargetFilter);
    }

    short count = 512;
    if (legacyTargetFilter.getIndex() == 6) {
      count = 83;
    }

    for (int index = 0; index < count; index++) {
      MC_CLASSnA mcnA2;
      if ((mcnA2 = legacyTargetFilter.getMcnA()) != null) {
        this.setMcnA(mcnA2);
        return;
      }

      this.applyLegacyTargetFilter(legacyTargetFilter);
    }
  }

  public TargetBoundingHelperAdapter append(MC_CLASSJA entity, double doubleValue) {
    this.mcyA =
        new MC_CLASSyA(
            LegacyTargetFilter.createDouble(doubleValue, entity.MC_FIELDsC, entity.MC_FIELDnC),
            LegacyTargetFilter.createDouble(doubleValue, entity.MC_FIELDtC, entity.MC_FIELDoC),
            LegacyTargetFilter.createDouble(doubleValue, entity.MC_FIELDuC, entity.MC_FIELDpC));
    return this;
  }

  private void applyLegacyTargetFilter(LegacyTargetFilter legacyTargetFilter) {
    this.setMcyA(
        new MC_CLASSyA(
            legacyTargetFilter.vec3d.x, legacyTargetFilter.vec3d.y, legacyTargetFilter.vec3d.z));
  }

  private void setMcyA(MC_CLASSyA mcyA2) {
    this.mcyA = mcyA2;
    this.fastArrayList.matchesObject(mcyA2);
  }

  private void setMcnA(MC_CLASSnA mcnA2) {
    if (mcnA2.MC_FIELD_B == MC_CLASSiB.MC_FIELDjC) {
      this.enabled = true;
      MC_CLASSyA hitVec = mcnA2.MC_FIELDBC;
      if (mcnA2.MC_FIELDKB != MC_CLASS_A.MC_FIELDYC && mcnA2.MC_FIELDKB != MC_CLASS_A.MC_FIELDdC) {
        this.active = false;
      } else {
        this.active = true;
      }

      this.mcnA = mcnA2;
      this.setMcyA(hitVec);
    } else {
      if (mcnA2.MC_FIELD_B == MC_CLASSiB.MC_FIELDvC) {
        this.mcJA = mcnA2.MC_FIELD1A;
        MC_CLASSyA hitVec2 = mcnA2.MC_FIELDBC;
        this.setMcyA(hitVec2);
        this.mcnA = mcnA2;
        MC_CLASSWA entityBoundingBox;
        double quotient =
            ((entityBoundingBox = this.mcJA.MC_METHODnD()).MC_FIELDgB
                    - entityBoundingBox.MC_FIELDhB)
                / 2.0;
        double quotient2 = (entityBoundingBox.MC_FIELDkB - entityBoundingBox.MC_FIELDlB) / 2.0;
        double quotient3 = (entityBoundingBox.MC_FIELDiB - entityBoundingBox.MC_FIELDjB) / 2.0;
        double sum = entityBoundingBox.MC_FIELDhB + quotient;
        double sum2 = entityBoundingBox.MC_FIELDlB + quotient2;
        double minZ = entityBoundingBox.MC_FIELDjB;

        double doubleValue = this.createDouble(hitVec2, sum, sum2, minZ);
        double sum3 = entityBoundingBox.MC_FIELDhB + quotient;
        double sum4 = entityBoundingBox.MC_FIELDlB + quotient2;
        double maxZ = entityBoundingBox.MC_FIELDiB;

        double doubleValue2 = this.createDouble(hitVec2, sum3, sum4, maxZ);
        double sum5 = entityBoundingBox.MC_FIELDlB + quotient2;
        double sum6 = entityBoundingBox.MC_FIELDjB + quotient3;

        double minX = entityBoundingBox.MC_FIELDhB;
        double doubleValue3 = this.createDouble(hitVec2, minX, sum5, sum6);
        double sum7 = entityBoundingBox.MC_FIELDlB + quotient2;
        double sum8 = entityBoundingBox.MC_FIELDjB + quotient3;

        double maxX = entityBoundingBox.MC_FIELDgB;
        double doubleValue4 = this.createDouble(hitVec2, maxX, sum7, sum8);
        double sum9 = entityBoundingBox.MC_FIELDhB + quotient;
        double sum10 = entityBoundingBox.MC_FIELDjB + quotient3;
        double minY = entityBoundingBox.MC_FIELDlB;

        double doubleValue5 = this.createDouble(hitVec2, sum9, minY, sum10);
        double sum11 = entityBoundingBox.MC_FIELDhB + quotient;
        double sum12 = entityBoundingBox.MC_FIELDjB + quotient3;
        double maxY = entityBoundingBox.MC_FIELDkB;

        double doubleValue6 = this.createDouble(hitVec2, sum11, maxY, sum12);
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
          this.mc_A = MC_CLASS_A.MC_FIELDZC;
        } else if (doubleValue7 == doubleValue2) {
          this.mc_A = MC_CLASS_A.MC_FIELDaC;
        } else if (doubleValue7 == doubleValue3) {
          this.mc_A = MC_CLASS_A.MC_FIELDbC;
        } else if (doubleValue7 == doubleValue4) {
          this.mc_A = MC_CLASS_A.MC_FIELDcC;
        } else if (doubleValue7 == doubleValue6) {
          this.mc_A = MC_CLASS_A.MC_FIELDYC;
        } else if (doubleValue7 == doubleValue5) {
          this.mc_A = MC_CLASS_A.MC_FIELDdC;
        }

        this.active = (!(this.mc_A != MC_CLASS_A.MC_FIELDdC && this.mc_A != MC_CLASS_A.MC_FIELDYC));
      }
    }
  }

  public double createDouble(
      MC_CLASSyA vec3d, double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = doubleValue - vec3d.MC_FIELDGC;
    double difference2 = doubleValue2 - vec3d.MC_FIELDHC;
    double difference3 = doubleValue3 - vec3d.MC_FIELDIC;
    return difference * difference + difference2 * difference2 + difference3 * difference3;
  }

  public void applyRenderHelper(RenderHelper renderHelper, int intValue) {
    this.applyRenderHelper(renderHelper, 0, intValue);
  }

  public void applyRenderHelper(RenderHelper renderHelper, int count, int intValue) {
    double x = RenderHelper.x;
    double z = RenderHelper.z;
    count++;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      MC_CLASSyA vec3d = (MC_CLASSyA) this.fastArrayList.getObject(count - 1);
      MC_CLASSyA vec3d2 = (MC_CLASSyA) this.fastArrayList.getObject(count);
      float floatValue = (float) (vec3d.MC_FIELDGC - x);
      float y = (float) vec3d.MC_FIELDHC;
      float floatValue2 = (float) (vec3d.MC_FIELDIC - z);
      float floatValue3 = (float) (vec3d2.MC_FIELDGC - x);
      float y2 = (float) vec3d2.MC_FIELDHC;
      float floatValue4 = (float) (vec3d2.MC_FIELDIC - z);
      renderHelper.applyFloat(floatValue, y, floatValue2, floatValue3, y2, floatValue4, intValue);
    }
  }

  public void applyRenderHelper(
      RenderHelper renderHelper, int intValue, int intValue2, int intValue3) {
    double x = RenderHelper.x;
    double z = RenderHelper.z;
    float floatValue = 0.045F;
    int count = 1;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      MC_CLASSyA vec3d;
      float floatValue2 =
          (float) ((vec3d = (MC_CLASSyA) this.fastArrayList.getObject(count)).MC_FIELDGC - x);
      float y = (float) vec3d.MC_FIELDHC;
      float floatValue3 = (float) (vec3d.MC_FIELDIC - z);
      float difference = floatValue2 - floatValue;
      float difference2 = y - floatValue;
      float difference3 = floatValue3 - floatValue;
      float sum = floatValue2 + floatValue;
      float sum2 = y + floatValue;
      float sum3 = floatValue3 + floatValue;

      renderHelper.updateFloat(difference, difference2, difference3, sum, sum2, sum3, intValue2);
      float difference4 = floatValue2 - floatValue;
      float difference5 = y - floatValue;
      float difference6 = floatValue3 - floatValue;
      float sum4 = floatValue2 + floatValue;
      float sum5 = y + floatValue;
      float sum6 = floatValue3 + floatValue;

      renderHelper.dispatch(difference4, difference5, difference6, sum4, sum5, sum6, intValue3);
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
    if (this.enabled && intValue2 != 0) {
      if (this.active) {
        MC_CLASSyA hitVec = this.mcnA.MC_FIELDBC;
        float floatValue2 = (float) (this.mcnA.MC_FIELDBC.MC_FIELDGC - x);
        float y = (float) hitVec.MC_FIELDHC;
        floatValue = (float) (hitVec.MC_FIELDIC - z);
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

      MC_CLASSyA hitVec2 = this.mcnA.MC_FIELDBC;
      float floatValue9 = (float) (this.mcnA.MC_FIELDBC.MC_FIELDGC - x);
      float y2 = (float) hitVec2.MC_FIELDHC;
      floatValue = (float) (hitVec2.MC_FIELDIC - z);
      MC_CLASS_A mc_A2;
      if (this.mcnA.MC_FIELD1A != null) {
        mc_A2 = this.mc_A;
      } else {
        mc_A2 = this.mcnA.MC_FIELDKB;
      }

      if (mc_A2 == MC_CLASS_A.MC_FIELDbC || mc_A2 == MC_CLASS_A.MC_FIELDcC) {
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

      if (mc_A2 == MC_CLASS_A.MC_FIELDaC || mc_A2 == MC_CLASS_A.MC_FIELDZC) {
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
    if (this.mcJA != null) {
      double posX = this.mcJA.MC_FIELDnC;
      double prevPosX = this.mcJA.MC_FIELDsC;
      double doubleValue = ModuleFactory.createDouble(prevPosX, posX, floatValue);
      double posY = this.mcJA.MC_FIELDoC;
      double prevPosY = this.mcJA.MC_FIELDtC;
      double floatValue2 = ModuleFactory.createDouble(prevPosY, posY, floatValue);
      double posZ = this.mcJA.MC_FIELDpC;
      double prevPosZ = this.mcJA.MC_FIELDuC;
      double doubleValue2 = ModuleFactory.createDouble(prevPosZ, posZ, floatValue);
      floatValue = (float) (doubleValue - RenderHelper.x);
      float floatValue3 = (float) floatValue2;
      float floatValue4 = (float) (doubleValue2 - RenderHelper.z);
      MC_CLASSWA entityBoundingBox;
      float floatValue5 =
          (float)
              (((entityBoundingBox = this.mcJA.MC_METHODnD()).MC_FIELDgB
                      - entityBoundingBox.MC_FIELDhB)
                  / 2.0);
      float floatValue6 =
          (float) ((entityBoundingBox.MC_FIELDiB - entityBoundingBox.MC_FIELDjB) / 2.0);
      float floatValue7 = (float) (this.mcJA.MC_FIELDoC - entityBoundingBox.MC_FIELDlB);
      float floatValue8 = (float) (entityBoundingBox.MC_FIELDkB - this.mcJA.MC_FIELDoC);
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
      MC_CLASSyA vec3d2 = (MC_CLASSyA) this.fastArrayList.getObject(index - 1);
      MC_CLASSyA vec3d3 = (MC_CLASSyA) this.fastArrayList.getObject(index);
      double doubleValue;
      if ((doubleValue =
              vec3d.createDouble(
                  vec3d2.MC_FIELDGC,
                  vec3d2.MC_FIELDHC,
                  vec3d2.MC_FIELDIC,
                  vec3d3.MC_FIELDGC,
                  vec3d3.MC_FIELDHC,
                  vec3d3.MC_FIELDIC))
          < positiveInfinity) {
        positiveInfinity = doubleValue;
      }
    }

    return positiveInfinity;
  }

  @Override
  public double getDouble() {
    return this.mcyA.MC_FIELDGC;
  }

  @Override
  public double readDouble() {
    return this.mcyA.MC_FIELDHC;
  }

  @Override
  public double buildDouble() {
    return this.mcyA.MC_FIELDIC;
  }

  @Override
  public void setObject(Object object) {
    this.setLegacyTargetFilter((LegacyTargetFilter) object);
  }
}
