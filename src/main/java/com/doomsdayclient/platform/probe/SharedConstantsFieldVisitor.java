package com.doomsdayclient.platform.probe;

import com.doomsdayclient.lib.asm.MethodVisitor;
import com.doomsdayclient.text.StringTable;

public final class SharedConstantsFieldVisitor extends MethodVisitor {
  private SharedConstantsClassVisitor sharedConstantsClassVisito;
  private String string;
  private int count;

  public SharedConstantsFieldVisitor(
      MethodVisitor methodVisitor2, SharedConstantsClassVisitor sharedConstantsClassVisito2) {
    super(methodVisitor2);
    this.sharedConstantsClassVisito = sharedConstantsClassVisito2;
  }

  @Override
  public final void setObject(Object count2) {
    if (count2 instanceof String) {
      this.string = count2.toString();
    } else {
      if (count2 instanceof Integer) {
        this.count = (Integer) count2;
      }
    }
  }

  @Override
  public final void applyInt(int intValue, int count2) {
    this.count = count2;
  }

  @Override
  public final void applyInt(int intValue, String text, String text2, String text3) {
    if (StringTable.STR_NETWORK_PROTOCOL_VERSION.checkString(text2)) {
      this.sharedConstantsClassVisito.index = this.count;
    } else {
      if (StringTable.STR_VERSION_STRING.checkString(text2)) {
        this.sharedConstantsClassVisito.string = this.string;
      }
    }
  }
}
