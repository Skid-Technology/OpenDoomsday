package com.doomsdayclient.mapping;

import com.doomsdayclient.text.ProtectedString;

public abstract class MappingExceptionHandler {
  public static final MappingErrorSink MAPPING_ERROR_SINK = new MappingErrorSink();

  public abstract void setProtectedString(ProtectedString protectedString);
}
