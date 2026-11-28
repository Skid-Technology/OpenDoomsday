package com.doomsdayclient.gui.component.picker;

public final class ItemIconDrawer implements EntityIconRenderer {
  private ItemIconDrawerBase itemIconDrawerBase;

  @Override
  public final boolean matchesObject(Object value) {
    if (this.itemIconDrawerBase == null) {
      this.itemIconDrawerBase = ItemIconDrawerBase.getItemIconDrawerBase();
    }

    return ((this.itemIconDrawerBase == null) || (this.itemIconDrawerBase.matchesObject(value)));
  }
}
