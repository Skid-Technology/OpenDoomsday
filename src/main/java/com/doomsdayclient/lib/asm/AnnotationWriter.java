package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.text.StringTable;

public final class AnnotationWriter extends AnnotationVisitor {
  private final Symbol symbol;
  private final boolean enabled;
  private final ByteVector byteVector;
  private final int index;
  private int count;
  private final AnnotationWriter annotationWriter;
  private AnnotationWriter annotationWriter2;

  public AnnotationWriter(
      Symbol symbol2,
      boolean enabled2,
      ByteVector byteVector2,
      AnnotationWriter annotationWriter3) {
    super((byte) 0);
    this.symbol = symbol2;
    this.enabled = enabled2;
    this.byteVector = byteVector2;
    this.index = byteVector2.index == 0 ? -1 : byteVector2.index - 2;
    this.annotationWriter = annotationWriter3;
    if (annotationWriter3 != null) {
      annotationWriter3.annotationWriter2 = this;
    }
  }

  public static AnnotationWriter createAnnotationWriter(
      Symbol symbol2, String text, AnnotationWriter annotationWriter3) {
    ByteVector byteVector2;
    (byteVector2 = new ByteVector()).withInt(symbol2.getInt(text)).withInt(0);
    return new AnnotationWriter(symbol2, true, byteVector2, annotationWriter3);
  }

  public static AnnotationWriter createAnnotationWriter(
      Symbol symbol2,
      int intValue,
      TypePath typePath,
      String text,
      AnnotationWriter annotationWriter3) {
    ByteVector byteVector2 = new ByteVector();
    int intValue2;
    if ((intValue2 = intValue >>> 24) == 0 || intValue2 == 1 || intValue2 == 22) {
      byteVector2.withInt(intValue >>> 16);
    } else if (intValue2 == 19 || intValue2 == 20 || intValue2 == 21) {
      byteVector2.appendInt(intValue >>> 24);
    } else if (intValue2 != 71
        && intValue2 != 72
        && intValue2 != 73
        && intValue2 != 74
        && intValue2 != 75) {
      if (intValue2 != 16
          && intValue2 != 17
          && intValue2 != 18
          && intValue2 != 23
          && intValue2 != 66
          && intValue2 != 67
          && intValue2 != 68
          && intValue2 != 69
          && intValue2 != 70) {
        throw new ClientIllegalArgumentException();
      }

      byteVector2.configure(intValue >>> 24, (intValue & 16776960) >> 8);
    } else {
      byteVector2.appendInt2(intValue);
    }

    TypePath.applyTypePath(typePath, byteVector2);
    byteVector2.withInt(symbol2.getInt(text)).withInt(0);
    return new AnnotationWriter(symbol2, true, byteVector2, annotationWriter3);
  }

  @Override
  public final void applyString(String text, Object text2) {
    this.count++;
    if (this.enabled) {
      this.byteVector.withInt(this.symbol.getInt(text));
    }

    if (text2 instanceof String) {
      this.byteVector.configure(115, this.symbol.getInt((String) text2));
    } else if (text2 instanceof Byte) {
      this.byteVector.configure(66, this.symbol.findSymbolTable((Byte) text2).index);
    } else if (text2 instanceof Boolean) {
      int intValue = (Boolean) text2 ? 1 : 0;
      this.byteVector.configure(90, this.symbol.findSymbolTable(intValue).index);
    } else if (text2 instanceof Character) {
      this.byteVector.configure(67, this.symbol.findSymbolTable((Character) text2).index);
    } else if (text2 instanceof Short) {
      this.byteVector.configure(83, this.symbol.findSymbolTable((Short) text2).index);
    } else if (text2 instanceof Type) {
      this.byteVector.configure(99, this.symbol.getInt(((Type) text2).readString()));
    } else if (text2 instanceof byte[]) {
      byte[] bytes = (byte[]) text2;
      this.byteVector.configure(91, bytes.length);

      for (byte byteValue : bytes) {
        this.byteVector.configure(66, this.symbol.findSymbolTable(byteValue).index);
      }
    } else if (text2 instanceof boolean[]) {
      boolean[] flags = (boolean[]) text2;
      this.byteVector.configure(91, flags.length);

      for (boolean flag : flags) {
        this.byteVector.configure(90, this.symbol.findSymbolTable(flag ? 1 : 0).index);
      }
    } else if (text2 instanceof short[]) {
      short[] shortValues = (short[]) text2;
      this.byteVector.configure(91, shortValues.length);

      for (short shortValue : shortValues) {
        this.byteVector.configure(83, this.symbol.findSymbolTable(shortValue).index);
      }
    } else if (text2 instanceof char[]) {
      char[] characters = (char[]) text2;
      this.byteVector.configure(91, characters.length);

      for (char character : characters) {
        this.byteVector.configure(67, this.symbol.findSymbolTable(character).index);
      }
    } else if (text2 instanceof int[]) {
      int[] integers = (int[]) text2;
      this.byteVector.configure(91, integers.length);

      for (int intValue2 : integers) {
        this.byteVector.configure(73, this.symbol.findSymbolTable(intValue2).index);
      }
    } else if (text2 instanceof long[]) {
      long[] longs = (long[]) text2;
      this.byteVector.configure(91, longs.length);

      for (long longValue : longs) {
        this.byteVector.configure(74, this.symbol.getSymbolTable(longValue).index);
      }
    } else if (text2 instanceof float[]) {
      float[] floats = (float[]) text2;
      this.byteVector.configure(91, floats.length);

      for (float floatValue : floats) {
        this.byteVector.configure(70, this.symbol.getSymbolTable(floatValue).index);
      }
    } else if (!(text2 instanceof double[])) {
      SymbolTable symbolTable = this.symbol.getSymbolTable(text2);
      this.byteVector.configure(
          StringTable.protectedString4.getChar(symbolTable.count), symbolTable.index);
    } else {
      double[] doubles = (double[]) text2;
      this.byteVector.configure(91, doubles.length);

      for (double doubleValue : doubles) {
        this.byteVector.configure(68, this.symbol.getSymbolTable(doubleValue).index);
      }
    }
  }

  @Override
  public final void applyString(String text, String text2, String text3) {
    this.count++;
    if (this.enabled) {
      this.byteVector.withInt(this.symbol.getInt(text));
    }

    this.byteVector.configure(101, this.symbol.getInt(text2)).withInt(this.symbol.getInt(text3));
  }

  @Override
  public final AnnotationVisitor append(String text, String text2) {
    this.count++;
    if (this.enabled) {
      this.byteVector.withInt(this.symbol.getInt(text));
    }

    this.byteVector.configure(64, this.symbol.getInt(text2)).withInt(0);
    return new AnnotationWriter(this.symbol, true, this.byteVector, null);
  }

  @Override
  public final AnnotationVisitor appendString(String text) {
    this.count++;
    if (this.enabled) {
      this.byteVector.withInt(this.symbol.getInt(text));
    }

    this.byteVector.configure(91, 0);
    return new AnnotationWriter(this.symbol, false, this.byteVector, null);
  }

  @Override
  public final void execute() {
    if (this.index != -1) {
      byte[] bytes = this.byteVector.bytes;
      this.byteVector.bytes[this.index] = (byte) (this.count >>> 8);
      bytes[this.index + 1] = (byte) this.count;
    }
  }

  public final int getInt(String text) {
    if (text != null) {
      this.symbol.getInt(text);
    }

    int total = 8;

    for (AnnotationWriter index2 = this; index2 != null; index2 = index2.annotationWriter) {
      total += index2.byteVector.index;
    }

    return total;
  }

  public static int createInt(
      AnnotationWriter annotationWriter3,
      AnnotationWriter annotationWriter4,
      AnnotationWriter annotationWriter5,
      AnnotationWriter annotationWriter6) {
    int total = 0;
    if (annotationWriter3 != null) {
      total = 0 + annotationWriter3.getInt("RuntimeVisibleAnnotations");
    }

    if (annotationWriter4 != null) {
      total += annotationWriter4.getInt("RuntimeInvisibleAnnotations");
    }

    if (annotationWriter5 != null) {
      total += annotationWriter5.getInt("RuntimeVisibleTypeAnnotations");
    }

    if (annotationWriter6 != null) {
      total += annotationWriter6.getInt("RuntimeInvisibleTypeAnnotations");
    }

    return total;
  }

  public final void applyInt(int intValue, ByteVector byteVector2) {
    int total = 2;
    int count2 = 0;
    AnnotationWriter annotationWriter3 = this;

    AnnotationWriter annotationWriter4;
    for (annotationWriter4 = null;
        annotationWriter3 != null;
        annotationWriter3 = annotationWriter3.annotationWriter) {
      annotationWriter3.execute();
      total += annotationWriter3.byteVector.index;
      count2++;
      annotationWriter4 = annotationWriter3;
    }

    byteVector2.withInt(intValue);
    byteVector2.appendInt2(total);
    byteVector2.withInt(count2);

    for (AnnotationWriter index2 = annotationWriter4;
        index2 != null;
        index2 = index2.annotationWriter2) {
      byteVector2.append(index2.byteVector.bytes, 0, index2.byteVector.index);
    }
  }

  public static void applySymbol(
      Symbol symbol2,
      AnnotationWriter annotationWriter3,
      AnnotationWriter annotationWriter4,
      AnnotationWriter annotationWriter5,
      AnnotationWriter annotationWriter6,
      ByteVector byteVector2) {
    if (annotationWriter3 != null) {
      annotationWriter3.applyInt(symbol2.getInt("RuntimeVisibleAnnotations"), byteVector2);
    }

    if (annotationWriter4 != null) {
      annotationWriter4.applyInt(symbol2.getInt("RuntimeInvisibleAnnotations"), byteVector2);
    }

    if (annotationWriter5 != null) {
      annotationWriter5.applyInt(symbol2.getInt("RuntimeVisibleTypeAnnotations"), byteVector2);
    }

    if (annotationWriter6 != null) {
      annotationWriter6.applyInt(symbol2.getInt("RuntimeInvisibleTypeAnnotations"), byteVector2);
    }
  }

  public static int createInt(String text, AnnotationWriter[] annotationWriters, int count2) {
    int total = 7 + 2 * count2;

    for (int annotationWriterIndex = 0; annotationWriterIndex < count2; annotationWriterIndex++) {
      AnnotationWriter annotationWriter3 = annotationWriters[annotationWriterIndex];
      total += annotationWriter3 == null ? 0 : annotationWriter3.getInt(text) - 8;
    }

    return total;
  }

  public static void applyInt(
      int intValue, AnnotationWriter[] annotationWriters, int count2, ByteVector byteVector2) {
    int total = 1 + 2 * count2;

    for (int annotationWriterIndex = 0; annotationWriterIndex < count2; annotationWriterIndex++) {
      AnnotationWriter annotationWriter3 = annotationWriters[annotationWriterIndex];
      total += annotationWriter3 == null ? 0 : annotationWriter3.getInt(null) - 8;
    }

    byteVector2.withInt(intValue);
    byteVector2.appendInt2(total);
    byteVector2.appendInt(count2);

    for (int annotationWriterIndex2 = 0;
        annotationWriterIndex2 < count2;
        annotationWriterIndex2++) {
      AnnotationWriter annotationWriter4 = annotationWriters[annotationWriterIndex2];
      AnnotationWriter annotationWriter5 = null;

      for (total = 0;
          annotationWriter4 != null;
          annotationWriter4 = annotationWriter4.annotationWriter) {
        annotationWriter4.execute();
        total++;
        annotationWriter5 = annotationWriter4;
      }

      byteVector2.withInt(total);

      for (AnnotationWriter index2 = annotationWriter5;
          index2 != null;
          index2 = index2.annotationWriter2) {
        byteVector2.append(index2.byteVector.bytes, 0, index2.byteVector.index);
      }
    }
  }
}
