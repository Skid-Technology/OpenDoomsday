package com.doomsdayclient.mc.item;

import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSpA;

public class ItemStackHandle1_14 {
  public final MC_CLASS_A mc_A;
  public final Object object;

  public ItemStackHandle1_14(Object itemStack) {
    MC_CLASSpA itemStack2 = (MC_CLASSpA) itemStack;
    this.mc_A = itemStack2.MC_METHODVB();
    this.object = itemStack2.MC_METHODkF();
  }

  @Override
  public int hashCode() {
    return (31 + (this.object == null ? 0 : this.object.hashCode())) * 31
        + (this.mc_A == null ? 0 : this.mc_A.hashCode());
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
      ItemStackHandle1_14 other = (ItemStackHandle1_14) other2;
      if (this.object == null) {
        if (other.object != null) {
          return false;
        }
      } else if (!this.object.equals(other.object)) {
        return false;
      }

      if (this.mc_A == null) {
        if (other.mc_A != null) {
          return false;
        }
      } else if (!this.mc_A.equals(other.mc_A)) {
        return false;
      }

      return true;
    }
  }
}
