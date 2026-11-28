package com.doomsdayclient.mc.render;

import com.doomsdayclient.util.math.MathHelper;

public final class Vec3f {
  public static Vec3f vec3f = new Vec3f(1.0F, 0.0F, 0.0F);
  public static Vec3f vec3f2 = new Vec3f(0.0F, 1.0F, 0.0F);
  public static Vec3f vec3f3 = new Vec3f(0.0F, 0.0F, 1.0F);
  public float x;
  public float y;
  public float z;

  static {
    new Vec3f(-1.0F, 0.0F, 0.0F);
    new Vec3f(0.0F, -1.0F, 0.0F);
    new Vec3f(0.0F, 0.0F, -1.0F);
  }

  public Vec3f() {}

  public Vec3f(float x2, float y2, float z2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
  }

  public final RenderAngleState getRenderAngleState(float floatValue) {
    return new RenderAngleState(this, floatValue);
  }

  public final Vec3f append() {
    float product = this.z * this.z;
    product = this.y * this.y + product;
    product = this.x * this.x + product;
    product = 1.0F / (float) MathHelper.getDouble7(product);
    this.x *= product;
    this.y *= product;
    this.z *= product;
    return this;
  }
}
