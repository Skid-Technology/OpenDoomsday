package com.doomsdayclient.agent;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class RedefineClassSpec {
  public ProtectedString protectedString;
  public ProtectedString protectedString2;
  public ProtectedString protectedString3;

  public RedefineClassSpec(Object arguments) {
    Object[] arguments2;
    byte[] bytes = (byte[]) (arguments2 = (Object[]) arguments)[0];
    byte[] bytes2 = (byte[]) arguments2[1];
    byte[] bytes3 = (byte[]) arguments2[2];
    this.protectedString = UnsafeMemory.getProtectedString(bytes);
    this.protectedString2 = UnsafeMemory.getProtectedString(bytes2);
    this.protectedString3 = UnsafeMemory.getProtectedString(bytes3);
    UnsafeMemory.setByteArray(bytes);
    UnsafeMemory.setByteArray(bytes2);
    UnsafeMemory.setByteArray(bytes3);
  }

  @Override
  public String toString() {
    return this.protectedString3.readString();
  }
}
