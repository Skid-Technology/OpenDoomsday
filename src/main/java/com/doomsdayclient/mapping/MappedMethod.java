package com.doomsdayclient.mapping;

import com.doomsdayclient.bridge.CallMarker;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.ConstantPoolWriter;

public class MappedMethod implements CallMarker {
  public ProtectedString protectedString;
  public ProtectedString protectedString2;
  public MappedClass mappedClass;
  public MappedClass mappedClass2;
  public ProtectedString[] protectedStrings;
  public ProtectedString[] protectedStrings2;
  public boolean enabled;
  public MethodMappingResolver methodMappingResolver;
  public boolean active;

  public MappedMethod(
      MappedClass mappedClass3,
      MappedClass mappedClass22,
      ProtectedString protectedString3,
      ProtectedString protectedString22,
      ProtectedString[] protectedStrings3,
      ProtectedString[] protectedStrings22) {
    this.mappedClass = mappedClass3;
    this.mappedClass2 = mappedClass22;
    this.protectedString = protectedString3;
    this.protectedString2 = protectedString22;
    this.protectedStrings = protectedStrings3;
    this.protectedStrings2 = protectedStrings22;
  }

  public boolean isActive() {
    return (this.protectedStrings == null);
  }

  public boolean matchesInt(int protectedStringIndex, String text) {
    return this.protectedStrings[protectedStringIndex].checkString(text);
  }

  public boolean supportsInt(int protectedStrings2Index, String text) {
    return this.protectedStrings2[protectedStrings2Index].checkString(text);
  }

  public boolean matchesInt(int protectedStringIndex, ProtectedString text) {
    return this.protectedStrings[protectedStringIndex].matchesProtectedCharSeque(text);
  }

  public boolean supportsInt(int protectedStrings2Index, ProtectedString text) {
    return this.protectedStrings2[protectedStrings2Index].matchesProtectedCharSeque(text);
  }

  public boolean isValid() {
    for (int protectedStringIndex = 0;
        protectedStringIndex < this.protectedStrings.length;
        protectedStringIndex++) {
      for (int protectedStringIndex2 = 0;
          protectedStringIndex2 < this.protectedStrings.length;
          protectedStringIndex2++) {
        if (protectedStringIndex != protectedStringIndex2
            && IdentifierParser.matchesProtectedCharSeque(
                this.protectedStrings[protectedStringIndex],
                this.protectedStrings[protectedStringIndex2])) {
          return true;
        }
      }
    }

    return false;
  }

  public MethodMappingResolver createMethodMappingResol(
      int protectedStringIndex, int protectedStrings2Index) {
    if (protectedStrings2Index >= this.protectedStrings2.length) {
      protectedStrings2Index = this.protectedStrings2.length - 1;
    }

    return new MethodMappingResolver(
        this.protectedStrings[protectedStringIndex].readString(),
        this.protectedStrings2[protectedStrings2Index].readString());
  }

  public MethodMappingResolver getMethodMappingResolver() {
    return this.methodMappingResolver;
  }

  public boolean matchesString(String text, String text2, String text3) {
    return (this.methodMappingResolver != null
        && this.mappedClass.string.equals(text)
        && this.methodMappingResolver.string.equals(text2)
        && this.methodMappingResolver.string2.equals(text3));
  }

  public boolean matchesString(String text, String text2) {
    return (this.methodMappingResolver != null
        && this.methodMappingResolver.string.equals(text)
        && this.methodMappingResolver.string2.equals(text2));
  }

  public boolean supportsString(String text, String string) {
    if (this.matchesString(text, string)) {
      return true;
    } else {
      if (this.methodMappingResolver != null && this.methodMappingResolver.string2.equals(string)) {
        string = this.methodMappingResolver.string;
        if (text.length() > string.length()
            && text.startsWith(string)
            && text.startsWith(StringTable.STR_MIXINEXTRAS_WRAPPED.readString(), string.length())) {
          return true;
        }
      }

      return false;
    }
  }

  public boolean matchesString(String text) {
    if (this.methodMappingResolver != null
        && this.methodMappingResolver.string.contentEquals(text)) {
      return true;
    } else {
      if (this.protectedStrings != null) {
        for (int protectedStringIndex = 0;
            protectedStringIndex < this.protectedStrings.length;
            protectedStringIndex++) {
          if (this.protectedStrings[protectedStringIndex].checkString(text)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  public boolean containsString(String text, String text2) {
    if (this.methodMappingResolver != null
        && this.methodMappingResolver.string.contentEquals(text)
        && this.methodMappingResolver.string2.contentEquals(text2)) {
      return true;
    } else {
      if (this.protectedStrings != null) {
        for (int protectedStringIndex = 0;
            protectedStringIndex < this.protectedStrings.length;
            protectedStringIndex++) {
          if (this.protectedStrings[protectedStringIndex].checkString(text)) {
            for (int protectedStrings2Index = 0;
                protectedStrings2Index < this.protectedStrings2.length;
                protectedStrings2Index++) {
              if (this.protectedStrings2[protectedStrings2Index].checkString(text2)) {
                return true;
              }
            }
          }
        }
      }

      return false;
    }
  }

  public int createInt(String text, String text2) {
    if (this.protectedStrings != null) {
      for (int protectedStringIndex = 0;
          protectedStringIndex < this.protectedStrings.length;
          protectedStringIndex++) {
        if (this.protectedStrings[protectedStringIndex].checkString(text)) {
          for (int protectedStrings2Index = 0;
              protectedStrings2Index < this.protectedStrings2.length;
              protectedStrings2Index++) {
            if (this.protectedStrings2[protectedStrings2Index].checkString(text2)) {
              return protectedStringIndex;
            }
          }
        }
      }
    }

    return -1;
  }

  public boolean matchesConstantPoolWriter(ConstantPoolWriter constantPoolWriter) {
    if (!constantPoolWriter.string.contentEquals(this.mappedClass2.string)) {
      return false;
    } else if (!constantPoolWriter.string2.contentEquals(this.methodMappingResolver.string)) {
      return false;
    } else {
      return (!(!constantPoolWriter.string3.contentEquals(this.methodMappingResolver.string2)));
    }
  }

  @Override
  public String toString() {
    return this.getProtectedString().readString();
  }

  @Override
  public ProtectedString getProtectedString() {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();
    this.setProtectedStringBui(builder);
    return builder.getProtectedString();
  }

  @Override
  public void setProtectedStringBui(ProtectedStringBuilder protectedStringBui) {
    protectedStringBui.appendProtectedCharSeque(this.mappedClass.protectedString);
    protectedStringBui.appendChar('(');
    if (this.mappedClass2 != null) {
      protectedStringBui.appendProtectedCharSeque(this.mappedClass2.protectedString);
    } else {
      protectedStringBui.appendProtectedCharSeque(StringTable.STR_NULL);
    }

    protectedStringBui.appendProtectedCharSeque(StringTable.STR_SYMBOL_525);
    protectedStringBui.appendProtectedCharSeque(this.protectedString);
    protectedStringBui.appendProtectedCharSeque(this.protectedString2);
    protectedStringBui.appendProtectedCharSeque(StringTable.STR_SYMBOL_7FA3);
    protectedStringBui.appendProtectedCharSeque(
        ProtectedString.getProtectedString(this.protectedStrings));
    protectedStringBui.appendChar(':');
    protectedStringBui.appendProtectedCharSeque(
        ProtectedString.getProtectedString(this.protectedStrings2));
  }
}
