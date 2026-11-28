package com.doomsdayclient.mc.effect;

import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSoC;

public class ActiveEffectReaderDelegate extends ActiveEffectReader {
  public MC_CLASSkA mckA;
  public MC_CLASSoC mcoC;
  public MC_CLASSmB mcmB;
  public String string;
  public MC_CLASSQB mcQB;

  public ActiveEffectReaderDelegate(MC_CLASSkA mckA2, MC_CLASSoC mcoC2) {
    this.mckA = mckA2;
    this.mcoC = mcoC2;
    this.string = this.mckA.MC_METHODXB().MC_METHODYB();
    super.enabled = true;
    super.active = true;
  }
}
