package com.doomsdayclient.lib.asm;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.agent.BytecodeSliceCursor;
import com.doomsdayclient.exception.ClientTypeNotPresentException;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public final class ClassWriter extends ClassVisitor {
  public static boolean enabled;
  private final int index;
  private int count;
  private final Symbol symbol;
  private int size;
  private int length;
  private int capacity;
  private int offset;
  private int[] ints;
  private FieldWriter fieldWriter;
  private FieldWriter fieldWriter2;
  private MethodWriter methodWriter;
  private MethodWriter methodWriter2;
  private int delay;
  private ByteVector byteVector;
  private int ticks;
  private int color;
  private int width;
  private int height;
  private ByteVector byteVector2;
  private AnnotationWriter annotationWriter;
  private AnnotationWriter annotationWriter2;
  private AnnotationWriter annotationWriter3;
  private AnnotationWriter annotationWriter4;
  private ModuleWriter moduleWriter;
  private int x;
  private int y;
  private ByteVector byteVector3;
  private int z;
  private ByteVector byteVector4;
  private RecordComponentWriter recordComponentWriter;
  private RecordComponentWriter recordComponentWriter2;
  private Attribute attribute;
  private int keyCode;
  private static FastArrayList fastArrayList = new FastArrayList();

  static {
    applyProtectedString(
        StringTable.STR_NET_MINECRAFT_CLASS_1937,
        StringTable.STR_NET_MINECRAFT_CLASS_1297,
        StringTable.STR_JAVA_LANG_OBJECT);
    applyProtectedString(
        StringTable.STR_NET_MINECRAFT_CLASS_1297,
        StringTable.STR_NET_MINECRAFT_CLASS_243,
        StringTable.STR_JAVA_LANG_OBJECT);
  }

  public ClassWriter() {
    this(null, 0);
  }

  public ClassWriter(ClassReader classReader, int index2) {
    super((byte) 0);
    this.index = index2;
    this.symbol = classReader == null ? new Symbol(this) : new Symbol(this, classReader);
    if ((index2 & 2) != 0) {
      this.keyCode = 4;
    } else if ((index2 & 1) != 0) {
      this.keyCode = 1;
    } else {
      this.keyCode = 0;
    }
  }

  private boolean isActive() {
    return ((this.index & 4) == 4);
  }

  @Override
  public final void applyInt(
      int count2, int size2, String text, String text2, String text3, String[] strings) {
    this.count = count2;
    this.size = size2;
    this.length = this.symbol.createInt(count2 & 65535, text);
    if (text2 != null) {
      this.width = this.symbol.getInt(text2);
    }

    this.capacity = text3 == null ? 0 : this.symbol.getSymbolTable(text3).index;
    if (strings != null && strings.length > 0) {
      this.offset = strings.length;
      this.ints = new int[this.offset];

      for (int intIndex = 0; intIndex < this.offset; intIndex++) {
        this.ints[intIndex] = this.symbol.getSymbolTable(strings[intIndex]).index;
      }
    }

    if (this.keyCode == 1 && (count2 & 65535) >= 51) {
      this.keyCode = 2;
    }
  }

  @Override
  public final void applyString(String text, String text2) {
    if (text != null) {
      this.height = this.symbol.getInt(text);
    }

    if (text2 != null) {
      this.byteVector2 = new ByteVector().append(text2, 0, Integer.MAX_VALUE);
    }
  }

  @Override
  public final ModuleVisitor createModuleVisitor(String text, int intValue, String text2) {
    return this.moduleWriter =
        new ModuleWriter(
            this.symbol,
            this.symbol.findSymbolTable(text).index,
            intValue,
            text2 == null ? 0 : this.symbol.getInt(text2));
  }

  @Override
  public final void setString(String string) {
    this.x = this.symbol.getSymbolTable(string).index;
  }

  @Override
  public final void applyString(String text, String text2, String text3) {
    this.ticks = this.symbol.getSymbolTable(text).index;
    if (text2 != null && text3 != null) {
      this.color = this.symbol.createInt(text2, text3);
    }
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(String text, boolean flag) {
    return flag
        ? (this.annotationWriter =
            AnnotationWriter.createAnnotationWriter(this.symbol, text, this.annotationWriter))
        : (this.annotationWriter2 =
            AnnotationWriter.createAnnotationWriter(this.symbol, text, this.annotationWriter2));
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    return flag
        ? (this.annotationWriter3 =
            AnnotationWriter.createAnnotationWriter(
                this.symbol, intValue, typePath, text, this.annotationWriter3))
        : (this.annotationWriter4 =
            AnnotationWriter.createAnnotationWriter(
                this.symbol, intValue, typePath, text, this.annotationWriter4));
  }

  @Override
  public final void setAttribute(Attribute attribute2) {
    attribute2.attribute = this.attribute;
    this.attribute = attribute2;
  }

  @Override
  public final void applyString(String text) {
    if (this.byteVector3 == null) {
      this.byteVector3 = new ByteVector();
    }

    this.y++;
    this.byteVector3.withInt(this.symbol.getSymbolTable(text).index);
  }

  @Override
  public final void onString(String text) {
    if (this.byteVector4 == null) {
      this.byteVector4 = new ByteVector();
    }

    this.z++;
    this.byteVector4.withInt(this.symbol.getSymbolTable(text).index);
  }

  @Override
  public final void applyString(String text, String text2, String text3, int intValue) {
    if (this.byteVector == null) {
      this.byteVector = new ByteVector();
    }

    SymbolTable symbolTable;
    if ((symbolTable = this.symbol.getSymbolTable(text)).size == 0) {
      this.delay++;
      this.byteVector.withInt(symbolTable.index);
      this.byteVector.withInt(text2 == null ? 0 : this.symbol.getSymbolTable(text2).index);
      this.byteVector.withInt(text3 == null ? 0 : this.symbol.getInt(text3));
      this.byteVector.withInt(intValue);
      symbolTable.size = this.delay;
    }
  }

  @Override
  public final RecordComponentVisitor createRecordComponentVis(
      String text, String text2, String text3) {
    RecordComponentWriter recordComponentWriter3 =
        new RecordComponentWriter(this.symbol, text, text2, text3);
    if (this.recordComponentWriter == null) {
      this.recordComponentWriter = recordComponentWriter3;
    } else {
      this.recordComponentWriter2.recordComponentWriter = recordComponentWriter3;
    }

    return this.recordComponentWriter2 = recordComponentWriter3;
  }

  @Override
  public final FieldVisitor createFieldVisitor(
      int intValue, String text, String text2, String text3, Object value) {
    FieldWriter fieldWriter3 = new FieldWriter(this.symbol, intValue, text, text2, text3, value);
    if (this.fieldWriter == null) {
      this.fieldWriter = fieldWriter3;
    } else {
      this.fieldWriter2.fieldWriter = fieldWriter3;
    }

    return this.fieldWriter2 = fieldWriter3;
  }

  @Override
  public final MethodVisitor createMethodVisitor(
      int intValue, String text, String text2, String text3, String[] strings) {
    Symbol symbol2 = this.symbol;
    int keyCode2 = this.keyCode;
    boolean active = this.isActive();
    MethodWriter methodWriter3 =
        new MethodWriter(symbol2, intValue, text, text2, text3, strings, keyCode2, active);
    if (this.methodWriter == null) {
      this.methodWriter = methodWriter3;
    } else {
      this.methodWriter2.methodVisitor = methodWriter3;
    }

    return this.methodWriter2 = methodWriter3;
  }

  public final MethodWriter createMethodWriter(
      int intValue, String text, String text2, String text3, String[] strings, int intValue2) {
    Symbol symbol2 = this.symbol;
    boolean active = this.isActive();
    MethodWriter methodWriter3 =
        new MethodWriter(symbol2, intValue, text, text2, text3, strings, intValue2, active);
    if (this.methodWriter == null) {
      this.methodWriter = methodWriter3;
    } else {
      this.methodWriter2.methodVisitor = methodWriter3;
    }

    return this.methodWriter2 = methodWriter3;
  }

  public final byte[] getByteArray() {
    while (true) {
      int total = 24 + 2 * this.offset;
      int count2 = 0;

      for (FieldWriter index2 = this.fieldWriter; index2 != null; index2 = index2.fieldWriter) {
        count2++;
        total += index2.getInt();
      }

      int count3 = 0;

      for (MethodWriter index3 = this.methodWriter;
          index3 != null;
          index3 = (MethodWriter) index3.methodVisitor) {
        count3++;
        total += index3.getInt();
      }

      int total2 = 0;
      if (this.byteVector != null) {
        total2 = 1;
        total += 8 + this.byteVector.index;
        this.symbol.getInt("InnerClasses");
      }

      if (this.ticks != 0) {
        total2++;
        total += 10;
        this.symbol.getInt(Constants.getString7());
      }

      if ((this.size & 4096) != 0 && (this.count & 65535) < 49) {
        total2++;
        total += 6;
        this.symbol.getInt("Synthetic");
      }

      if (this.width != 0) {
        total2++;
        total += 8;
        this.symbol.getInt("Signature");
      }

      if (this.height != 0) {
        total2++;
        total += 8;
        this.symbol.getInt("SourceFile");
      }

      if (this.byteVector2 != null) {
        total2++;
        total += 6 + this.byteVector2.index;
        this.symbol.getInt(Constants.getString8());
      }

      if ((this.size & 131072) != 0) {
        total2++;
        total += 6;
        this.symbol.getInt("Deprecated");
      }

      if (this.annotationWriter != null) {
        total2++;
        total += this.annotationWriter.getInt("RuntimeVisibleAnnotations");
      }

      if (this.annotationWriter2 != null) {
        total2++;
        total += this.annotationWriter2.getInt("RuntimeInvisibleAnnotations");
      }

      if (this.annotationWriter3 != null) {
        total2++;
        total += this.annotationWriter3.getInt("RuntimeVisibleTypeAnnotations");
      }

      if (this.annotationWriter4 != null) {
        total2++;
        total += this.annotationWriter4.getInt("RuntimeInvisibleTypeAnnotations");
      }

      if (this.symbol.readInt() > 0) {
        total2++;
        total += this.symbol.readInt();
      }

      if (this.moduleWriter != null) {
        total2 += this.moduleWriter.getInt();
        total += this.moduleWriter.readInt();
      }

      if (this.x != 0) {
        total2++;
        total += 8;
        this.symbol.getInt(Constants.createString());
      }

      if (this.byteVector3 != null) {
        total2++;
        total += 8 + this.byteVector3.index;
        this.symbol.getInt(Constants.buildString());
      }

      if (this.byteVector4 != null) {
        total2++;
        total += 8 + this.byteVector4.index;
        this.symbol.getInt(Constants.readString());
      }

      int count4 = 0;
      int total3 = 0;
      if ((this.size & 65536) != 0 || this.recordComponentWriter != null) {
        for (RecordComponentWriter index4 = this.recordComponentWriter;
            index4 != null;
            index4 = index4.recordComponentWriter) {
          count4++;
          total3 += index4.getInt();
        }

        total2++;
        total += total3 + 8;
        this.symbol.getInt(Constants.getString());
      }

      if (this.attribute != null) {
        total2 += this.attribute.getInt();
        total += this.attribute.getInt(this.symbol);
      }

      total += this.symbol.getInt();
      int size2;
      if ((size2 = this.symbol.getSize()) > 65535) {
        throw new ClassTooLargeException(this.symbol.getString(), size2);
      }

      ByteVector byteVector5;
      (byteVector5 = new ByteVector(total)).appendInt2(-889275714).appendInt2(this.count);
      this.symbol.setByteVector(byteVector5);
      size2 = (this.count & 65535) < 49 ? 4096 : 0;
      byteVector5.withInt(this.size & ~size2).withInt(this.length).withInt(this.capacity);
      byteVector5.withInt(this.offset);

      for (int intIndex = 0; intIndex < this.offset; intIndex++) {
        byteVector5.withInt(this.ints[intIndex]);
      }

      byteVector5.withInt(count2);

      for (FieldWriter index5 = this.fieldWriter; index5 != null; index5 = index5.fieldWriter) {
        index5.setByteVector(byteVector5);
      }

      byteVector5.withInt(count3);
      boolean flag = false;
      boolean flag2 = false;

      for (MethodWriter index6 = this.methodWriter;
          index6 != null;
          index6 = (MethodWriter) index6.methodVisitor) {
        flag |= index6.isActive();
        flag2 |= index6.hasActive();
        index6.setByteVector(byteVector5);
      }

      byteVector5.withInt(total2);
      if (this.byteVector != null) {
        byteVector5
            .withInt(this.symbol.getInt("InnerClasses"))
            .appendInt2(this.byteVector.index + 2)
            .withInt(this.delay)
            .append(this.byteVector.bytes, 0, this.byteVector.index);
      }

      if (this.ticks != 0) {
        byteVector5
            .withInt(this.symbol.getInt(Constants.getString7()))
            .appendInt2(4)
            .withInt(this.ticks)
            .withInt(this.color);
      }

      if ((this.size & 4096) != 0 && (this.count & 65535) < 49) {
        byteVector5.withInt(this.symbol.getInt("Synthetic")).appendInt2(0);
      }

      if (this.width != 0) {
        byteVector5.withInt(this.symbol.getInt("Signature")).appendInt2(2).withInt(this.width);
      }

      if (this.height != 0) {
        byteVector5.withInt(this.symbol.getInt("SourceFile")).appendInt2(2).withInt(this.height);
      }

      if (this.byteVector2 != null) {
        size2 = this.byteVector2.index;
        byteVector5
            .withInt(this.symbol.getInt(Constants.getString8()))
            .appendInt2(size2)
            .append(this.byteVector2.bytes, 0, size2);
      }

      if ((this.size & 131072) != 0) {
        byteVector5.withInt(this.symbol.getInt("Deprecated")).appendInt2(0);
      }

      AnnotationWriter.applySymbol(
          this.symbol,
          this.annotationWriter,
          this.annotationWriter2,
          this.annotationWriter3,
          this.annotationWriter4,
          byteVector5);
      this.symbol.applyByteVector(byteVector5);
      if (this.moduleWriter != null) {
        this.moduleWriter.setByteVector(byteVector5);
      }

      if (this.x != 0) {
        byteVector5
            .withInt(this.symbol.getInt(Constants.createString()))
            .appendInt2(2)
            .withInt(this.x);
      }

      if (this.byteVector3 != null) {
        byteVector5
            .withInt(this.symbol.getInt(Constants.buildString()))
            .appendInt2(this.byteVector3.index + 2)
            .withInt(this.y)
            .append(this.byteVector3.bytes, 0, this.byteVector3.index);
      }

      if (this.byteVector4 != null) {
        byteVector5
            .withInt(this.symbol.getInt(Constants.readString()))
            .appendInt2(this.byteVector4.index + 2)
            .withInt(this.z)
            .append(this.byteVector4.bytes, 0, this.byteVector4.index);
      }

      if ((this.size & 65536) != 0 || this.recordComponentWriter != null) {
        byteVector5
            .withInt(this.symbol.getInt(Constants.getString()))
            .appendInt2(total3 + 2)
            .withInt(count4);

        for (RecordComponentWriter index7 = this.recordComponentWriter;
            index7 != null;
            index7 = index7.recordComponentWriter) {
          index7.setByteVector(byteVector5);
        }
      }

      if (this.attribute != null) {
        this.attribute.applySymbol(this.symbol, byteVector5);
      }

      if (!flag2) {
        return byteVector5.bytes;
      }

      byte[] bytes = byteVector5.bytes;
      AttributeSet attributeSet;
      (attributeSet = new AttributeSet()).setAttribute(this.attribute);

      for (FieldWriter index8 = this.fieldWriter; index8 != null; index8 = index8.fieldWriter) {
        index8.setAttributeSet(attributeSet);
      }

      for (MethodWriter index9 = this.methodWriter;
          index9 != null;
          index9 = (MethodWriter) index9.methodVisitor) {
        index9.setAttributeSet(attributeSet);
      }

      for (RecordComponentWriter index10 = this.recordComponentWriter;
          index10 != null;
          index10 = index10.recordComponentWriter) {
        index10.setAttributeSet(attributeSet);
      }

      Attribute[] attributeArray = attributeSet.getAttributeArray();
      this.fieldWriter = null;
      this.fieldWriter2 = null;
      this.methodWriter = null;
      this.methodWriter2 = null;
      this.annotationWriter = null;
      this.annotationWriter2 = null;
      this.annotationWriter3 = null;
      this.annotationWriter4 = null;
      this.moduleWriter = null;
      this.x = 0;
      this.y = 0;
      this.byteVector3 = null;
      this.z = 0;
      this.byteVector4 = null;
      this.recordComponentWriter = null;
      this.recordComponentWriter2 = null;
      this.attribute = null;
      this.keyCode = flag ? 3 : 0;
      new ClassReader(bytes, false).applyClassVisitor(this, attributeArray, (flag ? 8 : 0) | 256);
    }
  }

  public final String createString(String text, String text2) {
    return this.computeString(text, text2);
  }

  public static final void applyProtectedString(
      ProtectedString text, ProtectedString text2, ProtectedString text3) {
    fastArrayList.matchesObject(new ClassHierarchyEntry(text, text2, text3));
  }

  private String computeString(String text, String text2) {
    if (!text2.equals("java/lang/Object") && !text.equals("java/lang/Object")) {
      if (DoomsDay.bytecodePatchBuffer != null) {
        if (DoomsDay.bytecodePatchBuffer.matchesString(text, text2)) {
          return text;
        }

        if (DoomsDay.bytecodePatchBuffer.matchesString(text2, text)) {
          return text2;
        }

        BytecodeSliceCursor bytecodeSliceCursor;
        if ((bytecodeSliceCursor = DoomsDay.bytecodePatchBuffer.getBytecodeSliceCurso(text))
            != null) {
          while ((bytecodeSliceCursor = bytecodeSliceCursor.bytecodeSliceCursor) != null
              && !DoomsDay.bytecodePatchBuffer.matchesString(bytecodeSliceCursor.string, text2)) {}

          if (bytecodeSliceCursor != null) {
            return bytecodeSliceCursor.string;
          }
        }
      }

      if (text.endsWith("Stack") && text2.endsWith("Dispatcher")) {
        return "java/lang/Object";
      } else if (text.endsWith("Renderer") && text2.endsWith("Stack")) {
        return "java/lang/Object";
      } else if (text.endsWith("Level") && text2.endsWith("Entity")) {
        return "java/lang/Object";
      } else if (text.endsWith("Entity") && text2.endsWith("Vec3")) {
        return "java/lang/Object";
      } else if (text.endsWith("Base") && text2.endsWith("Scoreboard")) {
        return "java/lang/Object";
      } else if (text.startsWith("net")
          && text2.startsWith("net")
          && text.endsWith("Player")
          && text2.endsWith("Entity")) {
        return text2;
      } else if (text.startsWith("net/")
          && text2.startsWith("net/")
          && text.contains("renderer")
          && text2.contains("renderer")
          && StringTable.STR_NET_MINECRAFT_CLIENT_RENDERER_REND.checkString(text)
          && StringTable.STR_NET_MINECRAFT_CLIENT_RENDERER_LEVE.checkString(text2)) {
        return "java/lang/Object";
      } else {
        for (int index2 = 0; index2 < fastArrayList.getIndex(); index2++) {
          ClassHierarchyEntry classHierarchyEntry;
          if (((classHierarchyEntry = (ClassHierarchyEntry) fastArrayList.getObject(index2))
                  .protectedString.checkString(text)
              && classHierarchyEntry.protectedString2.checkString(text2))) {
            return ((ClassHierarchyEntry) fastArrayList.getObject(index2))
                .protectedString3.readString();
          }
        }

        if (enabled) {
          System.out.println("~" + text + ' ' + text2 + '\n');
        }

        ClassLoader classLoader = this.getClass().getClassLoader();

        Class superclass;
        try {
          superclass = Class.forName(text.replace('/', '.'), false, classLoader);
        } catch (ClassNotFoundException classNotFoundException) {
          throw new ClientTypeNotPresentException(
              new ProtectedString(text), classNotFoundException.getMessage());
        }

        Class<?> type;
        try {
          type = Class.forName(text2.replace('/', '.'), false, classLoader);
        } catch (ClassNotFoundException classNotFoundException2) {
          throw new ClientTypeNotPresentException(
              new ProtectedString(text2), classNotFoundException2.getMessage());
        }

        if (superclass.isAssignableFrom(type)) {
          return text;
        } else if (type.isAssignableFrom(superclass)) {
          return text2;
        } else if (!superclass.isInterface() && !type.isInterface()) {
          while (!(superclass = superclass.getSuperclass()).isAssignableFrom(type)) {}

          return superclass.getName().replace('.', '/');
        } else {
          return "java/lang/Object";
        }
      }
    } else {
      return "java/lang/Object";
    }
  }

  public final int getKeyCode() {
    return this.keyCode;
  }
}
