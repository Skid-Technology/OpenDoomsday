package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSoA;

public class HotbarSelectAction1_9 extends HotbarSelectAction {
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
      if (this.mcAA.MC_FIELDDA != null && this.mcAA.MC_FIELDlA != null) {
        if (this.length == 0) {
          this.capacity = this.getInt();
          this.setInt(super.count);
          this.execute();
          this.mcAA.MC_FIELDDA.MC_METHODnF();
          this.length = 1;
          this.size = this.size + super.index;
        } else if (this.length == 1) {
          this.mcAA.MC_FIELDDA.MC_FIELDjA.MC_METHODwA(
              new MC_CLASS0A(A.MC_FIELD6F, MC_CLASSoA.MC_FIELD7F, MC_CLASS_A.MC_FIELDdC));
          this.length = 2;
          this.size = this.size + super.index;
        } else if (this.length == 2) {
          this.setInt(this.capacity);
          this.execute();
          this.mcAA.MC_FIELDDA.MC_METHODnF();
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
