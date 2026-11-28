package com.doomsdayclient.mc.block;

import com.doomsdayclient.text.ProtectedString;

public final class BlockPresetEntry {
  public final ProtectedString protectedString;
  public final int index;

  public BlockPresetEntry(ProtectedString protectedString2, int index2) {
    this.protectedString = protectedString2;
    this.index = index2;
  }

  @Override
  public final int hashCode() {
    return (31 + this.index) * 31
        + (this.protectedString == null ? 0 : this.protectedString.hashCode());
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
      BlockPresetEntry other = (BlockPresetEntry) other2;
      if (this.index != other.index) {
        return false;
      } else {
        if (this.protectedString == null) {
          if (other.protectedString != null) {
            return false;
          }
        } else if (!this.protectedString.matchesProtectedCharSeque(other.protectedString)) {
          return false;
        }

        return true;
      }
    }
  }
}
