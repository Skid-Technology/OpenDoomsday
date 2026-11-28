package com.doomsdayclient.module;

import com.doomsdayclient.text.ProtectedString;

public interface ConfigChangeListener {
  void setProfileDescriptor(ProfileDescriptor profileDescriptor);

  void setProtectedString(ProtectedString protectedString);

  void applyProtectedString(ProtectedString text, ProtectedString text2);

  void applyProtectedString(ProtectedString text);
}
