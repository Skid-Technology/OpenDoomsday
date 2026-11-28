package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ClientNumberFormatException extends ClientRuntimeException {
  public ClientNumberFormatException() {}

  public ClientNumberFormatException(ProtectedCharSequence text) {
    super(text);
  }

  public ClientNumberFormatException(String text) {
    super(new ProtectedString(text));
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_NUMBERFORMATEXCEPTION;
  }
}
