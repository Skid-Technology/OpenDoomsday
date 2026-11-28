package com.doomsdayclient.lib.asm;

public final class Attribute {
  public final String string;
  private byte[] bytes;
  public Attribute attribute;

  public Attribute(String string2) {
    this.string = string2;
  }

  public final Attribute append(ClassReader classReader, int intValue, int length) {
    Attribute attribute2;
    (attribute2 = new Attribute(this.string)).bytes = new byte[length];
    System.arraycopy(classReader.bytes2, intValue, attribute2.bytes, 0, length);
    return attribute2;
  }

  private ByteVector getByteVector() {
    return new ByteVector(this.bytes);
  }

  public final int getInt() {
    int count = 0;

    for (Attribute index = this; index != null; index = index.attribute) {
      count++;
    }

    return count;
  }

  public final int getInt(Symbol symbol) {
    Symbol symbol2 = symbol;
    Attribute attribute2 = this;

    int total;
    for (total = 0; attribute2 != null; attribute2 = attribute2.attribute) {
      symbol2.getInt(attribute2.string);
      total += 6 + attribute2.getByteVector().index;
    }

    return total;
  }

  public static int createInt(Symbol symbol, int intValue, int intValue2) {
    byte total = 0;
    if ((intValue & 4096) != 0 && symbol.getIndex() < 49) {
      symbol.getInt("Synthetic");
      total = 6;
    }

    if (intValue2 != 0) {
      symbol.getInt("Signature");
      total += 8;
    }

    if ((intValue & 131072) != 0) {
      symbol.getInt("Deprecated");
      total += 6;
    }

    return total;
  }

  public final void applySymbol(Symbol symbol, ByteVector byteVector) {
    ByteVector byteVector2 = byteVector;
    Symbol symbol2 = symbol;

    for (Attribute index = this; index != null; index = index.attribute) {
      ByteVector byteVector3 = index.getByteVector();
      byteVector2.withInt(symbol2.getInt(index.string)).appendInt2(byteVector3.index);
      byteVector2.append(byteVector3.bytes, 0, byteVector3.index);
    }
  }

  public static void applySymbol(
      Symbol symbol, int intValue, int intValue2, ByteVector byteVector) {
    if ((intValue & 4096) != 0 && symbol.getIndex() < 49) {
      byteVector.withInt(symbol.getInt("Synthetic")).appendInt2(0);
    }

    if (intValue2 != 0) {
      byteVector.withInt(symbol.getInt("Signature")).appendInt2(2).withInt(intValue2);
    }

    if ((intValue & 131072) != 0) {
      byteVector.withInt(symbol.getInt("Deprecated")).appendInt2(0);
    }
  }
}
