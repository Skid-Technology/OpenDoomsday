package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class MethodTooLargeException extends ClientRuntimeException {
  private final String string;
  private final String string2;
  private final String string3;
  private final int index;

  public MethodTooLargeException(String string4, String string22, String string32, int index2) {
    super(
        new ProtectedStringBuilder(StringTable.STR_METHOD_TOO_LARGE)
            .appendString(string4)
            .appendChar('.')
            .appendString(string22)
            .appendChar('.')
            .appendString(string32));
    this.string = string4;
    this.string2 = string22;
    this.string3 = string32;
    this.index = index2;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_METHODTOOLARGEEXCEPTION;
  }
}
