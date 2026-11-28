package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASS_A;

public class ContainerSlotClickAction1_17 extends ContainerSlotClickAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public MC_CLASS_A mc_A;
  public boolean enabled;
  public long handle;
  public MC_CLASSTC mcTC;
  public MC_CLASSTC mcTC2;
  public boolean active;
  public int capacity;

  public int getInt() {
    int total = this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_FIELD1B.MC_METHODOC();
    total += -1;

    for (int index2 = 9; index2 < total; index2++) {
      if (!this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_METHODSC(index2).MC_METHODTC()) {
        return index2;
      }
    }

    return -1;
  }

  @Override
  public boolean isValid() {
    if (this.mc_A != null) {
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
      if (this.mc_A != null) {
        if (this.enabled) {
          MC_CLASSBA player = this.mcAA.MC_FIELDWA;
          super.minecraftBridge.minecraftGameBridge.applyObject(
              null, new InventoryClickTransaction(0, -999, 0, 0, player));
          this.capacity = this.capacity + super.index;
          this.mc_A = null;
          this.mcTC = null;
        } else {
          if (this.mcTC != null) {
            MC_CLASSBA player2 = this.mcAA.MC_FIELDWA;
            int index2 = this.mcTC2.MC_FIELDLC;
            super.minecraftBridge.minecraftGameBridge.applyObject(
                null, new InventoryClickTransaction(0, index2, 0, 0, player2));
            this.capacity = this.capacity + super.index;
            if (this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_METHODPC().MC_METHODHC()) {
              this.mc_A = null;
              this.mcTC2 = null;
              this.mcTC = null;
            } else {
              this.mc_A = this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_METHODPC();
              this.mcTC2 = this.mcTC;
              this.mcTC = null;
            }

            return false;
          }

          if (this.mcTC2 == null) {
            return false;
          }

          int intValue = this.getInt();
          if (this.mcTC2.MC_METHODUC().MC_METHODHC()) {
            MC_CLASSBA player3 = this.mcAA.MC_FIELDWA;
            int index3 = this.mcTC2.MC_FIELDLC;
            super.minecraftBridge.minecraftGameBridge.applyObject(
                null, new InventoryClickTransaction(0, index3, 0, 0, player3));
            this.capacity = this.capacity + super.index;
            this.mcTC = null;
            this.mcTC2 = null;
            this.mc_A = null;
            return false;
          }

          if (intValue != -1) {
            MC_CLASSBA player4 = this.mcAA.MC_FIELDWA;
            super.minecraftBridge.minecraftGameBridge.applyObject(
                null, new InventoryClickTransaction(0, intValue, 0, 0, player4));
            this.capacity = this.capacity + super.index;
            this.mcTC = null;
            this.mcTC2 = null;
            this.mc_A = null;
            return false;
          }

          MC_CLASSBA player5 = this.mcAA.MC_FIELDWA;
          int index4 = this.mcTC2.MC_FIELDLC;
          super.minecraftBridge.minecraftGameBridge.applyObject(
              null, new InventoryClickTransaction(0, index4, 0, 0, player5));
          this.capacity = this.capacity + super.index;
          if (this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_METHODPC().MC_METHODHC()) {
            this.mc_A = null;
          } else {
            this.mc_A = this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_METHODPC();
            this.enabled = true;
          }
        }

        this.mcTC2 = null;
        return false;
      } else if (this.active) {
        return false;
      } else {
        if (super.size >= 36 && super.size <= 44) {
          int difference = super.size - 36;
          MC_CLASSBA player6 = this.mcAA.MC_FIELDWA;
          int intValue2 = difference;
          int count2 = super.count;
          super.minecraftBridge.minecraftGameBridge.applyObject(
              null, new InventoryClickTransaction(0, count2, intValue2, 2, player6));
          this.capacity = this.capacity + super.index;
        } else if (super.count >= 36 && super.count <= 44) {
          int difference2 = super.count - 36;
          MC_CLASSBA player7 = this.mcAA.MC_FIELDWA;

          int size2 = super.size;
          super.minecraftBridge.minecraftGameBridge.applyObject(
              null, new InventoryClickTransaction(0, size2, difference2, 2, player7));
          this.capacity = this.capacity + super.index;
        } else {
          this.mc_A =
              this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_METHODSC(super.count).MC_METHODUC().MC_METHODED();
          this.mcTC = this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_METHODSC(super.count);
          this.mcTC2 = this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_METHODSC(super.size);
          MC_CLASSBA player8 = this.mcAA.MC_FIELDWA;
          int count3 = super.count;
          super.minecraftBridge.minecraftGameBridge.applyObject(
              null, new InventoryClickTransaction(0, count3, 0, 0, player8));
          this.capacity = this.capacity + super.index;
        }

        this.active = true;
        return false;
      }
    }
  }
}
