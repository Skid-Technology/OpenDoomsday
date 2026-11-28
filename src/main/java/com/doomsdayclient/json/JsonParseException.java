package com.doomsdayclient.json;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class JsonParseException extends ClientRuntimeException {
  private int index;
  private Object object;
  private int count;

  public JsonParseException(int count2, JsonToken object2) {
    this.count = count2;
    this.index = 1;
    this.object = object2;
    ProtectedStringBuilder protectedCharSequence2;
    (protectedCharSequence2 = new ProtectedStringBuilder())
        .appendProtectedCharSeque(StringTable.STR_UNEXPECTED_TOKEN)
        .appendCallMarker(object2)
        .appendProtectedCharSeque(StringTable.STR_AT_POSITION)
        .appendInt(count2)
        .appendChar('.');
    super.protectedCharSequence = protectedCharSequence2;
  }

  public JsonParseException(int count2, int index2, Object object2) {
    this.count = count2;
    this.index = index2;
    this.object = object2;
    ProtectedStringBuilder protectedCharSequence2 = new ProtectedStringBuilder();
    if (index2 == 0) {
      protectedCharSequence2
          .appendProtectedCharSeque(StringTable.STR_UNEXPECTED_CHARACTER)
          .withObject(object2)
          .appendProtectedCharSeque(StringTable.STR_AT_POSITION2)
          .appendInt(count2)
          .appendChar('.');
    } else if (index2 == 1) {
      protectedCharSequence2
          .appendProtectedCharSeque(StringTable.STR_UNEXPECTED_TOKEN)
          .withObject(object2)
          .appendProtectedCharSeque(StringTable.STR_AT_POSITION)
          .appendInt(count2)
          .appendChar('.');
    } else if (index2 == 2) {
      protectedCharSequence2
          .appendProtectedCharSeque(StringTable.STR_UNEXPECTED_EXCEPTION_AT_POSITION)
          .appendInt(count2)
          .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
          .withObject(object2);
    } else {
      protectedCharSequence2
          .appendProtectedCharSeque(StringTable.STR_UNKOWN_ERROR_AT_POSITION)
          .appendInt(count2)
          .appendChar('.');
    }

    super.protectedCharSequence = protectedCharSequence2;
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_PARSEEXCEPTION;
  }
}
