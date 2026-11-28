package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.text.ProtectedString;

public interface ItemEntryResolver {
  ProtectedString getProtectedString();

  boolean isEnabled();

  Object getMc_A();
}
