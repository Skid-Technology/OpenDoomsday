package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSmA;

public class ContainerSlotClickAction1_8_9 extends ContainerSlotClickAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSNA mcNA;
  public boolean enabled;
  public long handle;
  public MC_CLASSmA mcmA;
  public MC_CLASSmA mcmA2;
  public boolean active;
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public static final int SIZE = 2;
  public int capacity;

  public int getInt() {
    int total = this.mcAA.MC_FIELDFA.MC_FIELDlA.MC_FIELDxB.size();
    total += -1;

    for (int index2 = 9; index2 < total; index2++) {
      if (!this.mcAA.MC_FIELDFA.MC_FIELDlA.MC_METHODcA(index2).MC_METHODLC()) {
        return index2;
      }
    }

    return -1;
  }

  @Override
  public boolean isValid() {
    if (this.mcNA != null) {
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
      if (this.mcNA != null) {
        if (this.enabled) {
          this.mcAA.MC_FIELDKA.MC_METHOD1B(0, -999, 0, 0, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
          this.mcNA = null;
          this.mcmA = null;
        } else {
          if (this.mcmA != null) {
            this.mcAA.MC_FIELDKA.MC_METHOD1B(0, this.mcmA2.MC_FIELDyB, 0, 0, this.mcAA.MC_FIELDFA);
            this.capacity = this.capacity + super.index;
            if (super.minecraftBridge.minecraftGameBridge.matchesObject8(
                this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODMC())) {
              this.mcNA = null;
              this.mcmA2 = null;
              this.mcmA = null;
            } else {
              this.mcNA = this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODMC();
              this.mcmA2 = this.mcmA;
              this.mcmA = null;
            }

            return false;
          }

          if (this.mcmA2 == null) {
            return false;
          }

          int intValue = this.getInt();
          if (super.minecraftBridge.minecraftGameBridge.matchesObject8(this.mcmA2.MC_METHODdA())) {
            this.mcAA.MC_FIELDKA.MC_METHOD1B(0, this.mcmA2.MC_FIELDyB, 0, 0, this.mcAA.MC_FIELDFA);
            this.capacity = this.capacity + super.index;
            this.mcmA = null;
            this.mcmA2 = null;
            this.mcNA = null;
            return false;
          }

          if (intValue != -1) {
            this.mcAA.MC_FIELDKA.MC_METHOD1B(0, intValue, 0, 0, this.mcAA.MC_FIELDFA);
            this.capacity = this.capacity + super.index;
            this.mcmA = null;
            this.mcmA2 = null;
            this.mcNA = null;
            return false;
          }

          this.mcAA.MC_FIELDKA.MC_METHOD1B(0, this.mcmA2.MC_FIELDyB, 0, 0, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
          if (super.minecraftBridge.minecraftGameBridge.matchesObject8(
              this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODMC())) {
            this.mcNA = null;
          } else {
            this.mcNA = this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_METHODMC();
            this.enabled = true;
          }
        }

        this.mcmA2 = null;
        return false;
      } else if (this.active) {
        return false;
      } else {
        if (super.size >= 36 && super.size <= 44) {
          this.mcAA.MC_FIELDKA.MC_METHOD1B(
              0, super.count, super.size - 36, 2, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
        } else if (super.count >= 36 && super.count <= 44) {
          this.mcAA.MC_FIELDKA.MC_METHOD1B(
              0, super.size, super.count - 36, 2, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
        } else {
          this.mcNA =
              this.mcAA.MC_FIELDFA.MC_FIELDlA.MC_METHODcA(super.count).MC_METHODdA().MC_METHODNC();
          this.mcmA = this.mcAA.MC_FIELDFA.MC_FIELDlA.MC_METHODcA(super.count);
          this.mcmA2 = this.mcAA.MC_FIELDFA.MC_FIELDlA.MC_METHODcA(super.size);
          this.mcAA.MC_FIELDKA.MC_METHOD1B(0, super.count, 0, 0, this.mcAA.MC_FIELDFA);
          this.capacity = this.capacity + super.index;
        }

        this.active = true;
        return false;
      }
    }
  }
}
