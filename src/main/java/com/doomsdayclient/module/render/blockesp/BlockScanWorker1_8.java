package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.util.concurrent.LockGuard;

public final class BlockScanWorker1_8 extends LockGuard {
  private com.doomsdayclient.module.render.BlockESP blockESP;
  private int index;
  private int count;
  private int size;
  private Object object;
  private Object object2;
  private boolean enabled;

  public BlockScanWorker1_8(
      com.doomsdayclient.module.render.BlockESP blockESP2,
      int index2,
      int count2,
      int size2,
      Object object3,
      Object object22,
      boolean enabled2) {
    this.blockESP = blockESP2;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.object = object3;
    this.object2 = object22;
    this.enabled = enabled2;
  }

  @Override
  public final void execute() {
    boolean enabled2 = this.enabled;
    Object object22 = this.object2;
    Object object3 = this.object;
    int size2 = this.size;
    int count2 = this.count;
    int index2 = this.index;
    this.blockESP.updateInt(index2, count2, size2, object3, object22, enabled2);
  }
}
