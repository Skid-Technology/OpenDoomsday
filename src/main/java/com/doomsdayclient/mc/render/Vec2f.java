package com.doomsdayclient.mc.render;

public class Vec2f {
  public float x;
  public float y;

  public Vec2f() {}

  public Vec2f(float floatValue, float floatValue2) {
    this.append(floatValue, floatValue2);
  }

  public final Vec2f append(float x2, float y2) {
    this.x = x2;
    this.y = y2;
    return this;
  }

  @Override
  public boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      Vec2f other = (Vec2f) other2;
      if (this.x != other.x) {
        return false;
      } else {
        return (!(this.y != other.y));
      }
    }
  }
}
