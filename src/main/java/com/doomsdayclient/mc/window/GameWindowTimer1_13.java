package com.doomsdayclient.mc.window;

import net.minecraft.obf.MC_CLASS5E;
import net.minecraft.obf.MC_CLASSAA;

public class GameWindowTimer1_13 extends GameWindowTimer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASS5E mc5E;

  @Override
  public Object buildObject() {
    return this.mcAA.MC_FIELDUA;
  }

  @Override
  public Object getObject() {
    this.mc5E =
        (MC_CLASS5E)
            super.moduleManager.movementStateAdapter.memberAccessorBase33.readObject(
                this.mcAA.MC_FIELDUA);
    return this.mc5E;
  }

  @Override
  public Object readObject() {
    if (this.mc5E == null) {
      this.getObject();
    }

    return this.mc5E.MC_METHODHM();
  }

  @Override
  public int getInt() {
    if (this.mc5E == null) {
      this.getObject();
    }

    return this.mc5E.MC_METHODIM();
  }

  @Override
  public int readInt() {
    if (this.mc5E == null) {
      this.getObject();
    }

    return this.mc5E.MC_METHODJM();
  }

  @Override
  public long getLong() {
    return this.mcAA.MC_FIELDUA.MC_METHODSA();
  }

  @Override
  public int createInt() {
    return this.mcAA.MC_FIELDUA.MC_METHODCE();
  }

  @Override
  public int buildInt() {
    return this.mcAA.MC_FIELDUA.MC_METHODBE();
  }

  @Override
  public float getFloat() {
    return (float) this.mcAA.MC_FIELDUA.MC_METHODfA();
  }
}
