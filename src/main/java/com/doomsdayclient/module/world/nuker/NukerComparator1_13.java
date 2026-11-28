package com.doomsdayclient.module.world.nuker;

import java.util.Comparator;

public final class NukerComparator1_13 implements Comparator {
  private final NukerMode1_13 nukerMode1_13;

  public NukerComparator1_13(NukerMode1_13 nukerMode1_132) {
    super();
    this.nukerMode1_13 = nukerMode1_132;
  }

  @Override
  public final int compare(Object value, Object value2) {
    return this.nukerMode1_13.createInt(value, value2);
  }
}
