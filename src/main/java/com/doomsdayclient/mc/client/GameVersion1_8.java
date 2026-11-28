package com.doomsdayclient.mc.client;

import net.minecraft.obf.MC_CLASSAA;

public class GameVersion1_8 extends GameVersionProvider {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object getObject() {
    return this.mcAA != null ? this.mcAA.MC_FIELDDA : null;
  }

  @Override
  public Object getMcAA() {
    return this.mcAA;
  }

  @Override
  public Object readObject() {
    return this.mcAA != null ? this.mcAA.MC_FIELDlA : null;
  }

  @Override
  public Object buildObject() {
    return this.mcAA != null ? this.mcAA.MC_FIELDiA : null;
  }

  @Override
  public Object createObject() {
    return null;
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDmI;
  }
}
