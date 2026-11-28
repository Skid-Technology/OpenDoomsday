package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class DictionaryWalker extends VmStructAccessor {
  private static int index = 24;
  private static int count = 28;

  public DictionaryWalker(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final int readInt() {
    long sum = super.address + count;
    return HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public final DictionaryBucketVisitor readDictionaryBucketVi(byte[] bytes) {
    long sum = super.address + index;

    for (DictionaryBucketVisitor index2 =
            new DictionaryBucketVisitor(
                super.hotSpotVmStructs,
                super.address + HotSpotVmStructs.UNSAFE.getInt(sum),
                this,
                0);
        index2 != null;
        index2 = index2.readDictionaryBucketVi()) {
      byte[] bytes2;
      if (UnsafeMemory.matchesByteArray(bytes2 = index2.readByteArray(), bytes)) {
        UnsafeMemory.setByteArray(bytes2);
        return index2;
      }

      UnsafeMemory.setByteArray(bytes2);
    }

    return null;
  }
}
