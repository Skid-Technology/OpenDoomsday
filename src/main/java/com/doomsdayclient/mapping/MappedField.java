package com.doomsdayclient.mapping;

import com.doomsdayclient.bridge.CallMarker;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public class MappedField implements CallMarker {
  public ProtectedString protectedString;
  public ProtectedString protectedString2;
  public MappedClass mappedClass;
  public MappedClass mappedClass2;
  public ProtectedString[] protectedStrings;
  public ProtectedString[] protectedStrings2;
  public boolean enabled;
  public FieldMappingResolver fieldMappingResolver;
  public boolean active;

  public MappedField(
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

  public boolean matchesInt(int protectedStringIndex, ProtectedString text) {
    return this.protectedStrings[protectedStringIndex].matchesProtectedCharSeque(text);
  }

  public boolean matchesInt(int protectedStringIndex, int protectedStringIndex2) {
    return this.protectedStrings[protectedStringIndex].matchesProtectedCharSeque(
        this.protectedStrings[protectedStringIndex2]);
  }

  public boolean supportsInt(int protectedStrings2Index, String text) {
    return this.protectedStrings2[protectedStrings2Index].checkString(text);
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

  public FieldMappingResolver createFieldMappingResolv(
      int protectedStringIndex, int protectedStrings2Index) {
    return new FieldMappingResolver(
        this.protectedStrings[protectedStringIndex].readString(),
        this.protectedStrings2[protectedStrings2Index].readString());
  }

  public boolean matchesString(String text, String text2) {
    if (this.fieldMappingResolver != null
        && this.fieldMappingResolver.string.contentEquals(text)
        && this.fieldMappingResolver.string2.contentEquals(text2)) {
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

  public boolean supportsString(String text, String text2) {
    return (this.fieldMappingResolver != null
        && this.fieldMappingResolver.string.equals(text)
        && this.fieldMappingResolver.string2.equals(text2));
  }
}
