package com.doomsdayclient.mc.effect;

import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSaC;

public class StatusEffectMapper {
  public MC_CLASSNA mcNA;
  public MC_CLASSaC mcaC;
  public boolean enabled;
  public boolean active;
  public MC_CLASSWA mcWA;
  public double x;
  public double y;
  public double z;
  public String string;
  public MC_CLASSLA mcLA;
  public float width;
  public long address;
  public long handle;
  public long timestamp;

  public StatusEffectMapper(MC_CLASSNA mcNA2, MC_CLASSaC mcaC2) {
    this.mcNA = mcNA2;
    this.mcaC = mcaC2;
    this.string = this.mcNA.MC_METHODWE();
    this.enabled = true;
    this.active = true;
  }
}
