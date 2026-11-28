package com.doomsdayclient.mc.client;

import net.minecraft.obf.MC_CLASSAA;

public class GameVersion1_14 extends GameVersionProvider {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object getObject() {
    return this.mcAA != null ? this.mcAA.MC_FIELDFA : null;
  }

  @Override
  public Object getMcAA() {
    return this.mcAA;
  }

  @Override
  public Object readObject() {
    return this.mcAA != null ? this.mcAA.MC_FIELDjA : null;
  }

  @Override
  public Object buildObject() {
    return this.mcAA != null ? this.mcAA.MC_FIELDRA : null;
  }

  @Override
  public Object createObject() {
    return this.mcAA != null ? this.mcAA.MC_FIELDAI : null;
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELD8J;
  }
}
