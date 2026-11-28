package com.doomsdayclient.module.world.worldtime;

import java.util.Comparator;

public final class WorldTimeComparator implements Comparator {
  private final WorldTimeMode worldTimeMode;

  public WorldTimeComparator(WorldTimeMode worldTimeMode2) {
    super();
    this.worldTimeMode = worldTimeMode2;
  }

  @Override
  public final int compare(Object value, Object value2) {
    return this.worldTimeMode.createInt(value, value2);
  }
}
