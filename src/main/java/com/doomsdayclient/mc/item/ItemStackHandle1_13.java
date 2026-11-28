package com.doomsdayclient.mc.item;

import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSmA;

public class ItemStackHandle1_13 {
  public final MC_CLASS0A mc0A;
  public final Object object;

  public ItemStackHandle1_13(MC_CLASSmA itemStack) {
    this.mc0A = itemStack.MC_METHODXB();
    this.object = itemStack.MC_METHODzE();
  }

  @Override
  public int hashCode() {
    return (31 + (this.object == null ? 0 : this.object.hashCode())) * 31
        + (this.mc0A == null ? 0 : this.mc0A.hashCode());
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
      ItemStackHandle1_13 other = (ItemStackHandle1_13) other2;
      if (this.object == null) {
        if (other.object != null) {
          return false;
        }
      } else if (!this.object.equals(other.object)) {
        return false;
      }

      if (this.mc0A == null) {
        if (other.mc0A != null) {
          return false;
        }
      } else if (!this.mc0A.equals(other.mc0A)) {
        return false;
      }

      return true;
    }
  }
}
