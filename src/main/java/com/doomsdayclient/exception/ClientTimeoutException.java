package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ClientTimeoutException extends ClientRuntimeException {
  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_TIMEOUTEXCEPTION;
  }
}
