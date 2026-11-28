package com.doomsdayclient.util.math;

public final class GeometryHelper {
  public long address;

  public GeometryHelper(long address2) {
    this.address = address2;
  }

  public GeometryHelper() {}

  @Override
  public final int hashCode() {
    return 31 + (int) (this.address ^ this.address >>> 32);
  }

  @Override
  public final boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      GeometryHelper other = (GeometryHelper) other2;
      return (!(this.address != other.address));
    }
  }
}
