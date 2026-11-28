package com.doomsdayclient.gui.component.picker;

public final class EntityIconDrawer implements EntityIconRenderer {
  private EntityIconDrawerBase entityIconDrawerBase;

  @Override
  public final boolean matchesObject(Object value) {
    if (this.entityIconDrawerBase == null) {
      this.entityIconDrawerBase = EntityIconDrawerBase.getEntityIconDrawerBa();
    }

    return ((this.entityIconDrawerBase == null)
        || (this.entityIconDrawerBase.matchesObject(value)));
  }
}
