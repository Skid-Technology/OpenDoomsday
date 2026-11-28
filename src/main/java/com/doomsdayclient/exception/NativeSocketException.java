package com.doomsdayclient.exception;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class NativeSocketException extends ClientRuntimeException {
  private int index;

  public NativeSocketException(ProtectedStringBuilder protectedCharSequence2, int index2) {
    super.protectedCharSequence = protectedCharSequence2;
    this.index = index2;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_SOCKEXCEPTION;
  }

  public final int getIndex() {
    return this.index;
  }
}
