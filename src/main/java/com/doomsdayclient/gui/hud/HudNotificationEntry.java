package com.doomsdayclient.gui.hud;

import com.doomsdayclient.text.ProtectedString;

public final class HudNotificationEntry {
  public final ProtectedString protectedString;
  public final long address;
  public final int index;
  public final int count;
  public final boolean enabled;
  public int size;
  public int length;
  public float x;
  public float y;
  public boolean active;

  public HudNotificationEntry(
      ProtectedString protectedString2, int index2, int count2, long address2) {
    this.protectedString = protectedString2;
    this.address = address2;
    this.index = index2;
    this.count = count2;
    this.enabled = false;
  }
}
