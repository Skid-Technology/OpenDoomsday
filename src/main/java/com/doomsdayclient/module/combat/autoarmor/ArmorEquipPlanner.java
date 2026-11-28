package com.doomsdayclient.module.combat.autoarmor;

import com.doomsdayclient.module.combat.AutoArmor;
import java.util.ArrayList;

public class ArmorEquipPlanner {
  public final ArrayList arrayList = new ArrayList(4);
  private ArrayList arrayList2 = new ArrayList(4);
  private ArmorPieceEntry armorPieceEntry;
  private ArmorPieceEntry armorPieceEntry2;
  private ArmorPieceEntry armorPieceEntry3;
  private ArmorPieceEntry armorPieceEntry4;
  public float x;
  public float y;
  public float z;
  private AutoArmor autoArmor;

  public ArmorEquipPlanner(AutoArmor autoArmor2) {
    this.autoArmor = autoArmor2;
    this.arrayList.add(autoArmor2.getObject());
    this.arrayList.add(autoArmor2.getObject());
    this.arrayList.add(autoArmor2.getObject());
    this.arrayList.add(autoArmor2.getObject());
    this.arrayList2.add(autoArmor2.getObject());
    this.arrayList2.add(autoArmor2.getObject());
    this.arrayList2.add(autoArmor2.getObject());
    this.arrayList2.add(autoArmor2.getObject());
  }

  public final ArmorPieceEntry getArmorPieceEntry() {
    return this.armorPieceEntry;
  }

  public final void setArmorPieceEntry(ArmorPieceEntry armorPieceEntry5) {
    this.armorPieceEntry = armorPieceEntry5;
    this.arrayList.set(
        3, armorPieceEntry5 == null ? this.autoArmor.getObject() : armorPieceEntry5.object);
    this.arrayList2.set(
        3, armorPieceEntry5 == null ? this.autoArmor.getObject() : armorPieceEntry5.object);
  }

  public final ArmorPieceEntry getArmorPieceEntry2() {
    return this.armorPieceEntry2;
  }

  public final void applyArmorPieceEntry(ArmorPieceEntry armorPieceEntry22) {
    this.armorPieceEntry2 = armorPieceEntry22;
    this.arrayList.set(
        2, armorPieceEntry22 == null ? this.autoArmor.getObject() : armorPieceEntry22.object);
  }

  public final ArmorPieceEntry getArmorPieceEntry3() {
    return this.armorPieceEntry3;
  }

  public final void onArmorPieceEntry(ArmorPieceEntry armorPieceEntry32) {
    this.armorPieceEntry3 = armorPieceEntry32;
    this.arrayList.set(
        1, armorPieceEntry32 == null ? this.autoArmor.getObject() : armorPieceEntry32.object);
    this.arrayList2.set(
        1, armorPieceEntry32 == null ? this.autoArmor.getObject() : armorPieceEntry32.object);
  }

  public final ArmorPieceEntry getArmorPieceEntry4() {
    return this.armorPieceEntry4;
  }

  public final void writeArmorPieceEntry(ArmorPieceEntry armorPieceEntry42) {
    this.armorPieceEntry4 = armorPieceEntry42;
    this.arrayList.set(
        0, armorPieceEntry42 == null ? this.autoArmor.getObject() : armorPieceEntry42.object);
    this.arrayList2.set(
        0, armorPieceEntry42 == null ? this.autoArmor.getObject() : armorPieceEntry42.object);
  }

  private boolean matchesInt(int intValue) {
    return (intValue >= 36 && intValue <= 44);
  }

  public final int getInt() {
    int count = 0;
    if (this.armorPieceEntry != null && this.matchesInt(this.armorPieceEntry.index)) {
      count = 1;
    }

    if (this.armorPieceEntry2 != null && this.matchesInt(this.armorPieceEntry2.index)) {
      count++;
    }

    if (this.armorPieceEntry3 != null && this.matchesInt(this.armorPieceEntry3.index)) {
      count++;
    }

    if (this.armorPieceEntry4 != null && this.matchesInt(this.armorPieceEntry4.index)) {
      count++;
    }

    return count;
  }
}
