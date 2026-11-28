package com.doomsdayclient.text;

public final class EncodedProtectedString extends ProtectedString {
  public int index;
  private byte tag;

  public EncodedProtectedString() {}

  public EncodedProtectedString(char[] characters, char[] characters2) {
    super(characters, characters2);
  }

  @Override
  public final ProtectedString getProtectedString() {
    if (this.tag < 0) {
      return this;
    } else {
      synchronized (this) {
        if (this.tag < 0) {
          return super.getProtectedString();
        }

        byte byteValue = (byte) (super.kind & 63);

        for (int charIndex = 0; charIndex < super.chars.length; charIndex++) {
          super.chars[charIndex] = (char) (super.chars[charIndex] ^ byteValue);
        }

        this.index -= byteValue;
        StringCodec.applyCharArray(super.chars2, this.index);
        if (super.chars2.length > 0) {
          this.tag = (byte) super.chars2[0];
        }

        if (this.tag >= 0) {
          this.tag = (byte) (~this.tag);
        }
      }

      return super.getProtectedString();
    }
  }

  @Override
  public final ProtectedString readProtectedString() {
    if (this.tag < 0) {
      return this;
    } else {
      synchronized (this) {
        if (this.tag < 0) {
          return super.getProtectedString();
        }

        double doubleValue;
        int intValue = (int) (doubleValue = (byte) (super.kind & 63) / 8 * 6 / 8.0);
        int intValue2 = (int) (doubleValue * 5.0);
        this.index += intValue;

        for (int charIndex = 0; charIndex < super.chars.length; charIndex++) {
          super.chars[charIndex] = (char) (super.chars[charIndex] - intValue2);
        }

        StringCodec.applyCharArray(super.chars2, this.index);
        if (super.chars2.length > 0) {
          this.tag = (byte) super.chars2[0];
        }

        if (this.tag >= 0) {
          this.tag = (byte) (~this.tag);
        }
      }

      return super.getProtectedString();
    }
  }

  @Override
  public final ProtectedString buildProtectedString() {
    if (this.tag < 0) {
      return this;
    } else {
      synchronized (this) {
        if (this.tag < 0) {
          return super.getProtectedString();
        }

        double doubleValue;
        int intValue = (int) (doubleValue = (byte) (super.kind & 63) / 8 * 6 / 8.0);
        int intValue2 = (int) (doubleValue * 3.0);
        this.index -= intValue;

        for (int charIndex = 0; charIndex < super.chars.length; charIndex++) {
          super.chars[charIndex] = (char) (super.chars[charIndex] + intValue2);
        }

        StringCodec.applyCharArray(super.chars2, this.index);
        if (super.chars2.length > 0) {
          this.tag = (byte) super.chars2[0];
        }

        if (this.tag >= 0) {
          this.tag = (byte) (~this.tag);
        }
      }

      return super.getProtectedString();
    }
  }

  @Override
  public final ProtectedString createProtectedString() {
    if (this.tag < 0) {
      return this;
    } else {
      synchronized (this) {
        if (this.tag < 0) {
          return super.readProtectedString();
        }

        for (int charIndex = 0; charIndex < super.chars.length; charIndex++) {
          super.chars[charIndex] = (char) (super.chars[charIndex] ^ 255);
        }

        this.index = ~this.index;
        StringCodec.applyCharArray(super.chars2, this.index);
        if (super.chars2.length > 0) {
          this.tag = (byte) super.chars2[0];
        }

        if (this.tag >= 0) {
          this.tag = (byte) (~this.tag);
        }
      }

      return super.readProtectedString();
    }
  }

  @Override
  public final ProtectedString computeProtectedString() {
    if (this.tag < 0) {
      return this;
    } else {
      synchronized (this) {
        if (this.tag < 0) {
          return super.readProtectedString();
        }

        int product = (byte) (super.kind & 63) / 8 * 6;

        for (int charIndex = 0; charIndex < super.chars.length; charIndex++) {
          super.chars[charIndex] = (char) (super.chars[charIndex] - product ^ 255);
        }

        this.index = -this.index;
        StringCodec.applyCharArray(super.chars2, this.index);
        if (super.chars2.length > 0) {
          this.tag = (byte) super.chars2[0];
        }

        if (this.tag >= 0) {
          this.tag = (byte) (~this.tag);
        }
      }

      return super.readProtectedString();
    }
  }

  @Override
  public final ProtectedString getProtectedString2() {
    if (this.tag < 0) {
      return this;
    } else {
      synchronized (this) {
        if (this.tag < 0) {
          return super.readProtectedString();
        }

        byte byteValue;
        int product = (byteValue = (byte) (super.kind & 63)) / 8 * 6;

        for (int charIndex = 0; charIndex < super.chars.length; charIndex++) {
          super.chars[charIndex] = (char) ((super.chars[charIndex] ^ 255) + product);
        }

        this.index = -(this.index - byteValue);
        StringCodec.applyCharArray(super.chars2, this.index);
        if (super.chars2.length > 0) {
          this.tag = (byte) super.chars2[0];
        }

        if (this.tag >= 0) {
          this.tag = (byte) (~this.tag);
        }
      }

      return super.readProtectedString();
    }
  }
}
