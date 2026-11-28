package com.doomsdayclient.gui.theme;

public final class OverlayRenderMetrics {
  public static int createInt(int intValue, int intValue2, int intValue3, int intValue4) {
    return (intValue & 0xFF) << 24
        | (intValue2 & 0xFF) << 16
        | (intValue3 & 0xFF) << 8
        | intValue4 & 0xFF;
  }
}
