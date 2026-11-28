package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ClientAssertionError extends ClientError {
  public ClientAssertionError() {}

  public ClientAssertionError(ProtectedString text) {
    super(text);
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_ASSERTIONERROR;
  }
}
