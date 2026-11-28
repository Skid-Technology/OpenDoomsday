package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ClientIllegalArgumentException extends ClientRuntimeException {
  public ClientIllegalArgumentException() {}

  public ClientIllegalArgumentException(ProtectedCharSequence text) {
    super(text);
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_ILLEGALARGUMENTEXCEPTION;
  }
}
