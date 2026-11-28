package com.doomsdayclient.lib.asm;

public final class FieldWriter extends FieldVisitor {
  private final Symbol symbol;
  private final int index;
  private final int count;
  private final int size;
  private int length;
  private int capacity;
  private AnnotationWriter annotationWriter;
  private AnnotationWriter annotationWriter2;
  private AnnotationWriter annotationWriter3;
  private AnnotationWriter annotationWriter4;
  private Attribute attribute;

  public FieldWriter(
      Symbol symbol2, int index2, String text, String text2, String text3, Object value) {
    super((byte) 0);
    this.symbol = symbol2;
    this.index = index2;
    this.count = symbol2.getInt(text);
    this.size = symbol2.getInt(text2);
    if (text3 != null) {
      this.length = symbol2.getInt(text3);
    }

    if (value != null) {
      this.capacity = symbol2.getSymbolTable(value).index;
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

  public final int getInt() {
    int total = 8;
    if (this.capacity != 0) {
      this.symbol.getInt("ConstantValue");
      total = 16;
    }

    total =
        total
            + Attribute.createInt(this.symbol, this.index, this.length)
            + AnnotationWriter.createInt(
                this.annotationWriter,
                this.annotationWriter2,
                this.annotationWriter3,
                this.annotationWriter4);
    if (this.attribute != null) {
      total += this.attribute.getInt(this.symbol);
    }

    return total;
  }

  public final void setByteVector(ByteVector byteVector) {
    int intValue;
    int total = (intValue = this.symbol.getIndex() < 49 ? 1 : 0) != 0 ? 4096 : 0;
    byteVector.withInt(this.index & ~total).withInt(this.count).withInt(this.size);
    total = 0;
    if (this.capacity != 0) {
      total = 1;
    }

    if ((this.index & 4096) != 0 && intValue != 0) {
      total++;
    }

    if (this.length != 0) {
      total++;
    }

    if ((this.index & 131072) != 0) {
      total++;
    }

    if (this.annotationWriter != null) {
      total++;
    }

    if (this.annotationWriter2 != null) {
      total++;
    }

    if (this.annotationWriter3 != null) {
      total++;
    }

    if (this.annotationWriter4 != null) {
      total++;
    }

    if (this.attribute != null) {
      total += this.attribute.getInt();
    }

    byteVector.withInt(total);
    if (this.capacity != 0) {
      byteVector.withInt(this.symbol.getInt("ConstantValue")).appendInt2(2).withInt(this.capacity);
    }

    Attribute.applySymbol(this.symbol, this.index, this.length, byteVector);
    AnnotationWriter.applySymbol(
        this.symbol,
        this.annotationWriter,
        this.annotationWriter2,
        this.annotationWriter3,
        this.annotationWriter4,
        byteVector);
    if (this.attribute != null) {
      this.attribute.applySymbol(this.symbol, byteVector);
    }
  }

  public final void setAttributeSet(AttributeSet attributeSet) {
    attributeSet.setAttribute(this.attribute);
  }
}
