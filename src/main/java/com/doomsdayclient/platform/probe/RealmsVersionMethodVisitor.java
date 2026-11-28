package com.doomsdayclient.platform.probe;

import com.doomsdayclient.lib.asm.MethodVisitor;

public final class RealmsVersionMethodVisitor extends MethodVisitor {
  private RealmsConstantsClassVisitor realmsConstantsClassVisito;

  public RealmsVersionMethodVisitor(
      MethodVisitor methodVisitor2, RealmsConstantsClassVisitor realmsConstantsClassVisito2) {
    super(methodVisitor2);
    this.realmsConstantsClassVisito = realmsConstantsClassVisito2;
  }

  @Override
  public final void setObject(Object index2) {
    if (index2 instanceof Integer
        && this.realmsConstantsClassVisito.string != null
        && this.realmsConstantsClassVisito.index < 0) {
      this.realmsConstantsClassVisito.index = (Integer) index2;
    }

    if (MinecraftVersionProbe.matchesString(index2.toString())) {
      this.realmsConstantsClassVisito.string = index2.toString();
    }

    super.setObject(index2);
  }

  @Override
  public final void setInt(int intValue) {
    if (this.realmsConstantsClassVisito.string != null
        && this.realmsConstantsClassVisito.index < 0) {
      if (intValue == 3) {
        this.realmsConstantsClassVisito.index = 0;
        return;
      }

      if (intValue == 4) {
        this.realmsConstantsClassVisito.index = 1;
        return;
      }

      if (intValue == 5) {
        this.realmsConstantsClassVisito.index = 2;
        return;
      }

      if (intValue == 6) {
        this.realmsConstantsClassVisito.index = 3;
        return;
      }

      if (intValue == 7) {
        this.realmsConstantsClassVisito.index = 4;
        return;
      }

      if (intValue == 8) {
        this.realmsConstantsClassVisito.index = 5;
      }
    }
  }

  @Override
  public final void applyInt(int intValue, int index2) {
    if (this.realmsConstantsClassVisito.string != null
        && this.realmsConstantsClassVisito.index < 0
        && (intValue == 16 || intValue == 17)) {
      this.realmsConstantsClassVisito.index = index2;
    }
  }
}
