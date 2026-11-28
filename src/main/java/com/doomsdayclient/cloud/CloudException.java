package com.doomsdayclient.cloud;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ProtectedString;

public final class CloudException extends ClientRuntimeException {
  public CloudException() {}

  public CloudException(ProtectedString text) {
    super(text);
  }
}
