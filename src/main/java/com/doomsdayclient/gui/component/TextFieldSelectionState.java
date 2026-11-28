package com.doomsdayclient.gui.component;

import com.doomsdayclient.text.ProtectedStringBuilder;

public final class TextFieldSelectionState {
  public int index;
  public int count;
  public boolean enabled;
  public ProtectedStringBuilder protectedStringBuilder;

  public TextFieldSelectionState(
      int index2, int count2, boolean enabled2, ProtectedStringBuilder protectedStringBuilder2) {
    this.index = index2;
    this.count = count2;
    this.enabled = enabled2;
    this.protectedStringBuilder = protectedStringBuilder2;
  }
}
