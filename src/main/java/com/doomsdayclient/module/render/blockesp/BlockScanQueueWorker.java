package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.util.concurrent.LockGuard;

public final class BlockScanQueueWorker extends LockGuard {
  private ScannedChunkCache scannedChunkCache;

  public BlockScanQueueWorker(ScannedChunkCache scannedChunkCache2) {
    this.scannedChunkCache = scannedChunkCache2;
  }

  @Override
  public final void execute() {
    this.scannedChunkCache.execute();
  }
}
