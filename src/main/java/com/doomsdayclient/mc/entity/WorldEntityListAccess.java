package com.doomsdayclient.mc.entity;

import com.doomsdayclient.mc.target.TargetBoundingHelperDelegate;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS0G;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;

public class WorldEntityListAccess {
  public final TargetBoundingHelperDelegate targetBoundingHelperDelega =
      new TargetBoundingHelperDelegate();
  public final TargetBoundingHelperDelegate targetBoundingHelperDelega2 =
      new TargetBoundingHelperDelegate();
  public final int index;
  public int count;
  public MC_CLASSPA mcPA;
  public MC_CLASSMA mcMA;
  public MC_CLASSMA mcMA2;
  public MC_CLASSPA mcPA2;
  public final FastArrayList fastArrayList = new FastArrayList();
  public int size;
  public int length;
  public long address;

  public WorldEntityListAccess(int index2) {
    this.index = index2;
  }

  public void execute() {
    if (this.fastArrayList.getIndex() == 0) {
      this.fastArrayList.matchesObject(this.mcPA.MC_METHODmD());
    } else {
      if (!this.mcPA
          .MC_METHODmD()
          .MC_METHODcR(this.fastArrayList.getObject(this.fastArrayList.getIndex() - 1))) {
        this.fastArrayList.matchesObject(this.mcPA.MC_METHODmD());
      }
    }
  }

  public void update() {
    if (this.mcPA != null) {
      double doubleValue = 100.0;
      MC_CLASSMA positionVec;
      double x = (positionVec = this.mcPA.MC_METHODmD()).MC_FIELDSA;
      double y = positionVec.MC_FIELDTA;
      double z = positionVec.MC_FIELDUA;
      int count2 = 0;

      for (int index2 = 0;
          index2 < this.targetBoundingHelperDelega.fastArrayList.getIndex();
          index2++) {
        double doubleValue2;
        if ((doubleValue2 =
                ((MC_CLASSMA) this.targetBoundingHelperDelega.fastArrayList.getObject(index2))
                    .MC_METHODjR(x, y, z))
            < doubleValue) {
          doubleValue = doubleValue2;
          count2 = index2;
        }
      }

      this.count = count2;
    }
  }

  public void refresh() {
    MC_CLASSAA instance = MC_CLASSAA.MC_METHODAA();
    double doubleValue = 9.0;
    MC_CLASSPA mcPA22 = null;
    Iterator iterator = instance.MC_FIELDjA.MC_METHODlD().iterator();

    while (iterator.hasNext()) {
      MC_CLASSPA item;
      if ((item = (MC_CLASSPA) iterator.next()).MC_METHODXI() != this.index) {
        MC_CLASSMA positionVec = item.MC_METHODmD();
        if (item instanceof MC_CLASSGA || item instanceof MC_CLASS0G) {
          positionVec = positionVec.MC_METHODPE(0.0, item.MC_METHODCH(), 0.0);
        }

        double doubleValue2;
        if ((doubleValue2 = this.mcMA2.MC_METHODNE(positionVec)) < doubleValue) {
          doubleValue = doubleValue2;
          mcPA22 = item;
        }
      }
    }

    if (mcPA22 != null && doubleValue < 0.6) {
      this.mcPA2 = mcPA22;
    }
  }
}
