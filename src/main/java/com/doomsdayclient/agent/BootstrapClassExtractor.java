package com.doomsdayclient.agent;

import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.collections.FastHashSet;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.function.Function;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public final class BootstrapClassExtractor implements Function {
  public File file;
  public FastHashMap fastHashMap = new FastHashMap();
  public FastHashMap fastHashMap2 = new FastHashMap();
  private FastHashMap fastHashMap3 = new FastHashMap();
  private FastHashSet fastHashSet = new FastHashSet();
  private FastHashSet fastHashSet2 = new FastHashSet();

  public BootstrapClassExtractor(ProtectedString text) {
    this.file = new File(text.readString());
  }

  @Override
  public final Object apply(Object arguments) {
    ClassLoader classLoader = (ClassLoader) ((Object[]) arguments)[0];
    if (((Object[]) arguments)[2] == null) {
      return null;
    } else {
      byte[] bytes = (byte[]) ((Object[]) arguments)[4];
      String className = new ClassReader(bytes).getString();
      String loaderName = (String) this.fastHashMap3.getObject(classLoader);
      String text;
      if (classLoader != null) {
        if ((text = (String) this.fastHashMap3.getObject(classLoader)) == null) {
          loaderName = classLoader.getClass().getName();
          String text2 = loaderName.substring(loaderName.lastIndexOf(46) + 1);
          text2 = text2 + '@';
          String text3;
          text = text3 = text2 + classLoader.hashCode();

          while (this.fastHashSet.matchesObject(text)) {
            text = text3 = text3 + "_0";
          }

          this.fastHashMap3.createObject(classLoader, text);
          this.fastHashSet.supportsObject(text);
        }
      } else {
        text = "bootstrap";
      }

      try {
        ZipOutputStream zipOutputStream;
        if ((zipOutputStream = (ZipOutputStream) this.fastHashMap.getObject(text)) == null) {
          ByteArrayOutputStream archiveBytes = new ByteArrayOutputStream();
          zipOutputStream = new ZipOutputStream(archiveBytes);
          this.fastHashMap.createObject(text, zipOutputStream);
          this.fastHashMap2.createObject(text, archiveBytes);
        }

        String text4;
        className = text4 = text + '/' + className;

        for (int index = 0; this.fastHashSet2.matchesObject(className + ".class"); index++) {
          className = text4 + '_' + index;
        }

        className = className + ".class";
        this.fastHashSet2.supportsObject(className);
        ZipEntry zipEntry = new ZipEntry(className);
        zipOutputStream.putNextEntry(zipEntry);
        zipOutputStream.write(bytes);
        zipOutputStream.closeEntry();
      } catch (Exception exception) {
        exception.printStackTrace();
      }

      return null;
    }
  }
}
