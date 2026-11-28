package com.doomsdayclient.platform;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public final class PathResolver extends DirectoryWatcher {
  public PathResolver(DoomsDay doomsDay) {
    super(doomsDay);
  }

  private ZipInputStream openArchive() throws IOException {
    return new ZipInputStream(
        new BufferedInputStream(
            new FileInputStream(super.doomsDay.clientConfig.getProtectedString3().readString())));
  }

  @Override
  public final boolean matchesProtectedString(ProtectedString entryName) {
    try (ZipInputStream archive = openArchive()) {
      for (ZipEntry entry; (entry = archive.getNextEntry()) != null; ) {
        if (entryName.checkString(entry.getName())) {
          return true;
        }
      }
    } catch (Exception failure) {
      ClientLog.applyThrowable(failure);
    }
    return false;
  }

  @Override
  public final byte[] getByteArray(ProtectedString entryName) {
    try (ZipInputStream archive = openArchive()) {
      for (ZipEntry entry; (entry = archive.getNextEntry()) != null; ) {
        if (entryName.checkString(entry.getName())) {
          return archive.readAllBytes();
        }
      }
    } catch (Exception failure) {
      ClientLog.applyThrowable(failure);
    }
    return null;
  }

  @Override
  public final void applyProtectedString(ProtectedString entryName, byte[] contents) {
    ByteArrayOutputStream archiveBytes = new ByteArrayOutputStream();
    try {
      try (ZipInputStream source = openArchive();
          ZipOutputStream destination = new ZipOutputStream(archiveBytes)) {
        for (ZipEntry entry; (entry = source.getNextEntry()) != null; ) {
          if (!entryName.checkString(entry.getName())) {
            destination.putNextEntry(entry);
            source.transferTo(destination);
            destination.closeEntry();
          }
        }
        destination.putNextEntry(new ZipEntry(entryName.readString()));
        destination.write(contents);
        destination.closeEntry();
      }
      try (FileOutputStream destination =
          new FileOutputStream(super.doomsDay.clientConfig.getProtectedString3().readString())) {
        archiveBytes.writeTo(destination);
      }
    } catch (Exception failure) {
      ClientLog.applyThrowable(failure);
    }
  }
}
