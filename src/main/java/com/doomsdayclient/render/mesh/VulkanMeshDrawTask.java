package com.doomsdayclient.render.mesh;

import com.doomsdayclient.render.pipeline.DeferredRenderTaskQueue;

public class VulkanMeshDrawTask extends DeferredRenderTaskQueue {
  public final VulkanVertexMeshPass vulkanVertexMeshPass;

  public VulkanMeshDrawTask(VulkanVertexMeshPass vulkanVertexMeshPass2) {
    this.vulkanVertexMeshPass = vulkanVertexMeshPass2;
  }

  @Override
  public void execute() {
    this.vulkanVertexMeshPass.update();
  }
}
