package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSWA;

public class BlockStateMatcher1_13 extends BlockStateMatcher {
  public final MC_CLASSWA mcWA;

  public BlockStateMatcher1_13(String text, MC_CLASSWA mcWA2) {
    super(text);
    this.mcWA = mcWA2;
  }

  @Override
  public int hashCode() {
    return (31 + (this.mcWA == null ? 0 : this.mcWA.hashCode())) * 31
        + (super.string == null ? 0 : super.string.hashCode());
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
      BlockStateMatcher1_13 other = (BlockStateMatcher1_13) other2;
      if (this.mcWA == null) {
        if (other.mcWA != null) {
          return false;
        }
      } else if (!this.mcWA.equals(other.mcWA)) {
        return false;
      }

      if (super.string == null) {
        if (other.string != null) {
          return false;
        }
      } else if (!super.string.equals(other.string)) {
        return false;
      }

      return true;
    }
  }

  public String getString() {
    return super.string;
  }
}
