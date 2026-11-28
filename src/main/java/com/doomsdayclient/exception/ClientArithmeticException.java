package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ClientArithmeticException extends ClientRuntimeException {
  public ClientArithmeticException() {}

  public ClientArithmeticException(ProtectedString text) {
    super(text);
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_ARITHMETICEXCEPTION;
  }
}
