package com.doomsdayclient.mapping;

import com.doomsdayclient.text.ByteSlice;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.collections.IntArrayList;

public class BaseClassMappings {
  private static ProtectedString[] protectedStrings =
      new ProtectedString[] {
        StringTable.STR_NET_MINECRAFT,
        StringTable.STR_COM_MOJANG_BLAZE3D,
        StringTable.STR_COM_MOJANG_REALMSCLIENT,
        StringTable.STR_COM_MOJANG_MATH,
        StringTable.STR_COM_MOJANG_RENDERPEARL
      };
  public static final char GLYPH = '\n';
  public static final char SYMBOL = ',';
  public FastArrayList fastArrayList = new FastArrayList();
  public final ProtectedString protectedString;
  public final ProtectedString protectedString2;
  public boolean enabled;
  public boolean active;
  public FastHashMap fastHashMap;
  public FastHashMap fastHashMap2;

  public BaseClassMappings(ProtectedString protectedString3, ProtectedString protectedString22) {
    this.protectedString = protectedString3;
    this.protectedString2 = protectedString22;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void execute() {}

  public final MappedClass getMappedClass(int intValue) {
    return (MappedClass) this.fastArrayList.getObject(intValue);
  }

  public final int[] getIntArray(String text) {
    IntArrayList intArrayList = new IntArrayList();

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedClass mappedClass;
      if ((mappedClass = (MappedClass) this.fastArrayList.getObject(index)).protectedStrings != null
          && mappedClass.protectedStrings[0].checkString(text)) {
        intArrayList.setInt(index);
      }
    }

    return intArrayList.getIntArray();
  }

  public final int getInt(ProtectedString text) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      if (IdentifierParser.matchesProtectedCharSeque(
          ((MappedClass) this.fastArrayList.getObject(index)).protectedString, text)) {
        return index;
      }
    }

    return -1;
  }

  public final MappedClass getMappedClass(ProtectedString text) {
    int intValue;
    return (intValue = this.getInt(text)) < 0
        ? null
        : (MappedClass) this.fastArrayList.getObject(intValue);
  }

  public final void applyMappingStringPool(
      MappingStringPool mappingStringPool, ByteSlice byteSlice, int[] integers) {
    int count = byteSlice.createInt();
    this.fastArrayList.setInt(count);
    MappingLookupIndex mappingLookupIndex = new MappingLookupIndex(byteSlice, count);

    for (int integerIndex = 0; integerIndex < count; integerIndex++) {
      ProtectedString text = mappingStringPool.findProtectedString(integers[integerIndex]);
      int intValue = mappingLookupIndex.getInt(integerIndex) & 15;
      ProtectedString[] protectedStringArray = null;
      if (intValue > 0) {
        protectedStringArray =
            mappingLookupIndex.createProtectedStringArray(mappingStringPool, intValue, text);
      }

      MappedClass mappedClass = new MappedClass(text, protectedStringArray);
      this.fastArrayList.matchesObject(mappedClass);
    }

    mappingLookupIndex.execute();
  }

  public final void update() {
    this.fastHashMap = new FastHashMap();

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedClass mappedClass;
      if ((mappedClass = (MappedClass) this.fastArrayList.getObject(index)).protectedStrings
          != null) {
        this.fastHashMap.createObject(mappedClass.protectedStrings[0], mappedClass);
      }
    }
  }

  public final void refresh() {
    this.fastHashMap2 = new FastHashMap();

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedClass mappedClass = (MappedClass) this.fastArrayList.getObject(index);
      if (!this.fastHashMap2.matchesObject(mappedClass.protectedString)) {
        this.fastHashMap2.createObject(mappedClass.protectedString, mappedClass);
      }
    }
  }

  public final ProtectedString getProtectedString(ProtectedString text) {
    if (text.fromInt(76) < 0) {
      return text;
    } else {
      if (this.fastHashMap2 == null) {
        this.refresh();
      }

      ProtectedStringBuilder builder = null;
      int count = text.getInt();

      for (int index = 0; index < count; index++) {
        int character;
        if ((character = text.getChar(index)) == 76) {
          character = text.createInt(59, index + 1);
          ProtectedString text2 = text.append(index + 1, character);
          MappedClass mappedClass;
          if ((mappedClass = (MappedClass) this.fastHashMap2.getObject(text2)) != null
              && mappedClass.protectedStrings != null
              && !mappedClass.protectedStrings[0].matchesProtectedCharSeque(text2)) {
            if (builder == null) {
              (builder = new ProtectedStringBuilder())
                  .appendProtectedCharSeque(text.append(0, index));
            }

            text2 = mappedClass.protectedStrings[0];
          }

          if (builder != null) {
            builder.appendChar('L');
            builder.appendProtectedCharSeque(text2);
            builder.appendChar(';');
          }

          index = character;
        } else if (builder != null) {
          builder.appendChar((char) character);
        }
      }

      return builder == null ? text : builder.getProtectedString();
    }
  }

  public final boolean matchesString(String prefix) {
    for (int protectedStringIndex = 0;
        protectedStringIndex < protectedStrings.length;
        protectedStringIndex++) {
      if (protectedStrings[protectedStringIndex].supportsString(prefix)) {
        return true;
      }
    }

    return false;
  }

  public final boolean supportsString(String prefix) {
    for (int protectedStringIndex = 0;
        protectedStringIndex < protectedStrings.length;
        protectedStringIndex++) {
      if (protectedStrings[protectedStringIndex].supportsString(prefix)) {
        return true;
      }
    }

    return (prefix.indexOf(47) == -1);
  }

  public final String getString(String text) {
    StringBuilder builder = new StringBuilder();

    for (int textIndex = 0; textIndex < text.length(); textIndex++) {
      if (text.charAt(textIndex) == 'L') {
        int intValue = text.indexOf(59, textIndex + 1);
        String string = text.substring(textIndex + 1, intValue);
        MappedClass mappedClass;
        if ((mappedClass = (MappedClass) this.fastHashMap.getObject(new ProtectedString(string)))
            != null) {
          string = mappedClass.string;
        }

        builder.append('L');
        builder.append(string);
        builder.append(';');
        textIndex = intValue;
      } else {
        builder.append(text.charAt(textIndex));
      }
    }

    return builder.toString();
  }

  public final String[] getStringArray(String text) {
    if (this.fastHashMap == null) {
      this.update();
    }

    String[] stringArray;
    StringBuilder[] builders =
        new StringBuilder
            [(stringArray =
                    new String
                        [((MappedClass) this.fastArrayList.getObject(0)).protectedStrings.length])
                .length];

    for (int builderIndex = 0; builderIndex < builders.length; builderIndex++) {
      builders[builderIndex] = new StringBuilder();
    }

    for (int textIndex = 0; textIndex < text.length(); textIndex++) {
      if (text.charAt(textIndex) != 'L') {
        for (int builderIndex2 = 0; builderIndex2 < builders.length; builderIndex2++) {
          builders[builderIndex2].append(text.charAt(textIndex));
        }
      } else {
        int intValue = text.indexOf(59, textIndex + 1);
        ProtectedString text2 = new ProtectedString(text.substring(textIndex + 1, intValue));
        MappedClass mappedClass = (MappedClass) this.fastHashMap.getObject(text2);

        for (int builderIndex3 = 0; builderIndex3 < builders.length; builderIndex3++) {
          if (mappedClass != null) {
            text2 = mappedClass.protectedStrings[builderIndex3];
          }

          builders[builderIndex3].append('L');
          builders[builderIndex3].append(text2);
          builders[builderIndex3].append(';');
        }

        textIndex = intValue;
      }
    }

    for (int builderIndex4 = 0; builderIndex4 < builders.length; builderIndex4++) {
      stringArray[builderIndex4] = builders[builderIndex4].toString();
    }

    return stringArray;
  }

  public final ProtectedString[] getProtectedStringArray(ProtectedString text) {
    if (this.fastHashMap == null) {
      this.update();
    }

    ProtectedString[] protectedStringArray;
    int length =
        (protectedStringArray =
                new ProtectedString
                    [((MappedClass) this.fastArrayList.getObject(0)).protectedStrings.length])
            .length;
    ProtectedStringBuilder[] builders = null;
    int count = text.getInt();

    for (int index = 0; index < count; index++) {
      char character;
      if ((character = text.getChar(index)) != 'L') {
        if (builders != null) {
          for (int builderIndex = 0; builderIndex < length; builderIndex++) {
            if (builders[builderIndex] != null) {
              builders[builderIndex].appendChar(character);
            }
          }
        }
      } else {
        int intValue = text.createInt(59, index + 1);
        ProtectedString text2 = text.append(index + 1, intValue);
        MappedClass mappedClass = (MappedClass) this.fastHashMap.getObject(text2);
        ProtectedString text3 = text2;

        for (int protectedStringIndex = 0; protectedStringIndex < length; protectedStringIndex++) {
          if (mappedClass != null
              && protectedStringIndex < createInt(mappedClass.protectedStrings.length, length)) {
            text3 = mappedClass.protectedStrings[protectedStringIndex];
          }

          if (builders == null || builders[protectedStringIndex] == null) {
            if (text3.matchesProtectedCharSeque(text2)) {
              continue;
            }

            if (builders == null) {
              builders = new ProtectedStringBuilder[length];
            }

            ProtectedStringBuilder builder = new ProtectedStringBuilder(count + 16);

            for (int index2 = 0; index2 < index; index2++) {
              builder.appendChar(text.getChar(index2));
            }

            builders[protectedStringIndex] = builder;
          }

          builders[protectedStringIndex].appendChar('L');
          builders[protectedStringIndex].appendProtectedCharSeque(text3);
          builders[protectedStringIndex].appendChar(';');
        }

        index = intValue;
      }
    }

    for (int textIndex = 0; textIndex < length; textIndex++) {
      protectedStringArray[textIndex] =
          builders != null && builders[textIndex] != null
              ? builders[textIndex].getProtectedString()
              : text;
    }

    return protectedStringArray;
  }

  public final void clearState() {
    this.fastHashMap2 = null;
  }

  private static int createInt(int intValue, int intValue2) {
    return intValue <= intValue2 ? intValue : intValue2;
  }

  public final int getInt(MappedClass mappedClass) {
    int count = this.fastArrayList.getIndex();

    for (int index = 0; index < count; index++) {
      if (((MappedClass) this.fastArrayList.getObject(index))
          .protectedString.matchesProtectedCharSeque(mappedClass.protectedString)) {
        return index;
      }
    }

    return -1;
  }

  public final void setInt(int protectedStringIndex) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedClass mappedClass;
      if ((mappedClass = (MappedClass) this.fastArrayList.getObject(index)).protectedStrings
          != null) {
        mappedClass.string = mappedClass.protectedStrings[protectedStringIndex].readString();
      }
    }
  }
}
