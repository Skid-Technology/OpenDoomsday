package com.doomsdayclient.jvm;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.probe.FileInputProbe;
import com.doomsdayclient.platform.probe.FileSystemProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DoomsdayResourceUrlHelper {
  private static FileSystemProbe fileSystemProbe;
  private static FileSystemProbe fileSystemProbe2;
  public boolean enabled;
  public boolean active;
  public boolean visible;
  public boolean initialized;
  public boolean running = true;
  public boolean loaded = false;
  public boolean ready;
  public boolean cancelled;
  public boolean dirty;
  public boolean focused;
  public boolean pressed;
  public int index;
  public ProtectedString[] protectedStrings;

  public static FileSystemProbe getFileSystemProbe(DoomsDay doomsDay) {
    if (fileSystemProbe == null) {
      applyDoomsDay(doomsDay);
    }

    return fileSystemProbe;
  }

  public static void setDoomsDay(DoomsDay doomsDay) {
    if (fileSystemProbe == null && fileSystemProbe2 == null) {
      applyDoomsDay(doomsDay);
    }

    if (fileSystemProbe != null || fileSystemProbe2 != null) {
      FastArrayList fastArrayList = new FastArrayList();
      if (fileSystemProbe != null) {
        fileSystemProbe.setFastArrayList(fastArrayList);
      }

      if (fileSystemProbe2 != null) {
        fileSystemProbe2.setFastArrayList(fastArrayList);
      }

      if (WindowsEnvironmentKeys.isSupported()) {
        FastArrayList fastArrayList2 = new FastArrayList(fastArrayList.getIndex());

        for (int index2 = 0; index2 < fastArrayList.getIndex(); index2++) {
          ProtectedString resourcePath =
              ((FileSystemProbe) fastArrayList.getObject(index2)).getProtectedString();
          ProtectedString text = resourcePath.withInt(resourcePath.fromInt(58) + 1);
          fastArrayList2.matchesObject(text);
        }

        ArrayList items = new ArrayList();
        doomsDay.nativeBridge.getInt((List) items);
        Iterator iterator = items.iterator();

        while (iterator.hasNext()) {
          Object[] item;
          char[] characters = (char[]) (item = (Object[]) iterator.next())[0];
          char[] characters2 = (char[]) item[1];
          if (characters.length == 4) {
            ProtectedString text2 = new ProtectedString(characters);
            ProtectedString text3 = new ProtectedString(characters2);
            int intValue = ((int[]) item[2])[0];
            if (text2.matchesProtectedString(StringTable.STR_FILE)) {
              for (int index3 = 0; index3 < fastArrayList2.getIndex(); index3++) {
                if (text3.containsProtectedString(
                        (ProtectedString) fastArrayList2.getObject(index3))
                    && doomsDay.nativeBridge.matchesLong(intValue)) {
                  ClientLog.setProtectedCharSeque(
                      new ProtectedStringBuilder(StringTable.STR_CLOSED)
                          .appendProtectedCharSeque(text3));
                }
              }
            }
          }

          UnsafeMemory.setCharArray(characters);
          UnsafeMemory.setCharArray(characters2);
        }
      }

      if (fileSystemProbe != null) {
        fileSystemProbe.execute();
      }

      if (fileSystemProbe2 != null) {
        fileSystemProbe2.execute();
      }
    }
  }

  private static void applyDoomsDay(DoomsDay doomsDay) {
    if (doomsDay.ticks == DoomsDay.offset || doomsDay.ticks == DoomsDay.size) {
      ProtectedString text =
          WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_CLASS_PATH);
      ProtectedString[] protectedStringArray;
      if (WindowsEnvironmentKeys.isSupported()) {
        protectedStringArray = text.getProtectedStringArray(';');
      } else {
        protectedStringArray = text.getProtectedStringArray(':');
      }

      ProtectedString[] texts = protectedStringArray;
      int count = protectedStringArray.length;

      for (int textIndex = 0; textIndex < count; textIndex++) {
        ProtectedString text2;
        if ((text2 = texts[textIndex]).isValidProtectedString(StringTable.STR_VERSIONS)
            && text2.containsProtectedString(StringTable.STR_JAR)) {
          ProtectedString text3 =
              new ProtectedStringBuilder(text2.append(0, text2.getInt() - 4))
                  .appendProtectedCharSeque(StringTable.STR_JSON)
                  .getProtectedString();
          FileSystemProbe fileSystemProbe3;
          byte[] byteValues =
              new byte
                  [(int) (fileSystemProbe3 = new FileSystemProbe(text3.readString())).getLong()];
          FileInputProbe fileInputProbe;
          (fileInputProbe = new FileInputProbe(fileSystemProbe3)).getInt(byteValues);
          fileInputProbe.execute();
          ProtectedString text4 = new ProtectedString(byteValues);
          UnsafeMemory.setByteArray(byteValues);
          if (text4.isValidProtectedString(StringTable.STR_DOOMSDAYARGS)
              || text4.isValidProtectedString(StringTable.STR_DOOMSDAYCLIENT_COM)) {
            FileSystemProbe fileSystemProbe4 =
                (fileSystemProbe = fileSystemProbe3.append()).append().append();
            FileSystemProbe fileSystemProbe5 =
                new FileSystemProbe(fileSystemProbe4, StringTable.protectedString82);
            FileSystemProbe fileSystemProbe6 =
                new FileSystemProbe(fileSystemProbe5, StringTable.STR_COM);
            fileSystemProbe2 = new FileSystemProbe(fileSystemProbe6, StringTable.STR_DOOMSDAY3);
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_VERSIONS_DIR)
                    .appendProtectedCharSeque(fileSystemProbe.getProtectedString()));
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_DOOMSDAY_DIR)
                    .appendProtectedCharSeque(fileSystemProbe2.getProtectedString()));
          }
        }
      }
    }
  }
}
