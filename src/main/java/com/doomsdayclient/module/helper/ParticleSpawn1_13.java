package com.doomsdayclient.module.helper;

import net.minecraft.obf.MC_CLASSAA;

public class ParticleSpawn1_13 extends ParticleSpawnHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHODvC().MC_FIELDAE;
  }

  @Override
  public float readFloat() {
    return this.mcAA.MC_METHODvC().MC_FIELD_D;
  }

  @Override
  public void setFloat(float rotationYaw) {
    this.mcAA.MC_METHODvC().MC_FIELDAE = rotationYaw;
  }

  @Override
  public void applyFloat(float rotationPitch) {
    this.mcAA.MC_METHODvC().MC_FIELD_D = rotationPitch;
  }

  @Override
  public void update() {
    if (this.mcAA.MC_FIELDAA == null) {
      this.setHeight(0.0F);
      this.setYaw(0.0F);
    } else {
      this.setHeight(this.mcAA.MC_FIELDAA.MC_FIELDVA);
      this.setYaw(this.mcAA.MC_FIELDAA.MC_FIELD5A);
      super.x = this.mcAA.MC_FIELDAA.MC_FIELDVA;
      super.y = this.mcAA.MC_FIELDAA.MC_FIELD5A;
      super.z = this.mcAA.MC_FIELDAA.MC_FIELD_B;
      super.width = this.mcAA.MC_FIELDAA.MC_FIELDFJ;
    }
  }
}
