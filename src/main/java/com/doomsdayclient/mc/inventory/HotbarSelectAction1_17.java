package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSlD;
import net.minecraft.obf.MC_CLASSmD;

public class HotbarSelectAction1_17 extends HotbarSelectAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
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
      if (this.mcAA.MC_FIELDWA != null && this.mcAA.MC_FIELDiB != null) {
        if (this.length == 0) {
          this.capacity = this.getInt();
          this.setInt(super.count);
          this.execute();
          this.mcAA.MC_FIELDWA.MC_METHODQC();
          this.length = 1;
          this.size = this.size + super.index;
        } else if (this.length == 1) {
          this.mcAA.MC_FIELDWA.MC_FIELD4A.MC_METHOD1B(
              new MC_CLASSlD(MC_CLASSmD.MC_FIELDMC, MC_CLASSMA.MC_FIELDNC, MC_CLASSaA.MC_FIELDFC));
          this.length = 2;
          this.size = this.size + super.index;
        } else if (this.length == 2) {
          this.setInt(this.capacity);
          this.execute();
          this.mcAA.MC_FIELDWA.MC_METHODQC();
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
