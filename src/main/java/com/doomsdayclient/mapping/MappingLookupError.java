package com.doomsdayclient.mapping;

import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class MappingLookupError {
  public static byte[] createByteArray(
      byte[] bytes,
      int intValue,
      MappingRegistry mappingRegistry,
      MappingExceptionHandler mappingExceptionHandler) {
    ByteBufferWriter byteBufferWriter = new ByteBufferWriter();
    createInt(bytes, intValue, byteBufferWriter, mappingRegistry, mappingExceptionHandler);
    return byteBufferWriter.getByteArray();
  }

  public static MappingMatchValidator createMappingMatchValida(
      byte[] bytes, int byteIndex, MappingRegistry mappingRegistry) {
    MappingMatchValidator mappingMatchValida = new MappingMatchValidator();
    int[] intValues;
    (intValues = new int[21])[3] = 4;
    intValues[4] = 4;
    intValues[5] = 8;
    intValues[6] = 8;
    intValues[7] = 2;
    intValues[8] = 2;
    intValues[9] = 4;
    intValues[10] = 4;
    intValues[11] = 4;
    intValues[12] = 4;
    intValues[15] = 3;
    intValues[16] = 2;
    intValues[17] = 4;
    intValues[18] = 4;
    intValues[19] = 2;
    intValues[20] = 2;
    int count = createShort(bytes, byteIndex) - 1;
    byteIndex += 2;

    for (int index = 0; index < count; index++) {
      byte index2 = bytes[byteIndex];
      byteIndex++;
      if (index2 == 1) {
        short shortValue = createShort(bytes, byteIndex);
        byteIndex += 2;
        ClassMappingTable classMappingTable = mappingRegistry.classMappingTable;
        FieldMappingTable fieldMappingTable = mappingRegistry.fieldMappingTable;
        MethodMappingTable methodMappingTable = mappingRegistry.methodMappingTable;
        ProtectedString protectedString = MappingMarkerTag.PROTECTED_STRING;
        ProtectedString protectedString2 = MappingMarkerTag.PROTECTED_STRING2;
        ProtectedString protectedString3 = MappingMarkerTag.PROTECTED_STRING3;
        if (matchesByteArray(bytes, byteIndex, bytes.length, protectedString)) {
          int intValue =
              UnsafeMemory.computeInt(
                  bytes, byteIndex + protectedString.getInt(), byteIndex + shortValue);
          MappedClass mappedClass = classMappingTable.getMappedClass(intValue);
          mappingMatchValida.fastArrayList.matchesObject(mappedClass);
        } else if (matchesByteArray(bytes, byteIndex, bytes.length, protectedString2)) {
          int intValue2 =
              UnsafeMemory.computeInt(
                  bytes, byteIndex + protectedString2.getInt(), byteIndex + shortValue);
          MappedField mappedField = fieldMappingTable.getMappedField(intValue2);
          mappingMatchValida.fastArrayList2.matchesObject(mappedField);
        } else if (matchesByteArray(bytes, byteIndex, bytes.length, protectedString3)) {
          int intValue3 =
              UnsafeMemory.computeInt(
                  bytes, byteIndex + protectedString3.getInt(), byteIndex + shortValue);
          MappedMethod mappedMethod = methodMappingTable.getMappedMethod(intValue3);
          mappingMatchValida.fastArrayList3.matchesObject(mappedMethod);
        } else if (bytes[byteIndex] == 40 || bytes[byteIndex] == 76 || bytes[byteIndex] == 91) {
          applyByteArray(bytes, byteIndex, shortValue, mappingMatchValida, mappingRegistry);
        }

        byteIndex += shortValue;
      } else {
        byteIndex += intValues[index2];
      }

      if (index2 == 6 || index2 == 5) {
        index++;
      }
    }

    return mappingMatchValida;
  }

  public static int createInt(
      byte[] bytes,
      int byteIndex,
      ByteBufferWriter byteBufferWriter,
      MappingRegistry mappingRegistry,
      MappingExceptionHandler mappingExceptionHandler) {
    int count = createShort(bytes, byteIndex, byteBufferWriter) - 1;
    byteIndex += 2;

    for (int index = 0; index < count; index++) {
      short selector = createByte(bytes, byteIndex, byteBufferWriter);
      byteIndex++;
      switch (selector) {
        case 1:
          selector = createShort(bytes, byteIndex);
          byteIndex += 2;
          ClassMappingTable classMappingTable = mappingRegistry.classMappingTable;
          FieldMappingTable fieldMappingTable = mappingRegistry.fieldMappingTable;
          MethodMappingTable methodMappingTable = mappingRegistry.methodMappingTable;
          if (matchesByteArray(bytes, byteIndex, bytes.length, MappingMarkerTag.PROTECTED_STRING)) {
            int intValue =
                UnsafeMemory.computeInt(
                    bytes,
                    byteIndex + MappingMarkerTag.PROTECTED_STRING.getInt(),
                    byteIndex + selector);
            if (classMappingTable.getMappedClass(intValue).string == null) {
              mappingExceptionHandler.setProtectedString(
                  new ProtectedStringBuilder(StringTable.STR_ERROR_ACTIVE_CLASS_IS_NULL_FOR)
                      .appendCallMarker(classMappingTable.getMappedClass(intValue))
                      .getProtectedString());
            }

            byte[] bytes2 =
                classMappingTable.getMappedClass(intValue).string.getBytes(UnsafeMemory.charset);
            applyByteBufferWriter(byteBufferWriter, bytes2.length);
            byteBufferWriter.applyByteArray(bytes2);
          } else if (matchesByteArray(
              bytes, byteIndex, bytes.length, MappingMarkerTag.PROTECTED_STRING2)) {
            int intValue2 =
                UnsafeMemory.computeInt(
                    bytes,
                    byteIndex + MappingMarkerTag.PROTECTED_STRING2.getInt(),
                    byteIndex + selector);
            if (fieldMappingTable.fastArrayList.getIndex() <= intValue2) {
              mappingExceptionHandler.setProtectedString(
                  new ProtectedStringBuilder(StringTable.STR_WARN)
                      .appendProtectedCharSeque(
                          new ProtectedString(
                              bytes,
                              byteIndex + MappingMarkerTag.PROTECTED_STRING2.getInt(),
                              byteIndex + selector,
                              UnsafeMemory.charset))
                      .getProtectedString());
            }

            if (fieldMappingTable.getMappedField(intValue2).fieldMappingResolver == null) {
              mappingExceptionHandler.setProtectedString(
                  new ProtectedStringBuilder(StringTable.STR_ERROR_ACTIVE_FIELD_IS_NULL_FOR)
                      .appendCallMarker(fieldMappingTable.getMappedField(intValue2))
                      .getProtectedString());
            }

            byte[] bytes3 =
                fieldMappingTable
                    .getMappedField(intValue2)
                    .fieldMappingResolver
                    .string
                    .getBytes(UnsafeMemory.charset);
            applyByteBufferWriter(byteBufferWriter, bytes3.length);
            byteBufferWriter.applyByteArray(bytes3);
          } else if (matchesByteArray(
              bytes, byteIndex, bytes.length, MappingMarkerTag.PROTECTED_STRING3)) {
            int intValue3 =
                UnsafeMemory.computeInt(
                    bytes,
                    byteIndex + MappingMarkerTag.PROTECTED_STRING3.getInt(),
                    byteIndex + selector);
            if (methodMappingTable.getMappedMethod(intValue3).methodMappingResolver == null) {
              mappingExceptionHandler.setProtectedString(
                  new ProtectedStringBuilder()
                      .appendProtectedCharSeque(classMappingTable.protectedString)
                      .appendString(" - ")
                      .appendProtectedCharSeque(classMappingTable.protectedString2)
                      .appendProtectedCharSeque(StringTable.STR_ERROR_ACTIVE_METHOD_IS_NULL_FOR)
                      .appendCallMarker(methodMappingTable.getMappedMethod(intValue3))
                      .getProtectedString());
            }

            byte[] bytes4 =
                methodMappingTable
                    .getMappedMethod(intValue3)
                    .getMethodMappingResolver()
                    .string
                    .getBytes(UnsafeMemory.charset);
            applyByteBufferWriter(byteBufferWriter, bytes4.length);
            byteBufferWriter.applyByteArray(bytes4);
          } else if (bytes[byteIndex] != 40 && bytes[byteIndex] != 76 && bytes[byteIndex] != 91) {
            applyByteBufferWriter(byteBufferWriter, selector);
            applyByteArray(bytes, byteIndex, selector, byteBufferWriter);
          } else {
            int intValue4 =
                createInt(bytes, byteIndex, selector, mappingRegistry, mappingExceptionHandler);
            applyByteBufferWriter(byteBufferWriter, intValue4);
            applyByteArray(bytes, byteIndex, selector, byteBufferWriter, mappingRegistry);
          }

          byteIndex += selector;
          break;
        case 2:
        case 13:
        case 14:
        default:
          throw new RuntimeException(Integer.toString(selector));
        case 3:
          createInt(bytes, byteIndex, byteBufferWriter);
          byteIndex += 4;
          break;
        case 4:
          createInt(bytes, byteIndex, byteBufferWriter);
          byteIndex += 4;
          break;
        case 5:
          index++;
          createInt(bytes, byteIndex, byteBufferWriter);
          byteIndex += 4;
          createInt(bytes, byteIndex, byteBufferWriter);
          byteIndex += 4;
          break;
        case 6:
          index++;
          createInt(bytes, byteIndex, byteBufferWriter);
          byteIndex += 4;
          createInt(bytes, byteIndex, byteBufferWriter);
          byteIndex += 4;
          break;
        case 7:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 8:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 9:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 10:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 11:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 12:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 15:
          createByte(bytes, byteIndex, byteBufferWriter);
          createShort(bytes, ++byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 16:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 17:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 18:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 19:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
          break;
        case 20:
          createShort(bytes, byteIndex, byteBufferWriter);
          byteIndex += 2;
      }
    }

    return byteIndex;
  }

  public static byte[] createByteArray(
      byte[] bytes,
      MappingRegistry mappingRegistry,
      MappingExceptionHandler mappingExceptionHandler) {
    ByteBufferWriter byteBufferWriter = new ByteBufferWriter(bytes.length * 3 / 2);
    createInt(bytes, 0, byteBufferWriter);
    createShort(bytes, 4, byteBufferWriter);
    createShort(bytes, 6, byteBufferWriter);
    int intValue = createInt(bytes, 8, byteBufferWriter, mappingRegistry, mappingExceptionHandler);
    byteBufferWriter.applyByteArray(bytes, intValue, bytes.length - intValue);
    return byteBufferWriter.getByteArray();
  }

  public static int createInt(byte[] bytes, int byteIndex, int intValue, char character) {
    for (int index = byteIndex + intValue; byteIndex < index; byteIndex++) {
      if (bytes[byteIndex] == character) {
        return byteIndex;
      }
    }

    return -1;
  }

  public static int createInt(
      byte[] bytes,
      int intValue,
      int intValue2,
      MappingRegistry mappingRegistry,
      MappingExceptionHandler mappingExceptionHandler) {
    int total = 0;

    for (int byteIndex = intValue; byteIndex < intValue + intValue2; byteIndex++) {
      if (bytes[byteIndex] == 76) {
        int sum = byteIndex + 1;
        int intValue3;
        if ((intValue3 = createInt(bytes, sum, intValue2, ';')) >= 0) {
          if (matchesByteArray(
              bytes, byteIndex + 1, intValue3, MappingMarkerTag.PROTECTED_STRING)) {
            byteIndex =
                UnsafeMemory.computeInt(
                    bytes, byteIndex + 1 + MappingMarkerTag.PROTECTED_STRING.getInt(), intValue3);
            if (mappingRegistry.classMappingTable.getMappedClass(byteIndex).string == null) {
              mappingExceptionHandler.setProtectedString(
                  new ProtectedStringBuilder(StringTable.STR_ERROR_ACTIVE_CLASS_IS_NULL_FOR)
                      .appendCallMarker(mappingRegistry.classMappingTable.getMappedClass(byteIndex))
                      .getProtectedString());
            }

            byte[] bytes2 =
                mappingRegistry
                    .classMappingTable
                    .getMappedClass(byteIndex)
                    .string
                    .getBytes(UnsafeMemory.charset);
            total += 2;
            total += bytes2.length;
          } else {
            total += intValue3 - byteIndex + 1;
          }

          byteIndex = intValue3;
        } else {
          total++;
        }
      } else {
        total++;
      }
    }

    return total;
  }

  public static void applyByteArray(
      byte[] bytes,
      int intValue,
      int intValue2,
      MappingMatchValidator mappingMatchValidator,
      MappingRegistry mappingRegistry) {
    for (int byteIndex = intValue; byteIndex < intValue + intValue2; byteIndex++) {
      if (bytes[byteIndex] == 76) {
        int sum = byteIndex + 1;
        int intValue3;
        if ((intValue3 = createInt(bytes, sum, intValue2, ';')) >= 0) {
          ProtectedString protectedString = MappingMarkerTag.PROTECTED_STRING;
          if (matchesByteArray(bytes, byteIndex + 1, intValue3, protectedString)) {
            byteIndex =
                UnsafeMemory.computeInt(bytes, byteIndex + 1 + protectedString.getInt(), intValue3);
            MappedClass mappedClass = mappingRegistry.classMappingTable.getMappedClass(byteIndex);
            mappingMatchValidator.fastArrayList.matchesObject(mappedClass);
          }

          byteIndex = intValue3;
        }
      }
    }
  }

  public static void applyByteArray(
      byte[] bytes,
      int intValue,
      int intValue2,
      ByteBufferWriter byteBufferWriter,
      MappingRegistry mappingRegistry) {
    for (int byteIndex = intValue; byteIndex < intValue + intValue2; byteIndex++) {
      if (bytes[byteIndex] == 76) {
        int sum = byteIndex + 1;
        int intValue3;
        if ((intValue3 = createInt(bytes, sum, intValue2, ';')) >= 0) {
          if (matchesByteArray(
              bytes, byteIndex + 1, intValue3, MappingMarkerTag.PROTECTED_STRING)) {
            byteBufferWriter.applyInt(76);
            byteIndex =
                UnsafeMemory.computeInt(
                    bytes, byteIndex + 1 + MappingMarkerTag.PROTECTED_STRING.getInt(), intValue3);
            byte[] bytes2 =
                mappingRegistry
                    .classMappingTable
                    .getMappedClass(byteIndex)
                    .string
                    .getBytes(UnsafeMemory.charset);
            byteBufferWriter.applyByteArray(bytes2);
            byteBufferWriter.applyInt(59);
          } else {
            applyByteArray(bytes, byteIndex, intValue3 - byteIndex + 1, byteBufferWriter);
          }

          byteIndex = intValue3;
        } else {
          byteBufferWriter.applyInt(bytes[byteIndex]);
        }
      } else {
        byteBufferWriter.applyInt(bytes[byteIndex]);
      }
    }
  }

  public static String createString(
      byte[] bytes,
      int intValue,
      int intValue2,
      ByteBufferWriter byteBufferWriter,
      MappingRegistry mappingRegistry) {
    int count = createInt(bytes, intValue, intValue2, ')');
    byteBufferWriter.applyInt(40);
    int intValue3;
    if ((intValue3 = count - intValue - 1) > 0) {
      for (int byteIndex = intValue + 1; byteIndex < count; byteIndex++) {
        if (bytes[byteIndex] == 76) {
          int sum = byteIndex + 1;
          int intValue4 = createInt(bytes, sum, intValue3, ';');
          if (matchesByteArray(
              bytes, byteIndex + 1, intValue4, MappingMarkerTag.PROTECTED_STRING)) {
            byteBufferWriter.applyInt(76);
            byteIndex =
                UnsafeMemory.computeInt(
                    bytes, byteIndex + 1 + MappingMarkerTag.PROTECTED_STRING.getInt(), intValue4);
            byte[] bytes2 =
                mappingRegistry
                    .classMappingTable
                    .getMappedClass(byteIndex)
                    .string
                    .getBytes(UnsafeMemory.charset);
            byteBufferWriter.applyByteArray(bytes2);
            byteBufferWriter.applyInt(59);
          } else {
            applyByteArray(bytes, byteIndex, intValue4 - byteIndex + 1, byteBufferWriter);
          }

          byteIndex = intValue4;
        } else {
          byteBufferWriter.applyInt(bytes[byteIndex]);
        }
      }
    }

    byteBufferWriter.applyInt(41);
    int byteIndex2 = count + 1;
    if (bytes[byteIndex2] == 76) {
      int difference = intValue + intValue2 - 1;
      if (matchesByteArray(bytes, byteIndex2 + 1, difference, MappingMarkerTag.PROTECTED_STRING)) {
        byteBufferWriter.applyInt(76);
        byteIndex2 =
            UnsafeMemory.computeInt(
                bytes, byteIndex2 + 1 + MappingMarkerTag.PROTECTED_STRING.getInt(), difference);
        byte[] bytes3 =
            mappingRegistry
                .classMappingTable
                .getMappedClass(byteIndex2)
                .string
                .getBytes(UnsafeMemory.charset);
        byteBufferWriter.applyByteArray(bytes3);
        byteBufferWriter.applyInt(59);
      } else {
        applyByteArray(bytes, byteIndex2, difference - byteIndex2 + 1, byteBufferWriter);
      }
    } else {
      byteBufferWriter.applyInt(bytes[byteIndex2]);
    }

    return null;
  }

  private static void applyByteArray(
      byte[] bytes, int intValue, int count, ByteBufferWriter byteBufferWriter) {
    for (int index = 0; index < count; index++) {
      byteBufferWriter.applyInt(bytes[intValue + index]);
    }
  }

  private static short createShort(byte[] bytes, int byteIndex, ByteBufferWriter byteBufferWriter) {
    int intValue = bytes[byteIndex] & 255;
    byteBufferWriter.applyInt(intValue);
    int intValue2 = bytes[byteIndex + 1] & 255;
    byteBufferWriter.applyInt(intValue2);
    return (short) ((intValue << 8) + intValue2);
  }

  private static short createShort(byte[] bytes, int byteIndex) {
    int intValue = bytes[byteIndex] & 255;
    int intValue2 = bytes[byteIndex + 1] & 255;
    return (short) ((intValue << 8) + intValue2);
  }

  private static void applyByteBufferWriter(ByteBufferWriter byteBufferWriter, int intValue) {
    byteBufferWriter.applyInt(intValue >>> 8 & 0xFF);
    byteBufferWriter.applyInt(intValue & 0xFF);
  }

  private static byte createByte(byte[] bytes, int byteIndex, ByteBufferWriter byteBufferWriter) {
    byte byteValue = (byte) bytes[byteIndex];
    byteBufferWriter.applyInt(byteValue);
    return byteValue;
  }

  public static int createInt(byte[] bytes, int byteIndex, ByteBufferWriter byteBufferWriter) {
    int intValue = bytes[byteIndex] & 255;
    int intValue2 = bytes[byteIndex + 1] & 255;
    int intValue3 = bytes[byteIndex + 2] & 255;
    int intValue4 = bytes[byteIndex + 3] & 255;
    byteBufferWriter.applyInt(intValue);
    byteBufferWriter.applyInt(intValue2);
    byteBufferWriter.applyInt(intValue3);
    byteBufferWriter.applyInt(intValue4);
    return (intValue << 24) + (intValue2 << 16) + (intValue3 << 8) + intValue4;
  }

  public static boolean matchesByteArray(byte[] bytes, int intValue, int intValue2, byte[] bytes2) {
    return matchesByteArray(bytes, intValue, intValue2, bytes2, 0, bytes2.length);
  }

  public static boolean matchesByteArray(
      byte[] bytes, int byteIndex, int intValue, byte[] bytes2, int intValue2, int count) {
    for (int byteIndex2 = intValue2; byteIndex2 < count; byteIndex2++) {
      if (bytes[byteIndex] != bytes2[byteIndex2]) {
        return false;
      }

      byteIndex++;
    }

    return true;
  }

  public static boolean matchesByteArray(
      byte[] bytes, int intValue, int intValue2, ProtectedCharSequence text) {
    return matchesByteArray(bytes, intValue, intValue2, text, 0, text.getInt());
  }

  public static boolean matchesByteArray(
      byte[] bytes,
      int byteIndex,
      int intValue,
      ProtectedCharSequence text,
      int intValue2,
      int count) {
    for (int index = intValue2; index < count; index++) {
      if (bytes[byteIndex] != text.getChar(index)) {
        return false;
      }

      byteIndex++;
    }

    return true;
  }
}
