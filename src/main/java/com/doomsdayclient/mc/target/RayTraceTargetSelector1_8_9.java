package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import net.minecraft.obf.MC_CLASSAF;
import net.minecraft.obf.MC_CLASSBF;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSDF;
import net.minecraft.obf.MC_CLASS_D;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;

public class RayTraceTargetSelector1_8_9 extends RayTraceTargetSelector {
  public Object getObject() {
    if (this.supportsMcaA(mcAA.MC_FIELDDA.MC_METHODuA())) {
      return mcAA.MC_FIELDDA.MC_METHODuA();
    } else {
      return this.supportsMcaA(mcAA.MC_FIELDDA.MC_METHODYB())
          ? mcAA.MC_FIELDDA.MC_METHODYB()
          : mcAA.MC_FIELDDA.MC_METHODuA();
    }
  }

  private boolean supportsMcaA(MC_CLASSaA itemStack) {
    MC_CLASSbA item;
    return (!(!((item = itemStack.MC_METHODvA()) instanceof MC_CLASSAF)
        && !(item instanceof MC_CLASSBF)
        && !(item instanceof MC_CLASS_D)
        && !(item instanceof MC_CLASSCF)
        && !(item instanceof MC_CLASSDF)
        && !MinecraftGameBridge.matchesObject34(itemStack)));
  }
}
