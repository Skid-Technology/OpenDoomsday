package com.doomsdayclient.jvm;

import com.doomsdayclient.jvm.classfile.InnerClassesAttributeWriter;
import com.doomsdayclient.jvm.classfile.InstanceKlassReader;
import com.doomsdayclient.util.collections.FastHashMap;

public final class VmVersionOffsets {
  public static void applyInstanceKlassReade(
      InstanceKlassReader instanceKlassReader, FastHashMap fastHashMap) {
    InnerClassesAttributeWriter innerClassesAttrib;
    if ((innerClassesAttrib = instanceKlassReader.readInnerClassesAttrib()) != null) {
      instanceKlassReader.readConstantPoolRecons();
      int count = innerClassesAttrib.getInt(0);
      int total = 2;

      for (int index = 0; index < count; index++) {
        int count2 = innerClassesAttrib.readInt(total) & 0xFF;
        total++;
        if (count2 < 0 || count2 > 63) {
          if (count2 >= 64 && count2 <= 127) {
            total = createInt(innerClassesAttrib, total, fastHashMap);
          } else if (count2 == 247) {
            innerClassesAttrib.getInt(total);
            int sum = total + 2;
            total = createInt(innerClassesAttrib, sum, fastHashMap);
          } else if (count2 >= 248 && count2 <= 250) {
            innerClassesAttrib.getInt(total);
            total += 2;
          } else if (count2 == 251) {
            innerClassesAttrib.getInt(total);
            total += 2;
          } else if (count2 >= 252 && count2 <= 254) {
            innerClassesAttrib.getInt(total);
            total += 2;
            count2 -= 251;

            for (int index2 = 0; index2 < count2; index2++) {
              total = createInt(innerClassesAttrib, total, fastHashMap);
            }
          } else if (count2 == 255) {
            innerClassesAttrib.getInt(total);
            int sum2 = total + 2;
            count2 = innerClassesAttrib.getInt(sum2);
            int sum3 = sum2 + 2;

            for (int index3 = 0; index3 < count2; index3++) {
              sum3 = createInt(innerClassesAttrib, sum3, fastHashMap);
            }

            int count3 = innerClassesAttrib.getInt(sum3);
            total = sum3 + 2;

            for (int index4 = 0; index4 < count3; index4++) {
              total = createInt(innerClassesAttrib, total, fastHashMap);
            }
          }
        }
      }
    }
  }

  private static int createInt(
      InnerClassesAttributeWriter innerClassesAttributeWriter, int total, FastHashMap fastHashMap) {
    int intValue = innerClassesAttributeWriter.readInt(total);
    total++;
    if (intValue != 0 && intValue != 1 && intValue != 2 && intValue != 5 && intValue != 6) {
      if (intValue == 7) {
        intValue = innerClassesAttributeWriter.getInt(total);
        Integer intValue2;
        if (fastHashMap != null
            && (intValue2 = (Integer) fastHashMap.getObject(intValue)) != null) {
          innerClassesAttributeWriter.applyInt(total, intValue2);
        }

        total += 2;
      } else if (intValue == 8) {
        innerClassesAttributeWriter.getInt(total);
        total += 2;
      }
    }

    return total;
  }
}
