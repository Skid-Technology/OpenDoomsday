package com.doomsdayclient.gui.theme;

import com.doomsdayclient.reflect.FieldInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;

public abstract class TextureResourceHandle {
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public static final int SIZE = 2;
  public static final int LENGTH = 3;
  public static final int CAPACITY = 4;
  public static final int OFFSET = 5;
  public static final int DELAY = 6;
  public static final int TICKS = 7;
  public static final int COLOR = 8;
  public static final int WIDTH = 9;
  public static final int HEIGHT = 10;
  public static final int X = 11;
  public static final int Y = 12;
  public static final int Z = 13;
  private int index;
  private int count;
  private int size;
  public static FieldInvoker fieldInvoker;

  public TextureResourceHandle(int index2, int count2, int size2) {
    this.index = index2;
    this.count = count2;
    this.size = size2;
  }

  public int getCount() {
    return this.count;
  }

  public int getIndex() {
    return this.index;
  }

  public int getSize() {
    return this.size;
  }

  public abstract Object getObject();

  public abstract Object readObject();

  public abstract void execute();

  public abstract TextureResourceHandle getTextureResourceHan();

  public static TextureResourceHandle createTextureResourceHan(
      byte[] bytes, int intValue, int intValue2, int intValue3) {
    if (fieldInvoker == null) {
      fieldInvoker =
          Reflector.createJvmFieldAccessor(CustomFontTextureHandle.class, StringTable.STR_BIII_V);
    }

    return fieldInvoker != null
        ? (TextureResourceHandle) fieldInvoker.getObject(bytes, intValue, intValue2, intValue3)
        : null;
  }
}
