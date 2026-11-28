package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public class ClientError extends Error {
  private ProtectedString protectedString;

  public ClientError() {
    this.protectedString = null;
  }

  public ClientError(ProtectedString protectedString2) {
    super((String) null);
    this.protectedString = protectedString2;
  }

  @Override
  public String getMessage() {
    return this.protectedString.readString();
  }

  @Override
  public String getLocalizedMessage() {
    return this.getMessage();
  }

  public ProtectedString getProtectedString() {
    return StringTable.STR_ERROR2;
  }

  public final ProtectedString readProtectedString() {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder()).appendProtectedCharSeque(this.getProtectedString());
    if (this.protectedString != null) {
      builder.appendProtectedCharSeque(StringTable.STR_COLON_SPACE);
      builder.appendProtectedCharSeque(this.protectedString);
    }

    return builder.getProtectedString();
  }
}
