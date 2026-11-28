package com.doomsdayclient.render.mesh;

public class MeshOverlayCallbacks {
  private MeshRenderTarget meshRenderTarget;
  private MeshRenderTarget meshRenderTarget2;

  public MeshOverlayCallbacks(
      MeshRenderTarget meshRenderTarget3, MeshRenderTarget meshRenderTarget22) {
    this.meshRenderTarget = meshRenderTarget3;
    this.meshRenderTarget2 = meshRenderTarget22;
  }

  public final void execute() {
    if (this.meshRenderTarget != null) {
      this.meshRenderTarget.update();
    }

    if (this.meshRenderTarget2 != null) {
      this.meshRenderTarget2.update();
    }
  }

  public final void tick() {
    if (this.meshRenderTarget != null) {
      this.meshRenderTarget.setBoolean(true);
    }

    if (this.meshRenderTarget2 != null) {
      this.meshRenderTarget2.setBoolean(true);
    }
  }

  public final boolean isActive() {
    if (this.meshRenderTarget != null && this.meshRenderTarget.isEnabled()) {
      return true;
    } else {
      return (this.meshRenderTarget2 != null && this.meshRenderTarget2.isEnabled());
    }
  }
}
