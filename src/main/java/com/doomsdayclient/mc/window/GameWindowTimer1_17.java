package com.doomsdayclient.mc.window;

import com.doomsdayclient.exception.ClientRuntimeException;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASSAA;

public class GameWindowTimer1_17 extends GameWindowTimer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public Object buildObject() {
    return this.mcAA.MC_METHODhB();
  }

  @Override
  public Object getObject() {
    throw new ClientRuntimeException();
  }

  @Override
  public Object readObject() {
    throw new ClientRuntimeException();
  }

  @Override
  public int getInt() {
    throw new ClientRuntimeException();
  }

  @Override
  public int readInt() {
    throw new ClientRuntimeException();
  }

  @Override
  public long getLong() {
    return this.mcAA.MC_METHODhB().MC_METHODiB();
  }

  @Override
  public int createInt() {
    return this.mcAA.MC_METHODhB().MC_METHODrG();
  }

  @Override
  public int buildInt() {
    return this.mcAA.MC_METHODhB().MC_METHODqG();
  }

  @Override
  public float getFloat() {
    MC_CLASS6B window;
    return (float) (window = this.mcAA.MC_METHODhB()).MC_METHODqG() / window.MC_METHODtJ();
  }

  @Override
  public void applyObject(
      Object value, float floatValue, float floatValue2, int intValue, int intValue2) {
    throw new ClientRuntimeException();
  }

  @Override
  public void applyObject(Object value, float floatValue, float floatValue2, int intValue) {
    throw new ClientRuntimeException();
  }
}
