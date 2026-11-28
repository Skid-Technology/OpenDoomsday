package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.util.concurrent.LockGuard;

public final class BlockScanWorker1_17 extends LockGuard {
  private com.doomsdayclient.module.render.BlockESP blockESP;
  private Object object;
  private boolean enabled;

  public BlockScanWorker1_17(
      com.doomsdayclient.module.render.BlockESP blockESP2, Object object2, boolean enabled2) {
    this.blockESP = blockESP2;
    this.object = object2;
    this.enabled = enabled2;
  }

  @Override
  public final void execute() {
    synchronized (com.doomsdayclient.module.render.BlockESP.CHAR_SINK) {
      com.doomsdayclient.module.render.BlockESP.index++;
    }

    this.blockESP.applyObject(this.object, this.enabled);
    synchronized (com.doomsdayclient.module.render.BlockESP.CHAR_SINK) {
      com.doomsdayclient.module.render.BlockESP.index--;
    }
  }
}
