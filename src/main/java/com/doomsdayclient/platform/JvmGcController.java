package com.doomsdayclient.platform;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.jvm.GcControllerHook;
import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.NativeMemoryAddressCheck;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.cleanup.ProcessMemoryMapCleaner;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.ArrayFormatter;
import com.doomsdayclient.util.collections.IntArrayList;
import com.doomsdayclient.util.collections.ShortArrayList;
import com.doomsdayclient.util.io.ByteBufferWriter;

public class JvmGcController {
  public static volatile boolean enabled;
  public static ShortArrayList shortArrayList = new ShortArrayList();
  public static ShortArrayList shortArrayList2 = new ShortArrayList();
  public static ShortArrayList shortArrayList3 = new ShortArrayList();
  public static IntArrayList intArrayList = new IntArrayList();

  public static void applyDoomsDay(DoomsDay doomsDay, int intValue, boolean flag) {
    try {
      NativeBridge nativeBridge = doomsDay.nativeBridge;
      NativeBridge nativeBridge2 = doomsDay.nativeBridge;
      Object[] request = new Object[1];
      long[] longValues = new long[] {137L};
      request[0] = longValues;
      nativeBridge2.doomsDay.getObject(request);
      long address = longValues[0];
      long[] longs3;
      if ((longs3 = (long[]) nativeBridge.computeObject()) != null) {
        if (WindowsEnvironmentKeys.isValid()) {
          for (int longIndex = 0; longIndex < longs3.length; longIndex++) {
            longs3[longIndex] &= 4294967295L;
          }
        }

        ByteBufferWriter byteBufferWriter = new ByteBufferWriter();
        long intValue2 = longs3[1];
        long intValue3 = longs3[0];
        long intValue4 = longs3[2];
        int intValue5 = (int) longs3[7];
        long handle = 0L;
        long address2 = 0L;
        long handle2 = 0L;
        if (WindowsEnvironmentKeys.isActive2()
            || WindowsEnvironmentKeys.isActive3()
            || WindowsEnvironmentKeys.canRun()) {
          ProcessMemoryMapCleaner[] processMemoryMapClArray =
              ProcessMemoryMapCleaner.getProcessMemoryMapClArray(nativeBridge);

          for (int processMemoryMapClIndex = 0;
              processMemoryMapClIndex < processMemoryMapClArray.length;
              processMemoryMapClIndex++) {
            ProcessMemoryMapCleaner processMemoryMapCleaner;
            if ((processMemoryMapCleaner = processMemoryMapClArray[processMemoryMapClIndex]).address
                == intValue4) {
              handle = processMemoryMapCleaner.handle;
              if (processMemoryMapClIndex + 1 < processMemoryMapClArray.length
                  && (((processMemoryMapCleaner =
                                  processMemoryMapClArray[processMemoryMapClIndex + 1])
                              .length
                          & ProcessMemoryMapCleaner.count)
                      == ProcessMemoryMapCleaner.count)
                  && ((processMemoryMapCleaner.length & ProcessMemoryMapCleaner.index)
                      == ProcessMemoryMapCleaner.index)) {
                address2 = processMemoryMapCleaner.address;
                handle2 = processMemoryMapCleaner.handle;
              }
            }
          }

          if (handle == 0L) {
            handle = longs3[3];
          }

          if (address2 == 0L) {
            address2 = longs3[4];
          }

          if (handle2 == 0L) {
            handle2 = longs3[5];
          }
        }

        if (WindowsEnvironmentKeys.isSupported()) {
          if (WindowsEnvironmentKeys.isReady()) {
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(131);
            byteBufferWriter.applyInt(236);
            byteBufferWriter.applyInt(40);
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(184);
            byteBufferWriter.setLong(Long.reverseBytes(intValue3));
            byteBufferWriter.applyInt(255);
            byteBufferWriter.applyInt(208);
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(131);
            byteBufferWriter.applyInt(196);
            byteBufferWriter.applyInt(40);
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(131);
            byteBufferWriter.applyInt(236);
            byteBufferWriter.applyInt(40);
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(184);
            byteBufferWriter.setLong(Long.reverseBytes(intValue2));
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(185);
            byteBufferWriter.setLong(Long.reverseBytes(intValue4));
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(186);
            byteBufferWriter.setLong(Long.reverseBytes(0L));
            byteBufferWriter.applyInt(73);
            byteBufferWriter.applyInt(184);
            byteBufferWriter.setLong(Long.reverseBytes(32768L));
            byteBufferWriter.applyInt(255);
            byteBufferWriter.applyInt(208);
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(131);
            byteBufferWriter.applyInt(196);
            byteBufferWriter.applyInt(40);
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(184);
            byteBufferWriter.setLong(Long.reverseBytes(intValue2));
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(185);
            byteBufferWriter.setLong(Long.reverseBytes(address));
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(186);
            byteBufferWriter.setLong(Long.reverseBytes(0L));
            byteBufferWriter.applyInt(73);
            byteBufferWriter.applyInt(184);
            byteBufferWriter.setLong(Long.reverseBytes(32768L));
            byteBufferWriter.applyInt(255);
            byteBufferWriter.applyInt(224);
          } else if (WindowsEnvironmentKeys.isValid()) {
            byteBufferWriter.applyInt(184);
            byteBufferWriter.updateInt(Integer.reverseBytes((int) intValue3));
            byteBufferWriter.applyInt(255);
            byteBufferWriter.applyInt(208);
            byteBufferWriter.applyInt(104);
            byteBufferWriter.updateInt(Integer.reverseBytes(32768));
            byteBufferWriter.applyInt(104);
            byteBufferWriter.updateInt(Integer.reverseBytes(0));
            byteBufferWriter.applyInt(104);
            byteBufferWriter.updateInt(Integer.reverseBytes((int) intValue4));
            byteBufferWriter.applyInt(184);
            byteBufferWriter.updateInt(Integer.reverseBytes((int) intValue2));
            byteBufferWriter.applyInt(255);
            byteBufferWriter.applyInt(208);
            byteBufferWriter.applyInt(104);
            byteBufferWriter.updateInt(Integer.reverseBytes(0));
            byteBufferWriter.applyInt(104);
            byteBufferWriter.updateInt(Integer.reverseBytes(32768));
            byteBufferWriter.applyInt(104);
            byteBufferWriter.updateInt(Integer.reverseBytes(0));
            byteBufferWriter.applyInt(104);
            byteBufferWriter.updateInt(Integer.reverseBytes((int) address));
            byteBufferWriter.applyInt(184);
            byteBufferWriter.updateInt(Integer.reverseBytes((int) intValue2));
            byteBufferWriter.applyInt(104);
            byteBufferWriter.updateInt(Integer.reverseBytes((int) longs3[6]));
            byteBufferWriter.applyInt(255);
            byteBufferWriter.applyInt(224);
          } else if (WindowsEnvironmentKeys.isActive()) {
            byteBufferWriter.applyInt(254);
            byteBufferWriter.applyInt(15);
            byteBufferWriter.applyInt(31);
            byteBufferWriter.applyInt(248);
            NativeMemoryAddressCheck.applyInt(8, intValue3, byteBufferWriter);
            byteBufferWriter.applyInt(0);
            byteBufferWriter.applyInt(1);
            byteBufferWriter.applyInt(63);
            byteBufferWriter.applyInt(214);
            byteBufferWriter.applyInt(254);
            byteBufferWriter.applyInt(7);
            byteBufferWriter.applyInt(65);
            byteBufferWriter.applyInt(248);
            byteBufferWriter.applyInt(254);
            byteBufferWriter.applyInt(15);
            byteBufferWriter.applyInt(31);
            byteBufferWriter.applyInt(248);
            NativeMemoryAddressCheck.applyInt(8, intValue2, byteBufferWriter);
            NativeMemoryAddressCheck.applyInt(0, intValue4, byteBufferWriter);
            NativeMemoryAddressCheck.applyInt(1, 0L, byteBufferWriter);
            NativeMemoryAddressCheck.applyInt(2, 32768L, byteBufferWriter);
            byteBufferWriter.applyInt(0);
            byteBufferWriter.applyInt(1);
            byteBufferWriter.applyInt(63);
            byteBufferWriter.applyInt(214);
            byteBufferWriter.applyInt(254);
            byteBufferWriter.applyInt(7);
            byteBufferWriter.applyInt(65);
            byteBufferWriter.applyInt(248);
            NativeMemoryAddressCheck.applyInt(8, intValue2, byteBufferWriter);
            NativeMemoryAddressCheck.applyInt(0, address, byteBufferWriter);
            NativeMemoryAddressCheck.applyInt(1, 0L, byteBufferWriter);
            NativeMemoryAddressCheck.applyInt(2, 32768L, byteBufferWriter);
            byteBufferWriter.applyInt(0);
            byteBufferWriter.applyInt(1);
            byteBufferWriter.applyInt(31);
            byteBufferWriter.applyInt(214);
          }
        } else if (WindowsEnvironmentKeys.isActive2()
            || WindowsEnvironmentKeys.isActive3()
            || WindowsEnvironmentKeys.canRun()) {
          if (!WindowsEnvironmentKeys.isReady()) {
            if (WindowsEnvironmentKeys.isValid()) {
              byteBufferWriter.applyInt(83);
              byteBufferWriter.applyInt(184);
              byteBufferWriter.updateInt(Integer.reverseBytes((int) intValue2));
              byteBufferWriter.applyInt(131);
              byteBufferWriter.applyInt(236);
              byteBufferWriter.applyInt(16);
              byteBufferWriter.applyInt(104);
              byteBufferWriter.updateInt(Integer.reverseBytes((int) handle));
              byteBufferWriter.applyInt(104);
              byteBufferWriter.updateInt(Integer.reverseBytes((int) intValue4));
              byteBufferWriter.applyInt(255);
              byteBufferWriter.applyInt(208);
              byteBufferWriter.applyInt(88);
              byteBufferWriter.applyInt(90);
              byteBufferWriter.applyInt(184);
              byteBufferWriter.updateInt(Integer.reverseBytes((int) intValue2));
              byteBufferWriter.applyInt(104);
              byteBufferWriter.updateInt(Integer.reverseBytes((int) handle2));
              byteBufferWriter.applyInt(104);
              byteBufferWriter.updateInt(Integer.reverseBytes((int) address2));
              byteBufferWriter.applyInt(255);
              byteBufferWriter.applyInt(208);
              byteBufferWriter.applyInt(184);
              byteBufferWriter.updateInt(Integer.reverseBytes((int) intValue2));
              byteBufferWriter.applyInt(199);
              byteBufferWriter.applyInt(68);
              byteBufferWriter.applyInt(36);
              byteBufferWriter.applyInt(36);
              byteBufferWriter.updateInt(Integer.reverseBytes(intValue5));
              byteBufferWriter.applyInt(199);
              byteBufferWriter.applyInt(68);
              byteBufferWriter.applyInt(36);
              byteBufferWriter.applyInt(32);
              byteBufferWriter.updateInt(Integer.reverseBytes((int) address));
              byteBufferWriter.applyInt(131);
              byteBufferWriter.applyInt(196);
              byteBufferWriter.applyInt(24);
              byteBufferWriter.applyInt(91);
              byteBufferWriter.applyInt(255);
              byteBufferWriter.applyInt(224);
            } else if (WindowsEnvironmentKeys.isActive()) {
              byteBufferWriter.applyInt(254);
              byteBufferWriter.applyInt(15);
              byteBufferWriter.applyInt(31);
              byteBufferWriter.applyInt(248);
              NativeMemoryAddressCheck.applyInt(8, intValue3, byteBufferWriter);
              byteBufferWriter.applyInt(0);
              byteBufferWriter.applyInt(1);
              byteBufferWriter.applyInt(63);
              byteBufferWriter.applyInt(214);
              byteBufferWriter.applyInt(254);
              byteBufferWriter.applyInt(7);
              byteBufferWriter.applyInt(65);
              byteBufferWriter.applyInt(248);
              byteBufferWriter.applyInt(254);
              byteBufferWriter.applyInt(15);
              byteBufferWriter.applyInt(31);
              byteBufferWriter.applyInt(248);
              NativeMemoryAddressCheck.applyInt(8, intValue2, byteBufferWriter);
              NativeMemoryAddressCheck.applyInt(0, intValue4, byteBufferWriter);
              NativeMemoryAddressCheck.applyInt(1, handle, byteBufferWriter);
              byteBufferWriter.applyInt(0);
              byteBufferWriter.applyInt(1);
              byteBufferWriter.applyInt(63);
              byteBufferWriter.applyInt(214);
              byteBufferWriter.applyInt(254);
              byteBufferWriter.applyInt(7);
              byteBufferWriter.applyInt(65);
              byteBufferWriter.applyInt(248);
              byteBufferWriter.applyInt(254);
              byteBufferWriter.applyInt(15);
              byteBufferWriter.applyInt(31);
              byteBufferWriter.applyInt(248);
              NativeMemoryAddressCheck.applyInt(8, intValue2, byteBufferWriter);
              NativeMemoryAddressCheck.applyInt(0, address2, byteBufferWriter);
              NativeMemoryAddressCheck.applyInt(1, handle2, byteBufferWriter);
              byteBufferWriter.applyInt(0);
              byteBufferWriter.applyInt(1);
              byteBufferWriter.applyInt(63);
              byteBufferWriter.applyInt(214);
              byteBufferWriter.applyInt(254);
              byteBufferWriter.applyInt(7);
              byteBufferWriter.applyInt(65);
              byteBufferWriter.applyInt(248);
              NativeMemoryAddressCheck.applyInt(8, intValue2, byteBufferWriter);
              NativeMemoryAddressCheck.applyInt(0, address, byteBufferWriter);
              NativeMemoryAddressCheck.applyInt(1, intValue5, byteBufferWriter);
              byteBufferWriter.applyInt(0);
              byteBufferWriter.applyInt(1);
              byteBufferWriter.applyInt(31);
              byteBufferWriter.applyInt(214);
            }
          } else {
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(184);
            byteBufferWriter.setLong(Long.reverseBytes(intValue3));
            byteBufferWriter.applyInt(255);
            byteBufferWriter.applyInt(208);
            if (WindowsEnvironmentKeys.canRun() && intValue == 9) {
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(184);
              byteBufferWriter.setLong(Long.reverseBytes(longs3[8]));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(191);
              byteBufferWriter.setLong(Long.reverseBytes(longs3[9]));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(190);
              byteBufferWriter.setLong(Long.reverseBytes(intValue4));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(186);
              byteBufferWriter.setLong(Long.reverseBytes(handle));
              byteBufferWriter.applyInt(255);
              byteBufferWriter.applyInt(208);
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(184);
              byteBufferWriter.setLong(Long.reverseBytes(longs3[8]));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(191);
              byteBufferWriter.setLong(Long.reverseBytes(longs3[9]));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(190);
              byteBufferWriter.setLong(Long.reverseBytes(address2));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(186);
              byteBufferWriter.setLong(Long.reverseBytes(handle2));
              byteBufferWriter.applyInt(255);
              byteBufferWriter.applyInt(208);
            } else {
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(184);
              byteBufferWriter.setLong(Long.reverseBytes(intValue2));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(191);
              byteBufferWriter.setLong(Long.reverseBytes(intValue4));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(190);
              byteBufferWriter.setLong(Long.reverseBytes(handle));
              byteBufferWriter.applyInt(255);
              byteBufferWriter.applyInt(208);
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(184);
              byteBufferWriter.setLong(Long.reverseBytes(intValue2));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(191);
              byteBufferWriter.setLong(Long.reverseBytes(address2));
              byteBufferWriter.applyInt(72);
              byteBufferWriter.applyInt(190);
              byteBufferWriter.setLong(Long.reverseBytes(handle2));
              byteBufferWriter.applyInt(255);
              byteBufferWriter.applyInt(208);
            }

            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(184);
            byteBufferWriter.setLong(Long.reverseBytes(intValue2));
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(191);
            byteBufferWriter.setLong(Long.reverseBytes(address));
            byteBufferWriter.applyInt(72);
            byteBufferWriter.applyInt(190);
            byteBufferWriter.setLong(Long.reverseBytes(intValue5));
            byteBufferWriter.applyInt(255);
            byteBufferWriter.applyInt(224);
          }
        }

        nativeBridge.buildInt();
        byte[] bytes = byteBufferWriter.getByteArray();
        Long longValue = address;
        Object[] request2 = new Object[3];
        longs3 = new long[] {138L};
        request2[0] = longs3;
        request2[1] = new long[] {longValue};
        request2[2] = bytes;
        nativeBridge.doomsDay.getObject(request2);
        Object[] request3 = new Object[2];
        longs3 = new long[] {139L};
        request3[0] = longs3;
        request3[1] = new long[] {address};
        nativeBridge.doomsDay.getObject(request3);
        byte index;
        if (flag && doomsDay.timestamp != 0L) {
          index = 16;
        } else {
          index = 2;
        }

        long handle3 = doomsDay.timestamp;
        long timestamp = doomsDay.startTime;
        long startTime = doomsDay.lastTime;
        GcControllerHook gcControllerHook;
        (gcControllerHook = new GcControllerHook()).address = address;
        gcControllerHook.index = index;
        gcControllerHook.count = 1000;
        if (WindowsEnvironmentKeys.isSupported() || WindowsEnvironmentKeys.isActive2()) {
          if (WindowsEnvironmentKeys.isValid()) {
            gcControllerHook.size = 128;
            gcControllerHook.length = 128;
            gcControllerHook.capacity = 256;
            gcControllerHook.offset = 64;
          } else {
            gcControllerHook.size = 26000;
            gcControllerHook.length = 512;
            gcControllerHook.capacity = 8192;
            gcControllerHook.offset = 64;
          }
        }

        gcControllerHook.handle = handle3;
        gcControllerHook.enabled = true;
        gcControllerHook.timestamp = timestamp;
        gcControllerHook.startTime = startTime;
        ShortArrayList shortArrayList4 = new ShortArrayList();
        ArrayFormatter arrayFormatter = new ArrayFormatter();
        HotSpotVmStructs hotSpotVmStructs;
        if ((hotSpotVmStructs = doomsDay.getHotSpotVmStructs()) != null
            && HotSpotVmStructs.enabled) {
          shortArrayList4.setLong(
              hotSpotVmStructs
                  .readCompiledMethodPatc(StringTable.STR_DISABLEEXPLICITGC)
                  .readLong());
          arrayFormatter.update();
        }

        gcControllerHook.longs = shortArrayList4.getLongArray();
        gcControllerHook.bytes = arrayFormatter.getByteArray();
        long[] longs2 = new long[shortArrayList.getSize()];
        longs3 = new long[shortArrayList2.getSize()];

        for (int longValueIndex = 0; longValueIndex < longs2.length; longValueIndex++) {
          longs2[longValueIndex] = shortArrayList.getLong(longValueIndex);
          longs3[longValueIndex] = shortArrayList2.getLong(longValueIndex);
        }

        gcControllerHook.longs4 = shortArrayList3.getLongArray();
        gcControllerHook.ints = intArrayList.getIntArray();
        gcControllerHook.longs2 = longs2;
        gcControllerHook.longs3 = longs3;
        gcControllerHook.active = doomsDay.isActive3();
        enabled = true;
        Object[] request4 = new Object[23];
        long[] longValues2 = new long[] {140L};
        request4[0] = longValues2;
        request4[1] = new long[] {gcControllerHook.address};
        request4[2] = new long[] {gcControllerHook.index};
        request4[3] = new long[] {gcControllerHook.count};
        request4[4] = new long[] {gcControllerHook.size};
        request4[5] = new long[] {gcControllerHook.length};
        request4[6] = new long[] {gcControllerHook.capacity};
        request4[7] = new long[] {gcControllerHook.offset};
        request4[8] = new long[] {gcControllerHook.handle};
        request4[9] = new long[] {gcControllerHook.enabled ? 1 : 0};
        request4[10] = new long[] {gcControllerHook.timestamp};
        request4[11] = new long[] {gcControllerHook.startTime};
        request4[12] = gcControllerHook.longs;
        request4[13] = gcControllerHook.bytes;
        request4[14] = gcControllerHook.longs2;
        request4[15] = gcControllerHook.longs3;
        request4[16] = gcControllerHook.longs4;
        request4[17] = gcControllerHook.ints;
        request4[18] = gcControllerHook.longs5;
        request4[19] = gcControllerHook.ints2;
        request4[20] = gcControllerHook.longs6;
        request4[21] = gcControllerHook.bytes2;
        request4[22] = new long[] {gcControllerHook.active ? 1 : 0};
        nativeBridge.doomsDay.getObject(request4);
      }
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
      throw new ClientRuntimeException(exception);
    }
  }
}
