package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;

public class InventoryClickTransaction {
  public final int index;
  public final int count;
  public final int size;
  public final int length;
  private Object object;
  private long address;

  public InventoryClickTransaction(int index2, int count2, int size2, int length2, Object object2) {
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.length = length2;
    this.object = object2;
    this.address = DoomsDay.getLong();
  }

  public final boolean matchesInt(int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.index != intValue) {
      return false;
    } else if (this.count != intValue2) {
      return false;
    } else if (this.size != intValue3) {
      return false;
    } else {
      return (!(this.length != intValue4));
    }
  }
}
