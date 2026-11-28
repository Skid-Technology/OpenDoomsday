package com.doomsdayclient.render.mesh;

public class ImmediateOverlayDispatcher {
  private VertexDrawCallback vertexDrawCallback;
  private VertexDrawCallback vertexDrawCallback2;

  public ImmediateOverlayDispatcher(
      VertexDrawCallback vertexDrawCallback3, VertexDrawCallback vertexDrawCallback22) {
    this.vertexDrawCallback = vertexDrawCallback3;
    this.vertexDrawCallback2 = vertexDrawCallback22;
  }

  public final void execute() {
    if (this.vertexDrawCallback != null) {
      this.vertexDrawCallback.update();
    }

    if (this.vertexDrawCallback2 != null) {
      this.vertexDrawCallback2.update();
    }
  }

  public final void tick() {
    if (this.vertexDrawCallback != null) {
      this.vertexDrawCallback.setBoolean(false);
    }

    if (this.vertexDrawCallback2 != null) {
      this.vertexDrawCallback2.setBoolean(false);
    }
  }

  public final void applyDouble(double doubleValue, double doubleValue2) {
    if (this.vertexDrawCallback != null) {
      this.vertexDrawCallback.applyDouble(doubleValue, doubleValue2);
    }

    if (this.vertexDrawCallback2 != null) {
      this.vertexDrawCallback2.applyDouble(doubleValue, doubleValue2);
    }
  }

  public final boolean isActive() {
    if (this.vertexDrawCallback != null && this.vertexDrawCallback.isEnabled()) {
      return true;
    } else {
      return (this.vertexDrawCallback2 != null && this.vertexDrawCallback2.isEnabled());
    }
  }
}
