package com.doomsdayclient.render.mesh;

import com.doomsdayclient.render.pipeline.DeferredRenderTaskQueue;

public class MeshDrawTask extends DeferredRenderTaskQueue {
  public final VertexBufferRenderer vertexBufferRenderer;

  public MeshDrawTask(VertexBufferRenderer vertexBufferRenderer2) {
    this.vertexBufferRenderer = vertexBufferRenderer2;
  }

  @Override
  public void execute() {
    this.vertexBufferRenderer.reset6();
  }
}
