package com.doomsdayclient.mc.block;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.mc.target.TargetBoundingHelper;
import com.doomsdayclient.util.collections.PropertyEntryIterator;
import com.doomsdayclient.util.collections.PropertyKeyIterator;

public class BlockRayResult {
  public boolean enabled;
  public final Object object;
  private Vec3d[] vec3ds = new Vec3d[40];
  private int index;
  private int count;
  public Object object2;
  public Object object3;
  public long address;
  public long handle;
  public TargetBoundingHelper targetBoundingHelper;
  public TargetBoundingHelper targetBoundingHelper2;
  public final PropertyEntryIterator propertyEntryIterator = new PropertyEntryIterator();
  public final PropertyKeyIterator propertyKeyIterator = new PropertyKeyIterator();
  public final PropertyKeyIterator propertyKeyIterator2 = new PropertyKeyIterator();

  public BlockRayResult(Object object4) {
    this.object = object4;

    for (int vec3dIndex = 0; vec3dIndex < this.vec3ds.length; vec3dIndex++) {
      this.vec3ds[vec3dIndex] = new Vec3d();
    }
  }

  public final void applyDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    if (this.index >= this.vec3ds.length) {
      this.index = 0;
    }

    this.vec3ds[this.index++].append(doubleValue, doubleValue2, doubleValue3);
    if (this.count < this.vec3ds.length) {
      this.count++;
    }
  }

  public final Vec3d getVec3d(int vec3dIndex) {
    if (vec3dIndex >= this.count) {
      return null;
    } else {
      if ((vec3dIndex = this.index - vec3dIndex - 1) < 0) {
        vec3dIndex += this.vec3ds.length;
      }

      return this.vec3ds[vec3dIndex];
    }
  }

  public final double getDouble() {
    Vec3d vec3d = this.getVec3d(0);
    Vec3d vec3d2 = this.getVec3d(1);
    return vec3d != null && vec3d2 != null ? vec3d.findDouble(vec3d2) : Double.NaN;
  }
}
