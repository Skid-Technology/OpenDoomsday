package com.doomsdayclient.module.player.cheststealer;

import java.util.Comparator;

public final class ChestStealerComparator1_13 implements Comparator {
  private final ChestStealerMode1_13 chestStealerMode1_13;

  public ChestStealerComparator1_13(ChestStealerMode1_13 chestStealerMode1_132) {
    super();
    this.chestStealerMode1_13 = chestStealerMode1_132;
  }

  @Override
  public final int compare(Object value, Object value2) {
    return ChestStealerMode1_13.createInt(this.chestStealerMode1_13, value, value2);
  }
}
