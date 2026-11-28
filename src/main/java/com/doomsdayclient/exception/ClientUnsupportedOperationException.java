package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ClientUnsupportedOperationException extends ClientRuntimeException {
  public ClientUnsupportedOperationException() {}

  public ClientUnsupportedOperationException(ProtectedCharSequence text) {
    super(text);
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_UNSUPPORTEDOPERATIONEXCEPTION;
  }
}
