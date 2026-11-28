package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientUnsupportedOperationException;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class MethodVisitor {
  private static final ProtectedString PROTECTED_STRING =
      StringTable.STR_THIS_FEATURE_REQUIRES_ASM5;
  public final int index = 589824;
  public MethodVisitor methodVisitor;

  public MethodVisitor() {
    this(null);
  }

  public MethodVisitor(MethodVisitor methodVisitor2) {
    this.methodVisitor = methodVisitor2;
  }

  public void applyString(String text, int intValue) {
    if (this.index < 327680) {
      throw new ClientUnsupportedOperationException(PROTECTED_STRING);
    } else {
      if (this.methodVisitor != null) {
        this.methodVisitor.applyString(text, intValue);
      }
    }
  }

  public AnnotationVisitor getAnnotationVisitor() {
    return this.methodVisitor != null ? this.methodVisitor.getAnnotationVisitor() : null;
  }

  public AnnotationVisitor createAnnotationVisitor(String text, boolean flag) {
    return this.methodVisitor != null
        ? this.methodVisitor.createAnnotationVisitor(text, flag)
        : null;
  }

  public AnnotationVisitor createAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    if (this.index < 327680) {
      throw new ClientUnsupportedOperationException(PROTECTED_STRING);
    } else {
      return this.methodVisitor != null
          ? this.methodVisitor.createAnnotationVisitor(intValue, typePath, text, flag)
          : null;
    }
  }

  public void applyInt(int intValue, boolean flag) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyInt(intValue, flag);
    }
  }

  public AnnotationVisitor createAnnotationVisitor(int intValue, String text, boolean flag) {
    return this.methodVisitor != null
        ? this.methodVisitor.createAnnotationVisitor(intValue, text, flag)
        : null;
  }

  public void setAttribute(Attribute attribute) {
    if (this.methodVisitor != null) {
      this.methodVisitor.setAttribute(attribute);
    }
  }

  public void applyInt(
      int intValue, int intValue2, Object[] arguments, int intValue3, Object[] arguments2) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyInt(intValue, intValue2, arguments, intValue3, arguments2);
    }
  }

  public void setInt(int intValue) {
    if (this.methodVisitor != null) {
      this.methodVisitor.setInt(intValue);
    }
  }

  public void applyInt(int intValue, int intValue2) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyInt(intValue, intValue2);
    }
  }

  public void updateInt(int intValue, int intValue2) {
    if (this.methodVisitor != null) {
      this.methodVisitor.updateInt(intValue, intValue2);
    }
  }

  public void applyInt(int intValue, String text) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyInt(intValue, text);
    }
  }

  public void applyInt(int intValue, String text, String text2, String text3) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyInt(intValue, text, text2, text3);
    }
  }

  public void applyInt(int intValue, String text, String text2, String text3, boolean flag) {
    if (this.index < 327680 && (intValue & 256) == 0) {
      if (flag != (intValue == 185)) {
        throw new ClientUnsupportedOperationException(
            StringTable.STR_INVOKESPECIAL_STATIC_ON_INTERFACES);
      } else {
        int intValue2 = intValue | (this.index < 327680 ? 256 : 0);
        this.applyInt(intValue2, text, text2, text3, (intValue == 185));
      }
    } else {
      if (this.methodVisitor != null) {
        this.methodVisitor.applyInt(intValue & -257, text, text2, text3, flag);
      }
    }
  }

  public void applyString(
      String text, String text2, Handle handle, Object[] arguments, int[] integers) {
    if (this.index < 327680) {
      throw new ClientUnsupportedOperationException(PROTECTED_STRING);
    } else {
      if (this.methodVisitor != null) {
        this.methodVisitor.applyString(text, text2, handle, arguments, integers);
      }
    }
  }

  public void applyInt(int intValue, Label label) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyInt(intValue, label);
    }
  }

  public void setLabel(Label label) {
    if (this.methodVisitor != null) {
      this.methodVisitor.setLabel(label);
    }
  }

  public void setObject(Object object) {
    if (this.index >= 327680
        || !(object instanceof Handle)
            && (!(object instanceof Type) || ((Type) object).getInt() != 11)) {
      if (this.index < 458752 && object instanceof ConstantDynamic) {
        throw new ClientUnsupportedOperationException(StringTable.STR_THIS_FEATURE_REQUIRES_ASM7);
      } else {
        if (this.methodVisitor != null) {
          this.methodVisitor.setObject(object);
        }
      }
    } else {
      throw new ClientUnsupportedOperationException(PROTECTED_STRING);
    }
  }

  public void writeInt(int intValue, int intValue2) {
    if (this.methodVisitor != null) {
      this.methodVisitor.writeInt(intValue, intValue2);
    }
  }

  public void applyInt(int intValue, int intValue2, Label label, Label... labels) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyInt(intValue, intValue2, label, labels);
    }
  }

  public void applyLabel(Label label, int[] integers, Label[] labels) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyLabel(label, integers, labels);
    }
  }

  public void updateString(String text, int intValue) {
    if (this.methodVisitor != null) {
      this.methodVisitor.updateString(text, intValue);
    }
  }

  public AnnotationVisitor computeAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    if (this.index < 327680) {
      throw new ClientUnsupportedOperationException(PROTECTED_STRING);
    } else {
      return this.methodVisitor != null
          ? this.methodVisitor.computeAnnotationVisitor(intValue, typePath, text, flag)
          : null;
    }
  }

  public void applyLabel(Label label, Label label2, Label label3, String text) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyLabel(label, label2, label3, text);
    }
  }

  public AnnotationVisitor findAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    if (this.index < 327680) {
      throw new ClientUnsupportedOperationException(PROTECTED_STRING);
    } else {
      return this.methodVisitor != null
          ? this.methodVisitor.findAnnotationVisitor(intValue, typePath, text, flag)
          : null;
    }
  }

  public void applyString(
      String text, String text2, String text3, Label label, Label label2, int intValue) {
    if (this.methodVisitor != null) {
      this.methodVisitor.applyString(text, text2, text3, label, label2, intValue);
    }
  }

  public AnnotationVisitor createAnnotationVisitor(
      int intValue,
      TypePath typePath,
      Label[] labels,
      Label[] labels2,
      int[] integers,
      String text,
      boolean flag) {
    if (this.index < 327680) {
      throw new ClientUnsupportedOperationException(PROTECTED_STRING);
    } else {
      return this.methodVisitor != null
          ? this.methodVisitor.createAnnotationVisitor(
              intValue, typePath, labels, labels2, integers, text, flag)
          : null;
    }
  }

  public void updateInt(int intValue, Label label) {
    if (this.methodVisitor != null) {
      this.methodVisitor.updateInt(intValue, label);
    }
  }

  public void processInt(int intValue, int intValue2) {
    if (this.methodVisitor != null) {
      this.methodVisitor.processInt(intValue, intValue2);
    }
  }

  public void execute() {
    if (this.methodVisitor != null) {
      this.methodVisitor.execute();
    }
  }
}
