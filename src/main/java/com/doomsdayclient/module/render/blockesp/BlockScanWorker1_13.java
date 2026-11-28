package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.util.concurrent.LockGuard;

public final class BlockScanWorker1_13 extends LockGuard {
  private com.doomsdayclient.module.render.BlockESP blockESP;
  private int index;
  private int count;
  private int size;
  private int length;

  public BlockScanWorker1_13(
      com.doomsdayclient.module.render.BlockESP blockESP2,
      int index2,
      int count2,
      int size2,
      int length2) {
    this.blockESP = blockESP2;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.length = length2;
  }

  @Override
  public final void execute() {
    this.blockESP.updateInt(this.index, this.count, this.size, this.length);
  }
}
