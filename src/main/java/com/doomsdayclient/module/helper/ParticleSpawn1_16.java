package com.doomsdayclient.module.helper;

import net.minecraft.obf.MC_CLASSAA;

public class ParticleSpawn1_16 extends ParticleSpawnHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHOD9C().MC_FIELDUE;
  }

  @Override
  public float readFloat() {
    return this.mcAA.MC_METHOD9C().MC_FIELDbE;
  }

  @Override
  public void setFloat(float rotationYaw) {
    this.mcAA.MC_METHOD9C().MC_FIELDUE = rotationYaw;
  }

  @Override
  public void applyFloat(float rotationPitch) {
    this.mcAA.MC_METHOD9C().MC_FIELDbE = rotationPitch;
  }

  @Override
  public void update() {
    if (this.mcAA.MC_FIELDFA == null) {
      this.setHeight(0.0F);
      this.setYaw(0.0F);
    } else {
      this.setHeight(this.mcAA.MC_FIELDFA.MC_FIELDXA);
      this.setYaw(this.mcAA.MC_FIELDFA.MC_FIELDyA);
      super.x = this.mcAA.MC_FIELDFA.MC_FIELDXA;
      super.y = this.mcAA.MC_FIELDFA.MC_FIELDyA;
      super.z = this.mcAA.MC_FIELDFA.MC_FIELDEC;
      super.width = this.mcAA.MC_FIELDFA.MC_FIELDQC;
    }
  }
}
