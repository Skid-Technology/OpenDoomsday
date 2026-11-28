package com.doomsdayclient.platform.cleanup;

import com.doomsdayclient.util.collections.CompactArrayList;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.IntArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class NativeStringScanTask extends ClientWorkerThread {
  private final NativeStringMemoryCleaner nativeStringMemoryCleaner;
  private final FastArrayList fastArrayList;
  private final FastArrayList fastArrayList2;
  private final CompactArrayList compactArrayList;

  public NativeStringScanTask(
      NativeStringMemoryCleaner nativeStringMemoryCleaner2,
      FastArrayList fastArrayList3,
      FastArrayList fastArrayList22,
      CompactArrayList compactArrayList2) {
    super();
    this.nativeStringMemoryCleaner = nativeStringMemoryCleaner2;
    this.fastArrayList = fastArrayList3;
    this.fastArrayList2 = fastArrayList22;
    this.compactArrayList = compactArrayList2;
  }

  @Override
  public final void execute() {
    byte[] byteValues = new byte[1048576];
    int[] intValues = new int[1];

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ProcessMemoryMapCleaner processMemoryMapCleaner;
      long total =
          (processMemoryMapCleaner = (ProcessMemoryMapCleaner) this.fastArrayList.getObject(index))
              .address;
      long handle = processMemoryMapCleaner.handle;

      while (handle > 0L) {
        int length;
        if (handle > 1048576L) {
          length = byteValues.length;
        } else {
          length = (int) handle;
        }

        handle -= length;
        if (length > 0) {
          long address = this.nativeStringMemoryCleaner.address;
          this.nativeStringMemoryCleaner.doomsDay.nativeBridge.supportsLong(
              address, total, byteValues, length, intValues);
          if (intValues[0] > 0) {
            for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
              if (((byte[]) this.fastArrayList2.getObject(index2)).length != 0) {
                byte[] bytes = (byte[]) this.fastArrayList2.getObject(index2);
                IntArrayList intArrayList;
                if ((intArrayList =
                        NativeStringMemoryCleaner.createIntArrayList(byteValues, length, bytes))
                    != null) {
                  for (int index3 = 0; index3 < intArrayList.getSize(); index3++) {
                    CompactArrayList compactArrayList2 = this.compactArrayList;
                    long sum = total + intArrayList.getInt(index3);
                    byte[] bytes2 = (byte[]) this.fastArrayList2.getObject(index2);
                    compactArrayList2.matchesObject(new NativeStringMatchCallback(sum, bytes2));
                  }
                }
              }
            }
          }

          total += length;
        }
      }
    }

    UnsafeMemory.setByteArray(byteValues);
  }
}
