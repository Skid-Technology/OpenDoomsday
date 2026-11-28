package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSkA;

public class HotbarSelectAction1_14 extends HotbarSelectAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public int size;
  private int length;
  public int capacity;
  public long handle;

  @Override
  public boolean isValid() {
    if (super.address == 0L) {
      return false;
    } else if (this.length != -1) {
      return false;
    } else {
      return (DoomsDay.getLong() - super.address > this.size);
    }
  }

  @Override
  public boolean isActive() {
    if (DoomsDay.getLong() - this.handle <= super.index && super.index > 50) {
      return false;
    } else {
      this.handle = DoomsDay.getLong();
      if (this.mcAA.MC_FIELDFA != null && this.mcAA.MC_FIELDjA != null) {
        if (this.length == 0) {
          this.capacity = this.getInt();
          this.setInt(super.count);
          this.execute();
          this.mcAA.MC_FIELDFA.MC_METHODMH();
          this.length = 1;
          this.size = this.size + super.index;
        } else if (this.length == 1) {
          this.mcAA.MC_FIELDFA.MC_FIELDqA.MC_METHODFB(
              new MC_CLASSBB(MC_CLASSCB.MC_FIELDkH, MC_CLASSkA.MC_FIELDlH, MC_CLASSDB.MC_FIELDmC));
          this.length = 2;
          this.size = this.size + super.index;
        } else if (this.length == 2) {
          this.setInt(this.capacity);
          this.execute();
          this.mcAA.MC_FIELDFA.MC_METHODMH();
          this.length = -1;
          this.size = this.size + super.index;
        }

        return false;
      } else {
        return false;
      }
    }
  }
}
