package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public class ClientRuntimeException extends RuntimeException {
  public ProtectedCharSequence protectedCharSequence;

  public ClientRuntimeException() {
    this.protectedCharSequence = null;
  }

  public ClientRuntimeException(ProtectedCharSequence protectedCharSequence2) {
    super((String) null);
    this.protectedCharSequence = protectedCharSequence2;
  }

  public ClientRuntimeException(Throwable exception) {
    super(exception);
    this.protectedCharSequence = null;
  }

  public ProtectedString getProtectedString() {
    return StringTable.STR_RUNTIMEEXCEPTION;
  }

  @Override
  public String getMessage() {
    return this.protectedCharSequence == null ? "null" : this.protectedCharSequence.readString();
  }

  @Override
  public String getLocalizedMessage() {
    return this.getMessage();
  }

  public final ProtectedString readProtectedString() {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder()).appendProtectedCharSeque(this.getProtectedString());
    if (this.protectedCharSequence != null) {
      builder.appendProtectedCharSeque(StringTable.STR_COLON_SPACE);
      builder.appendProtectedCharSeque(this.protectedCharSequence);
    }

    return builder.getProtectedString();
  }
}
