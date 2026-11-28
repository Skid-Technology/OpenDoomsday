package com.doomsdayclient.mc.item;

import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;

public class ItemEntryKey1_8 {
  public MC_CLASSbA mcbA;
  public int index;

  public ItemEntryKey1_8(MC_CLASSaA itemStack) {
    this(itemStack.MC_METHODvA(), itemStack.MC_METHODXD());
  }

  public ItemEntryKey1_8(MC_CLASSbA mcbA2, int index2) {
    this.mcbA = mcbA2;
    this.index = index2;
  }

  public ItemEntryKey1_8() {}

  public ItemEntryKey1_8 appendMcaA(MC_CLASSaA itemStack) {
    this.mcbA = itemStack.MC_METHODvA();
    if (itemStack.MC_METHODvF()) {
      this.index = 0;
    } else {
      this.index = itemStack.MC_METHODXD();
    }

    return this;
  }

  @Override
  public int hashCode() {
    return (31 + (this.mcbA == null ? 0 : this.mcbA.hashCode())) * 31 + this.index;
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
      ItemEntryKey1_8 other = (ItemEntryKey1_8) other2;
      if (this.mcbA == null) {
        if (other.mcbA != null) {
          return false;
        }
      } else if (!this.mcbA.equals(other.mcbA)) {
        return false;
      }

      return (!(this.index != other.index));
    }
  }
}
