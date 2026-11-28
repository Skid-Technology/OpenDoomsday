package com.doomsdayclient.text;

import com.doomsdayclient.exception.ClientIllegalArgumentException;

public final class LiteralStringAdapter extends ProtectedString {
  private String string;

  public LiteralStringAdapter(String string2) {
    this.string = string2;
  }

  @Override
  public final char getChar(int index) {
    return this.string.charAt(index);
  }

  @Override
  public final int hashCode() {
    return this.string.hashCode();
  }

  @Override
  public final int getInt() {
    return this.string.length();
  }

  @Override
  public final ProtectedString appendInt(int intValue) {
    throw new ClientIllegalArgumentException();
  }
}
