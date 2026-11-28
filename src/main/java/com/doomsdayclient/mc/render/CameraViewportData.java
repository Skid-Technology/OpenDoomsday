package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.pipeline.MatrixCaptureHelper;
import com.doomsdayclient.util.math.MathHelper;
import java.nio.FloatBuffer;

public class CameraViewportData {
  public float x;
  public float y;
  public float z;
  public float width;
  public float height;
  public float yaw;
  public float pitch;
  public float scale;
  public float alpha;
  public float red;
  public float green;
  public float blue;
  public float speed;
  public float range;
  public float distance;
  public float factor;

  public CameraViewportData() {}

  private CameraViewportData(RenderAngleState renderAngleState) {
    float x2 = renderAngleState.getX();
    float y2 = renderAngleState.getY();
    float z2 = renderAngleState.getZ();
    float width2 = renderAngleState.getWidth();
    float product = x2 * 2.0F * x2;
    float product2 = y2 * 2.0F * y2;
    float product3 = z2 * 2.0F * z2;
    this.x = 1.0F - product2 - product3;
    this.yaw = 1.0F - product3 - product;
    this.green = 1.0F - product - product2;
    this.factor = 1.0F;
    product = x2 * y2;
    product2 = y2 * z2;
    product3 = z2 * x2;
    x2 *= width2;
    y2 *= width2;
    float product4 = z2 * width2;
    this.height = 2.0F * (product + product4);
    this.y = 2.0F * (product - product4);
    this.alpha = 2.0F * (product3 - y2);
    this.z = 2.0F * (product3 + y2);
    this.red = 2.0F * (product2 + x2);
    this.pitch = 2.0F * (product2 - x2);
  }

  private CameraViewportData(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float product = floatValue * 2.0F * floatValue;
    float product2 = floatValue2 * 2.0F * floatValue2;
    float product3 = floatValue3 * 2.0F * floatValue3;
    this.x = 1.0F - product2 - product3;
    this.yaw = 1.0F - product3 - product;
    this.green = 1.0F - product - product2;
    this.factor = 1.0F;
    product = floatValue * floatValue2;
    product2 = floatValue2 * floatValue3;
    product3 = floatValue3 * floatValue;
    floatValue *= floatValue4;
    floatValue2 *= floatValue4;
    floatValue3 *= floatValue4;
    this.height = 2.0F * (product + floatValue3);
    this.y = 2.0F * (product - floatValue3);
    this.alpha = 2.0F * (product3 - floatValue2);
    this.z = 2.0F * (product3 + floatValue2);
    this.red = 2.0F * (product2 + floatValue);
    this.pitch = 2.0F * (product2 - floatValue);
  }

  public final void setRenderAngleState(RenderAngleState renderAngleState) {
    this.setCameraViewportData(new CameraViewportData(renderAngleState));
  }

  public final CameraViewportData appendCameraViewportData(CameraViewportData cameraViewportData) {
    this.x = cameraViewportData.x;
    this.y = cameraViewportData.y;
    this.z = cameraViewportData.z;
    this.width = cameraViewportData.width;
    this.height = cameraViewportData.height;
    this.yaw = cameraViewportData.yaw;
    this.pitch = cameraViewportData.pitch;
    this.scale = cameraViewportData.scale;
    this.alpha = cameraViewportData.alpha;
    this.red = cameraViewportData.red;
    this.green = cameraViewportData.green;
    this.blue = cameraViewportData.blue;
    this.speed = cameraViewportData.speed;
    this.range = cameraViewportData.range;
    this.distance = cameraViewportData.distance;
    this.factor = cameraViewportData.factor;
    return this;
  }

  public final void update() {
    this.x = 1.0F;
    this.y = 0.0F;
    this.z = 0.0F;
    this.width = 0.0F;
    this.height = 0.0F;
    this.yaw = 1.0F;
    this.pitch = 0.0F;
    this.scale = 0.0F;
    this.alpha = 0.0F;
    this.red = 0.0F;
    this.green = 1.0F;
    this.blue = 0.0F;
    this.speed = 0.0F;
    this.range = 0.0F;
    this.distance = 0.0F;
    this.factor = 1.0F;
  }

  public final void applyFloat(float floatValue, float floatValue2) {
    this.width = this.width + (this.x * floatValue + this.y * floatValue2 + this.z * 0.0F);
    this.scale =
        this.scale + (this.height * floatValue + this.yaw * floatValue2 + this.pitch * 0.0F);
    this.blue = this.blue + (this.alpha * floatValue + this.red * floatValue2 + this.green * 0.0F);
    this.factor =
        this.factor + (this.speed * floatValue + this.range * floatValue2 + this.distance * 0.0F);
  }

  public final Vec3d createVec3d(float floatValue, Vec3d vec3d) {
    vec3d.append(
        0.0F * this.x + 0.0F * this.y + floatValue * this.z + this.width,
        0.0F * this.height + 0.0F * this.yaw + floatValue * this.pitch + this.scale,
        0.0F * this.alpha + 0.0F * this.red + floatValue * this.green + this.blue);
    return vec3d;
  }

  public final void applyFloat(float floatValue, float factor2, float x2, float y2) {
    CameraViewportData cameraViewportData = new CameraViewportData(floatValue, factor2, x2, y2);
    x2 =
        this.x * cameraViewportData.x
            + this.y * cameraViewportData.height
            + this.z * cameraViewportData.alpha
            + this.width * cameraViewportData.speed;
    y2 =
        this.x * cameraViewportData.y
            + this.y * cameraViewportData.yaw
            + this.z * cameraViewportData.red
            + this.width * cameraViewportData.range;
    float z2 =
        this.x * cameraViewportData.z
            + this.y * cameraViewportData.pitch
            + this.z * cameraViewportData.green
            + this.width * cameraViewportData.distance;
    float width2 =
        this.x * cameraViewportData.width
            + this.y * cameraViewportData.scale
            + this.z * cameraViewportData.blue
            + this.width * cameraViewportData.factor;
    float height2 =
        this.height * cameraViewportData.x
            + this.yaw * cameraViewportData.height
            + this.pitch * cameraViewportData.alpha
            + this.scale * cameraViewportData.speed;
    float yaw2 =
        this.height * cameraViewportData.y
            + this.yaw * cameraViewportData.yaw
            + this.pitch * cameraViewportData.red
            + this.scale * cameraViewportData.range;
    float pitch2 =
        this.height * cameraViewportData.z
            + this.yaw * cameraViewportData.pitch
            + this.pitch * cameraViewportData.green
            + this.scale * cameraViewportData.distance;
    float scale2 =
        this.height * cameraViewportData.width
            + this.yaw * cameraViewportData.scale
            + this.pitch * cameraViewportData.blue
            + this.scale * cameraViewportData.factor;
    float alpha2 =
        this.alpha * cameraViewportData.x
            + this.red * cameraViewportData.height
            + this.green * cameraViewportData.alpha
            + this.blue * cameraViewportData.speed;
    float red2 =
        this.alpha * cameraViewportData.y
            + this.red * cameraViewportData.yaw
            + this.green * cameraViewportData.red
            + this.blue * cameraViewportData.range;
    float green2 =
        this.alpha * cameraViewportData.z
            + this.red * cameraViewportData.pitch
            + this.green * cameraViewportData.green
            + this.blue * cameraViewportData.distance;
    float blue2 =
        this.alpha * cameraViewportData.width
            + this.red * cameraViewportData.scale
            + this.green * cameraViewportData.blue
            + this.blue * cameraViewportData.factor;
    float speed2 =
        this.speed * cameraViewportData.x
            + this.range * cameraViewportData.height
            + this.distance * cameraViewportData.alpha
            + this.factor * cameraViewportData.speed;
    float range2 =
        this.speed * cameraViewportData.y
            + this.range * cameraViewportData.yaw
            + this.distance * cameraViewportData.red
            + this.factor * cameraViewportData.range;
    float distance2 =
        this.speed * cameraViewportData.z
            + this.range * cameraViewportData.pitch
            + this.distance * cameraViewportData.green
            + this.factor * cameraViewportData.distance;
    factor2 =
        this.speed * cameraViewportData.width
            + this.range * cameraViewportData.scale
            + this.distance * cameraViewportData.blue
            + this.factor * cameraViewportData.factor;
    this.x = x2;
    this.y = y2;
    this.z = z2;
    this.width = width2;
    this.height = height2;
    this.yaw = yaw2;
    this.pitch = pitch2;
    this.scale = scale2;
    this.alpha = alpha2;
    this.red = red2;
    this.green = green2;
    this.blue = blue2;
    this.speed = speed2;
    this.range = range2;
    this.distance = distance2;
    this.factor = factor2;
  }

  public final boolean isActive() {
    float difference = this.x * this.yaw - this.y * this.height;
    float difference2 = this.x * this.pitch - this.z * this.height;
    float difference3 = this.x * this.scale - this.width * this.height;
    float difference4 = this.y * this.pitch - this.z * this.yaw;
    float difference5 = this.y * this.scale - this.width * this.yaw;
    float difference6 = this.z * this.scale - this.width * this.pitch;
    float difference7 = this.alpha * this.range - this.red * this.speed;
    float difference8 = this.alpha * this.distance - this.green * this.speed;
    float difference9 = this.alpha * this.factor - this.blue * this.speed;
    float difference10 = this.red * this.distance - this.green * this.range;
    float difference11 = this.red * this.factor - this.blue * this.range;
    float difference12 = this.green * this.factor - this.blue * this.distance;
    float x2 = this.yaw * difference12 - this.pitch * difference11 + this.scale * difference10;
    float height2 =
        -this.height * difference12 + this.pitch * difference9 - this.scale * difference8;
    float alpha2 = this.height * difference11 - this.yaw * difference9 + this.scale * difference7;
    float speed2 = -this.height * difference10 + this.yaw * difference8 - this.pitch * difference7;
    float y2 = -this.y * difference12 + this.z * difference11 - this.width * difference10;
    float yaw2 = this.x * difference12 - this.z * difference9 + this.width * difference8;
    float red2 = -this.x * difference11 + this.y * difference9 - this.width * difference7;
    float range2 = this.x * difference10 - this.y * difference8 + this.z * difference7;
    float z2 = this.range * difference6 - this.distance * difference5 + this.factor * difference4;
    float pitch2 =
        -this.speed * difference6 + this.distance * difference3 - this.factor * difference2;
    float green2 = this.speed * difference5 - this.range * difference3 + this.factor * difference;
    float distance2 =
        -this.speed * difference4 + this.range * difference2 - this.distance * difference;
    float width2 = -this.red * difference6 + this.green * difference5 - this.blue * difference4;
    float scale2 = this.alpha * difference6 - this.green * difference3 + this.blue * difference2;
    float blue2 = -this.alpha * difference5 + this.red * difference3 - this.blue * difference;
    float factor2 = this.alpha * difference4 - this.red * difference2 + this.green * difference;
    this.x = x2;
    this.height = height2;
    this.alpha = alpha2;
    this.speed = speed2;
    this.y = y2;
    this.yaw = yaw2;
    this.red = red2;
    this.range = range2;
    this.z = z2;
    this.pitch = pitch2;
    this.green = green2;
    this.distance = distance2;
    this.width = width2;
    this.scale = scale2;
    this.blue = blue2;
    this.factor = factor2;
    float floatValue;
    if (MathHelper.parseFloat(
            floatValue =
                difference * difference12
                    - difference2 * difference11
                    + difference3 * difference10
                    + difference4 * difference9
                    - difference5 * difference8
                    + difference6 * difference7)
        > 1.0E-6F) {
      this.x *= floatValue;
      this.y *= floatValue;
      this.z *= floatValue;
      this.width *= floatValue;
      this.height *= floatValue;
      this.yaw *= floatValue;
      this.pitch *= floatValue;
      this.scale *= floatValue;
      this.alpha *= floatValue;
      this.red *= floatValue;
      this.green *= floatValue;
      this.blue *= floatValue;
      this.speed *= floatValue;
      this.range *= floatValue;
      this.distance *= floatValue;
      this.factor *= floatValue;
      return true;
    } else {
      return false;
    }
  }

  public final void setCameraViewportData(CameraViewportData cameraViewportData) {
    float x2 =
        this.x * cameraViewportData.x
            + this.y * cameraViewportData.height
            + this.z * cameraViewportData.alpha
            + this.width * cameraViewportData.speed;
    float y2 =
        this.x * cameraViewportData.y
            + this.y * cameraViewportData.yaw
            + this.z * cameraViewportData.red
            + this.width * cameraViewportData.range;
    float z2 =
        this.x * cameraViewportData.z
            + this.y * cameraViewportData.pitch
            + this.z * cameraViewportData.green
            + this.width * cameraViewportData.distance;
    float width2 =
        this.x * cameraViewportData.width
            + this.y * cameraViewportData.scale
            + this.z * cameraViewportData.blue
            + this.width * cameraViewportData.factor;
    float height2 =
        this.height * cameraViewportData.x
            + this.yaw * cameraViewportData.height
            + this.pitch * cameraViewportData.alpha
            + this.scale * cameraViewportData.speed;
    float yaw2 =
        this.height * cameraViewportData.y
            + this.yaw * cameraViewportData.yaw
            + this.pitch * cameraViewportData.red
            + this.scale * cameraViewportData.range;
    float pitch2 =
        this.height * cameraViewportData.z
            + this.yaw * cameraViewportData.pitch
            + this.pitch * cameraViewportData.green
            + this.scale * cameraViewportData.distance;
    float scale2 =
        this.height * cameraViewportData.width
            + this.yaw * cameraViewportData.scale
            + this.pitch * cameraViewportData.blue
            + this.scale * cameraViewportData.factor;
    float alpha2 =
        this.alpha * cameraViewportData.x
            + this.red * cameraViewportData.height
            + this.green * cameraViewportData.alpha
            + this.blue * cameraViewportData.speed;
    float red2 =
        this.alpha * cameraViewportData.y
            + this.red * cameraViewportData.yaw
            + this.green * cameraViewportData.red
            + this.blue * cameraViewportData.range;
    float green2 =
        this.alpha * cameraViewportData.z
            + this.red * cameraViewportData.pitch
            + this.green * cameraViewportData.green
            + this.blue * cameraViewportData.distance;
    float blue2 =
        this.alpha * cameraViewportData.width
            + this.red * cameraViewportData.scale
            + this.green * cameraViewportData.blue
            + this.blue * cameraViewportData.factor;
    float speed2 =
        this.speed * cameraViewportData.x
            + this.range * cameraViewportData.height
            + this.distance * cameraViewportData.alpha
            + this.factor * cameraViewportData.speed;
    float range2 =
        this.speed * cameraViewportData.y
            + this.range * cameraViewportData.yaw
            + this.distance * cameraViewportData.red
            + this.factor * cameraViewportData.range;
    float distance2 =
        this.speed * cameraViewportData.z
            + this.range * cameraViewportData.pitch
            + this.distance * cameraViewportData.green
            + this.factor * cameraViewportData.distance;
    float factor2 =
        this.speed * cameraViewportData.width
            + this.range * cameraViewportData.scale
            + this.distance * cameraViewportData.blue
            + this.factor * cameraViewportData.factor;
    this.x = x2;
    this.y = y2;
    this.z = z2;
    this.width = width2;
    this.height = height2;
    this.yaw = yaw2;
    this.pitch = pitch2;
    this.scale = scale2;
    this.alpha = alpha2;
    this.red = red2;
    this.green = green2;
    this.blue = blue2;
    this.speed = speed2;
    this.range = range2;
    this.distance = distance2;
    this.factor = factor2;
  }

  public final CameraViewportData appendFloatBuffer(FloatBuffer buffer) {
    this.x = buffer.get();
    this.height = buffer.get();
    this.alpha = buffer.get();
    this.speed = buffer.get();
    this.y = buffer.get();
    this.yaw = buffer.get();
    this.red = buffer.get();
    this.range = buffer.get();
    this.z = buffer.get();
    this.pitch = buffer.get();
    this.green = buffer.get();
    this.distance = buffer.get();
    this.width = buffer.get();
    this.scale = buffer.get();
    this.blue = buffer.get();
    this.factor = buffer.get();
    return this;
  }

  public final void applyMatrixCaptureHelpe(
      MatrixCaptureHelper matrixCaptureHelper, MatrixCaptureHelper matrixCaptureHelper2) {
    matrixCaptureHelper2.applyDouble(
        this.x * matrixCaptureHelper.x
            + this.y * matrixCaptureHelper.y
            + this.z * matrixCaptureHelper.z
            + this.width * matrixCaptureHelper.minX,
        this.height * matrixCaptureHelper.x
            + this.yaw * matrixCaptureHelper.y
            + this.pitch * matrixCaptureHelper.z
            + this.scale * matrixCaptureHelper.minX,
        this.alpha * matrixCaptureHelper.x
            + this.red * matrixCaptureHelper.y
            + this.green * matrixCaptureHelper.z
            + this.blue * matrixCaptureHelper.minX,
        this.speed * matrixCaptureHelper.x
            + this.range * matrixCaptureHelper.y
            + this.distance * matrixCaptureHelper.z
            + this.factor * matrixCaptureHelper.minX);
  }

  public static CameraViewportData createCameraViewportData(
      double doubleValue, float floatValue, float floatValue2) {
    float yaw2 = (float) (1.0 / Math.tan(doubleValue * (float) (Math.PI / 180.0) / 2.0));
    CameraViewportData cameraViewportData;
    (cameraViewportData = new CameraViewportData()).x = yaw2 / floatValue;
    cameraViewportData.yaw = yaw2;
    cameraViewportData.green = (floatValue2 + 0.05F) / (0.05F - floatValue2);
    cameraViewportData.distance = -1.0F;
    cameraViewportData.blue = floatValue2 * 2.0F * 0.05F / (0.05F - floatValue2);
    return cameraViewportData;
  }

  public final void setFloatBuffer(FloatBuffer floatBuffer) {
    floatBuffer.put(0, this.x);
    floatBuffer.put(4, this.y);
    floatBuffer.put(8, this.z);
    floatBuffer.put(12, this.width);
    floatBuffer.put(1, this.height);
    floatBuffer.put(5, this.yaw);
    floatBuffer.put(9, this.pitch);
    floatBuffer.put(13, this.scale);
    floatBuffer.put(2, this.alpha);
    floatBuffer.put(6, this.red);
    floatBuffer.put(10, this.green);
    floatBuffer.put(14, this.blue);
    floatBuffer.put(3, this.speed);
    floatBuffer.put(7, this.range);
    floatBuffer.put(11, this.distance);
    floatBuffer.put(15, this.factor);
  }
}
