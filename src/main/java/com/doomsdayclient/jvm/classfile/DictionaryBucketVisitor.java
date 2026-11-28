package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public class DictionaryBucketVisitor extends VmStructAccessor {
  private DictionaryWalker dictionaryWalker;
  private int index;

  public DictionaryBucketVisitor(
      HotSpotVmStructs hotSpotVmStructs2,
      long address2,
      DictionaryWalker dictionaryWalker2,
      int index2) {
    super(hotSpotVmStructs2);
    super.address = address2;
    this.dictionaryWalker = dictionaryWalker2;
    this.index = index2;
  }

  public final byte[] readByteArray() {
    int length = 0;
    long offsetAddress = super.address + super.hotSpotVmStructs.perfDataEntryStruct.count;
    long nameAddress = super.address + HotSpotVmStructs.UNSAFE.getInt(offsetAddress);
    while (HotSpotVmStructs.UNSAFE.getByte(nameAddress + length) != 0) {
      length++;
    }
    byte[] bytes = new byte[length];
    for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
      bytes[byteIndex] = HotSpotVmStructs.UNSAFE.getByte(nameAddress + byteIndex);
    }
    return bytes;
  }

  public final long readLong() {
    long sum = super.address + super.hotSpotVmStructs.perfDataEntryStruct.ticks;
    return super.address + HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public final DictionaryBucketVisitor readDictionaryBucketVi() {
    if (this.index >= this.dictionaryWalker.readInt()) {
      return null;
    } else {
      long sum = super.address + super.hotSpotVmStructs.perfDataEntryStruct.index;
      return new DictionaryBucketVisitor(
          super.hotSpotVmStructs,
          super.address + HotSpotVmStructs.UNSAFE.getInt(sum),
          this.dictionaryWalker,
          this.index + 1);
    }
  }
}
