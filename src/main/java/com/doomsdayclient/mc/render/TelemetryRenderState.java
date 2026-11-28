package com.doomsdayclient.mc.render;

import com.doomsdayclient.text.ProtectedString;

public final class TelemetryRenderState {
  private long address;
  public ProtectedString protectedString;
  public int index;

  public TelemetryRenderState(long address2) {
    this.address = address2;
  }
}
