package com.doomsdayclient.platform.cleanup;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CompactArrayList;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.IntArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class NativeStringMemoryCleaner {
  public DoomsDay doomsDay;
  public long address;
  public static int index = 8;
  public static int count = 16;
  public static int size = 32;
  public static int length = 1024;
  private static int capacity = 2048;
  private FastArrayList fastArrayList = new FastArrayList();
  private ProbeUtil probeUtil = new ProbeUtil();
  private long handle;
  private long timestamp;

  public NativeStringMemoryCleaner(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
  }

  public final void update() {
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_EXPLORER_PID)
            .appendInt(this.doomsDay.clientConfig.getOffset()));
    this.address =
        this.doomsDay.nativeBridge.createLong(
            count | size | length | index | capacity, this.doomsDay.clientConfig.getOffset());
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_PROC_HANDLE)
            .withLong(this.address)
            .appendString(" "));
    if (this.handle == 0L) {
      String text = "NtSuspendProcess";
      String text2 = "ntdll.dll";
      this.handle = this.doomsDay.nativeBridge.createLong(text2, text);
    }

    if (this.handle != 0L) {
      this.doomsDay.nativeBridge.createInt(this.address, this.handle);
    }

    long address2 = this.address;
    NativeStringMemoryCleaner nativeStringMemoryCleaner = this;
    long total = 0L;
    FastArrayList fastArrayList2 = new FastArrayList();

    long[] longValues = new long[7];
    while (nativeStringMemoryCleaner.doomsDay.nativeBridge.createInt(address2, total, longValues)
        != 0) {
      WindowsTraceCleanupRunner windowsTraceCleanupRunner =
          new WindowsTraceCleanupRunner(longValues);
      fastArrayList2.matchesObject(windowsTraceCleanupRunner);
      total += windowsTraceCleanupRunner.startTime;
      longValues = new long[7];
    }
    WindowsTraceCleanupRunner[] objectArray =
        (WindowsTraceCleanupRunner[])
            fastArrayList2.getObjectArray(new WindowsTraceCleanupRunner[fastArrayList2.getIndex()]);
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_INFOS).appendInt(objectArray.length));

    for (int objectIndex = 0; objectIndex < objectArray.length; objectIndex++) {
      if (!objectArray[objectIndex].isActive() && !objectArray[objectIndex].isValid()) {
        ProcessMemoryMapCleaner processMemoryMapCleaner =
            new ProcessMemoryMapCleaner(
                objectArray[objectIndex].address, objectArray[objectIndex].startTime);
        this.fastArrayList.matchesObject(processMemoryMapCleaner);
      }
    }

    ProtectedString protectedString2;
    ProtectedString protectedString22;
    ProtectedString protectedString23;
    if ((protectedString22 = this.doomsDay.clientConfig.getProtectedString3()) != null) {
      protectedString23 = protectedString22.withInt(protectedString22.parseInt(92) + 1);
      protectedString2 =
          protectedString22.append(
              protectedString22.parseInt(92) + 1, protectedString22.parseInt(46));
    } else {
      protectedString23 = ProtectedString.PROTECTED_STRING2;
      protectedString2 = ProtectedString.PROTECTED_STRING2;
      protectedString22 = ProtectedString.PROTECTED_STRING2;
    }

    ProtectedString protectedString24;
    ProtectedString protectedString25;
    ProtectedString protectedString26;
    if ((protectedString26 = this.doomsDay.clientConfig.getProtectedString3()) != null) {
      protectedString24 = protectedString26.withInt(protectedString26.parseInt(92) + 1);
      protectedString25 =
          protectedString26.append(
              protectedString26.parseInt(92) + 1, protectedString26.parseInt(46));
    } else {
      protectedString24 = ProtectedString.PROTECTED_STRING2;
      protectedString25 = ProtectedString.PROTECTED_STRING2;
      protectedString26 = ProtectedString.PROTECTED_STRING2;
    }

    FastArrayList fastArrayList3;
    (fastArrayList3 = new FastArrayList()).matchesObject(protectedString22.getByteArray());
    fastArrayList3.matchesObject(protectedString22.readByteArray());
    fastArrayList3.matchesObject(protectedString23.getByteArray());
    fastArrayList3.matchesObject(protectedString23.readByteArray());
    fastArrayList3.matchesObject(protectedString2.getByteArray());
    fastArrayList3.matchesObject(protectedString2.readByteArray());
    fastArrayList3.matchesObject(protectedString26.getByteArray());
    fastArrayList3.matchesObject(protectedString26.readByteArray());
    fastArrayList3.matchesObject(protectedString24.getByteArray());
    fastArrayList3.matchesObject(protectedString24.readByteArray());
    fastArrayList3.matchesObject(protectedString25.getByteArray());
    fastArrayList3.matchesObject(protectedString25.readByteArray());
    fastArrayList3.matchesObject(protectedString22.getByteArray());
    CompactArrayList compactArrayList = this.getCompactArrayList(fastArrayList3);

    for (int index2 = 0; index2 < compactArrayList.getIndex(); index2++) {
      int[] intValues = new int[1];
      byte[] byteValues;
      if ((byteValues =
                  new byte
                      [((NativeStringMatchCallback) compactArrayList.getObject(index2))
                          .bytes
                          .length])
              .length
          > 0) {
        byteValues[0] = (byte) this.probeUtil.findInt(16);
        byteValues[byteValues.length - 1] = (byte) this.probeUtil.findInt(16);
      }

      long address3 = this.address;
      int length2 = byteValues.length;
      long address4 = ((NativeStringMatchCallback) compactArrayList.getObject(index2)).address;
      this.doomsDay.nativeBridge.matchesLong(address3, address4, byteValues, length2, intValues);
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_CLEAR_STRING_AT)
              .withLong(((NativeStringMatchCallback) compactArrayList.getObject(index2)).address));
    }

    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_ALL_STRINGS_COUNT)
            .appendInt(compactArrayList.getIndex()));
    if (this.timestamp == 0L) {
      String text3 = "NtResumeProcess";
      String text4 = "ntdll.dll";
      this.timestamp = this.doomsDay.nativeBridge.createLong(text4, text3);
    }

    if (this.timestamp != 0L) {
      this.doomsDay.nativeBridge.createInt(this.address, this.timestamp);
    }

    this.doomsDay.nativeBridge.matchesLong(this.address);

    for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
      UnsafeMemory.setByteArray((byte[]) fastArrayList3.getObject(index3));
    }

    this.doomsDay.nativeBridge.matchesLong(this.address);
    return;
  }

  private CompactArrayList getCompactArrayList(FastArrayList fastArrayList2) {
    CompactArrayList compactArrayList = new CompactArrayList();
    FastArrayList[] fastArrayLists = new FastArrayList[6];
    FastArrayList fastArrayList3;
    int count2 =
        (fastArrayList3 = this.fastArrayList.configure()).getIndex() / fastArrayLists.length;

    for (int fastArrayListIndex = 0;
        fastArrayListIndex < fastArrayLists.length;
        fastArrayListIndex++) {
      fastArrayLists[fastArrayListIndex] = new FastArrayList();

      for (int index2 = 0; index2 < count2; index2++) {
        fastArrayLists[fastArrayListIndex].matchesObject(
            fastArrayList3.findObject(fastArrayList3.getIndex() - 1));
      }
    }

    while (fastArrayList3.getIndex() > 0) {
      fastArrayLists[0].matchesObject(fastArrayList3.findObject(fastArrayList3.getIndex() - 1));
    }

    ClientWorkerThread[] clientWorkerThreads = new ClientWorkerThread[fastArrayLists.length];

    for (int fastArrayListIndex2 = 0;
        fastArrayListIndex2 < fastArrayLists.length;
        fastArrayListIndex2++) {
      fastArrayList3 = fastArrayLists[fastArrayListIndex2];
      clientWorkerThreads[fastArrayListIndex2] =
          new NativeStringScanTask(this, fastArrayList3, fastArrayList2, compactArrayList);
      clientWorkerThreads[fastArrayListIndex2].tick();
    }

    for (int clientWorkerThreadIndex = 0;
        clientWorkerThreadIndex < clientWorkerThreads.length;
        clientWorkerThreadIndex++) {
      try {
        clientWorkerThreads[clientWorkerThreadIndex].dispatch();
      } catch (Exception exception) {
        ClientLog.applyThrowable(exception);
      }
    }

    return compactArrayList;
  }

  public static IntArrayList createIntArrayList(byte[] bytes, int intValue, byte[] bytes2) {
    if (bytes2.length == 0) {
      return null;
    } else {
      IntArrayList intArrayList = null;
      intValue -= bytes2.length;

      for (int candidate = 0; candidate <= intValue; candidate++) {
        if (java.util.Arrays.equals(
            bytes, candidate, candidate + bytes2.length, bytes2, 0, bytes2.length)) {
          if (intArrayList == null) {
            intArrayList = new IntArrayList();
          }
          intArrayList.setInt(candidate);
        }
      }

      return intArrayList;
    }
  }
}
