package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASS8A;

public class BlockStateMatcherLegacy {
  public final String string;
  public final MC_CLASS8A mc8A;
  public final String string2;
  public final int index;

  public BlockStateMatcherLegacy(MC_CLASS8A mc8A2, int index2, String string3, String string22) {
    this.mc8A = mc8A2;
    this.index = index2;
    this.string = string3;
    this.string2 = string22;
  }

  @Override
  public int hashCode() {
    return (31 + (this.mc8A == null ? 0 : this.mc8A.hashCode())) * 31 + this.index;
  }

  @Override
  public boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      BlockStateMatcherLegacy other = (BlockStateMatcherLegacy) other2;
      if (this.mc8A == null) {
        if (other.mc8A != null) {
          return false;
        }
      } else if (!this.mc8A.equals(other.mc8A)) {
        return false;
      }

      return (!(this.index != other.index));
    }
  }

  public String getString() {
    String string3;
    if (this.mc8A != null) {
      string3 = this.mc8A.MC_METHODzB().substring(5);
    } else {
      string3 = this.string;
    }

    if (this.string2 != null) {
      string3 = string3 + ':' + this.string2;
    }

    return string3;
  }
}
