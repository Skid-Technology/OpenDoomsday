package com.doomsdayclient.module.player.cheststealer;

import java.util.Comparator;

public final class ChestStealerComparator1_8 implements Comparator {
  private final ChestStealerMode1_8 chestStealerMode1_8;

  public ChestStealerComparator1_8(ChestStealerMode1_8 chestStealerMode1_82) {
    super();
    this.chestStealerMode1_8 = chestStealerMode1_82;
  }

  @Override
  public final int compare(Object value, Object value2) {
    return ChestStealerMode1_8.createInt(this.chestStealerMode1_8, value, value2);
  }
}
