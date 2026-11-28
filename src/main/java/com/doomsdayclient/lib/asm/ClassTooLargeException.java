package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ClassTooLargeException extends ClientRuntimeException {
  private final String string;
  private final int index;

  public ClassTooLargeException(String string2, int index2) {
    super(new ProtectedStringBuilder(StringTable.STR_CLASS_TOO_LARGE).appendString(string2));
    this.string = string2;
    this.index = index2;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_CLASSTOOLARGEEXCEPTION;
  }
}
