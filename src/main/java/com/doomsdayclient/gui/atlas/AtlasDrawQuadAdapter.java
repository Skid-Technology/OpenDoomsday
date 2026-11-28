package com.doomsdayclient.gui.atlas;

public class AtlasDrawQuadAdapter extends AtlasDrawQuad {
  public short port;
  public short code;
  public char codePoint;
  public char separator;
  public short flags;
  private boolean enabled;
  private boolean active;

  public final synchronized boolean hasActive() {
    return this.active;
  }

  public final synchronized void setActive(boolean active2) {
    this.active = active2;
  }

  @Override
  public final void execute() {
    this.enabled = true;
  }

  public final boolean isEnabled() {
    return this.enabled;
  }

  @Override
  public final boolean isActive() {
    return (this.flags > 30);
  }
}
