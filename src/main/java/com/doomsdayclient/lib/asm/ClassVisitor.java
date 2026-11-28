package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientUnsupportedOperationException;
import com.doomsdayclient.text.StringTable;

public abstract class ClassVisitor {
  private int index = 589824;
  private ClassVisitor classVisitor = null;

  public ClassVisitor(byte byteValue) {
    this();
  }

  private ClassVisitor() {}

  public void applyInt(
      int intValue, int intValue2, String text, String text2, String text3, String[] strings) {
    if (this.index < 524288 && (intValue2 & 65536) != 0) {
      throw new ClientUnsupportedOperationException(StringTable.STR_RECORDS_REQUIRES_ASM8);
    }
  }

  public void applyString(String text, String text2) {}

  public ModuleVisitor createModuleVisitor(String text, int intValue, String text2) {
    if (this.index < 393216) {
      throw new ClientUnsupportedOperationException(StringTable.STR_MODULE_REQUIRES_ASM6);
    } else {
      return null;
    }
  }

  public void setString(String string) {
    if (this.index < 458752) {
      throw new ClientUnsupportedOperationException(StringTable.STR_NESTHOST_REQUIRES_ASM7);
    }
  }

  public void applyString(String text, String text2, String text3) {}

  public AnnotationVisitor createAnnotationVisitor(String text, boolean flag) {
    return null;
  }

  public AnnotationVisitor createAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    if (this.index < 327680) {
      throw new ClientUnsupportedOperationException(StringTable.STR_TYPEANNOTATION_REQUIRES_ASM5);
    } else {
      return null;
    }
  }

  public void setAttribute(Attribute attribute) {}

  public void applyString(String text) {
    if (this.index < 458752) {
      throw new ClientUnsupportedOperationException(StringTable.STR_NESTMEMBER_REQUIRES_ASM7);
    }
  }

  public void onString(String text) {
    if (this.index < 589824) {
      throw new ClientUnsupportedOperationException(
          StringTable.STR_PERMITTEDSUBCLASSES_REQUIRES_ASM9);
    }
  }

  public void applyString(String text, String text2, String text3, int intValue) {}

  public RecordComponentVisitor createRecordComponentVis(String text, String text2, String text3) {
    if (this.index < 524288) {
      throw new ClientUnsupportedOperationException(StringTable.STR_RECORD_REQUIRES_ASM8);
    } else {
      return null;
    }
  }

  public FieldVisitor createFieldVisitor(
      int intValue, String text, String text2, String text3, Object value) {
    return null;
  }

  public MethodVisitor createMethodVisitor(
      int intValue, String text, String text2, String text3, String[] strings) {
    return null;
  }
}
