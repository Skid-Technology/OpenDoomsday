package com.doomsdayclient.platform.cleanup;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.IntArrayList;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.ArrayList;
import java.util.Iterator;

public final class DiagTrackServiceCleaner {
  private DoomsDay doomsDay;
  private NativeBridge nativeBridge;
  private ProbeUtil probeUtil = new ProbeUtil();

  public DiagTrackServiceCleaner(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.nativeBridge = doomsDay2.nativeBridge;
  }

  public final void execute() {
    ProtectedString text;
    if ((text = this.doomsDay.clientConfig.getProtectedString3()) != null) {
      text = text.withInt(2);
      FastArrayList fastArrayList = new FastArrayList();
      int intValue;
      ProtectedString text2;
      if ((intValue = text.parseInt(92)) >= 0
          && (text2 = text.withInt(intValue + 1)).getInt() > 4) {
        fastArrayList.matchesObject(text2.getByteArray());
        fastArrayList.matchesObject(text2.readByteArray());
        fastArrayList.matchesObject(text2.append().getByteArray());
        fastArrayList.matchesObject(text2.append().readByteArray());
      }

      fastArrayList.matchesObject(text.getByteArray());
      fastArrayList.matchesObject(text.readByteArray());
      fastArrayList.matchesObject(text.append().getByteArray());
      fastArrayList.matchesObject(text.append().readByteArray());
      byte[] byteValues = new byte[1048576];
      int[] intValues = new int[1];
      ArrayList items = new ArrayList();
      this.nativeBridge.setList(items);
      int count = 0;
      Iterator iterator = items.iterator();

      while (iterator.hasNext()) {
        Object[] item;
        int intValue2 = ((int[]) (item = (Object[]) iterator.next())[0])[0];
        char[] characters = (char[]) item[1];
        ProtectedString text3 = new ProtectedString(characters);
        UnsafeMemory.setCharArray(characters);
        char[] characters2;
        if (text3.matchesProtectedCharSeque(StringTable.STR_SVCHOST_EXE)
            && (characters2 = this.nativeBridge.getCharArray(intValue2)) != null) {
          text3 = new ProtectedString(characters2);
          UnsafeMemory.setCharArray(characters2);
          if (text3.isValidProtectedString(StringTable.STR_K_UTCSVC_P)) {
            long longValue =
                this.nativeBridge.createLong(
                    NativeStringMemoryCleaner.count
                        | NativeStringMemoryCleaner.size
                        | NativeStringMemoryCleaner.length
                        | NativeStringMemoryCleaner.index,
                    intValue2);
            long longValue2 = longValue;
            DiagTrackServiceCleaner diagTrackServiceCleaner = this;
            long total = 0L;
            FastArrayList fastArrayList2 = new FastArrayList();

            long[] longValues = new long[7];
            while (diagTrackServiceCleaner.doomsDay.nativeBridge.createInt(
                    longValue2, total, longValues)
                != 0) {
              WindowsTraceCleanupRunner windowsTraceCleanupRunner =
                  new WindowsTraceCleanupRunner(longValues);
              fastArrayList2.matchesObject(windowsTraceCleanupRunner);
              total += windowsTraceCleanupRunner.startTime;
              longValues = new long[7];
            }
            WindowsTraceCleanupRunner[] objectArray =
                (WindowsTraceCleanupRunner[])
                    fastArrayList2.getObjectArray(
                        new WindowsTraceCleanupRunner[fastArrayList2.getIndex()]);

            for (int objectIndex = 0; objectIndex < objectArray.length; objectIndex++) {
              if (!objectArray[objectIndex].isActive() && !objectArray[objectIndex].isValid()) {
                ProcessMemoryMapCleaner processMemoryMapCleaner;
                long total2 =
                    (processMemoryMapCleaner =
                            new ProcessMemoryMapCleaner(
                                objectArray[objectIndex].address,
                                objectArray[objectIndex].startTime))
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
                    boolean flag =
                        this.doomsDay.nativeBridge.supportsLong(
                            longValue, total2, byteValues, length, intValues);
                    int intValue3 = intValues[0];
                    if (flag && intValue3 > 0) {
                      for (int index = 0; index < fastArrayList.getIndex(); index++) {
                        byte[] bytes;
                        if ((bytes = (byte[]) fastArrayList.getObject(index)).length != 0) {
                          IntArrayList intArrayList =
                              NativeStringMemoryCleaner.createIntArrayList(
                                  byteValues, length, bytes);
                          if (intArrayList != null) {
                            for (int index2 = 0; index2 < intArrayList.getSize(); index2++) {
                              int intValue4 = intArrayList.getInt(index2);
                              int intValue5 = intValue4;
                              byte[] bytes2 = byteValues;
                              int prefixLength2 = MathHelper.createInt(128, intValue4);
                              int prefixLength3 = 0;

                              int prefixLength = prefixLength2;

                              while (prefixLength3 < prefixLength2) {
                                byte byteValue = bytes2[intValue5 - prefixLength3 - 1];
                                byte byteValue2 = bytes2[intValue5 - prefixLength3 - 2];
                                char character;
                                if ((character = (char) (byteValue << 8 | byteValue2)) < ' '
                                    || character >= 127) {
                                  prefixLength = prefixLength3;
                                  break;
                                }

                                prefixLength3 += 2;
                              }

                              int prefixLength4 = prefixLength;
                              int difference = intValue4 + bytes.length - 1;
                              byte[] bytes3 = byteValues;
                              int suffixLength2 = MathHelper.createInt(128, difference);
                              prefixLength3 = 0;

                              int suffixLength = suffixLength2;

                              while (prefixLength3 < suffixLength2) {
                                byte byteValue3 = bytes3[difference + prefixLength3];
                                byte byteValue4 = bytes3[difference + prefixLength3 + 1];
                                char character2;
                                if ((character2 = (char) (byteValue3 << 8 | byteValue4)) < ' '
                                    || character2 >= 127) {
                                  suffixLength = prefixLength3;
                                  break;
                                }

                                prefixLength3 += 2;
                              }

                              int suffixLength3 = suffixLength;
                              byte[] byteValues2 =
                                  new byte[bytes.length + prefixLength4 + suffixLength3];
                              intValue4 -= prefixLength4;
                              byteValues2[0] = 1;
                              byteValues2[byteValues2.length - 1] = 1;
                              long sum = total2 + intValue4;
                              int length2 = byteValues2.length;
                              this.doomsDay.nativeBridge.matchesLong(
                                  longValue, sum, byteValues2, length2, intValues);
                              count++;
                            }
                          }
                        }
                      }
                    }

                    total2 += length;
                  }
                }
              }
            }

            this.doomsDay.nativeBridge.matchesLong(longValue);
          }
        }
      }

      UnsafeMemory.setByteArray(byteValues);

      for (int index3 = 0; index3 < fastArrayList.getIndex(); index3++) {
        UnsafeMemory.setByteArray((byte[]) fastArrayList.getObject(index3));
      }

      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_DIAGTRACK).appendInt(count));
    }
  }
}
