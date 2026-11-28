package com.doomsdayclient.module.player.cheststealer;

import java.util.Comparator;

public final class ChestStealerComparator1_14 implements Comparator {
  private final ChestStealerMode1_14 chestStealerMode1_14;

  public ChestStealerComparator1_14(ChestStealerMode1_14 chestStealerMode1_142) {
    super();
    this.chestStealerMode1_14 = chestStealerMode1_142;
  }

  @Override
  public final int compare(Object value, Object value2) {
    return ChestStealerMode1_14.createInt(this.chestStealerMode1_14, value, value2);
  }
}
