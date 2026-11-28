package com.doomsdayclient.mc.entity;

import com.doomsdayclient.mc.target.TargetBoundingHelperAdapter;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSyA;

public class PlayerPoseIterator {
  public final TargetBoundingHelperAdapter targetBoundingHelperAdapte =
      new TargetBoundingHelperAdapter();
  public final TargetBoundingHelperAdapter targetBoundingHelperAdapte2 =
      new TargetBoundingHelperAdapter();
  public final int index;
  public int count;
  public MC_CLASSJA mcJA;
  public MC_CLASSyA mcyA;
  public MC_CLASSyA mcyA2;
  public MC_CLASSJA mcJA2;
  public final FastArrayList fastArrayList = new FastArrayList();
  public int size;
  public int length;
  public long address;

  public PlayerPoseIterator(int index2) {
    this.index = index2;
  }

  public void execute() {
    if (this.fastArrayList.getIndex() == 0) {
      this.fastArrayList.matchesObject(
          new MC_CLASSyA(this.mcJA.MC_FIELDnC, this.mcJA.MC_FIELDoC, this.mcJA.MC_FIELDpC));
    } else {
      MC_CLASSyA vec3d;
      if ((vec3d = (MC_CLASSyA) this.fastArrayList.getObject(this.fastArrayList.getIndex() - 1))
                  .MC_FIELDGC
              != this.mcJA.MC_FIELDnC
          || vec3d.MC_FIELDHC != this.mcJA.MC_FIELDoC
          || vec3d.MC_FIELDIC != this.mcJA.MC_FIELDpC) {
        this.fastArrayList.matchesObject(
            new MC_CLASSyA(this.mcJA.MC_FIELDnC, this.mcJA.MC_FIELDoC, this.mcJA.MC_FIELDpC));
      }
    }
  }

  public void applyDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    this.mcyA = new MC_CLASSyA(doubleValue, doubleValue2, doubleValue3);
  }

  public void updateDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    this.mcyA2 = new MC_CLASSyA(doubleValue, doubleValue2, doubleValue3);
  }

  public void update() {
    if (this.mcJA != null) {
      double doubleValue = 100.0;
      double posX = this.mcJA.MC_FIELDnC;
      double posY = this.mcJA.MC_FIELDoC;
      double posZ = this.mcJA.MC_FIELDpC;
      int count2 = 0;

      for (int index2 = 0;
          index2 < this.targetBoundingHelperAdapte.fastArrayList.getIndex();
          index2++) {
        MC_CLASSyA vec3d =
            (MC_CLASSyA) this.targetBoundingHelperAdapte.fastArrayList.getObject(index2);
        double doubleValue2;
        if ((doubleValue2 = createDouble(vec3d, posX, posY, posZ)) < doubleValue) {
          doubleValue = doubleValue2;
          count2 = index2;
        }
      }

      this.count = count2;
    }
  }

  private static double createDouble(
      MC_CLASSyA vec3d, double doubleValue, double doubleValue2, double doubleValue3) {
    double difference = doubleValue - vec3d.MC_FIELDGC;
    double difference2 = doubleValue2 - vec3d.MC_FIELDHC;
    double difference3 = doubleValue3 - vec3d.MC_FIELDIC;
    return difference * difference + difference2 * difference2 + difference3 * difference3;
  }

  public void refresh() {
    MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
    double doubleValue = 9.0;
    MC_CLASSJA mcJA22 = null;
    Iterator iterator = minecraft.MC_FIELDlA.MC_FIELDmC.iterator();

    while (iterator.hasNext()) {
      MC_CLASSJA item;
      if ((item = (MC_CLASSJA) iterator.next()).MC_METHODPG() != this.index) {
        double posX = item.MC_FIELDnC;
        double total = item.MC_FIELDoC;
        double posZ = item.MC_FIELDpC;
        if (item instanceof MC_CLASSNA || item instanceof MC_CLASSPF) {
          total += item.MC_METHODiF();
        }

        MC_CLASSyA mcyA22 = this.mcyA2;
        double doubleValue2;
        if ((doubleValue2 = createDouble(mcyA22, posX, total, posZ)) < doubleValue) {
          doubleValue = doubleValue2;
          mcJA22 = item;
        }
      }
    }

    if (mcJA22 != null && doubleValue < 0.6) {
      this.mcJA2 = mcJA22;
    }
  }
}
