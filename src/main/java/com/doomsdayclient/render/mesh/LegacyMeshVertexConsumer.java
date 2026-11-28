package com.doomsdayclient.render.mesh;

import sun.misc.Unsafe;

public final class LegacyMeshVertexConsumer extends MeshDrawCallback {
  private LegacyUnsafeMeshBuilder legacyUnsafeMeshBuilder;

  public LegacyMeshVertexConsumer(
      LegacyUnsafeMeshBuilder legacyUnsafeMeshBuilder2,
      long longValue,
      int intValue,
      int intValue2) {
    super(legacyUnsafeMeshBuilder2, longValue, intValue, intValue2);
    this.legacyUnsafeMeshBuilder = legacyUnsafeMeshBuilder2;
  }

  @Override
  public final void applyDouble(double x2, double y2) {
    float floatValue = (float) (x2 - super.x);
    float floatValue2 = (float) (y2 - super.y);
    Unsafe unsafe = LegacyUnsafeMeshBuilder.UNSAFE;
    if (floatValue != 0.0F || floatValue2 != 0.0F) {
      int size = this.legacyUnsafeMeshBuilder.size;
      long count2 = super.address + super.index * size;

      for (long index2 = super.address; index2 < count2; index2 += size) {
        unsafe.putFloat(index2, unsafe.getFloat(index2) - floatValue);
        unsafe.putFloat(index2 + 8L, unsafe.getFloat(index2 + 8L) - floatValue2);
      }

      super.x = x2;
      super.y = y2;
    }
  }
}
