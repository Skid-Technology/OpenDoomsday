package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class Symbol {
  public final ClassWriter classWriter;
  private final ClassReader classReader;
  private int index;
  private String string;
  private int count;
  private SymbolTable[] symbolTables;
  private int size;
  private ByteVector byteVector;
  private int length;
  private ByteVector byteVector2;
  private int capacity;
  private SymbolTable[] symbolTables2;

  public Symbol(ClassWriter classWriter2) {
    this.classWriter = classWriter2;
    this.classReader = null;
    this.symbolTables = new SymbolTable[256];
    this.size = 1;
    this.byteVector = new ByteVector();
  }

  public Symbol(ClassWriter classWriter2, ClassReader classReader2) {
    this.classWriter = classWriter2;
    this.classReader = classReader2;
    byte[] bytes2 = classReader2.bytes2;
    int difference = classReader2.getInt(1) - 1;
    int difference2 = classReader2.index - difference;
    this.size = classReader2.readInt();
    this.byteVector = new ByteVector(difference2);
    this.byteVector.append(bytes2, difference, difference2);
    this.symbolTables = new SymbolTable[this.size << 1];
    char[] characters = new char[classReader2.getCount()];
    int count2 = 0;
    int total = 1;

    while (total < this.size) {
      int intValue = classReader2.getInt(total);
      byte byteValue;
      if ((byteValue = bytes2[intValue - 1]) == 9 || byteValue == 10 || byteValue == 11) {
        int intValue2 = classReader2.getInt(classReader2.fromInt(intValue + 2));
        String text = classReader2.readString(intValue, characters);
        String text2 = classReader2.createString(intValue2, characters);
        int sum = intValue2 + 2;
        String text3 = classReader2.createString(sum, characters);
        String text4 = text2;
        String text5 = text;
        int intValue3 = createInt(byteValue, text5, text4, text3);
        this.setSymbolTable(new SymbolTable(total, byteValue, text5, text4, text3, 0L, intValue3));
      } else if (byteValue == 3 || byteValue == 4) {
        int intValue4 = classReader2.parseInt(intValue);
        this.setSymbolTable(
            new SymbolTable(total, byteValue, intValue4, 2147483647 & byteValue + intValue4));
      } else if (byteValue == 12) {
        String text6 = classReader2.createString(intValue, characters);
        int sum2 = intValue + 2;
        String text7 = classReader2.createString(sum2, characters);
        int intValue5 = computeInt(text6, text7);
        this.setSymbolTable(new SymbolTable(total, text6, text7, intValue5));
      } else if (byteValue == 5 || byteValue == 6) {
        long longValue = classReader2.getLong(intValue);
        this.setSymbolTable(
            new SymbolTable(total, byteValue, longValue, createInt(byteValue, longValue)));
      } else if (byteValue == 1) {
        String text8 = classReader2.computeString(total, characters);
        int intValue6 = computeInt(1, text8);
        this.setSymbolTable(new SymbolTable(total, 1, text8, intValue6));
      } else if (byteValue == 15) {
        int intValue7 = classReader2.getInt(classReader2.fromInt(intValue + 1));
        int intValue8 = classReader2.getInt(classReader2.fromInt(intValue7 + 2));
        int intValue9 = classReader2.findInt(intValue);
        String text9 = classReader2.readString(intValue7, characters);
        String text10 = classReader2.createString(intValue8, characters);
        int sum3 = intValue8 + 2;
        String text11 = classReader2.createString(sum3, characters);
        intValue7 = intValue9;
        int intValue10 = createInt(text9, text10, text11, intValue7);
        long longValue2 = intValue7;
        this.setSymbolTable(
            new SymbolTable(total, 15, text9, text10, text11, longValue2, intValue10));
      } else if (byteValue != 17 && byteValue != 18) {
        if (byteValue != 8
            && byteValue != 7
            && byteValue != 16
            && byteValue != 19
            && byteValue != 20) {
          throw new ClientIllegalArgumentException();
        }

        String text12 = classReader2.createString(intValue, characters);
        int intValue11 = computeInt(byteValue, text12);
        this.setSymbolTable(new SymbolTable(total, byteValue, text12, intValue11));
      } else {
        count2 = 1;
        int intValue12 = classReader2.getInt(classReader2.fromInt(intValue + 2));
        String text13 = classReader2.createString(intValue12, characters);
        int sum4 = intValue12 + 2;
        String text14 = classReader2.createString(sum4, characters);
        int intValue13 = classReader2.fromInt(intValue);
        String text15 = text14;
        String text16 = text13;
        int intValue14 = createInt(byteValue, text16, text15, intValue13);
        long longValue3 = intValue13;
        Object text17 = null;
        this.setSymbolTable(
            new SymbolTable(
                total, byteValue, (String) text17, text16, text15, longValue3, intValue14));
      }

      total += byteValue != 5 && byteValue != 6 ? 1 : 2;
    }

    if (count2 != 0) {
      char[] characters2 = characters;
      ClassReader classReader3 = classReader2;
      Symbol symbol = this;
      byte[] bytes22 = classReader2.bytes2;
      int total2 = classReader2.getInt();

      for (int index2 = classReader2.fromInt(total2 - 2); index2 > 0; index2 += -1) {
        String text18 = classReader3.createString(total2, characters2);
        if (Constants.getString5().equals(text18)) {
          this.length = classReader3.fromInt(total2 + 6);
          break;
        }

        total2 += 6 + classReader3.parseInt(total2 + 2);
      }

      if (this.length > 0) {
        int sum5 = total2 + 8;
        int total3 = classReader3.parseInt(total2 + 2) - 2;
        this.byteVector2 = new ByteVector(total3);
        this.byteVector2.append(bytes22, sum5, total3);
        total3 = sum5;

        for (int symbolIndex = 0; symbolIndex < symbol.length; symbolIndex++) {
          int difference3 = total3 - sum5;
          difference = classReader3.fromInt(total3);
          total3 += 2;
          count2 = classReader3.fromInt(total3);
          total3 += 2;
          difference = classReader3.createObject(difference, characters2).hashCode();

          while (count2-- > 0) {
            total = classReader3.fromInt(total3);
            total3 += 2;
            difference ^= classReader3.createObject(total, characters2).hashCode();
          }
          symbol.setSymbolTable(
              new SymbolTable(symbolIndex, 64, difference3, difference & Integer.MAX_VALUE));
        }
      }
    }
  }

  public final ClassReader getClassReader() {
    return this.classReader;
  }

  public final int getIndex() {
    return this.index;
  }

  public final String getString() {
    return this.string;
  }

  public final int createInt(int index2, String string2) {
    this.index = index2;
    this.string = string2;
    return this.createSymbolTable(7, string2).index;
  }

  public final int getSize() {
    return this.size;
  }

  public final int getInt() {
    return this.byteVector.index;
  }

  public final void setByteVector(ByteVector byteVector3) {
    byteVector3.withInt(this.size).append(this.byteVector.bytes, 0, this.byteVector.index);
  }

  public final int readInt() {
    if (this.byteVector2 != null) {
      this.getInt(Constants.getString5());
      return 8 + this.byteVector2.index;
    } else {
      return 0;
    }
  }

  public final void applyByteVector(ByteVector byteVector3) {
    if (this.byteVector2 != null) {
      byteVector3
          .withInt(this.getInt(Constants.getString5()))
          .appendInt2(this.byteVector2.index + 2)
          .withInt(this.length)
          .append(this.byteVector2.bytes, 0, this.byteVector2.index);
    }
  }

  private SymbolTable getSymbolTable(int intValue) {
    return this.symbolTables[intValue % this.symbolTables.length];
  }

  private SymbolTable getSymbolTable(SymbolTable symbolTable) {
    if (this.count > this.symbolTables.length * 3 / 4) {
      int symbolTablesLength;
      int intValue;
      SymbolTable[] symbolTables3 =
          new SymbolTable[intValue = ((symbolTablesLength = this.symbolTables.length) << 1) + 1];

      for (int symbolTableIndex = symbolTablesLength + -1;
          symbolTableIndex >= 0;
          symbolTableIndex += -1) {
        SymbolTable symbolTable2 = this.symbolTables[symbolTableIndex];

        while (symbolTable2 != null) {
          int symbolTableIndex2 = symbolTable2.length % intValue;
          SymbolTable symbolTable3 = symbolTable2.symbolTable;
          symbolTable2.symbolTable = symbolTables3[symbolTableIndex2];
          symbolTables3[symbolTableIndex2] = symbolTable2;
          symbolTable2 = symbolTable3;
        }
      }

      this.symbolTables = symbolTables3;
    }

    this.count++;
    int symbolTableIndex3 = symbolTable.length % this.symbolTables.length;
    symbolTable.symbolTable = this.symbolTables[symbolTableIndex3];
    return this.symbolTables[symbolTableIndex3] = symbolTable;
  }

  private void setSymbolTable(SymbolTable symbolTable) {
    this.count++;
    int symbolTableIndex = symbolTable.length % this.symbolTables.length;
    symbolTable.symbolTable = this.symbolTables[symbolTableIndex];
    this.symbolTables[symbolTableIndex] = symbolTable;
  }

  public final SymbolTable getSymbolTable(Object intValue) {
    if (intValue instanceof Integer) {
      int intValue2 = (Integer) intValue;
      return this.createSymbolTable(3, intValue2);
    } else if (intValue instanceof Byte) {
      int intValue3 = ((Byte) intValue).intValue();
      return this.createSymbolTable(3, intValue3);
    } else if (intValue instanceof Character) {
      char character = (Character) intValue;
      return this.createSymbolTable(3, character);
    } else if (intValue instanceof Short) {
      int intValue4 = ((Short) intValue).intValue();
      return this.createSymbolTable(3, intValue4);
    } else if (intValue instanceof Boolean) {
      int intValue5 = (Boolean) intValue ? 1 : 0;
      return this.createSymbolTable(3, intValue5);
    } else if (intValue instanceof Float) {
      return this.getSymbolTable(((Float) intValue).floatValue());
    } else if (intValue instanceof Long) {
      long longValue = (Long) intValue;
      return this.createSymbolTable(5, longValue);
    } else if (intValue instanceof Double) {
      return this.getSymbolTable(((Double) intValue).doubleValue());
    } else if (intValue instanceof String) {
      String text = (String) intValue;
      return this.createSymbolTable(8, text);
    } else if (intValue instanceof Type type) {
      int intValue6;
      if ((intValue6 = type.getInt()) == 10) {
        String text2 = type.getString();
        return this.createSymbolTable(7, text2);
      } else if (intValue6 == 11) {
        String text3 = type.readString();
        return this.createSymbolTable(16, text3);
      } else {
        String text4 = type.readString();
        return this.createSymbolTable(7, text4);
      }
    } else if (intValue instanceof Handle) {
      Handle handle = (Handle) intValue;
      int index2 = handle.getIndex();
      String text5 = handle.getString();
      String text6 = handle.getString2();
      boolean enabled = handle.isEnabled();
      String text7 = handle.getString3();
      String text8 = text5;
      int intValue7 = index2;
      return this.createSymbolTable(intValue7, text8, text6, text7, enabled);
    } else if (intValue instanceof ConstantDynamic) {
      ConstantDynamic constantDynamic = (ConstantDynamic) intValue;
      String text9 = constantDynamic.getString();
      String text10 = constantDynamic.getString2();
      Object[] objects = constantDynamic.getObjects();
      Handle handle2 = constantDynamic.getHandle();
      Object integers = null;
      SymbolTable symbolTable = this.createSymbolTable(handle2, objects, (int[]) integers);
      int index3 = symbolTable.index;
      return this.createSymbolTable(17, text9, text10, index3);
    } else {
      ProtectedStringBuilder builder =
          new ProtectedStringBuilder(StringTable.STR_VALUE2).withObject(intValue);
      throw new ClientIllegalArgumentException(builder);
    }
  }

  public final SymbolTable getSymbolTable(String text) {
    return this.createSymbolTable(7, text);
  }

  public final SymbolTable createSymbolTable(String text, String text2, String text3) {
    return this.createSymbolTable(9, text, text2, text3);
  }

  public final SymbolTable createSymbolTable(
      String text, String text2, String text3, boolean flag) {
    return this.createSymbolTable(flag ? 11 : 10, text, text2, text3);
  }

  private SymbolTable createSymbolTable(int intValue, String text, String text2, String text3) {
    int intValue2 = createInt(intValue, text, text2, text3);

    for (SymbolTable index2 = this.getSymbolTable(intValue2);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == intValue
          && index2.length == intValue2
          && index2.string.equals(text)
          && index2.string2.equals(text2)
          && index2.string3.equals(text3)) {
        return index2;
      }
    }

    this.byteVector.append(
        intValue, this.createSymbolTable(7, text).index, this.createInt(text2, text3));
    int intValue3 = this.size++;
    return this.getSymbolTable(
        new SymbolTable(intValue3, intValue, text, text2, text3, 0L, intValue2));
  }

  public final SymbolTable findSymbolTable(int intValue) {
    return this.createSymbolTable(3, intValue);
  }

  public final SymbolTable getSymbolTable(float floatValue) {
    return this.createSymbolTable(4, Float.floatToRawIntBits(floatValue));
  }

  private SymbolTable createSymbolTable(int intValue, int intValue2) {
    int intValue3 = 2147483647 & intValue + intValue2;

    for (SymbolTable index2 = this.getSymbolTable(intValue3);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == intValue && index2.length == intValue3 && index2.address == intValue2) {
        return index2;
      }
    }

    this.byteVector.appendInt(intValue).appendInt2(intValue2);
    return this.getSymbolTable(new SymbolTable(this.size++, intValue, intValue2, intValue3));
  }

  public final SymbolTable getSymbolTable(long longValue) {
    return this.createSymbolTable(5, longValue);
  }

  public final SymbolTable getSymbolTable(double doubleValue) {
    return this.createSymbolTable(6, Double.doubleToRawLongBits(doubleValue));
  }

  private SymbolTable createSymbolTable(int intValue, long longValue) {
    int intValue2 = createInt(intValue, longValue);

    for (SymbolTable index2 = this.getSymbolTable(intValue2);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == intValue && index2.length == intValue2 && index2.address == longValue) {
        return index2;
      }
    }

    int size2 = this.size;
    this.byteVector.appendInt(intValue).appendLong(longValue);
    this.size += 2;
    return this.getSymbolTable(new SymbolTable(size2, intValue, longValue, intValue2));
  }

  public final int createInt(String text, String text2) {
    int intValue = computeInt(text, text2);

    for (SymbolTable index2 = this.getSymbolTable(intValue);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == 12
          && index2.length == intValue
          && index2.string2.equals(text)
          && index2.string3.equals(text2)) {
        return index2.index;
      }
    }

    this.byteVector.append(12, this.getInt(text), this.getInt(text2));
    int intValue2 = this.size++;
    return this.getSymbolTable(new SymbolTable(intValue2, text, text2, intValue)).index;
  }

  public final int getInt(String text) {
    int intValue = computeInt(1, text);

    for (SymbolTable index2 = this.getSymbolTable(intValue);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == 1 && index2.length == intValue && index2.string3.equals(text)) {
        return index2.index;
      }
    }

    this.byteVector.appendInt(1).appendString(text);
    int intValue2 = this.size++;
    return this.getSymbolTable(new SymbolTable(intValue2, 1, text, intValue)).index;
  }

  private SymbolTable createSymbolTable(
      int intValue, String text, String text2, String text3, boolean flag) {
    int intValue2 = createInt(text, text2, text3, intValue);

    for (SymbolTable index2 = this.getSymbolTable(intValue2);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == 15
          && index2.length == intValue2
          && index2.address == intValue
          && index2.string.equals(text)
          && index2.string2.equals(text2)
          && index2.string3.equals(text3)) {
        return index2;
      }
    }

    if (intValue <= 4) {
      this.byteVector.build(intValue, this.createSymbolTable(text, text2, text3).index);
    } else {
      this.byteVector.build(intValue, this.createSymbolTable(text, text2, text3, flag).index);
    }

    int intValue3 = this.size++;
    long longValue = intValue;
    return this.getSymbolTable(
        new SymbolTable(intValue3, 15, text, text2, text3, longValue, intValue2));
  }

  public final SymbolTable createSymbolTable(
      String text, String text2, Handle handle, Object[] arguments, int[] integers) {
    SymbolTable symbolTable = this.createSymbolTable(handle, arguments, integers);
    int index2 = symbolTable.index;
    return this.createSymbolTable(18, text, text2, index2);
  }

  private SymbolTable createSymbolTable(int intValue, String text, String text2, int intValue2) {
    int intValue3 = createInt(intValue, text, text2, intValue2);

    for (SymbolTable index2 = this.getSymbolTable(intValue3);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == intValue
          && index2.length == intValue3
          && index2.address == intValue2
          && index2.string2.equals(text)
          && index2.string3.equals(text2)) {
        return index2;
      }
    }

    this.byteVector.append(intValue, intValue2, this.createInt(text, text2));
    int intValue4 = this.size++;
    long longValue = intValue2;
    Object text3 = null;
    return this.getSymbolTable(
        new SymbolTable(intValue4, intValue, (String) text3, text, text2, longValue, intValue3));
  }

  public final SymbolTable findSymbolTable(String text) {
    return this.createSymbolTable(19, text);
  }

  public final SymbolTable fromString(String text) {
    return this.createSymbolTable(20, text);
  }

  private SymbolTable createSymbolTable(int intValue, String text) {
    int intValue2 = computeInt(intValue, text);

    for (SymbolTable index2 = this.getSymbolTable(intValue2);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == intValue && index2.length == intValue2 && index2.string3.equals(text)) {
        return index2;
      }
    }

    this.byteVector.configure(intValue, this.getInt(text));
    int intValue3 = this.size++;
    return this.getSymbolTable(new SymbolTable(intValue3, intValue, text, intValue2));
  }

  private SymbolTable createSymbolTable(Handle handle, Object[] arguments, int[] intValues) {
    ByteVector byteVector22 = this.byteVector2;
    if (this.byteVector2 == null) {
      byteVector22 = this.byteVector2 = new ByteVector();
    }

    int length2 = ((Object[]) arguments).length;
    if (this.classReader == null
        || intValues == null
        || intValues.length != ((Object[]) arguments).length) {
      intValues = new int[length2];

      for (int index2 = 0; index2 < length2; index2++) {
        intValues[index2] = this.getSymbolTable(((Object[]) arguments)[index2]).index;
      }
    }

    int index3 = byteVector22.index;
    int index4 = handle.getIndex();
    String text = handle.getString();
    String text2 = handle.getString2();
    boolean enabled = handle.isEnabled();
    String text3 = handle.getString3();
    byteVector22.withInt(this.createSymbolTable(index4, text, text2, text3, enabled).index);
    byteVector22.withInt(length2);

    for (int index5 = 0; index5 < length2; index5++) {
      byteVector22.withInt(intValues[index5]);
    }

    int difference = byteVector22.index - index3;
    int intValue = handle.hashCode();

    for (Object var2Elem : arguments) {
      intValue ^= var2Elem.hashCode();
    }

    int intValue2 = intValue & 2147483647;
    return this.createSymbolTable(index3, difference, intValue2);
  }

  private SymbolTable createSymbolTable(int index2, int count2, int intValue) {
    byte[] bytes = this.byteVector2.bytes;

    for (SymbolTable index3 = this.getSymbolTable(intValue);
        index3 != null;
        index3 = index3.symbolTable) {
      if (index3.count == 64 && index3.length == intValue) {
        int address = (int) index3.address;
        byte byteValue = 1;

        for (int index4 = 0; index4 < count2; index4++) {
          if (bytes[index2 + index4] != bytes[address + index4]) {
            byteValue = 0;
            break;
          }
        }

        if (byteValue != 0) {
          this.byteVector2.index = index2;
          return index3;
        }
      }
    }

    return this.getSymbolTable(new SymbolTable(this.length++, 64, index2, intValue));
  }

  public final SymbolTable fromInt(int symbolTables2Index) {
    return this.symbolTables2[symbolTables2Index];
  }

  public final int findInt(String text) {
    int intValue = computeInt(128, text);

    for (SymbolTable index2 = this.getSymbolTable(intValue);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == 128 && index2.length == intValue && index2.string3.equals(text)) {
        return index2.index;
      }
    }

    int capacity2 = this.capacity;
    return this.getInt(new SymbolTable(capacity2, 128, text, intValue));
  }

  public final int createInt(String text, int intValue) {
    int intValue2 = 2147483647 & 129 + text.hashCode() + intValue;

    for (SymbolTable index2 = this.getSymbolTable(intValue2);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == 129
          && index2.length == intValue2
          && index2.address == intValue
          && index2.string3.equals(text)) {
        return index2.index;
      }
    }

    long longValue = intValue;
    int capacity2 = this.capacity;
    return this.getInt(new SymbolTable(capacity2, text, longValue, intValue2));
  }

  public final int createInt(int size2, int symbolTables2Index) {
    long longValue =
        size2 < symbolTables2Index
            ? size2 | (long) symbolTables2Index << 32
            : symbolTables2Index | (long) size2 << 32;
    int sum = size2 + symbolTables2Index;
    int intValue = 2147483647 & sum + 130;

    for (SymbolTable index2 = this.getSymbolTable(intValue);
        index2 != null;
        index2 = index2.symbolTable) {
      if (index2.count == 130 && index2.length == intValue && index2.address == longValue) {
        return index2.size;
      }
    }

    String string3 = this.symbolTables2[size2].string3;
    String string32 = this.symbolTables2[symbolTables2Index].string3;
    size2 = this.findInt(this.classWriter.createString(string3, string32));
    this.getSymbolTable(new SymbolTable(this.capacity, 130, longValue, intValue)).size = size2;
    return size2;
  }

  private int getInt(SymbolTable symbolTable) {
    if (this.symbolTables2 == null) {
      this.symbolTables2 = new SymbolTable[16];
    }

    if (this.capacity == this.symbolTables2.length) {
      SymbolTable[] symbolTables22 = new SymbolTable[2 * this.symbolTables2.length];
      System.arraycopy(this.symbolTables2, 0, symbolTables22, 0, this.symbolTables2.length);
      this.symbolTables2 = symbolTables22;
    }

    this.symbolTables2[this.capacity++] = symbolTable;
    return this.getSymbolTable(symbolTable).index;
  }

  private static int createInt(int intValue, long intValue2) {
    return 2147483647 & intValue + (int) intValue2 + (int) (intValue2 >>> 32);
  }

  private static int computeInt(int intValue, String text) {
    return 2147483647 & intValue + text.hashCode();
  }

  private static int computeInt(String text, String text2) {
    return 2147483647 & 12 + text.hashCode() * text2.hashCode();
  }

  private static int createInt(int intValue, String text, String text2, int intValue2) {
    return 2147483647 & intValue + text.hashCode() * text2.hashCode() * (intValue2 + 1);
  }

  private static int createInt(int intValue, String text, String text2, String text3) {
    return 2147483647 & intValue + text.hashCode() * text2.hashCode() * text3.hashCode();
  }

  private static int createInt(String text, String text2, String text3, int intValue) {
    return 2147483647 & 15 + text.hashCode() * text2.hashCode() * text3.hashCode() * intValue;
  }
}
