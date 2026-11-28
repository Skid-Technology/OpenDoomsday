package com.doomsdayclient.bridge;

import com.doomsdayclient.exception.ClientNoSuchElementException;

public final class NativeBridgeCharCodec {
  private int index;
  private int count;
  private int size;
  private String string;
  private String string2;
  private boolean enabled;
  private boolean active;
  private int length;
  private boolean visible = false;
  private int[] ints;

  private NativeBridgeCharCodec(String string3, String string22) {
    this.index = 0;
    this.count = -1;
    this.active = false;
    this.string = string3;
    this.size = string3.length();
    this.string2 = string22;
    this.enabled = false;
    NativeBridgeCharCodec nativeBridgeCharCodec = this;
    if (this.string2 == null) {
      this.length = 0;
    } else {
      int length2 = 0;
      int length3 = 0;
      int string2Index = 0;

      while (string2Index < nativeBridgeCharCodec.string2.length()) {
        int intValue;
        if ((intValue = nativeBridgeCharCodec.string2.charAt(string2Index)) >= 55296
            && intValue <= 57343) {
          intValue = nativeBridgeCharCodec.string2.codePointAt(string2Index);
          nativeBridgeCharCodec.visible = true;
        }

        if (length2 < intValue) {
          length2 = intValue;
        }

        length3++;
        string2Index += Character.charCount(intValue);
      }

      nativeBridgeCharCodec.length = length2;
      if (nativeBridgeCharCodec.visible) {
        nativeBridgeCharCodec.ints = new int[length3];
        string2Index = 0;
        int total = 0;

        while (string2Index < length3) {
          int intValue2 = nativeBridgeCharCodec.string2.codePointAt(total);
          nativeBridgeCharCodec.ints[string2Index] = intValue2;
          string2Index++;
          total += Character.charCount(intValue2);
        }
      }
    }
  }

  public NativeBridgeCharCodec(String input) {
    this(input, " \t\n\r\f");
  }

  private int getInt(int total) {
    if (this.string2 == null) {
      throw new NullPointerException();
    } else {
      while (total < this.size) {
        if (!this.visible) {
          char character;
          if ((character = this.string.charAt(total)) > this.length
              || this.string2.indexOf(character) < 0) {
            break;
          }

          total++;
        } else {
          int intValue;
          if ((intValue = this.string.codePointAt(total)) > this.length
              || !this.matchesInt(intValue)) {
            break;
          }

          total += Character.charCount(intValue);
        }
      }

      return total;
    }
  }

  private int findInt(int total) {
    while (total < this.size) {
      if (!this.visible) {
        char character;
        if ((character = this.string.charAt(total)) > this.length
            || this.string2.indexOf(character) < 0) {
          total++;
          continue;
        }
      } else {
        int intValue;
        if ((intValue = this.string.codePointAt(total)) > this.length
            || !this.matchesInt(intValue)) {
          total += Character.charCount(intValue);
          continue;
        }
      }
      break;
    }

    return total;
  }

  private boolean matchesInt(int intValue) {
    for (int intIndex = 0; intIndex < this.ints.length; intIndex++) {
      if (this.ints[intIndex] == intValue) {
        return true;
      }
    }

    return false;
  }

  public final boolean isActive() {
    this.count = this.getInt(this.index);
    return (this.count < this.size);
  }

  public final String getString() {
    this.index = this.count >= 0 ? this.count : this.getInt(this.index);
    this.active = false;
    this.count = -1;
    if (this.index >= this.size) {
      throw new ClientNoSuchElementException();
    } else {
      int index2 = this.index;
      this.index = this.findInt(this.index);
      return this.string.substring(index2, this.index);
    }
  }

  public final int getInt() {
    int count2 = 0;

    int index2;
    for (index2 = this.index;
        index2 < this.size && (index2 = this.getInt(index2)) < this.size;
        count2++) {
      index2 = this.findInt(index2);
    }

    return count2;
  }
}
