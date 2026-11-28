package com.doomsdayclient.render;

import net.minecraft.obf.MC_CLASS2C;

public class TesselatorBackend26_2 extends TesselatorBackend1_21_5 {
  @Override
  public void tick() {}

  @Override
  public void update() {}

  @Override
  public void onUpdate() {}

  @Override
  public void dispatch() {}

  @Override
  public void execute2() {}

  @Override
  public void execute3() {
    MC_CLASS2C.MC_METHODVF();
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    if (!super.dirty) {
      GlStateGuard.draw(intValue, intValue2, intValue3, intValue4);
    } else {
      MC_CLASS2C.MC_METHODWF(intValue, intValue2, intValue3, intValue4);
    }
  }

  @Override
  public void reset4() {
    super.reset4();
  }

  @Override
  public void reset5() {
    super.reset5();
  }

  @Override
  public void execute5() {
    super.execute5();
  }

  @Override
  public void render(int intValue, int intValue2) {
    super.render(intValue, intValue2);
  }

  @Override
  public void render() {
    super.render();
  }

  @Override
  public void reset2() {
    super.reset2();
  }

  @Override
  public void reset3() {
    super.reset3();
  }

  @Override
  public void execute() {
    super.execute();
  }
}
