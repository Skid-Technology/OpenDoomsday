package com.doomsdayclient.gui.component;

import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class HexColorFormatter extends TextFieldComponent {
  private long address = Long.MIN_VALUE;
  private long handle = Long.MAX_VALUE;

  public HexColorFormatter() {
    super.focused = true;
  }

  public final void reset9() {
    this.handle = 255L;

    try {
      if (super.protectedStringBuilder.getInt() > 0
          && NumberParser.getLong(super.protectedStringBuilder) > 255L) {
        this.applyProtectedCharSeque(ProtectedString.getProtectedString(255L), false);
        return;
      }
    } catch (Throwable exception) {
    }
  }

  public final void reset10() {
    this.address = 0L;

    try {
      if (super.protectedStringBuilder.getInt() > 0
          && NumberParser.getLong(super.protectedStringBuilder) < 0L) {
        this.applyProtectedCharSeque(ProtectedString.getProtectedString(0L), false);
        return;
      }
    } catch (Throwable exception) {
    }
  }

  @Override
  public final boolean matchesProtectedStringBui(
      ProtectedStringBuilder builder, int intValue, ProtectedCharSequence text) {
    if (builder.getInt() == 0
        && text.getInt() == 1
        && text.getChar(0) == '-'
        && this.address < 0L) {
      return true;
    } else {
      ProtectedStringBuilder builder2;
      (builder2 = new ProtectedStringBuilder(builder)).append(intValue, text);

      try {
        Long.parseLong(builder2.readString());
        return true;
      } catch (Throwable exception) {
        return false;
      }
    }
  }

  @Override
  public final void setGuiComponent(GuiComponent component) {
    if (!isValidDecimal(super.protectedStringBuilder)) {
      long replacement = Math.max(this.address, Math.min(this.handle, 0L));
      this.applyProtectedCharSeque(ProtectedString.getProtectedString(replacement), true);
    }
    super.hovered = false;
  }

  private static boolean isValidDecimal(ProtectedCharSequence text) {
    if (text == null || text.getInt() == 0) {
      return false;
    }
    int length = text.getInt();
    boolean negative = text.getChar(0) == '-';
    int cursor = negative ? 1 : 0;
    if (cursor == length) {
      return false;
    }
    long limit = negative ? Long.MIN_VALUE : -Long.MAX_VALUE;
    long result = 0;
    for (; cursor < length; cursor++) {
      char character = text.getChar(cursor);
      if (character < '0' || character > '9' || result < limit / 10) {
        return false;
      }
      int digit = character - '0';
      result *= 10;
      if (result < limit + digit) {
        return false;
      }
      result -= digit;
    }
    return true;
  }

  @Override
  public final void setBoolean(boolean booleanValue) {
    try {
      if (super.protectedStringBuilder.getInt() > 0
          && !super.protectedStringBuilder.matchesProtectedCharSeque(StringTable.STR_DASH)) {
        long address2 = NumberParser.getLong(super.protectedStringBuilder);
        byte byteValue = 0;
        if (address2 < this.address) {
          address2 = this.address;
          byteValue = 1;
        } else if (address2 > this.handle) {
          address2 = this.handle;
          byteValue = 1;
        }

        if (byteValue != 0) {
          this.setProtectedCharSeque(ProtectedString.getProtectedString(address2));
        }
      }
    } catch (Throwable exception) {
    }

    if (super.colorHexInputActionEntryAd != null) {
      super.colorHexInputActionEntryAd.matchesTextFieldComponent(this, booleanValue);
    }
  }
}
