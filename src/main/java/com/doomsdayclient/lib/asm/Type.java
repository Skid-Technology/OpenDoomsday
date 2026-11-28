package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientAssertionError;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.text.ProtectedString;
import java.lang.reflect.Method;

public final class Type {
  private static Type type = new Type(0, 'V');
  private static Type type2 = new Type(1, 'Z');
  private static Type type3 = new Type(2, 'C');
  private static Type type4 = new Type(3, 'B');
  private static Type type5 = new Type(4, 'S');
  private static Type type6 = new Type(5, 'I');
  private static Type type7 = new Type(6, 'F');
  private static Type type8 = new Type(7, 'J');
  private static Type type9 = new Type(8, 'D');
  private final int index;
  private final String string;
  private final int count;
  private final int size;

  private Type(int index2, String string2, int count2, int size2) {
    this.index = index2;
    this.string = string2;
    this.count = count2;
    this.size = size2;
  }

  private Type(int index2, char character) {
    this.index = index2;
    this.string = Character.toString(character);
    this.count = 0;
    this.size = 1;
  }

  public static Type getType(String text) {
    return createType(text, 0, text.length());
  }

  public static Type findType(String text) {
    int intValue = text.charAt(0) == '[' ? 9 : 12;
    int length = text.length();
    return new Type(intValue, text, 0, length);
  }

  public static Type fromString(String text) {
    int length = text.length();
    return new Type(11, text, 0, length);
  }

  private static int createInt(int intValue, int intValue2) {
    return intValue >= intValue2 ? intValue : intValue2;
  }

  public static Type[] getTypeArray(String text) {
    int length = 0;

    for (int index2 = 1; text.charAt(index2) != ')'; length++) {
      while (text.charAt(index2) == '[') {
        index2++;
      }

      if (text.charAt(index2++) == 'L') {
        int intValue = text.indexOf(59, index2);
        index2 = createInt(index2, intValue + 1);
      }
    }

    Type[] typeArray = new Type[length];
    int count2 = 1;
    length = 0;

    while (text.charAt(count2) != ')') {
      int intValue2 = count2;

      while (text.charAt(count2) == '[') {
        count2++;
      }

      if (text.charAt(count2++) == 'L') {
        int intValue3 = text.indexOf(59, count2);
        count2 = createInt(count2, intValue3 + 1);
      }

      typeArray[length++] = createType(text, intValue2, count2);
    }

    return typeArray;
  }

  public static Type[] getTypeArray(ProtectedString text) {
    int length = 0;

    for (int index2 = 1; text.getChar(index2) != ')'; length++) {
      while (text.getChar(index2) == '[') {
        index2++;
      }

      if (text.getChar(index2++) == 'L') {
        int intValue = text.createInt(59, index2);
        index2 = createInt(index2, intValue + 1);
      }
    }

    Type[] typeArray = new Type[length];
    int count2 = 1;
    length = 0;

    while (text.getChar(count2) != ')') {
      int intValue2 = count2;

      while (text.getChar(count2) == '[') {
        count2++;
      }

      if (text.getChar(count2++) == 'L') {
        int intValue3 = text.createInt(59, count2);
        count2 = createInt(count2, intValue3 + 1);
      }

      typeArray[length++] = createType(text, intValue2, count2);
    }

    return typeArray;
  }

  public static Type parseType(String text) {
    return createType(text, getInt(text), text.length());
  }

  public static Type getType(ProtectedString text) {
    ProtectedString text2 = text;
    int count2 = 1;

    while (text2.getChar(count2) != ')') {
      while (text2.getChar(count2) == '[') {
        count2++;
      }

      if (text2.getChar(count2++) == 'L') {
        int intValue = text2.createInt(59, count2);
        count2 = createInt(count2, intValue + 1);
      }
    }

    return createType(text, count2 + 1, text.getInt());
  }

  public static int getInt(String text) {
    int count2 = 1;

    while (text.charAt(count2) != ')') {
      while (text.charAt(count2) == '[') {
        count2++;
      }

      if (text.charAt(count2++) == 'L') {
        int intValue = text.indexOf(59, count2);
        count2 = createInt(count2, intValue + 1);
      }
    }

    return count2 + 1;
  }

  private static Type createType(String text, int intValue, int intValue2) {
    char character;
    if ((character = text.charAt(intValue)) == 'V') {
      return type;
    } else if (character == 'Z') {
      return type2;
    } else if (character == 'C') {
      return type3;
    } else if (character == 'B') {
      return type4;
    } else if (character == 'S') {
      return type5;
    } else if (character == 'I') {
      return type6;
    } else if (character == 'F') {
      return type7;
    } else if (character == 'J') {
      return type8;
    } else if (character == 'D') {
      return type9;
    } else if (character == '[') {
      return new Type(9, text, intValue, intValue2);
    } else if (character == 'L') {
      int sum = intValue + 1;
      int difference = intValue2 - 1;
      return new Type(10, text, sum, difference);
    } else if (character == '(') {
      return new Type(11, text, intValue, intValue2);
    } else {
      throw new ClientIllegalArgumentException();
    }
  }

  private static Type createType(ProtectedString text, int intValue, int intValue2) {
    char character;
    if ((character = text.getChar(intValue)) == 'V') {
      return type;
    } else if (character == 'Z') {
      return type2;
    } else if (character == 'C') {
      return type3;
    } else if (character == 'B') {
      return type4;
    } else if (character == 'S') {
      return type5;
    } else if (character == 'I') {
      return type6;
    } else if (character == 'F') {
      return type7;
    } else if (character == 'J') {
      return type8;
    } else if (character == 'D') {
      return type9;
    } else if (character == '[') {
      String text2 = text.readString();
      return new Type(9, text2, intValue, intValue2);
    } else if (character == 'L') {
      String text3 = text.readString();
      int sum = intValue + 1;
      int difference = intValue2 - 1;
      return new Type(10, text3, sum, difference);
    } else if (character == '(') {
      String text4 = text.readString();
      return new Type(11, text4, intValue, intValue2);
    } else {
      throw new ClientIllegalArgumentException();
    }
  }

  public final String getString() {
    return this.string.substring(this.count, this.size);
  }

  private static String getString(Class type10) {
    return type10.getName().replace('.', '/');
  }

  public final String readString() {
    if (this.index == 10) {
      return this.string.substring(this.count - 1, this.size + 1);
    } else {
      return this.index == 12
          ? "L" + this.string.substring(this.count, this.size) + ';'
          : this.string.substring(this.count, this.size);
    }
  }

  public static String findString(Class type10) {
    StringBuilder builder = new StringBuilder();
    applyClassRef(type10, builder);
    return builder.toString();
  }

  public static String getString(Method method) {
    StringBuilder builder;
    (builder = new StringBuilder()).append('(');
    Class[] parameterTypes;
    int count2 = (parameterTypes = method.getParameterTypes()).length;

    for (int parameterTypeIndex = 0; parameterTypeIndex < count2; parameterTypeIndex++) {
      applyClassRef(parameterTypes[parameterTypeIndex], builder);
    }

    builder.append(')');
    applyClassRef(method.getReturnType(), builder);
    return builder.toString();
  }

  private static void applyClassRef(Class componentType, StringBuilder builder) {
    while (componentType.isArray()) {
      builder.append('[');
      componentType = componentType.getComponentType();
    }

    if (componentType.isPrimitive()) {
      char character;
      if (componentType == int.class) {
        character = 'I';
      } else if (componentType == void.class) {
        character = 'V';
      } else if (componentType == boolean.class) {
        character = 'Z';
      } else if (componentType == byte.class) {
        character = 'B';
      } else if (componentType == char.class) {
        character = 'C';
      } else if (componentType == short.class) {
        character = 'S';
      } else if (componentType == double.class) {
        character = 'D';
      } else if (componentType == float.class) {
        character = 'F';
      } else {
        if (componentType != long.class) {
          throw new ClientAssertionError();
        }

        character = 'J';
      }

      builder.append(character);
    } else {
      builder.append('L').append(getString(componentType)).append(';');
    }
  }

  public final int getInt() {
    return this.index == 12 ? 10 : this.index;
  }

  public static int findInt(String text) {
    int total = 1;
    int count2 = 1;

    for (int index2 = text.charAt(1); index2 != 41; index2 = text.charAt(count2)) {
      if (index2 != 74 && index2 != 68) {
        while (text.charAt(count2) == '[') {
          count2++;
        }

        if (text.charAt(count2++) == 'L') {
          index2 = text.indexOf(59, count2);
          count2 = createInt(count2, index2 + 1);
        }

        total++;
      } else {
        count2++;
        total += 2;
      }
    }

    int intValue;
    if ((intValue = text.charAt(count2 + 1)) == 86) {
      return total << 2;
    } else {
      intValue = intValue != 74 && intValue != 68 ? 1 : 2;
      return total << 2 | intValue;
    }
  }

  @Override
  public final boolean equals(Object object) {
    if (this == object) {
      return true;
    } else if (!(object instanceof Type)) {
      return false;
    } else {
      Type other = (Type) object;
      if ((this.index == 12 ? 10 : this.index) != (other.index == 12 ? 10 : other.index)) {
        return false;
      } else {
        int count2 = this.count;
        int size2 = this.size;
        int count3 = other.count;
        int size3 = other.size;
        if (size2 - count2 != size3 - count3) {
          return false;
        } else {
          while (count2 < size2) {
            if (this.string.charAt(count2) != other.string.charAt(count3)) {
              return false;
            }

            count2++;
            count3++;
          }

          return true;
        }
      }
    }
  }

  @Override
  public final int hashCode() {
    int hash = 13 * (this.index == 12 ? 10 : this.index);
    if (this.index >= 9) {
      int count2 = this.count;

      for (int index2 = this.size; count2 < index2; count2++) {
        hash = 17 * (hash + this.string.charAt(count2));
      }
    }

    return hash;
  }

  @Override
  public final String toString() {
    return this.readString();
  }
}
