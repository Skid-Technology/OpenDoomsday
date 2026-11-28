package com.doomsdayclient.module.world.nuker;

import java.util.Comparator;

public final class NukerComparator1_14 implements Comparator {
  private final NukerMode1_14 nukerMode1_14;

  public NukerComparator1_14(NukerMode1_14 nukerMode1_142) {
    super();
    this.nukerMode1_14 = nukerMode1_142;
  }

  @Override
  public final int compare(Object value, Object value2) {
    return this.nukerMode1_14.createInt(value, value2);
  }
}
