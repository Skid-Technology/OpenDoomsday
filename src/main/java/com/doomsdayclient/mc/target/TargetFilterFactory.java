package com.doomsdayclient.mc.target;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.util.math.MathHelper;

public final class TargetFilterFactory {
  private double x;
  private double y;
  private double z;
  private double minX;

  public final TargetFilterFactory append(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    double doubleValue5 = MathHelper.getDouble13(doubleValue * 0.5);
    this.x = doubleValue2 * doubleValue5;
    this.y = doubleValue3 * doubleValue5;
    this.z = doubleValue4 * doubleValue5;
    double product = doubleValue * 0.5;
    double doubleValue6 = MathHelper.getDouble7(1.0 - doubleValue5 * doubleValue5);
    double total;
    if ((total =
            product
                + (Math.PI / 2)
                - (int) ((product + (Math.PI / 2)) / (Math.PI * 2)) * (Math.PI * 2))
        < 0.0) {
      total += Math.PI * 2;
    }

    this.minX = total >= Math.PI ? -doubleValue6 : doubleValue6;
    return this;
  }

  public final Vec3d createVec3d(Vec3d vector, Vec3d result) {
    double sourceZ = vector.z;
    double sourceY = vector.y;
    double sourceX = vector.x;
    double squareX = this.x * this.x;
    double squareY = this.y * this.y;
    double squareZ = this.z * this.z;
    double squareW = this.minX * this.minX;
    double productXY = this.x * this.y;
    double productXZ = this.x * this.z;
    double productYZ = this.y * this.z;
    double productXW = this.x * this.minX;
    double productZW = this.z * this.minX;
    double productYW = this.y * this.minX;
    double inverseNorm = 1.0 / (squareX + squareY + squareZ + squareW);
    double rotatedX =
        (squareX - squareY - squareZ + squareW) * inverseNorm * sourceX
            + (2.0 * (productXY - productZW) * inverseNorm * sourceY
                + 2.0 * (productXZ + productYW) * inverseNorm * sourceZ);
    double rotatedY =
        2.0 * (productXY + productZW) * inverseNorm * sourceX
            + ((squareY - squareX - squareZ + squareW) * inverseNorm * sourceY
                + 2.0 * (productYZ - productXW) * inverseNorm * sourceZ);
    double rotatedZ =
        2.0 * (productXZ - productYW) * inverseNorm * sourceX
            + (2.0 * (productYZ + productXW) * inverseNorm * sourceY
                + (squareZ - squareX - squareY + squareW) * inverseNorm * sourceZ);
    return result.append(rotatedX, rotatedY, rotatedZ);
  }
}
