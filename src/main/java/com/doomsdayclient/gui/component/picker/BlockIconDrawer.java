package com.doomsdayclient.gui.component.picker;

public final class BlockIconDrawer implements EntityIconRenderer {
  private BlockIconDrawerBase blockIconDrawerBase;

  @Override
  public final boolean matchesObject(Object value) {
    if (this.blockIconDrawerBase == null) {
      this.blockIconDrawerBase = BlockIconDrawerBase.getBlockIconDrawerBas();
    }

    return ((this.blockIconDrawerBase == null) || (this.blockIconDrawerBase.matchesObject(value)));
  }
}
