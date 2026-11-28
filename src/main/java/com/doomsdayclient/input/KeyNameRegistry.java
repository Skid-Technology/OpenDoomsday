package com.doomsdayclient.input;

import com.doomsdayclient.text.ProtectedString;

public class KeyNameRegistry {
  public final ProtectedString protectedString;
  public final ProtectedString protectedString2;
  public final int index;
  public final int count;
  public final int size;

  public KeyNameRegistry(
      ProtectedString protectedString3,
      ProtectedString protectedString22,
      int index2,
      int count2,
      int size2) {
    this.protectedString = protectedString3;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.protectedString2 = protectedString22;
  }

  public KeyNameRegistry(ProtectedString text, int intValue, int intValue2, int intValue3) {
    this(text, text, intValue, intValue2, intValue3);
  }

  public final boolean isActive() {
    return (this.index <= -100);
  }
}
