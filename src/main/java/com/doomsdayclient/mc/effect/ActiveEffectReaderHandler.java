package com.doomsdayclient.mc.effect;

import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSaB;

public class ActiveEffectReaderHandler extends ActiveEffectReader {
  public MC_CLASSGA mcGA;
  public MC_CLASS3C mc3C;
  public MC_CLASSaB mcaB;
  public String string;
  public MC_CLASSTA mcTA;

  public ActiveEffectReaderHandler(MC_CLASSGA mcGA2, MC_CLASS3C mc3C2) {
    this.mcGA = mcGA2;
    this.mc3C = mc3C2;
    this.string = this.mcGA.MC_METHODUF().MC_METHODzD();
    super.enabled = true;
    super.active = true;
  }
}
