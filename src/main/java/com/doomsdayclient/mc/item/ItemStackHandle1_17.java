package com.doomsdayclient.mc.item;

import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS_A;

public class ItemStackHandle1_17 {
  public final MC_CLASS6C mc6C;
  public final Object object;

  public ItemStackHandle1_17(MC_CLASS_A itemStack) {
    this.mc6C = itemStack.MC_METHODlB();
    this.object = MinecraftGameBridge.getObject18(itemStack);
  }

  @Override
  public int hashCode() {
    return (31 + (this.object == null ? 0 : this.object.hashCode())) * 31
        + (this.mc6C == null ? 0 : this.mc6C.hashCode());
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
      ItemStackHandle1_17 other = (ItemStackHandle1_17) other2;
      if (this.object == null) {
        if (other.object != null) {
          return false;
        }
      } else if (!this.object.equals(other.object)) {
        return false;
      }

      if (this.mc6C == null) {
        if (other.mc6C != null) {
          return false;
        }
      } else if (!this.mc6C.equals(other.mc6C)) {
        return false;
      }

      return true;
    }
  }
}
