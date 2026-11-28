package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ClientTypeNotPresentException extends ClientRuntimeException {
  private ProtectedString protectedString;

  public ClientTypeNotPresentException(ProtectedString protectedString2, String text) {
    super(
        new ProtectedStringBuilder(StringTable.protectedString37)
            .appendProtectedCharSeque(protectedString2)
            .appendProtectedCharSeque(StringTable.STR_NOT_PRESENT)
            .appendString(text));
    this.protectedString = protectedString2;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_TYPENOTPRESENTEXCEPTION;
  }
}
