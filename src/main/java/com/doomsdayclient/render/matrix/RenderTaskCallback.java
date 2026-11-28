package com.doomsdayclient.render.matrix;

import com.doomsdayclient.render.pipeline.DeferredRenderTaskQueue;

public interface RenderTaskCallback {
  void setDeferredRenderTaskQueue(DeferredRenderTaskQueue deferredRenderTaskQueue);
}
