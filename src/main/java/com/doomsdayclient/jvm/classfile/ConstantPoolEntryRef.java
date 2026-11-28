package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.util.collections.FastHashMap;

public final class ConstantPoolEntryRef {
  private Class classRef;
  public ConstantPoolReconstructor constantPoolReconstructor;
  public ConstantPoolWriter constantPoolWriter;
  public ConstantPoolReconstructor constantPoolReconstructor2;
  public ConstantPoolWriter constantPoolWriter2;
  public long address;
  public FastHashMap fastHashMap;
  public FastHashMap fastHashMap2;
  public FastHashMap fastHashMap3;
  public FastHashMap fastHashMap4;
  public Class classRef2;

  public ConstantPoolEntryRef(Class classRef3) {
    this.classRef = classRef3;
  }
}
