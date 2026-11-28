package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSaB;

public class BlockStateMatcher1_17 extends BlockStateMatcher {
  public final MC_CLASSaB mcaB;

  public BlockStateMatcher1_17(String text, MC_CLASSaB mcaB2) {
    super(text);
    this.mcaB = mcaB2;
  }

  @Override
  public int hashCode() {
    return (31 + (this.mcaB == null ? 0 : this.mcaB.hashCode())) * 31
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
      BlockStateMatcher1_17 other = (BlockStateMatcher1_17) other2;
      if (this.mcaB == null) {
        if (other.mcaB != null) {
          return false;
        }
      } else if (!this.mcaB.equals(other.mcaB)) {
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
