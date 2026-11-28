package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedString;

public final class ClientNoSuchElementException extends ClientRuntimeException {
  public ClientNoSuchElementException() {}

  public ClientNoSuchElementException(ProtectedString text) {
    super(text);
  }
}
