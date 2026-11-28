package com.doomsdayclient.mc.client;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import net.minecraft.obf.MC_CLASSAA;

public class GameVersion1_17 extends GameVersionProvider {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public Object getObject() {
    return this.mcAA != null ? this.mcAA.MC_FIELDWA : null;
  }

  @Override
  public Object getMcAA() {
    return this.mcAA;
  }

  @Override
  public Object readObject() {
    return this.mcAA != null ? this.mcAA.MC_FIELDiB : null;
  }

  @Override
  public Object buildObject() {
    return this.mcAA != null ? Vec3dAccess.getObject9() : null;
  }

  @Override
  public Object createObject() {
    return this.mcAA != null ? Vec3dAccess.getObject10() : null;
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELD$G;
  }
}
