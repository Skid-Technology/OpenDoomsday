package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSmA;

public class ContainerSlotClickAction1_13 extends ContainerSlotClickAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSmA mcmA;
  public boolean enabled;
  public long handle;
  public MC_CLASS7B mc7B;
  public MC_CLASS7B mc7B2;
  public boolean active;
  public int capacity;

  public int getInt() {
    int total = this.mcAA.MC_FIELDAA.MC_FIELDjC.MC_FIELDLE.size();
    total += -1;

    for (int index2 = 9; index2 < total; index2++) {
      if (!this.mcAA.MC_FIELDAA.MC_FIELDjC.MC_METHODKD(index2).MC_METHODIG()) {
        return index2;
      }
    }

    return -1;
  }

  @Override
  public boolean isValid() {
    if (this.mcmA != null) {
      return false;
    } else if (super.address == 0L) {
      return false;
    } else {
      return (DoomsDay.getLong() - super.address > this.capacity);
    }
  }

  @Override
  public boolean isActive() {
    if (DoomsDay.getLong() - this.handle <= super.index && super.index > 50) {
      return false;
    } else {
      this.handle = DoomsDay.getLong();
      if (this.mcmA != null) {
        if (this.enabled) {
          this.mcAA.MC_FIELDnA.MC_METHODEG(0, -999, 0, MC_CLASS9C.MC_FIELDME, this.mcAA.MC_FIELDAA);
          this.capacity = this.capacity + super.index;
          this.mcmA = null;
          this.mc7B = null;
        } else {
          if (this.mc7B != null) {
            this.mcAA.MC_FIELDnA.MC_METHODEG(
                0, this.mc7B2.MC_FIELD8F, 0, MC_CLASS9C.MC_FIELDME, this.mcAA.MC_FIELDAA);
            this.capacity = this.capacity + super.index;
            if (this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODFG().MC_METHODpE()) {
              this.mcmA = null;
              this.mc7B2 = null;
              this.mc7B = null;
            } else {
              this.mcmA = this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODFG();
              this.mc7B2 = this.mc7B;
              this.mc7B = null;
            }

            return false;
          }

          if (this.mc7B2 == null) {
            return false;
          }

          int intValue = this.getInt();
          if (this.mc7B2.MC_METHODLD().MC_METHODpE()) {
            this.mcAA.MC_FIELDnA.MC_METHODEG(
                0, this.mc7B2.MC_FIELD8F, 0, MC_CLASS9C.MC_FIELDME, this.mcAA.MC_FIELDAA);
            this.capacity = this.capacity + super.index;
            this.mc7B = null;
            this.mc7B2 = null;
            this.mcmA = null;
            return false;
          }

          if (intValue != -1) {
            this.mcAA.MC_FIELDnA.MC_METHODEG(
                0, intValue, 0, MC_CLASS9C.MC_FIELDME, this.mcAA.MC_FIELDAA);
            this.capacity = this.capacity + super.index;
            this.mc7B = null;
            this.mc7B2 = null;
            this.mcmA = null;
            return false;
          }

          this.mcAA.MC_FIELDnA.MC_METHODEG(
              0, this.mc7B2.MC_FIELD8F, 0, MC_CLASS9C.MC_FIELDME, this.mcAA.MC_FIELDAA);
          this.capacity = this.capacity + super.index;
          if (this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODFG().MC_METHODpE()) {
            this.mcmA = null;
          } else {
            this.mcmA = this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_METHODFG();
            this.enabled = true;
          }
        }

        this.mc7B2 = null;
        return false;
      } else if (this.active) {
        return false;
      } else {
        if (super.size >= 36 && super.size <= 44) {
          this.mcAA.MC_FIELDnA.MC_METHODEG(
              0, super.count, super.size - 36, MC_CLASS9C.MC_FIELDOE, this.mcAA.MC_FIELDAA);
          this.capacity = this.capacity + super.index;
        } else if (super.count >= 36 && super.count <= 44) {
          this.mcAA.MC_FIELDnA.MC_METHODEG(
              0, super.size, super.count - 36, MC_CLASS9C.MC_FIELDOE, this.mcAA.MC_FIELDAA);
          this.capacity = this.capacity + super.index;
        } else {
          this.mcmA =
              this.mcAA.MC_FIELDAA.MC_FIELDjC.MC_METHODKD(super.count).MC_METHODLD().MC_METHODvH();
          this.mc7B = this.mcAA.MC_FIELDAA.MC_FIELDjC.MC_METHODKD(super.count);
          this.mc7B2 = this.mcAA.MC_FIELDAA.MC_FIELDjC.MC_METHODKD(super.size);
          this.mcAA.MC_FIELDnA.MC_METHODEG(
              0, super.count, 0, MC_CLASS9C.MC_FIELDME, this.mcAA.MC_FIELDAA);
          this.capacity = this.capacity + super.index;
        }

        this.active = true;
        return false;
      }
    }
  }
}
