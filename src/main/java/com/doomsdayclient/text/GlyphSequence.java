package com.doomsdayclient.text;

import com.doomsdayclient.util.memory.UnsafeMemory;

public class GlyphSequence implements ProtectedCharSequence {
  public StringBuilder stringBuilder;

  @Override
  public int getInt() {
    return this.stringBuilder.length();
  }

  @Override
  public char getChar(int index) {
    return this.stringBuilder.charAt(index);
  }

  @Override
  public ProtectedCharSequence getProtectedCharSeque(int index) {
    return null;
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
  public ProtectedCharSequence createProtectedCharSeque(int intValue, int intValue2) {
    GlyphRangeFilter glyphRangeFilter;
    (glyphRangeFilter = new GlyphRangeFilter()).string =
        this.stringBuilder.substring(intValue, intValue2);
    return glyphRangeFilter;
  }

  @Override
  public String readString() {
    return this.stringBuilder.toString();
  }

  @Override
  public byte[] getByteArray() {
    return this.stringBuilder.toString().getBytes(UnsafeMemory.charset);
  }

  @Override
  public ProtectedString getProtectedString3() {
    return this.getProtectedString();
  }

  @Override
  public ProtectedString getProtectedString() {
    return new ProtectedString(this.stringBuilder);
  }

  @Override
  public ProtectedString readProtectedString() {
    return new ProtectedString(this.stringBuilder);
  }

  @Override
  public ProtectedString buildProtectedString() {
    return new ProtectedString(this.stringBuilder);
  }

  @Override
  public ProtectedString createProtectedString() {
    return new ProtectedString(this.stringBuilder);
  }

  @Override
  public ProtectedString computeProtectedString() {
    return new ProtectedString(this.stringBuilder);
  }

  @Override
  public ProtectedString getProtectedString2() {
    return new ProtectedString(this.stringBuilder);
  }

  @Override
  public boolean matchesProtectedCharSeque(ProtectedCharSequence text) {
    if (this.stringBuilder == null && text == null) {
      return true;
    } else if (this.stringBuilder == null) {
      return false;
    } else if (text == null) {
      return false;
    } else {
      int count;
      if ((count = this.stringBuilder.length()) != text.getInt()) {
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
    return this.stringBuilder.toString();
  }
}
