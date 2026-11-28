package com.doomsdayclient.platform.probe;

import com.doomsdayclient.lib.asm.ClassVisitor;
import com.doomsdayclient.lib.asm.FieldVisitor;
import com.doomsdayclient.lib.asm.MethodVisitor;
import com.doomsdayclient.text.StringTable;

public final class SharedConstantsClassVisitor extends ClassVisitor {
  public String string;
  public int index;

  public SharedConstantsClassVisitor() {
    super((byte) 0);
  }

  @Override
  public final FieldVisitor createFieldVisitor(
      int intValue, String text, String text2, String text3, Object index2) {
    try {
      if (index2 != null) {
        if (StringTable.STR_VERSION_STRING.checkString(text)) {
          this.string = index2.toString();
        } else if (StringTable.STR_NETWORK_PROTOCOL_VERSION.checkString(text)
            || StringTable.STR_RELEASE_NETWORK_PROTOCOL_VERSION.checkString(text)) {
          this.index = (Integer) index2;
        }
      }
    } catch (Exception exception) {
    }

    return null;
  }

  @Override
  public final MethodVisitor createMethodVisitor(
      int intValue, String text, String text2, String text3, String[] strings) {
    return text.equals("<clinit>")
        ? new SharedConstantsFieldVisitor(
            super.createMethodVisitor(intValue, text, text2, text3, strings), this)
        : null;
  }
}
