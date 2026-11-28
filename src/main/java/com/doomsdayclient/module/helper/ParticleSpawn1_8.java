package com.doomsdayclient.module.helper;

import net.minecraft.obf.MC_CLASSAA;

public class ParticleSpawn1_8 extends ParticleSpawnHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHODnC().MC_FIELD_D;
  }

  @Override
  public float readFloat() {
    return this.mcAA.MC_METHODnC().MC_FIELD$D;
  }

  @Override
  public void setFloat(float rotationYaw) {
    this.mcAA.MC_METHODnC().MC_FIELD_D = rotationYaw;
  }

  @Override
  public void applyFloat(float rotationPitch) {
    this.mcAA.MC_METHODnC().MC_FIELD$D = rotationPitch;
  }

  @Override
  public void update() {
    if (this.mcAA.MC_FIELDDA == null) {
      this.setHeight(0.0F);
      this.setYaw(0.0F);
    } else {
      this.setHeight(this.mcAA.MC_FIELDDA.MC_FIELDHA);
      this.setYaw(this.mcAA.MC_FIELDDA.MC_FIELDrA);
      super.x = this.mcAA.MC_FIELDDA.MC_FIELDHA;
      super.y = this.mcAA.MC_FIELDDA.MC_FIELDrA;
      super.z = this.mcAA.MC_FIELDDA.MC_FIELDDC;
      super.width = this.mcAA.MC_FIELDDA.MC_FIELDvI;
    }
  }
}
