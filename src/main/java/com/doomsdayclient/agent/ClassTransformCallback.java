package com.doomsdayclient.agent;

public class ClassTransformCallback {
  public static final byte KIND = 1;
  public static final byte TAG = 2;
  public static final byte OPCODE = 4;
  public static final byte FLAGS = 8;
  public byte kind;
  public RedefineClassSpec redefineClassSpec;
  public LoadedClassEntry loadedClassEntry;
  public boolean enabled;
  public byte[] bytes;

  public ClassTransformCallback(
      RedefineClassSpec redefineClassSpec2,
      LoadedClassEntry loadedClassEntry2,
      boolean enabled2,
      RedefineClassSpec redefineClassSpec3,
      byte[] bytes2,
      RedefineClassSpec redefineClassSpec4) {
    this.redefineClassSpec = redefineClassSpec2;
    this.loadedClassEntry = loadedClassEntry2;
    this.enabled = enabled2;
    this.bytes = bytes2;
  }
}
