package com.doomsdayclient.module.helper;

import net.minecraft.obf.MC_CLASSAA;

public class ParticleSpawn1_20 extends ParticleSpawnHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHOD7B().MC_METHODUD();
  }

  @Override
  public float readFloat() {
    return this.mcAA.MC_METHOD7B().MC_METHODVD();
  }

  @Override
  public void setFloat(float floatValue) {
    this.mcAA.MC_METHOD7B().MC_METHODEF(floatValue);
  }

  @Override
  public void applyFloat(float floatValue) {
    this.mcAA.MC_METHOD7B().MC_METHODFF(floatValue);
  }

  @Override
  public void update() {
    if (this.mcAA.MC_FIELDWA == null) {
      this.setHeight(0.0F);
      this.setYaw(0.0F);
    } else {
      this.setHeight(this.mcAA.MC_FIELDWA.MC_METHODfB());
      this.setYaw(this.mcAA.MC_FIELDWA.MC_METHODgB());
      super.x = this.mcAA.MC_FIELDWA.MC_METHODfB();
      super.y = this.mcAA.MC_FIELDWA.MC_METHODgB();
      super.z = this.mcAA.MC_FIELDWA.MC_METHOD4C();
      super.width = this.mcAA.MC_FIELDWA.MC_FIELD_B;
    }
  }
}
