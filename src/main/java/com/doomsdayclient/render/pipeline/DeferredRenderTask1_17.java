package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.matrix.RenderTaskCallback;
import net.minecraft.obf.MC_CLASSlB;

public class DeferredRenderTask1_17 implements MC_CLASSlB, RenderTaskCallback, Runnable {
  public DeferredRenderTaskQueue deferredRenderTaskQueue;

  public void MC_METHODZC() {
    this.deferredRenderTaskQueue.execute();
  }

  @Override
  public void setDeferredRenderTaskQueue(DeferredRenderTaskQueue deferredRenderTaskQueue2) {
    this.deferredRenderTaskQueue = deferredRenderTaskQueue2;
  }

  @Override
  public void run() {
    this.MC_METHODZC();
  }
}
