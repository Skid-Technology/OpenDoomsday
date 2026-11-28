package com.doomsdayclient.crypto;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class CipherStreamException extends ClientRuntimeException {
  public CipherStreamException() {}

  public CipherStreamException(ProtectedStringBuilder builder) {
    super(builder);
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_EXC3;
  }
}
