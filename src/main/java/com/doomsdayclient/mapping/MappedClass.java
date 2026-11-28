package com.doomsdayclient.mapping;

import com.doomsdayclient.bridge.CallMarker;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Arrays;

public class MappedClass implements CallMarker {
  private static byte kind = 1;
  private static byte tag = 2;
  private static byte opcode = 3;
  public final ProtectedString protectedString;
  public ProtectedString[] protectedStrings;
  public String string;
  public byte flags;
  public FastArrayList fastArrayList;
  public FastArrayList fastArrayList2;

  public MappedClass(ProtectedString protectedString2, ProtectedString[] texts) {
    this.protectedString = protectedString2;
    this.setProtectedStringArray(texts);
  }

  public void setProtectedStringArray(ProtectedString[] protectedStrings2) {
    this.protectedStrings = protectedStrings2;
    if (protectedStrings2 != null) {
      for (int protectedStringIndex = 0;
          protectedStringIndex < protectedStrings2.length - 1;
          protectedStringIndex++) {
        for (int protectedStringIndex2 = protectedStringIndex + 1;
            protectedStringIndex2 < protectedStrings2.length;
            protectedStringIndex2++) {
          if (protectedStrings2[protectedStringIndex].matchesProtectedCharSeque(
              protectedStrings2[protectedStringIndex2])) {
            this.flags = (byte) (this.flags | kind);
            return;
          }
        }
      }
    }
  }

  public boolean matchesMappedClass(MappedClass mappedClass) {
    if (this.protectedStrings == null) {
      return false;
    } else if (mappedClass.protectedStrings == null) {
      return false;
    } else {
      for (int protectedStringIndex = 0;
          protectedStringIndex < this.protectedStrings.length;
          protectedStringIndex++) {
        for (int protectedStringIndex2 = 0;
            protectedStringIndex2 < mappedClass.protectedStrings.length;
            protectedStringIndex2++) {
          if (protectedStringIndex != protectedStringIndex2
              && this.protectedStrings[protectedStringIndex].matchesProtectedCharSeque(
                  mappedClass.protectedStrings[protectedStringIndex2])
              && (protectedStringIndex2 >= this.protectedStrings.length
                  || protectedStringIndex >= mappedClass.protectedStrings.length
                  || !this.protectedStrings[protectedStringIndex2].matchesProtectedCharSeque(
                      mappedClass.protectedStrings[protectedStringIndex]))) {
            return true;
          }
        }
      }

      return false;
    }
  }

  public void update() {
    this.flags = (byte) (this.flags | opcode);
  }

  public boolean isValid() {
    return ((this.flags & opcode) == opcode);
  }

  public void refresh() {
    this.flags = (byte) (this.flags | tag);
  }

  public boolean isReady() {
    return ((this.flags & tag) == tag);
  }

  public boolean isSupported() {
    return ((this.flags & kind) == kind);
  }

  public MappedClass(ProtectedString[] texts) {
    this(texts.length > 0 ? texts[0] : null, texts);
  }

  public boolean matchesString(String text) {
    if (this.string != null && this.string.contentEquals(text)) {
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

  public boolean supportsString(String text) {
    if (this.string != null && this.string.contains(text)) {
      return true;
    } else {
      if (this.protectedStrings != null) {
        for (int protectedStringIndex = 0;
            protectedStringIndex < this.protectedStrings.length;
            protectedStringIndex++) {
          if (this.protectedStrings[protectedStringIndex].isValidString(text)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  public static boolean matchesString(String text, String text2) {
    if (text == text2) {
      return true;
    } else if (text == null) {
      return false;
    } else if (text2 == null) {
      return false;
    } else {
      int count;
      if ((count = text.length()) != text2.length()) {
        return false;
      } else {
        for (int index = 0; index < count; index++) {
          char character = text.charAt(index);
          char character2 = text2.charAt(index);
          if (character != character2
              && (character != '/' || character2 != '.')
              && (character != '.' || character2 != '/')) {
            return false;
          }
        }

        return true;
      }
    }
  }

  @Override
  public String toString() {
    return this.protectedString + "=" + ProtectedString.getProtectedString(this.protectedStrings);
  }

  @Override
  public int hashCode() {
    return (31 + Arrays.hashCode((Object[]) this.protectedStrings)) * 31
        + (this.protectedString == null ? 0 : this.protectedString.hashCode());
  }

  @Override
  public boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      MappedClass other = (MappedClass) other2;
      if (!Arrays.equals((Object[]) this.protectedStrings, (Object[]) other.protectedStrings)) {
        return false;
      } else {
        if (this.protectedString == null) {
          if (other.protectedString != null) {
            return false;
          }
        } else if (!this.protectedString.matchesProtectedCharSeque(other.protectedString)) {
          return false;
        }

        return true;
      }
    }
  }

  @Override
  public ProtectedString getProtectedString() {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();
    this.setProtectedStringBui(builder);
    return builder.getProtectedString();
  }

  @Override
  public void setProtectedStringBui(ProtectedStringBuilder protectedStringBui) {
    protectedStringBui.appendProtectedCharSeque(this.protectedString);
    protectedStringBui.appendChar('=');
    if (this.protectedStrings == null) {
      protectedStringBui.appendString("null");
    } else {
      protectedStringBui.appendChar('{');

      for (int protectedStringIndex = 0;
          protectedStringIndex < this.protectedStrings.length;
          protectedStringIndex++) {
        protectedStringBui.appendProtectedCharSeque(this.protectedStrings[protectedStringIndex]);
        if (protectedStringIndex < this.protectedStrings.length - 1) {
          protectedStringBui.appendString(", ");
        }
      }

      protectedStringBui.appendChar('}');
    }
  }

  public boolean isActive() {
    return false;
  }
}
