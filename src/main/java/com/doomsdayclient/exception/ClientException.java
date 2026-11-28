package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class ClientException extends ClientRuntimeException {
  public ClientException() {}

  public ClientException(ProtectedCharSequence text) {
    super(text);
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_EXC5;
  }
}
