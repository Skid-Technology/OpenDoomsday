package com.doomsdayclient.gui.component;

public class DialogModalOverlay {
  public final float x;
  public final float y;
  public final float z;
  public final float width;

  static {
    new DialogModalOverlay(5.0F);
    new DialogModalOverlay(10.0F);
  }

  public DialogModalOverlay(float floatValue) {
    this(floatValue, floatValue, floatValue, floatValue);
  }

  public DialogModalOverlay(float x2, float y2, float z2, float width2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
    this.width = width2;
  }

  public final float getX() {
    return this.x;
  }

  public final float getY() {
    return this.y;
  }

  public final float getZ() {
    return this.z;
  }

  public final float getWidth() {
    return this.width;
  }
}
