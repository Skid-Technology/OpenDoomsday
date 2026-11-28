package com.doomsdayclient.mc.item;

import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class AbstractItemEntry {
  public final ProtectedString protectedString;
  public final int index;
  public boolean enabled;

  public AbstractItemEntry(ProtectedString protectedString2, int index2) {
    this.protectedString = protectedString2;
    this.index = index2;
  }

  public JsonObject getJsonObject() {
    JsonObject jsonObject;
    (jsonObject = new JsonObject()).createObject(StringTable.STR_KEY, this.protectedString);
    if (this.index != 0) {
      jsonObject.createObject(StringTable.STR_META, this.index);
    }

    if (this.enabled) {
      jsonObject.createObject(StringTable.STR_SELECTED2, Boolean.TRUE);
    }

    return jsonObject;
  }

  public JsonObject readJsonObject() {
    JsonObject jsonObject;
    return (jsonObject = this.getJsonObject()).getInt() <= 1 ? null : jsonObject;
  }
}
