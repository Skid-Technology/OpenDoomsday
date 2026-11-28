package com.doomsdayclient.mc.window;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSRA;

public class GameWindowTimer1_8 extends GameWindowTimer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private double x;
  private double y;
  private int index;
  private int count;
  private int size;

  @Override
  public Object buildObject() {
    return null;
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public Object readObject() {
    return null;
  }

  @Override
  public int getInt() {
    return 0;
  }

  @Override
  public int readInt() {
    return 0;
  }

  @Override
  public long getLong() {
    return 0L;
  }

  @Override
  public int createInt() {
    return this.mcAA.MC_FIELDWA;
  }

  @Override
  public int buildInt() {
    return this.mcAA.MC_FIELDVA;
  }

  @Override
  public float getFloat() {
    this.setMcAA(this.mcAA);
    return this.size;
  }

  public void setMcAA(MC_CLASSAA mcAA2) {
    this.index = mcAA2.MC_FIELDVA;
    this.count = mcAA2.MC_FIELDWA;
    this.size = 1;
    boolean unicode = mcAA2.MC_METHODTA();
    int guiScale;
    if ((guiScale = mcAA2.MC_FIELDAA.MC_FIELDXA) == 0) {
      guiScale = 1000;
    }

    while (this.size < guiScale
        && this.index / (this.size + 1) >= 320
        && this.count / (this.size + 1) >= 240) {
      this.size++;
    }

    if (unicode && this.size % 2 != 0 && this.size != 1) {
      this.size--;
    }

    this.x = (double) this.index / this.size;
    this.y = (double) this.count / this.size;
    this.index = MC_CLASSRA.MC_METHODlA(this.x);
    this.count = MC_CLASSRA.MC_METHODlA(this.y);
  }
}
