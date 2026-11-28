package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.util.concurrent.LockGuard;

public final class BlockScanWorker1_14 extends LockGuard {
  private com.doomsdayclient.module.render.BlockESP blockESP;

  public BlockScanWorker1_14(com.doomsdayclient.module.render.BlockESP blockESP2) {
    this.blockESP = blockESP2;
  }

  @Override
  public final void execute() {
    this.blockESP.execute2();
  }
}
