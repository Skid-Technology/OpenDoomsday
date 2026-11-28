package com.doomsdayclient.mc.render;

public class ProjectedVertex {
  private float x;
  private float y;
  private float z;
  private float width;

  public ProjectedVertex() {}

  public ProjectedVertex(byte byteValue) {
    this.x = 0.0F;
    this.y = 0.0F;
    this.z = 0.0F;
    this.width = 0.0F;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (object == null || this.getClass() != object.getClass()) {
      return false;
    }
    ProjectedVertex other = (ProjectedVertex) object;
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

  public final ProjectedVertex append(float x2, float y2, float z2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
    this.width = 1.0F;
    return this;
  }

  public final float getFloat(ProjectedVertex projectedVertex) {
    return this.x * projectedVertex.x
        + this.y * projectedVertex.y
        + this.z * projectedVertex.z
        + this.width * projectedVertex.width;
  }

  public final boolean isActive() {
    float floatValue;
    if ((floatValue = this.x * this.x + this.y * this.y + this.z * this.z + this.width * this.width)
        < 1.0E-5) {
      return false;
    } else {
      float product = 0.5F * floatValue;
      int intValue = Float.floatToIntBits(floatValue);
      floatValue =
          (floatValue = Float.intBitsToFloat(1597463007 - (intValue >> 1)))
              * (1.5F - product * floatValue * floatValue);
      this.x *= floatValue;
      this.y *= floatValue;
      this.z *= floatValue;
      this.width *= floatValue;
      return true;
    }
  }

  public final void setCameraViewportData(CameraViewportData cameraViewportData) {
    float x2 = this.x;
    float y2 = this.y;
    float z2 = this.z;
    float width2 = this.width;
    this.x =
        cameraViewportData.x * x2
            + cameraViewportData.y * y2
            + cameraViewportData.z * z2
            + cameraViewportData.width * width2;
    this.y =
        cameraViewportData.height * x2
            + cameraViewportData.yaw * y2
            + cameraViewportData.pitch * z2
            + cameraViewportData.scale * width2;
    this.z =
        cameraViewportData.alpha * x2
            + cameraViewportData.red * y2
            + cameraViewportData.green * z2
            + cameraViewportData.blue * width2;
    this.width =
        cameraViewportData.speed * x2
            + cameraViewportData.range * y2
            + cameraViewportData.distance * z2
            + cameraViewportData.factor * width2;
  }

  @Override
  public String toString() {
    return "[" + this.x + ", " + this.y + ", " + this.z + ", " + this.width + "]";
  }
}
