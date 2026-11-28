package com.doomsdayclient.json;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.CaseInsensitiveMap;
import com.doomsdayclient.util.collections.CollectionPredicate;
import java.util.Iterator;

public class JsonObject extends CaseInsensitiveMap implements JsonSerializable, JsonWriter {
  public static void applyCaseInsensitiveMap(
      CaseInsensitiveMap caseInsensitiveMap, ProtectedStringBuilder builder) {
    if (caseInsensitiveMap == null) {
      builder.appendString("null");
    } else {
      byte byteValue = 1;
      builder.appendChar('{');

      for (CollectionPredicate collectionPredicate : caseInsensitiveMap) {
        if (byteValue != 0) {
          byteValue = 0;
        } else {
          builder.appendChar(',');
        }

        builder.appendChar('"');
        ProtectedString object;
        if ((object = (ProtectedString) collectionPredicate.object) == null) {
          builder.appendProtectedCharSeque(
              JsonFormatter.getProtectedString(ProtectedString.PROTECTED_STRING));
        } else {
          builder.appendProtectedCharSeque(JsonFormatter.getProtectedString(object));
        }

        builder.appendChar('"');
        builder.appendChar(':');
        JsonFormatter.applyObject(collectionPredicate.object2, builder);
      }

      builder.appendChar('}');
    }
  }

  @Override
  public final void setProtectedStringBui(ProtectedStringBuilder protectedStringBui) {
    applyCaseInsensitiveMap(this, protectedStringBui);
  }

  @Override
  public final ProtectedString getProtectedString() {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();
    applyCaseInsensitiveMap(this, builder);
    return builder.getProtectedString();
  }

  public final boolean matchesProtectedString(ProtectedString text) {
    return (this.getObject(text) == Boolean.TRUE);
  }

  public final int getInt(ProtectedString text) {
    Object number;
    return (number = this.getObject(text)) instanceof Number ? ((Number) number).intValue() : 0;
  }

  public final ProtectedString getProtectedString(ProtectedString text) {
    Object text2;
    return (text2 = this.getObject(text)) instanceof ProtectedString
        ? (ProtectedString) text2
        : null;
  }

  public final JsonObject appendProtectedString(ProtectedString text) {
    return (JsonObject) this.getObject(text);
  }

  public final JsonObject configure() {
    JsonObject jsonObject = new JsonObject();
    Iterator iterator = this.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if ((item = (CollectionPredicate) iterator.next()).object2 instanceof JsonObject) {
        jsonObject.createObject(item.object, ((JsonObject) item.object2).configure());
      } else if (item.object2 instanceof JsonArray) {
        jsonObject.createObject(item.object, ((JsonArray) item.object2).configure());
      } else {
        jsonObject.createObject(item.object, item.object2);
      }
    }

    return jsonObject;
  }

  @Override
  public Iterator iterator() {
    return super.iterator();
  }
}
