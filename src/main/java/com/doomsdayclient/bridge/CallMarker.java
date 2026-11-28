package com.doomsdayclient.bridge;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;

public interface CallMarker {
  ProtectedString getProtectedString();

  void setProtectedStringBui(ProtectedStringBuilder protectedStringBui);
}
