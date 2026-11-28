package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ClientIndexOutOfBoundsException extends ClientRuntimeException {
  public ClientIndexOutOfBoundsException() {}

  public ClientIndexOutOfBoundsException(ProtectedStringBuilder builder) {
    super(builder);
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_INDEXOUTOFBOUNDSEXCEPTION;
  }
}
