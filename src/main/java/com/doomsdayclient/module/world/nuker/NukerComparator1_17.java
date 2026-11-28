package com.doomsdayclient.module.world.nuker;

import java.util.Comparator;

public final class NukerComparator1_17 implements Comparator {
  private final NukerMode1_17 nukerMode1_17;

  public NukerComparator1_17(NukerMode1_17 nukerMode1_172) {
    super();
    this.nukerMode1_17 = nukerMode1_172;
  }

  @Override
  public final int compare(Object value, Object value2) {
    return this.nukerMode1_17.createInt(value, value2);
  }
}
