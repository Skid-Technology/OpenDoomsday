package com.doomsdayclient.reflect;

import com.doomsdayclient.lib.asm.Type;
import com.doomsdayclient.text.ProtectedString;
import java.lang.reflect.Field;

public abstract class FieldAccessorBase extends MemberAccessorBase {
  public static Field createField(Class type, ProtectedString text, ProtectedString text2) {
    Field[] declaredFields = type.getDeclaredFields();

    for (int declaredFieldIndex = 0;
        declaredFieldIndex < declaredFields.length;
        declaredFieldIndex++) {
      Field field = declaredFields[declaredFieldIndex];
      if (text.checkString(field.getName())
          && text2.checkString(Type.findString(field.getType()))) {
        return field;
      }
    }

    return null;
  }
}
