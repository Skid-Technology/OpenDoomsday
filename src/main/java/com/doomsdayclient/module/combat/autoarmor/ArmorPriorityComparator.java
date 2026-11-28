package com.doomsdayclient.module.combat.autoarmor;

public class ArmorPriorityComparator {
  public ArmorPieceEntry armorPieceEntry;
  public ArmorPieceEntry armorPieceEntry2;
  public float x;
  public float y;
  public float z;

  public final void update() {
    if (this.armorPieceEntry2 == null) {
      this.x = this.armorPieceEntry.x;
      this.y = this.armorPieceEntry.y;
      this.y = this.armorPieceEntry.z;
    } else {
      this.x = this.armorPieceEntry.x - this.armorPieceEntry2.x;
      this.y = this.armorPieceEntry.y - this.armorPieceEntry2.y;
      this.z = this.armorPieceEntry2.z - this.armorPieceEntry.z;
    }
  }

  public final boolean isActive() {
    if (this.armorPieceEntry != null && this.armorPieceEntry2 != null) {
      if (this.armorPieceEntry.index == this.armorPieceEntry2.index) {
        return true;
      }

      if (this.armorPieceEntry.x == this.armorPieceEntry2.x
          && this.armorPieceEntry.y == this.armorPieceEntry2.y
          && this.armorPieceEntry.z == this.armorPieceEntry2.z) {
        return true;
      }
    }

    return (this.armorPieceEntry == null && this.armorPieceEntry2 == null);
  }
}
