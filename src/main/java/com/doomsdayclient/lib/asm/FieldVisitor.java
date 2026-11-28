package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientUnsupportedOperationException;
import com.doomsdayclient.text.StringTable;

public abstract class FieldVisitor {
  private int index = 589824;
  public FieldWriter fieldWriter = null;

  public FieldVisitor(byte byteValue) {
    this();
  }

  private FieldVisitor() {}

  public AnnotationVisitor createAnnotationVisitor(String text, boolean flag) {
    return this.fieldWriter != null ? this.fieldWriter.createAnnotationVisitor(text, flag) : null;
  }

  public AnnotationVisitor createAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    if (this.index < 327680) {
      throw new ClientUnsupportedOperationException(StringTable.STR_THIS_FEATURE_REQUIRES_ASM5);
    } else {
      return this.fieldWriter != null
          ? this.fieldWriter.createAnnotationVisitor(intValue, typePath, text, flag)
          : null;
    }
  }

  public void setAttribute(Attribute attribute) {
    if (this.fieldWriter != null) {
      this.fieldWriter.setAttribute(attribute);
    }
  }
}
