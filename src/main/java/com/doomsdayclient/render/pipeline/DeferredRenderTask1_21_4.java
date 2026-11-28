package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.matrix.RenderTaskCallback;
import net.minecraft.obf.MC_CLASSDA;

public class DeferredRenderTask1_21_4 implements MC_CLASSDA, RenderTaskCallback, Runnable {
  public DeferredRenderTaskQueue deferredRenderTaskQueue;

  public void MC_METHODAA() {
    this.deferredRenderTaskQueue.execute();
  }

  @Override
  public void setDeferredRenderTaskQueue(DeferredRenderTaskQueue deferredRenderTaskQueue2) {
    this.deferredRenderTaskQueue = deferredRenderTaskQueue2;
  }

  @Override
  public void run() {
    this.MC_METHODAA();
  }
}
