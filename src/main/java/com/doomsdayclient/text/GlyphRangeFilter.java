package com.doomsdayclient.text;

import com.doomsdayclient.util.memory.UnsafeMemory;

public class GlyphRangeFilter implements ProtectedCharSequence {
  public String string;

  @Override
  public int getInt() {
    return this.string.length();
  }

  @Override
  public char getChar(int index) {
    return this.string.charAt(index);
  }

  @Override
  public int getInt(int count) {
    char character;
    if (ProtectedString.supportsChar(character = this.getChar(count))) {
      count++;
      char character2;
      if (count < this.getInt() && ProtectedString.containsChar(character2 = this.getChar(count))) {
        return ProtectedString.createInt(character, character2);
      }
    }

    return character;
  }

  @Override
  public ProtectedCharSequence getProtectedCharSeque(int index) {
    return null;
  }

  @Override
  public ProtectedCharSequence createProtectedCharSeque(int intValue, int intValue2) {
    GlyphRangeFilter glyphRangeFilter;
    (glyphRangeFilter = new GlyphRangeFilter()).string = this.string.substring(intValue, intValue2);
    return glyphRangeFilter;
  }

  @Override
  public String readString() {
    return this.string;
  }

  @Override
  public byte[] getByteArray() {
    return this.string.getBytes(UnsafeMemory.charset);
  }

  @Override
  public ProtectedString getProtectedString3() {
    return this.getProtectedString();
  }

  @Override
  public ProtectedString getProtectedString() {
    return new ProtectedString(this.string);
  }

  @Override
  public ProtectedString readProtectedString() {
    return new ProtectedString(this.string);
  }

  @Override
  public ProtectedString buildProtectedString() {
    return new ProtectedString(this.string);
  }

  @Override
  public ProtectedString createProtectedString() {
    return new ProtectedString(this.string);
  }

  @Override
  public ProtectedString computeProtectedString() {
    return new ProtectedString(this.string);
  }

  @Override
  public ProtectedString getProtectedString2() {
    return new ProtectedString(this.string);
  }

  @Override
  public boolean matchesProtectedCharSeque(ProtectedCharSequence text) {
    if (this.string == null && text == null) {
      return true;
    } else if (this.string == null) {
      return false;
    } else if (text == null) {
      return false;
    } else {
      int count;
      if ((count = this.string.length()) != text.getInt()) {
        return false;
      } else {
        for (int index = 0; index < count; index++) {
          if (this.getChar(index) != text.getChar(index)) {
            return false;
          }
        }

        return true;
      }
    }
  }

  @Override
  public String getString() {
    return this.string;
  }
}
