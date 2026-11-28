package com.doomsdayclient.lib.asm;

public final class RecordComponentWriter extends RecordComponentVisitor {
  private final Symbol symbol;
  private final int index;
  private final int count;
  private int size;
  private AnnotationWriter annotationWriter;
  private AnnotationWriter annotationWriter2;
  private AnnotationWriter annotationWriter3;
  private AnnotationWriter annotationWriter4;
  private Attribute attribute;

  public RecordComponentWriter(Symbol symbol2, String text, String text2, String text3) {
    super((byte) 0);
    this.symbol = symbol2;
    this.index = symbol2.getInt(text);
    this.count = symbol2.getInt(text2);
    if (text3 != null) {
      this.size = symbol2.getInt(text3);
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
    int total =
        6
            + Attribute.createInt(this.symbol, 0, this.size)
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
    byteVector.withInt(this.index).withInt(this.count);
    int total = 0;
    if (this.size != 0) {
      total = 1;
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
    Attribute.applySymbol(this.symbol, 0, this.size, byteVector);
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
