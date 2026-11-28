package com.doomsdayclient.module.player.cheststealer;

import java.util.Comparator;

public final class ChestStealerComparator1_17 implements Comparator {
  private final ChestStealerMode1_17 chestStealerMode1_17;

  public ChestStealerComparator1_17(ChestStealerMode1_17 chestStealerMode1_172) {
    super();
    this.chestStealerMode1_17 = chestStealerMode1_172;
  }

  @Override
  public final int compare(Object value, Object value2) {
    return ChestStealerMode1_17.createInt(this.chestStealerMode1_17, value, value2);
  }
}
