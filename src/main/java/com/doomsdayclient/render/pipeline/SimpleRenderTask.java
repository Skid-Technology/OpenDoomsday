package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.matrix.RenderTaskCallback;

public final class SimpleRenderTask implements RenderTaskCallback, Runnable {
  private DeferredRenderTaskQueue deferredRenderTaskQueue;

  @Override
  public final void setDeferredRenderTaskQueue(DeferredRenderTaskQueue deferredRenderTaskQueue2) {
    this.deferredRenderTaskQueue = deferredRenderTaskQueue2;
  }

  @Override
  public final void run() {
    this.deferredRenderTaskQueue.execute();
  }
}
