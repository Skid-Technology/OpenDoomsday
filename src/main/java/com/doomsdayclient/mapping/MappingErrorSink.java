package com.doomsdayclient.mapping;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;

public final class MappingErrorSink extends MappingExceptionHandler {
  @Override
  public final void setProtectedString(ProtectedString protectedString) {
    ClientLog.setProtectedCharSeque(protectedString);
  }
}
