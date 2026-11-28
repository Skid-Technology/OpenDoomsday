package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASS.A;

public class BlockStateMatcher1_14 extends BlockStateMatcher {
  public final A a;

  public BlockStateMatcher1_14(String text, A a2) {
    super(text);
    this.a = a2;
  }

  @Override
  public int hashCode() {
    return (31 + (this.a == null ? 0 : this.a.hashCode())) * 31
        + (super.string == null ? 0 : super.string.hashCode());
  }

  @Override
  public boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (!(other2 instanceof BlockStateMatcher1_14)) {
      return false;
    } else {
      BlockStateMatcher1_14 other = (BlockStateMatcher1_14) other2;
      if (this.a == null) {
        if (other.a != null) {
          return false;
        }
      } else if (!this.a.equals(other.a)) {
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
