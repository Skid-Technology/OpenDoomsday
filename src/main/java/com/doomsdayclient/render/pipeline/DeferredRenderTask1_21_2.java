package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.matrix.RenderTaskCallback;
import net.minecraft.obf.MC_CLASSTA;

public class DeferredRenderTask1_21_2 implements MC_CLASSTA, RenderTaskCallback, Runnable {
  public DeferredRenderTaskQueue deferredRenderTaskQueue;

  public void MC_METHODRA() {
    this.deferredRenderTaskQueue.execute();
  }

  @Override
  public void setDeferredRenderTaskQueue(DeferredRenderTaskQueue deferredRenderTaskQueue2) {
    this.deferredRenderTaskQueue = deferredRenderTaskQueue2;
  }

  @Override
  public void run() {
    this.MC_METHODRA();
  }
}
