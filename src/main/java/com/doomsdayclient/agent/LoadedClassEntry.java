package com.doomsdayclient.agent;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class LoadedClassEntry {
  public ProtectedString protectedString;
  public ProtectedString protectedString2;

  public LoadedClassEntry(Object arguments) {
    Object[] arguments2;
    byte[] bytes = (byte[]) (arguments2 = (Object[]) arguments)[0];
    byte[] bytes2 = (byte[]) arguments2[1];
    this.protectedString = UnsafeMemory.getProtectedString(bytes);
    this.protectedString2 = UnsafeMemory.getProtectedString(bytes2);
    UnsafeMemory.setByteArray(bytes);
    UnsafeMemory.setByteArray(bytes2);
  }
}
