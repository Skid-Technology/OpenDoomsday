package com.doomsdayclient.mc.entity;

import com.doomsdayclient.mc.target.TargetBoundingHelperProvider;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS2F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSkA;

public class ModernEntityCollection {
  public final TargetBoundingHelperProvider targetBoundingHelperProvid =
      new TargetBoundingHelperProvider();
  public final TargetBoundingHelperProvider targetBoundingHelperProvid2 =
      new TargetBoundingHelperProvider();
  public final int index;
  public int count;
  public MC_CLASSVA mcVA;
  public MC_CLASSDA mcDA;
  public MC_CLASSDA mcDA2;
  public MC_CLASSVA mcVA2;
  public final FastArrayList fastArrayList = new FastArrayList();
  public int size;
  public int length;
  public long address;

  public ModernEntityCollection(int index2) {
    this.index = index2;
  }

  public void execute() {
    if (this.fastArrayList.getIndex() == 0) {
      this.fastArrayList.matchesObject(this.mcVA.MC_METHODjB());
    } else {
      if (!this.mcVA
          .MC_METHODjB()
          .MC_METHODfF(this.fastArrayList.getObject(this.fastArrayList.getIndex() - 1))) {
        this.fastArrayList.matchesObject(this.mcVA.MC_METHODjB());
      }
    }
  }

  public void update() {
    if (this.mcVA != null) {
      double doubleValue = 100.0;
      double x = this.mcVA.MC_METHODIE();
      double y = this.mcVA.MC_METHODKE();
      double z = this.mcVA.MC_METHODLE();
      int count2 = 0;

      for (int index2 = 0;
          index2 < this.targetBoundingHelperProvid.fastArrayList.getIndex();
          index2++) {
        double doubleValue2;
        if ((doubleValue2 =
                ((MC_CLASSDA) this.targetBoundingHelperProvid.fastArrayList.getObject(index2))
                    .MC_METHODuK(x, y, z))
            < doubleValue) {
          doubleValue = doubleValue2;
          count2 = index2;
        }
      }

      this.count = count2;
    }
  }

  public void refresh() {
    MC_CLASSAA instance = MC_CLASSAA.MC_METHODuA();
    double doubleValue = 9.0;
    MC_CLASSVA mcVA22 = null;
    Iterator iterator = instance.MC_FIELDiB.MC_METHODtB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSVA item;
      if ((item = (MC_CLASSVA) iterator.next()).MC_METHOD8B() != this.index) {
        MC_CLASSDA position = item.MC_METHODjB();
        if (item instanceof MC_CLASSkA || item instanceof MC_CLASS2F) {
          position = position.MC_METHODwB(0.0, item.MC_METHOD8F(), 0.0);
        }

        double doubleValue2;
        if ((doubleValue2 = this.mcDA2.MC_METHODyE(position)) < doubleValue) {
          doubleValue = doubleValue2;
          mcVA22 = item;
        }
      }
    }

    if (mcVA22 != null && doubleValue < 0.6) {
      this.mcVA2 = mcVA22;
    }
  }
}
