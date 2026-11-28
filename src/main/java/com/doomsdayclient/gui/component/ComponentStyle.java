package com.doomsdayclient.gui.component;

public class ComponentStyle {
  private StyleChangeAction styleChangeAction;
  public final StyleChangeAction styleChangeAction2;
  public final StyleChangeAction styleChangeAction3;
  public float x;
  public float y;
  public float z;
  public float width;
  public int index;
  public float height;
  public float yaw;
  public float pitch;
  public float scale;
  private boolean enabled;

  // The recovered bytecode contains no constructor for this legacy holder.
  private ComponentStyle() {
    this.styleChangeAction2 = null;
    this.styleChangeAction3 = null;
  }

  private static boolean matchesFloat(float floatValue, float floatValue2) {
    if (floatValue != floatValue) {
      return false;
    } else {
      return !(floatValue2 != floatValue2);
    }
  }

  public final void setFloat(float floatValue) {
    throw null;
  }

  private float createFloat(float count, float floatValue, float floatValue2, float floatValue3) {
    if (floatValue2 > floatValue) {
      count = -(count - 1.0F);
      return floatValue2 - floatValue3 * count;
    } else if (floatValue2 < floatValue) {
      count--;
      return floatValue2 - floatValue3 * count;
    } else {
      return floatValue2;
    }
  }
}
