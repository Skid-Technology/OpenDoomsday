package com.doomsdayclient.platform.cleanup;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.jvm.NativeMemoryAddressCheck;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.io.FilteredDataOutput;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileReader;
import java.io.RandomAccessFile;
import java.util.Arrays;

public final class ProcMapsShutdownPatcher {
  private long address;
  private RandomAccessFile randomAccessFile;
  private long handle;

  public ProcMapsShutdownPatcher(long handle2) {
    ProcMapsShutdownPatcher procMapsShutdownPatcher = this;

    try {
      BufferedReader input =
          new BufferedReader(new FileReader(StringTable.STR_PROC_SELF_MAPS.readString()));
      long longValue = 0L;
      String text = null;

      String line;
      while ((line = input.readLine()) != null) {
        int intValue;
        if ((intValue = line.indexOf(StringTable.protectedString77.readString())) != -1) {
          int intValue2 = line.indexOf(45);
          longValue = Long.parseLong(line.substring(0, intValue2), 16);
          int intValue3;
          if ((intValue3 = line.indexOf(47)) < 0) {
            intValue3 = line.lastIndexOf(32, intValue) + 1;
          }

          text = line.substring(intValue3);
          break;
        }
      }

      input.close();
      line = StringTable.STR_JAVA_JAVA_LANG_SHUTDOWN_HALT0.readString();
      RandomAccessFile randomAccessFile2 = new RandomAccessFile(text, "r");
      byte[] byteValues = new byte[16];
      randomAccessFile2.read(byteValues);
      short count;
      long longValue2;
      short count2;
      short count3;
      if (byteValues[4] == 1) {
        Short.reverseBytes(randomAccessFile2.readShort());
        Short.reverseBytes(randomAccessFile2.readShort());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        longValue2 = Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Short.reverseBytes(randomAccessFile2.readShort());
        Short.reverseBytes(randomAccessFile2.readShort());
        Short.reverseBytes(randomAccessFile2.readShort());
        count3 = Short.reverseBytes(randomAccessFile2.readShort());
        count2 = Short.reverseBytes(randomAccessFile2.readShort());
        count = Short.reverseBytes(randomAccessFile2.readShort());
      } else {
        if (byteValues[4] != 2) {
          randomAccessFile2.close();
          throw new ClientRuntimeException(StringTable.STR_UNSUPPORTED);
        }

        Short.reverseBytes(randomAccessFile2.readShort());
        Short.reverseBytes(randomAccessFile2.readShort());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Long.reverseBytes(randomAccessFile2.readLong());
        Long.reverseBytes(randomAccessFile2.readLong());
        longValue2 = Long.reverseBytes(randomAccessFile2.readLong());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Short.reverseBytes(randomAccessFile2.readShort());
        Short.reverseBytes(randomAccessFile2.readShort());
        Short.reverseBytes(randomAccessFile2.readShort());
        count3 = Short.reverseBytes(randomAccessFile2.readShort());
        count2 = Short.reverseBytes(randomAccessFile2.readShort());
        count = Short.reverseBytes(randomAccessFile2.readShort());
      }

      randomAccessFile2.seek(longValue2 + count * count3);
      long longValue3;
      if (byteValues[4] == 1) {
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        int intValue4 = Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        longValue3 = intValue4;
      } else {
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Long.reverseBytes(randomAccessFile2.readLong());
        Long.reverseBytes(randomAccessFile2.readLong());
        long longValue4 = Long.reverseBytes(randomAccessFile2.readLong());
        Long.reverseBytes(randomAccessFile2.readLong());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Integer.reverseBytes(randomAccessFile2.readInt());
        Long.reverseBytes(randomAccessFile2.readLong());
        Long.reverseBytes(randomAccessFile2.readLong());
        longValue3 = longValue4;
      }

      randomAccessFile2.seek(longValue2);
      byte[] byteValues2 = new byte[7];
      byte[] bytes = StringTable.STR_DYNSTR.readString().getBytes(UnsafeMemory.charset);
      byte[] bytes2 = StringTable.STR_DYNSYM.readString().getBytes(UnsafeMemory.charset);
      long longValue5 = 0L;
      long longValue6 = 0L;
      long longValue7 = 0L;
      long count4 = 0L;

      for (int index = 0; index < count2; index++) {
        int intValue5;
        int intValue6;
        long longValue8;
        long longValue9;
        long longValue10;
        if (byteValues[4] == 1) {
          intValue5 = Integer.reverseBytes(randomAccessFile2.readInt());
          intValue6 = Integer.reverseBytes(randomAccessFile2.readInt());
          Integer.reverseBytes(randomAccessFile2.readInt());
          Integer.reverseBytes(randomAccessFile2.readInt());
          longValue8 = Integer.reverseBytes(randomAccessFile2.readInt());
          longValue9 = Integer.reverseBytes(randomAccessFile2.readInt());
          Integer.reverseBytes(randomAccessFile2.readInt());
          Integer.reverseBytes(randomAccessFile2.readInt());
          Integer.reverseBytes(randomAccessFile2.readInt());
          longValue10 = Integer.reverseBytes(randomAccessFile2.readInt());
        } else {
          intValue5 = Integer.reverseBytes(randomAccessFile2.readInt());
          intValue6 = Integer.reverseBytes(randomAccessFile2.readInt());
          Long.reverseBytes(randomAccessFile2.readLong());
          Long.reverseBytes(randomAccessFile2.readLong());
          longValue8 = Long.reverseBytes(randomAccessFile2.readLong());
          longValue9 = Long.reverseBytes(randomAccessFile2.readLong());
          Integer.reverseBytes(randomAccessFile2.readInt());
          Integer.reverseBytes(randomAccessFile2.readInt());
          Long.reverseBytes(randomAccessFile2.readLong());
          longValue10 = Long.reverseBytes(randomAccessFile2.readLong());
        }

        if (intValue6 == 3) {
          long filePointer = randomAccessFile2.getFilePointer();
          randomAccessFile2.seek(longValue3 + intValue5);
          randomAccessFile2.readFully(byteValues2);
          randomAccessFile2.seek(filePointer);
          if (Arrays.equals(byteValues2, bytes)) {
            longValue5 = longValue8;
            longValue6 = longValue9;
          }
        } else if (intValue6 == 11) {
          long filePointer2 = randomAccessFile2.getFilePointer();
          randomAccessFile2.seek(longValue3 + intValue5);
          randomAccessFile2.readFully(byteValues2);
          randomAccessFile2.seek(filePointer2);
          if (Arrays.equals(byteValues2, bytes2)) {
            longValue7 = longValue8;
            count4 = longValue9 / longValue10;
          }
        }

        if (longValue7 != 0L && longValue5 != 0L) {
          break;
        }
      }

      String text2 = line;
      long longValue11 = longValue6;
      RandomAccessFile randomAccessFile3 = randomAccessFile2;
      count3 = 0;
      count = 0;
      randomAccessFile2.seek(longValue5);
      long count5 = 0L;

      long nameOffset = 0L;
      while (count5 < longValue11) {

        int intValue7;
        if ((intValue7 = randomAccessFile3.read()) == -1) {
          break;
        }

        if (intValue7 != 0) {
          count++;
        }

        if ((intValue7 != 0 || count3 != text2.length()) && intValue7 != text2.charAt(count3)) {
          count3 = 0;
        } else if (intValue7 == 0) {
          if (count == text2.length()) {
            nameOffset = count5 - count3;
            break;
          }

          count3 = 0;
        } else {
          count3++;
        }

        if (intValue7 == 0) {
          count = 0;
        }

        count5++;
      }

      long symbolAddress = 0L;
      {
        long nameOffset2 = nameOffset;
        if (nameOffset != 0L) {
          randomAccessFile2.seek(longValue7);

          for (int index2 = 0; index2 < count4; index2++) {
            int intValue8;
            long symbolAddress2;
            if (byteValues[4] == 1) {
              intValue8 = Integer.reverseBytes(randomAccessFile2.readInt());
              symbolAddress2 = Integer.reverseBytes(randomAccessFile2.readInt());
              Integer.reverseBytes(randomAccessFile2.readInt());
              randomAccessFile2.read();
              randomAccessFile2.read();
              Short.reverseBytes(randomAccessFile2.readShort());
            } else {
              intValue8 = Integer.reverseBytes(randomAccessFile2.readInt());
              randomAccessFile2.readByte();
              randomAccessFile2.readByte();
              Short.reverseBytes(randomAccessFile2.readShort());
              symbolAddress2 = Long.reverseBytes(randomAccessFile2.readLong());
              Long.reverseBytes(randomAccessFile2.readLong());
            }

            if (nameOffset2 == intValue8) {
              symbolAddress = symbolAddress2;
              break;
            }
          }
        }
      }

      if (symbolAddress == 0L) {
        throw new ClientRuntimeException(StringTable.STR_HALT0_NOT_FOUND);
      }

      procMapsShutdownPatcher.address = longValue + symbolAddress;
      procMapsShutdownPatcher.randomAccessFile =
          new RandomAccessFile(StringTable.STR_PROC_SELF_MEM.readString(), "rw");
    } catch (Exception exception) {
      throw new ClientRuntimeException(exception);
    }

    this.handle = handle2;
  }

  public final void execute() {
    try {
      this.randomAccessFile.seek(this.address);
      if (WindowsEnvironmentKeys.isReady()) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        FilteredDataOutput filteredDataOutput;
        (filteredDataOutput = new FilteredDataOutput(output)).write(72);
        filteredDataOutput.write(184);
        filteredDataOutput.writeLong(Long.reverseBytes(this.handle));
        filteredDataOutput.write(72);
        filteredDataOutput.write(49);
        filteredDataOutput.write(255);
        filteredDataOutput.write(255);
        filteredDataOutput.write(208);
        this.randomAccessFile.write(output.toByteArray());
      } else if (WindowsEnvironmentKeys.isValid()) {
        ByteArrayOutputStream output2 = new ByteArrayOutputStream();
        FilteredDataOutput filteredDataOutput2;
        (filteredDataOutput2 = new FilteredDataOutput(output2)).write(184);
        filteredDataOutput2.writeInt(Integer.reverseBytes((int) this.handle));
        filteredDataOutput2.write(106);
        filteredDataOutput2.write(0);
        filteredDataOutput2.write(255);
        filteredDataOutput2.write(208);
        this.randomAccessFile.write(output2.toByteArray());
      } else if (WindowsEnvironmentKeys.isActive()) {
        ByteBufferWriter byteBufferWriter = new ByteBufferWriter();
        NativeMemoryAddressCheck.applyInt(8, this.handle, byteBufferWriter);
        NativeMemoryAddressCheck.applyInt(0, 0L, byteBufferWriter);
        byteBufferWriter.applyInt(0);
        byteBufferWriter.applyInt(1);
        byteBufferWriter.applyInt(63);
        byteBufferWriter.applyInt(214);
        this.randomAccessFile.write(byteBufferWriter.getByteArray());
      }
    } catch (Exception exception) {
      throw new ClientRuntimeException(exception);
    }
  }
}
