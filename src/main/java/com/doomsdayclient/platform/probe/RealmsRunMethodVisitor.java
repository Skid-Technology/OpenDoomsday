package com.doomsdayclient.platform.probe;

import com.doomsdayclient.lib.asm.MethodVisitor;

public final class RealmsRunMethodVisitor extends MethodVisitor {
  private RealmsConstantsClassVisitor realmsConstantsClassVisito;
  private boolean enabled;

  public RealmsRunMethodVisitor(
      MethodVisitor methodVisitor2, RealmsConstantsClassVisitor realmsConstantsClassVisito2) {
    super(methodVisitor2);
    this.realmsConstantsClassVisito = realmsConstantsClassVisito2;
  }

  @Override
  public final void setObject(Object object) {
    if (!this.enabled && object instanceof String) {
      if (MinecraftVersionProbe.matchesString(object.toString())) {
        this.realmsConstantsClassVisito.string = object.toString();
      }

      this.enabled = true;
    }
  }
}
