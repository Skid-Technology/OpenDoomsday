package com.doomsdayclient.mc.effect;

import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSnC;

public class ActiveEffectReaderAdapter extends ActiveEffectReader {
  public MC_CLASSKA mcKA;
  public MC_CLASSnC mcnC;
  public MC_CLASSXB mcXB;
  public String string;
  public MC_CLASSTA mcTA;

  public ActiveEffectReaderAdapter(MC_CLASSKA mcKA2, MC_CLASSnC mcnC2) {
    this.mcKA = mcKA2;
    this.mcnC = mcnC2;
    this.string = this.mcKA.MC_METHODkE().MC_METHODvD();
    super.enabled = true;
    super.active = true;
  }
}
