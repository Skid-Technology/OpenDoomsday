package com.doomsdayclient.platform;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.text.ProtectedString;

public class DirectoryWatcher {
  public DoomsDay doomsDay;

  public DirectoryWatcher(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
  }

  public boolean matchesProtectedString(ProtectedString text) {
    return false;
  }

  public byte[] getByteArray(ProtectedString text) {
    return null;
  }

  public void applyProtectedString(ProtectedString text, byte[] bytes) {}
}
