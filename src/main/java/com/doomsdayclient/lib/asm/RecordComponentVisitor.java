package com.doomsdayclient.lib.asm;

public abstract class RecordComponentVisitor {
  private int index = 589824;
  public RecordComponentWriter recordComponentWriter = null;

  public RecordComponentVisitor(byte byteValue) {
    this();
  }

  private RecordComponentVisitor() {}

  public AnnotationVisitor createAnnotationVisitor(String text, boolean flag) {
    return this.recordComponentWriter != null
        ? this.recordComponentWriter.createAnnotationVisitor(text, flag)
        : null;
  }

  public AnnotationVisitor createAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    return this.recordComponentWriter != null
        ? this.recordComponentWriter.createAnnotationVisitor(intValue, typePath, text, flag)
        : null;
  }

  public void setAttribute(Attribute attribute) {
    if (this.recordComponentWriter != null) {
      this.recordComponentWriter.setAttribute(attribute);
    }
  }
}
