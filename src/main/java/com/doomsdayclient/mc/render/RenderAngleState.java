package com.doomsdayclient.mc.render;

import com.doomsdayclient.util.math.MathHelper;

public class RenderAngleState {
  private float x;
  private float y;
  private float z;
  private float width;

  static {
    new RenderAngleState(1.0F);
  }

  public RenderAngleState(float width2) {
    this.x = 0.0F;
    this.y = 0.0F;
    this.z = 0.0F;
    this.width = width2;
  }

  public RenderAngleState(Vec3f vec3f, float floatValue) {
    float floatValue2;
    float floatValue3 =
        (float)
            MathHelper.getDouble13((floatValue2 = floatValue * (float) (Math.PI / 180.0)) / 2.0F);
    this.x = vec3f.x * floatValue3;
    this.y = vec3f.y * floatValue3;
    this.z = vec3f.z * floatValue3;
    this.width = (float) MathHelper.getDouble14(floatValue2 / 2.0F);
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (object == null || this.getClass() != object.getClass()) {
      return false;
    }
    RenderAngleState other = (RenderAngleState) object;
    return Float.compare(other.x, this.x) == 0
        && Float.compare(other.y, this.y) == 0
        && Float.compare(other.z, this.z) == 0
        && Float.compare(other.width, this.width) == 0;
  }

  @Override
  public int hashCode() {
    return ((Float.floatToIntBits(this.x) * 31 + Float.floatToIntBits(this.y)) * 31
                + Float.floatToIntBits(this.z))
            * 31
        + Float.floatToIntBits(this.width);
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

  public final void applyVec3f(Vec3f vec3f, float floatValue) {
    float floatValue2;
    float floatValue3 =
        (float)
            MathHelper.getDouble13((floatValue2 = floatValue * (float) (Math.PI / 180.0)) / 2.0F);
    this.x = vec3f.x * floatValue3;
    this.y = vec3f.y * floatValue3;
    this.z = vec3f.z * floatValue3;
    this.width = (float) MathHelper.getDouble14(floatValue2 / 2.0F);
  }
}
