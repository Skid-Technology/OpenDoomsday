package com.doomsdayclient.json;

import com.doomsdayclient.bridge.CallMarker;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class JsonToken implements CallMarker {
  public int index = 0;
  public Object object = null;

  public JsonToken(int index2, Object object2) {
    this.index = index2;
    this.object = object2;
  }

  @Override
  public final ProtectedString getProtectedString() {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();
    this.setProtectedStringBui(builder);
    return builder.getProtectedString();
  }

  @Override
  public final void setProtectedStringBui(ProtectedStringBuilder protectedStringBui) {
    if (this.index == 0) {
      protectedStringBui
          .appendProtectedCharSeque(StringTable.STR_VALUE)
          .withObject(this.object)
          .appendChar(')');
    } else if (this.index == 1) {
      protectedStringBui.appendProtectedCharSeque(StringTable.STR_LEFT_BRACE);
    } else if (this.index == 2) {
      protectedStringBui.appendProtectedCharSeque(StringTable.STR_RIGHT_BRACE);
    } else if (this.index == 3) {
      protectedStringBui.appendProtectedCharSeque(StringTable.STR_LEFT_SQUARE);
    } else if (this.index == 4) {
      protectedStringBui.appendProtectedCharSeque(StringTable.STR_RIGHT_SQUARE);
    } else if (this.index == 5) {
      protectedStringBui.appendProtectedCharSeque(StringTable.STR_COMMA3);
    } else if (this.index == 6) {
      protectedStringBui.appendProtectedCharSeque(StringTable.STR_COLON2);
    } else {
      if (this.index == -1) {
        protectedStringBui.appendProtectedCharSeque(StringTable.STR_END_OF_FILE);
      }
    }
  }
}
