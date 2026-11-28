package com.doomsdayclient.render.font;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.math.MathHelper;

public class FontDescriptor {
  public final ProtectedString protectedString;
  public final int index;
  public final int count;
  private FontDescriptor[] fontDescriptors;
  private Object object;

  public static boolean matchesInt(int intValue) {
    return ((intValue & 8) == 8);
  }

  public static boolean supportsInt(int intValue) {
    return ((intValue & 4) == 4);
  }

  public static boolean containsInt(int intValue) {
    return ((intValue & 1) == 1);
  }

  public static boolean checkInt(int intValue) {
    return ((intValue & 2) == 2);
  }

  public boolean isActive() {
    return containsInt(this.index);
  }

  public boolean isValid() {
    return checkInt(this.index);
  }

  public boolean isReady() {
    return supportsInt(this.index);
  }

  public boolean isSupported() {
    return matchesInt(this.index);
  }

  private FontDescriptor(
      ProtectedString protectedString2, int index2, int count2, FontDescriptor[] fontDescriptors2) {
    this.protectedString = protectedString2;
    this.index = index2;
    this.count = count2;
    this.fontDescriptors = fontDescriptors2;
    this.fontDescriptors[index2] = this;
  }

  @Override
  public String toString() {
    return "Font [name=" + this.protectedString + ", style=" + this.index + ", size=" + this.count;
  }

  public FontDescriptor(ProtectedString text, int intValue, int intValue2) {
    this(text, intValue, intValue2, new FontDescriptor[16]);
  }

  public FontDescriptor appendFloat(float floatValue) {
    return new FontDescriptor(this.protectedString, this.index, MathHelper.getInt(floatValue));
  }

  public FontDescriptor appendInt(int fontDescriptorIndex) {
    if (this.fontDescriptors[fontDescriptorIndex] == null) {
      this.fontDescriptors[fontDescriptorIndex] =
          new FontDescriptor(
              this.protectedString, fontDescriptorIndex, this.count, this.fontDescriptors);
    }

    return this.fontDescriptors[fontDescriptorIndex];
  }

  public void setObject(Object object2) {
    this.object = object2;
  }

  public Object getObject() {
    return this.object;
  }

  public int getInt() {
    return this.index & 3;
  }

  @Override
  public int hashCode() {
    return ((31 + (this.protectedString == null ? 0 : this.protectedString.hashCode())) * 31
                + this.count)
            * 31
        + this.index;
  }

  public boolean matchesProtectedString(ProtectedString text, int intValue, int intValue2) {
    if (!this.protectedString.matchesProtectedCharSeque(text)) {
      return false;
    } else if (this.index != intValue) {
      return false;
    } else {
      return !(this.count != intValue2);
    }
  }

  public boolean matchesFontDescriptor(FontDescriptor fontDescriptor) {
    if (this == fontDescriptor) {
      return true;
    } else if (fontDescriptor == null) {
      return false;
    } else {
      if (this.protectedString == null) {
        if (fontDescriptor.protectedString != null) {
          return false;
        }
      } else if (!this.protectedString.matchesProtectedCharSeque(fontDescriptor.protectedString)) {
        return false;
      }

      if (this.count != fontDescriptor.count) {
        return false;
      } else {
        return !(this.index != fontDescriptor.index);
      }
    }
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    } else if (other == null) {
      return false;
    } else if (this.getClass() != other.getClass()) {
      return false;
    } else {
      FontDescriptor fontDescriptor = (FontDescriptor) other;
      if (this.protectedString == null) {
        if (fontDescriptor.protectedString != null) {
          return false;
        }
      } else if (!this.protectedString.matchesProtectedCharSeque(fontDescriptor.protectedString)) {
        return false;
      }

      if (this.count != fontDescriptor.count) {
        return false;
      } else {
        return !(this.index != fontDescriptor.index);
      }
    }
  }

  public Object readObject() {
    return new FontDescriptor(this.protectedString, this.index, this.count);
  }
}
