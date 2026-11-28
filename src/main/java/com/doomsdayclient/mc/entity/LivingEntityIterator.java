package com.doomsdayclient.mc.entity;

import com.doomsdayclient.mc.target.TargetBoundingHelperHandler;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS2F;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;

public class LivingEntityIterator {
  public final TargetBoundingHelperHandler targetBoundingHelperHandle =
      new TargetBoundingHelperHandler();
  public final TargetBoundingHelperHandler targetBoundingHelperHandle2 =
      new TargetBoundingHelperHandler();
  public final int index;
  public int count;
  public MC_CLASSHA mcHA;
  public MC_CLASS4A mc4A;
  public MC_CLASS4A mc4A2;
  public MC_CLASSHA mcHA2;
  public final FastArrayList fastArrayList = new FastArrayList();
  public int size;
  public int length;
  public long address;

  public LivingEntityIterator(int index2) {
    this.index = index2;
  }

  public void execute() {
    if (this.fastArrayList.getIndex() == 0) {
      this.fastArrayList.matchesObject(
          new MC_CLASS4A(this.mcHA.MC_FIELDoC, this.mcHA.MC_FIELDpC, this.mcHA.MC_FIELDqC));
    } else {
      MC_CLASS4A vec3d;
      if ((vec3d = (MC_CLASS4A) this.fastArrayList.getObject(this.fastArrayList.getIndex() - 1))
                  .MC_FIELDDC
              != this.mcHA.MC_FIELDoC
          || vec3d.MC_FIELDEC != this.mcHA.MC_FIELDpC
          || vec3d.MC_FIELDFC != this.mcHA.MC_FIELDqC) {
        this.fastArrayList.matchesObject(
            new MC_CLASS4A(this.mcHA.MC_FIELDoC, this.mcHA.MC_FIELDpC, this.mcHA.MC_FIELDqC));
      }
    }
  }

  public void update() {
    if (this.mcHA != null) {
      double doubleValue = 100.0;
      double posX = this.mcHA.MC_FIELDoC;
      double posY = this.mcHA.MC_FIELDpC;
      double posZ = this.mcHA.MC_FIELDqC;
      int count2 = 0;

      for (int index2 = 0;
          index2 < this.targetBoundingHelperHandle.fastArrayList.getIndex();
          index2++) {
        double doubleValue2;
        if ((doubleValue2 =
                ((MC_CLASS4A) this.targetBoundingHelperHandle.fastArrayList.getObject(index2))
                    .MC_METHODRF(posX, posY, posZ))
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
    MC_CLASSHA mcHA22 = null;
    Iterator iterator = instance.MC_FIELDjA.MC_FIELDnC.iterator();

    while (iterator.hasNext()) {
      MC_CLASSHA item;
      if ((item = (MC_CLASSHA) iterator.next()).MC_METHODoG() != this.index) {
        double posX = item.MC_FIELDoC;
        double total = item.MC_FIELDpC;
        double posZ = item.MC_FIELDqC;
        if (item instanceof MC_CLASSKA || item instanceof MC_CLASS2F) {
          total += item.MC_METHOD0F();
        }

        double doubleValue2;
        if ((doubleValue2 = this.mc4A2.MC_METHODRF(posX, total, posZ)) < doubleValue) {
          doubleValue = doubleValue2;
          mcHA22 = item;
        }
      }
    }

    if (mcHA22 != null && doubleValue < 0.6) {
      this.mcHA2 = mcHA22;
    }
  }
}
