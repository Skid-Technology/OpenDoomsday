package com.doomsdayclient.platform.cleanup;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.jvm.SelfDestructCleanupTask;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ProcessMemoryMapCleaner implements Comparable {
  public static int index = 1;
  public static int count = 2;
  private static int size = 4;
  public long address;
  public long handle;
  public int length;
  private ProtectedString protectedString;

  public ProcessMemoryMapCleaner(long address2, long handle2) {
    this.address = address2;
    this.handle = handle2;
  }

  private ProcessMemoryMapCleaner(
      long address2, long handle2, int length2, ProtectedString protectedString2) {
    this.address = address2;
    this.handle = handle2;
    this.length = length2;
    this.protectedString = protectedString2;
  }

  public static ProcessMemoryMapCleaner[] getProcessMemoryMapClArray(NativeBridge nativeBridge) {
    FastArrayList fastArrayList = new FastArrayList(1024);
    if (WindowsEnvironmentKeys.isSupported()) {
      FastArrayList fastArrayList2 = new FastArrayList();
      long longValue = nativeBridge.getLong(nativeBridge.buildInt());
      long[] longValues = new long[8];
      char[][] charactersArray = new char[2][];

      while (nativeBridge.matchesLong(longValue, longValues, charactersArray)) {
        char[] characters = charactersArray[0];
        char[] characters2 = charactersArray[1];
        SelfDestructCoordinator selfDestructCoordinator =
            new SelfDestructCoordinator(longValues, characters, characters2);
        fastArrayList2.matchesObject(selfDestructCoordinator);
        UnsafeMemory.setCharArray(charactersArray[0]);
        UnsafeMemory.setCharArray(charactersArray[1]);
      }

      nativeBridge.matchesLong(longValue);
      long longValue2 = nativeBridge.createLong(1040, nativeBridge.buildInt());
      long longValue3 = longValue;
      NativeBridge nativeBridge2 = nativeBridge;
      long total = 0L;
      ArrayList<SelfDestructCleanupTask> items = new ArrayList<>();

      long[] longValues2 = new long[7];
      while (nativeBridge2.createInt(longValue3, total, longValues2) != 0) {
        SelfDestructCleanupTask selfDestructCleanupTask = new SelfDestructCleanupTask(longValues2);
        items.add(selfDestructCleanupTask);
        total += selfDestructCleanupTask.startTime;
        longValues2 = new long[7];
      }
      SelfDestructCleanupTask[] array = items.toArray(new SelfDestructCleanupTask[items.size()]);

      for (int arrayIndex = 0; arrayIndex < array.length; arrayIndex++) {
        SelfDestructCleanupTask selfDestructCleanupTask2;
        if (!((selfDestructCleanupTask2 = array[arrayIndex]).index == 65536)
            && !(selfDestructCleanupTask2.index == 8192)) {
          SelfDestructCoordinator selfDestructCoordinator2 = null;

          for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
            long duration = ((SelfDestructCoordinator) fastArrayList2.getObject(index2)).duration;
            if (((SelfDestructCoordinator) fastArrayList2.getObject(index2)).duration
                        + ((SelfDestructCoordinator) fastArrayList2.getObject(index2)).pointer
                    >= selfDestructCleanupTask2.address
                && duration <= selfDestructCleanupTask2.address) {
              selfDestructCoordinator2 = (SelfDestructCoordinator) fastArrayList2.getObject(index2);
            }
          }

          ProtectedString text =
              selfDestructCoordinator2 == null ? null : selfDestructCoordinator2.protectedString;
          int permissions =
              switch (selfDestructCleanupTask2.count) {
                case 16 -> size;
                case 32, 128 -> size | index;
                case 64 -> size | index | count;
                case 2, 8 -> index;
                case 4 -> index | count;
                default -> 0;
              };
          ProcessMemoryMapCleaner processMemoryMapCleaner =
              new ProcessMemoryMapCleaner(
                  selfDestructCleanupTask2.address,
                  selfDestructCleanupTask2.startTime,
                  permissions,
                  text);
          fastArrayList.matchesObject(processMemoryMapCleaner);
        }
      }

      nativeBridge.matchesLong(longValue2);
    } else if (WindowsEnvironmentKeys.isActive2() || WindowsEnvironmentKeys.isActive3()) {
      try {
        byte[] bytes = StringTable.STR_PROC_SELF_MAPS.computeByteArray();
        Object[] request = new Object[4];
        long[] longValues3 = new long[] {110L};
        request[0] = longValues3;
        request[1] = bytes;
        request[2] = new long[] {0L};
        request[3] = new long[] {0L};
        nativeBridge.doomsDay.getObject(request);
        int intValue = (int) longValues3[0];
        UnsafeMemory.setByteArray(bytes);
        ByteBufferWriter byteBufferWriter = new ByteBufferWriter();
        byte[] byteValues = new byte[8192];

        int intValue2;
        do {
          int length2 = byteValues.length;
          Object[] request2 = new Object[5];
          long[] longValues4 = new long[] {142L};
          request2[0] = longValues4;
          request2[1] = new long[] {intValue};
          request2[2] = byteValues;
          request2[3] = new long[] {0L};
          request2[4] = new long[] {8192L};
          nativeBridge.doomsDay.getObject(request2);
          intValue2 = (int) longValues4[0];
          byteBufferWriter.applyByteArray(byteValues, 0, intValue2);
        } while (intValue2 > 0);

        UnsafeMemory.setByteArray(byteValues);
        byte[] bytes2 = byteBufferWriter.getByteArray();
        byteBufferWriter.tick();
        ProtectedString text2 = new ProtectedString(bytes2, UnsafeMemory.charset);
        UnsafeMemory.setByteArray(bytes2);
        ProtectedString[] protectedStringArray = text2.getProtectedStringArray('\n');

        for (int protectedStringIndex = 0;
            protectedStringIndex < protectedStringArray.length;
            protectedStringIndex++) {
          long longValue4 = 0L;
          long longValue5 = 0L;
          int intValue3 = 0;
          ProtectedString text3 = null;

          try {
            int intValue4;
            ProtectedString text4;
            if ((intValue4 =
                    (text4 = protectedStringArray[protectedStringIndex].build()).fromInt(45))
                >= 0) {
              int intValue5 = computeInt(text4, intValue4);
              longValue4 = HexCodec.createLong(text4, 0, intValue4);
              if (intValue5 >= 0) {
                longValue5 = HexCodec.createLong(text4, intValue4 + 1, intValue5);
                int intValue6 = createInt(text4, intValue5);
                intValue5 = computeInt(text4, intValue6);
                if (intValue6 >= 0) {
                  char lowerCase = Character.toLowerCase(text4.getChar(intValue6));
                  char lowerCase2 = Character.toLowerCase(text4.getChar(intValue6 + 1));
                  char lowerCase3 = Character.toLowerCase(text4.getChar(intValue6 + 2));
                  char lowerCase4 = Character.toLowerCase(text4.getChar(intValue6 + 3));
                  if (lowerCase == 'r'
                      || lowerCase2 == 'r'
                      || lowerCase3 == 'r'
                      || lowerCase4 == 'r') {
                    intValue3 = 0 | index;
                  }

                  if (lowerCase == 'w'
                      || lowerCase2 == 'w'
                      || lowerCase3 == 'w'
                      || lowerCase4 == 'w') {
                    intValue3 |= count;
                  }

                  if (lowerCase == 'x'
                      || lowerCase2 == 'x'
                      || lowerCase3 == 'x'
                      || lowerCase4 == 'x') {
                    intValue3 |= size;
                  }

                  int intValue7 = createInt(text4, intValue5);
                  int intValue8;
                  if ((intValue8 = computeInt(text4, intValue7)) >= 0) {
                    int intValue9 = createInt(text4, intValue8);
                    int intValue10;
                    if ((intValue10 = computeInt(text4, intValue9)) >= 0) {
                      int intValue11 = createInt(text4, intValue10);
                      int intValue12;
                      if ((intValue12 = computeInt(text4, intValue11)) >= 0) {
                        int intValue13 = createInt(text4, intValue12);
                        text3 = text4.withInt(intValue13);
                      }
                    }
                  }
                }
              }
            }
          } catch (Exception exception) {
            exception.printStackTrace();
          }

          ProcessMemoryMapCleaner processMemoryMapCleaner2 =
              new ProcessMemoryMapCleaner(longValue4, longValue5 - longValue4, intValue3, text3);
          fastArrayList.matchesObject(processMemoryMapCleaner2);
        }
      } catch (Exception exception2) {
        exception2.printStackTrace();
      }
    } else if (WindowsEnvironmentKeys.canRun()) {
      ArrayList items2 = new ArrayList();
      ArrayList items3 = items2;
      NativeBridge nativeBridge3 = nativeBridge;

      try {
        Object[] request3 = new Object[6];
        long[] longValues5 = new long[] {143L};
        request3[0] = longValues5;
        request3[1] = new long[] {-1L};
        request3[2] = items3;
        request3[3] = Object.class;
        request3[4] = List.class;
        request3[5] =
            new long[] {
              nativeBridge3.createLong(
                  List.class, StringTable.STR_ADD, StringTable.STR_LJAVA_LANG_OBJECT_Z, false)
            };
        nativeBridge3.doomsDay.getObject(request3);
      } catch (Exception exception3) {
        throw new ClientRuntimeException(exception3);
      }

      Iterator iterator = items2.iterator();

      while (iterator.hasNext()) {
        Object[] item;
        long[] longs = (long[]) (item = (Object[]) iterator.next())[0];
        byte[] bytes3 = (byte[]) item[1];
        long longValue6 = longs[0];
        long longValue7 = longs[1];
        int intValue14 = (int) longs[2];
        ProtectedString text5 = null;
        if (bytes3 != null) {
          text5 = new ProtectedString(bytes3, UnsafeMemory.charset);
        }

        UnsafeMemory.setByteArray(bytes3);
        ProcessMemoryMapCleaner processMemoryMapCleaner3 =
            new ProcessMemoryMapCleaner(longValue6, longValue7 - longValue6, intValue14, text5);
        fastArrayList.matchesObject(processMemoryMapCleaner3);
      }
    }

    ProcessMemoryMapCleaner[] processMemoryMapClArray;
    Arrays.sort(
        (Object[])
            (processMemoryMapClArray =
                (ProcessMemoryMapCleaner[])
                    fastArrayList.getObjectArray(
                        new ProcessMemoryMapCleaner[fastArrayList.getIndex()])));
    return processMemoryMapClArray;
  }

  private static int createInt(ProtectedString text, int count2) {
    count2++;

    while (count2 < text.getInt()) {
      if (!Character.isWhitespace(text.getChar(count2))) {
        return count2;
      }

      count2++;
    }

    return -1;
  }

  private static int computeInt(ProtectedString text, int count2) {
    count2++;

    while (count2 < text.getInt()) {
      if (Character.isWhitespace(text.getChar(count2))) {
        return count2;
      }

      count2++;
    }

    return -1;
  }

  @Override
  public int compareTo(Object other) {
    ProcessMemoryMapCleaner processMemoryMapCleaner = (ProcessMemoryMapCleaner) other;
    long address2 = processMemoryMapCleaner.address;
    long address3 = this.address;
    if (this.address < address2) {
      return -1;
    } else {
      return address3 == address2 ? 0 : 1;
    }
  }
}
