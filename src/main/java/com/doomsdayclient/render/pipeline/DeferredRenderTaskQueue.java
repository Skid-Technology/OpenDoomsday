package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.matrix.RenderTaskCallback;

public abstract class DeferredRenderTaskQueue {
  public abstract void execute();

  public static RenderTaskCallback getRenderTaskCallback(
      DeferredRenderTaskQueue deferredRenderTaskQueue) {
    Object renderTaskCallback = null;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      renderTaskCallback = (RenderTaskCallback) Reflector.getObject(DeferredRenderTask1_17.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      renderTaskCallback = (RenderTaskCallback) Reflector.getObject(DeferredRenderTask1_21_2.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
      renderTaskCallback = (RenderTaskCallback) Reflector.getObject(DeferredRenderTask1_21_4.class);
    }

    if (renderTaskCallback == null) {
      renderTaskCallback = new SimpleRenderTask();
    }

    if (renderTaskCallback != null) {
      ((RenderTaskCallback) renderTaskCallback).setDeferredRenderTaskQueue(deferredRenderTaskQueue);
    }

    return (RenderTaskCallback) renderTaskCallback;
  }
}
