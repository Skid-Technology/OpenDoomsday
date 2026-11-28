package com.doomsdayclient.crypto;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class ConstantTimeEquals {
  public ProtectedString protectedString;
  private ProtectedString protectedString2;
  public ProtectedString protectedString3;
  public long address;
  public long handle;
  public long timestamp;
  private FastArrayList fastArrayList = new FastArrayList();

  public ConstantTimeEquals(ProtectedString protectedString4, ProtectedString protectedString22) {
    this.protectedString = protectedString4;
    this.protectedString2 = protectedString22;
  }

  public final boolean isActive() {
    return (!(this.address == 0L && this.handle == 0L && this.timestamp == 0L));
  }

  public final boolean matchesInt(int shift) {
    if (shift < 64) {
      return ((this.address >>> shift & 1L) == 1L);
    } else if (shift < 128) {
      shift += -64;
      return ((this.handle >>> shift & 1L) == 1L);
    } else if (shift < 192) {
      shift += -128;
      return ((this.timestamp >>> shift & 1L) == 1L);
    } else {
      return false;
    }
  }
}
