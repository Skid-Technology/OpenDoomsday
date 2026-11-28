package com.doomsdayclient.reflect;

import com.doomsdayclient.text.ProtectedString;

public final class ReflectionBinding {
  public final ProtectedString protectedString;
  public final ProtectedString protectedString2;
  public Class classRef;
  public long address;
  public boolean enabled;

  public ReflectionBinding(ProtectedString protectedString3, ProtectedString protectedString22) {
    this.protectedString = protectedString3;
    this.protectedString2 = protectedString22;
  }
}
