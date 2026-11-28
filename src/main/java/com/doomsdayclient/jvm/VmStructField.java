package com.doomsdayclient.jvm;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class VmStructField implements Comparable {
  public final ProtectedString protectedString;
  public final ProtectedString protectedString2;
  public final long address;
  public final boolean enabled;

  public VmStructField(
      ProtectedString protectedString3,
      ProtectedString protectedString22,
      long address2,
      boolean enabled2) {
    this.protectedString = protectedString3;
    this.protectedString2 = protectedString22;
    this.address = address2;
    this.enabled = enabled2;
  }

  @Override
  public final String toString() {
    if (this.enabled) {
      return StringTable.STR_STATIC2.readString()
          + this.protectedString2
          + ' '
          + this.protectedString
          + StringTable.STR_0X.readString()
          + Long.toHexString(this.address);
    } else {
      return this.protectedString2 == null
          ? " " + this.protectedString + " @ " + this.address
          : this.protectedString2 + " " + this.protectedString + " @ " + this.address;
    }
  }

  @Override
  public final int compareTo(Object other) {
    VmStructField vmStructField = (VmStructField) other;
    if (this.enabled != vmStructField.enabled) {
      return this.enabled ? -1 : 1;
    } else if (this.address > vmStructField.address) {
      return 1;
    } else {
      return this.address < vmStructField.address ? -1 : 0;
    }
  }
}
