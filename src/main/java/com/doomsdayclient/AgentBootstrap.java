package com.doomsdayclient;

import com.doomsdayclient.agent.AbstractClassDumper;
import com.doomsdayclient.agent.BootstrapClassExtractor;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.FileSystemProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CollectionPredicate;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.zip.ZipOutputStream;

public class AgentBootstrap extends AbstractClassDumper {
  public NativeBridge nativeBridge;

  @Override
  public void setObject(Object nativeBridge2) {
    this.nativeBridge = (NativeBridge) nativeBridge2;
  }

  @Override
  public void setProtectedString(ProtectedString protectedString) {
    this.nativeBridge.readLong();
    BootstrapClassExtractor bootstrapClassExtractor = new BootstrapClassExtractor(protectedString);
    this.nativeBridge.findInt(bootstrapClassExtractor);
    ClientLog.setProtectedCharSeque(StringTable.STR_GET);
    Class[] types = (Class[]) this.nativeBridge.createObject();
    ClientLog.setCharSequence(String.valueOf(types.length));
    String text = StringTable.STR_0X2.readString();
    String text2 = StringTable.STR_JAVA_LANG.readString();

    for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
      if (!types[typeIndex].isArray()
          && !types[typeIndex].isPrimitive()
          && !types[typeIndex].getName().contains(text)
          && !types[typeIndex].getName().startsWith(text2)) {
        ClientLog.setCharSequence(types[typeIndex].getName());
        this.nativeBridge.getInt(new Class[] {types[typeIndex]});
      }
    }

    try {
      Iterator iterator = bootstrapClassExtractor.fastHashMap.iterator();

      while (iterator.hasNext()) {
        ((ZipOutputStream) ((CollectionPredicate) iterator.next()).object2).close();
      }

      for (CollectionPredicate collectionPredicate : bootstrapClassExtractor.fastHashMap2) {
        try {
          File file;
          (file =
                  new File(
                      bootstrapClassExtractor.file,
                      ((String) collectionPredicate.object).replace('/', '_').replace('\\', '_')
                          + ".jar"))
              .getParentFile()
              .mkdirs();
          FileOutputStream fileOutputStream = new FileOutputStream(file);
          ((ByteArrayOutputStream) collectionPredicate.object2).writeTo(fileOutputStream);
          fileOutputStream.close();
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }

    this.nativeBridge.getInt();
  }

  @Override
  public void applyProtectedString(ProtectedString text) {
    Class[] types = (Class[]) this.nativeBridge.createObject();
    ClientLog.setCharSequence(String.valueOf(types.length));
    String text2 = StringTable.STR_0X2.readString();
    String text3 = StringTable.STR_JAVA_LANG.readString();
    ProtectedStringBuilder builder = new ProtectedStringBuilder();

    for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
      if (!types[typeIndex].isArray()
          && !types[typeIndex].isPrimitive()
          && !types[typeIndex].getName().contains(text2)
          && !types[typeIndex].getName().startsWith(text3)) {
        ClientLog.setCharSequence(types[typeIndex].getName());
        builder.appendString(types[typeIndex].getName());
        builder.appendChar('\n');
      }
    }

    if (text != null) {
      new FileSystemProbe(text).setByteArray(builder.getByteArray());
    }
  }
}
