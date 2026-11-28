package com.doomsdayclient.module;

import com.doomsdayclient.text.ProtectedString;

public interface FriendChangeListener {
  void applyProtectedString(ProtectedString text, ProtectedString text2);

  void setProtectedString(ProtectedString protectedString);

  void applyProtectedString(ProtectedString text, ProtectedString text2, ProtectedString text3);
}
