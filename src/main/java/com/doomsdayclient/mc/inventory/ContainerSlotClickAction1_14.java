package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBC;
import net.minecraft.obf.MC_CLASSaD;
import net.minecraft.obf.MC_CLASSpA;

public class ContainerSlotClickAction1_14 extends ContainerSlotClickAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSpA mcpA;
  public boolean enabled;
  public long handle;
  public MC_CLASSBC mcBC;
  public MC_CLASSBC mcBC2;
  public boolean active;
  public int capacity;

  public int getInt() {
    int total = this.mcAA.MC_FIELDFA.MC_FIELDqC.MC_FIELDmE.size();
    total += -1;

    for (int index2 = 9; index2 < total; index2++) {
      if (!this.mcAA.MC_FIELDFA.MC_FIELDqC.MC_METHODWD(index2).MC_METHODNH()) {
        return index2;
      }
    }

    return -1;
  }

  @Override
  public boolean isValid() {
    if (this.mcpA != null) {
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
      if (this.mcpA != null) {
        if (this.enabled) {
          this.mcAA.MC_FIELDnA.MC_METHODJH(0, -999, 0, MC_CLASSaD.MC_FIELDnE, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
          this.mcpA = null;
          this.mcBC = null;
        } else {
          if (this.mcBC != null) {
            this.mcAA.MC_FIELDnA.MC_METHODJH(
                0, this.mcBC2.MC_FIELD4G, 0, MC_CLASSaD.MC_FIELDnE, this.mcAA.MC_FIELDFA);
            this.capacity = this.capacity + super.index;
            if (this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_METHODKH().MC_METHODZF()) {
              this.mcpA = null;
              this.mcBC2 = null;
              this.mcBC = null;
            } else {
              this.mcpA = this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_METHODKH();
              this.mcBC2 = this.mcBC;
              this.mcBC = null;
            }

            return false;
          }

          if (this.mcBC2 == null) {
            return false;
          }

          int intValue = this.getInt();
          if (this.mcBC2.MC_METHODXD().MC_METHODZF()) {
            this.mcAA.MC_FIELDnA.MC_METHODJH(
                0, this.mcBC2.MC_FIELD4G, 0, MC_CLASSaD.MC_FIELDnE, this.mcAA.MC_FIELDFA);
            this.capacity = this.capacity + super.index;
            this.mcBC = null;
            this.mcBC2 = null;
            this.mcpA = null;
            return false;
          }

          if (intValue != -1) {
            this.mcAA.MC_FIELDnA.MC_METHODJH(
                0, intValue, 0, MC_CLASSaD.MC_FIELDnE, this.mcAA.MC_FIELDFA);
            this.capacity = this.capacity + super.index;
            this.mcBC = null;
            this.mcBC2 = null;
            this.mcpA = null;
            return false;
          }

          this.mcAA.MC_FIELDnA.MC_METHODJH(
              0, this.mcBC2.MC_FIELD4G, 0, MC_CLASSaD.MC_FIELDnE, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
          if (this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_METHODKH().MC_METHODZF()) {
            this.mcpA = null;
          } else {
            this.mcpA = this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_METHODKH();
            this.enabled = true;
          }
        }

        this.mcBC2 = null;
        return false;
      } else if (this.active) {
        return false;
      } else {
        if (super.size >= 36 && super.size <= 44) {
          this.mcAA.MC_FIELDnA.MC_METHODJH(
              0, super.count, super.size - 36, MC_CLASSaD.MC_FIELDpE, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
        } else if (super.count >= 36 && super.count <= 44) {
          this.mcAA.MC_FIELDnA.MC_METHODJH(
              0, super.size, super.count - 36, MC_CLASSaD.MC_FIELDpE, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
        } else {
          this.mcpA =
              this.mcAA.MC_FIELDFA.MC_FIELDqC.MC_METHODWD(super.count).MC_METHODXD().MC_METHODnJ();
          this.mcBC = this.mcAA.MC_FIELDFA.MC_FIELDqC.MC_METHODWD(super.count);
          this.mcBC2 = this.mcAA.MC_FIELDFA.MC_FIELDqC.MC_METHODWD(super.size);
          this.mcAA.MC_FIELDnA.MC_METHODJH(
              0, super.count, 0, MC_CLASSaD.MC_FIELDnE, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
        }

        this.active = true;
        return false;
      }
    }
  }
}
