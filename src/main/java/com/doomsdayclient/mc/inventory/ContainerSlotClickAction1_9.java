package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSoC;
import net.minecraft.obf.MC_CLASSuB;

public class ContainerSlotClickAction1_9 extends ContainerSlotClickAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSaA mcaA;
  public boolean enabled;
  public long handle;
  public MC_CLASSuB mcuB;
  public MC_CLASSuB mcuB2;
  public boolean active;
  public int capacity;

  public int getInt() {
    int total = this.mcAA.MC_FIELDDA.MC_FIELDXC.MC_FIELDFE.size();
    total += -1;

    for (int index2 = 9; index2 < total; index2++) {
      if (!this.mcAA.MC_FIELDDA.MC_FIELDXC.MC_METHOD7C(index2).MC_METHODyF()) {
        return index2;
      }
    }

    return -1;
  }

  @Override
  public boolean isValid() {
    if (this.mcaA != null) {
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
      if (this.mcaA != null) {
        if (this.enabled) {
          this.mcAA.MC_FIELDkA.MC_METHODkF(0, -999, 0, MC_CLASSoC.MC_FIELDwF, this.mcAA.MC_FIELDDA);
          this.capacity = this.capacity + super.index;
          this.mcaA = null;
          this.mcuB = null;
        } else {
          if (this.mcuB != null) {
            if (this.mcuB2 != null) {
              this.mcAA.MC_FIELDkA.MC_METHODkF(
                  0, this.mcuB2.MC_FIELDcF, 0, MC_CLASSoC.MC_FIELDwF, this.mcAA.MC_FIELDDA);
            } else {
              ClientLog.setProtectedCharSeque(StringTable.STR_ERROR_PICKUPFROMSLOT_IS_NULL);
            }

            this.capacity = this.capacity + super.index;
            if (super.minecraftBridge.minecraftGameBridge.matchesObject8(
                this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODxF())) {
              this.mcaA = null;
              this.mcuB2 = null;
              this.mcuB = null;
            } else {
              this.mcaA = this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODxF();
              this.mcuB2 = this.mcuB;
              this.mcuB = null;
            }

            return false;
          }

          if (this.mcuB2 == null) {
            return false;
          }

          int intValue = this.getInt();
          if (super.minecraftBridge.minecraftGameBridge.matchesObject8(this.mcuB2.MC_METHOD8C())) {
            this.mcAA.MC_FIELDkA.MC_METHODkF(
                0, this.mcuB2.MC_FIELDcF, 0, MC_CLASSoC.MC_FIELDwF, this.mcAA.MC_FIELDDA);
            this.capacity = this.capacity + super.index;
            this.mcuB = null;
            this.mcuB2 = null;
            this.mcaA = null;
            return false;
          }

          if (intValue != -1) {
            this.mcAA.MC_FIELDkA.MC_METHODkF(
                0, intValue, 0, MC_CLASSoC.MC_FIELDwF, this.mcAA.MC_FIELDDA);
            this.capacity = this.capacity + super.index;
            this.mcuB = null;
            this.mcuB2 = null;
            this.mcaA = null;
            return false;
          }

          this.mcAA.MC_FIELDkA.MC_METHODkF(
              0, this.mcuB2.MC_FIELDcF, 0, MC_CLASSoC.MC_FIELDwF, this.mcAA.MC_FIELDDA);
          this.capacity = this.capacity + super.index;
          if (super.minecraftBridge.minecraftGameBridge.matchesObject8(
              this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODxF())) {
            this.mcaA = null;
          } else {
            this.mcaA = this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_METHODxF();
            this.enabled = true;
          }
        }

        this.mcuB2 = null;
        return false;
      } else if (this.active) {
        return false;
      } else {
        if (super.size >= 36 && super.size <= 44) {
          this.mcAA.MC_FIELDkA.MC_METHODkF(
              0, super.count, super.size - 36, MC_CLASSoC.MC_FIELD1F, this.mcAA.MC_FIELDDA);
          this.capacity = this.capacity + super.index;
        } else if (super.count >= 36 && super.count <= 44) {
          this.mcAA.MC_FIELDkA.MC_METHODkF(
              0, super.size, super.count - 36, MC_CLASSoC.MC_FIELD1F, this.mcAA.MC_FIELDDA);
          this.capacity = this.capacity + super.index;
        } else {
          this.mcaA =
              this.mcAA.MC_FIELDDA.MC_FIELDXC.MC_METHOD7C(super.count).MC_METHOD8C().MC_METHODSH();
          this.mcuB = this.mcAA.MC_FIELDDA.MC_FIELDXC.MC_METHOD7C(super.count);
          this.mcuB2 = this.mcAA.MC_FIELDDA.MC_FIELDXC.MC_METHOD7C(super.size);
          this.mcAA.MC_FIELDkA.MC_METHODkF(
              0, super.count, 0, MC_CLASSoC.MC_FIELDwF, this.mcAA.MC_FIELDDA);
          this.capacity = this.capacity + super.index;
        }

        this.active = true;
        return false;
      }
    }
  }
}
