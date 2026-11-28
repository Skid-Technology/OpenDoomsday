package com.doomsdayclient.lib.asm;

import java.util.Arrays;

public final class ConstantDynamic {
  private final String string;
  private final String string2;
  private final Handle handle;
  private final Object[] objects;

  public ConstantDynamic(String string3, String string22, Handle handle2, Object... objects2) {
    this.string = string3;
    this.string2 = string22;
    this.handle = handle2;
    this.objects = objects2;
  }

  public final String getString() {
    return this.string;
  }

  public final String getString2() {
    return this.string2;
  }

  public final Handle getHandle() {
    return this.handle;
  }

  public final Object[] getObjects() {
    return this.objects;
  }

  @Override
  public final boolean equals(Object object) {
    if (object == this) {
      return true;
    } else if (!(object instanceof ConstantDynamic)) {
      return false;
    } else {
      ConstantDynamic other = (ConstantDynamic) object;
      return (this.string.equals(other.string)
          && this.string2.equals(other.string2)
          && this.handle.equals(other.handle)
          && Arrays.equals(this.objects, other.objects));
    }
  }

  @Override
  public final int hashCode() {
    return this.string.hashCode()
        ^ Integer.rotateLeft(this.string2.hashCode(), 8)
        ^ Integer.rotateLeft(this.handle.hashCode(), 16)
        ^ Integer.rotateLeft(Arrays.hashCode(this.objects), 24);
  }

  @Override
  public final String toString() {
    return this.string
        + ' '
        + ':'
        + ' '
        + this.string2
        + ' '
        + this.handle
        + ' '
        + Arrays.toString(this.objects);
  }
}
