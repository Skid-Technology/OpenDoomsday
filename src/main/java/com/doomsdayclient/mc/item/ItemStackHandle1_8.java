package com.doomsdayclient.mc.item;

import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;

public class ItemStackHandle1_8 {
  public final MC_CLASSbA mcbA;
  public final Object object;

  public ItemStackHandle1_8(MC_CLASSaA itemStack) {
    this.mcbA = itemStack.MC_METHODvA();
    this.object = itemStack.MC_METHODtE();
  }

  @Override
  public int hashCode() {
    return (31 + (this.object == null ? 0 : this.object.hashCode())) * 31
        + (this.mcbA == null ? 0 : this.mcbA.hashCode());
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
      ItemStackHandle1_8 other = (ItemStackHandle1_8) other2;
      if (this.object == null) {
        if (other.object != null) {
          return false;
        }
      } else if (!this.object.equals(other.object)) {
        return false;
      }

      if (this.mcbA == null) {
        if (other.mcbA != null) {
          return false;
        }
      } else if (!this.mcbA.equals(other.mcbA)) {
        return false;
      }

      return true;
    }
  }
}
