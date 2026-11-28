package com.doomsdayclient.platform;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.FileInputProbe;
import com.doomsdayclient.platform.probe.FileOutputProbe;
import com.doomsdayclient.platform.probe.FileSystemProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class FileAccessHelper extends DirectoryWatcher {
  public FileAccessHelper(DoomsDay doomsDay2) {
    super(doomsDay2);
  }

  @Override
  public final boolean matchesProtectedString(ProtectedString text) {
    FileSystemProbe[] fileSystemProbeArray =
        super.doomsDay.clientConfig.getFileSystemProbe().getFileSystemProbeArray();

    for (int fileSystemProbeIndex = 0;
        fileSystemProbeIndex < fileSystemProbeArray.length;
        fileSystemProbeIndex++) {
      if (text.matchesProtectedCharSeque(
          fileSystemProbeArray[fileSystemProbeIndex].readProtectedString())) {
        return true;
      }
    }

    return false;
  }

  @Override
  public final byte[] getByteArray(ProtectedString text) {
    try {
      if (super.doomsDay.clientConfig.getFileSystemProbe() == null) {
        return null;
      }

      FileSystemProbe fileSystemProbe = null;
      FileSystemProbe[] fileSystemProbeArray =
          super.doomsDay.clientConfig.getFileSystemProbe().getFileSystemProbeArray();

      for (int fileSystemProbeIndex = 0;
          fileSystemProbeIndex < fileSystemProbeArray.length;
          fileSystemProbeIndex++) {
        if (text.matchesProtectedCharSeque(
            fileSystemProbeArray[fileSystemProbeIndex].readProtectedString())) {
          fileSystemProbe = fileSystemProbeArray[fileSystemProbeIndex];
          break;
        }
      }

      if (fileSystemProbe != null && fileSystemProbe.isActive()) {
        byte[] byteValues = new byte[1024];
        byte[] byteValues2 = new byte[(int) fileSystemProbe.getLong()];
        FileInputProbe fileInputProbe = new FileInputProbe(fileSystemProbe);
        int total = 0;

        int bytesRead;
        while ((bytesRead = fileInputProbe.createInt(byteValues, byteValues.length)) > 0) {
          for (int byteValueIndex = 0; byteValueIndex < bytesRead; byteValueIndex++) {
            byteValues2[total + byteValueIndex] = byteValues[byteValueIndex];
          }

          total += bytesRead;
        }

        UnsafeMemory.setByteArray(byteValues);
        fileInputProbe.execute();

        try {
          if ((fileSystemProbe = new FileSystemProbe(StringTable.STR_OPTIONS_TXT)).isActive()) {
            byte[] byteValues3 = new byte[4096];
            FileInputProbe fileInputProbe2 = new FileInputProbe(fileSystemProbe);

            while (fileInputProbe2.createInt(byteValues3, byteValues3.length) > 0) {}

            UnsafeMemory.setByteArray(byteValues3);
            fileInputProbe2.execute();
          }
        } catch (Exception exception) {
          ClientLog.applyThrowable(exception);
        }

        return byteValues2;
      }
    } catch (Exception exception2) {
      ClientLog.applyThrowable(exception2);
    }

    return null;
  }

  @Override
  public final void applyProtectedString(ProtectedString text, byte[] bytes) {
    if (super.doomsDay.clientConfig.getFileSystemProbe() != null) {
      try {
        FileSystemProbe fileSystemProbe = null;
        FileSystemProbe[] fileSystemProbeArray =
            super.doomsDay.clientConfig.getFileSystemProbe().getFileSystemProbeArray();

        for (int fileSystemProbeIndex = 0;
            fileSystemProbeIndex < fileSystemProbeArray.length;
            fileSystemProbeIndex++) {
          if (text.matchesProtectedCharSeque(
              fileSystemProbeArray[fileSystemProbeIndex].readProtectedString())) {
            fileSystemProbe = fileSystemProbeArray[fileSystemProbeIndex];
            break;
          }
        }

        if (fileSystemProbe == null) {
          fileSystemProbe =
              new FileSystemProbe(super.doomsDay.clientConfig.getFileSystemProbe(), text);
        }

        FileOutputProbe fileOutputProbe;
        (fileOutputProbe = new FileOutputProbe(fileSystemProbe)).setByteArray(bytes);
        fileOutputProbe.execute();
      } catch (Exception exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }
}
