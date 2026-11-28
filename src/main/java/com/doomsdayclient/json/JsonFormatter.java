package com.doomsdayclient.json;

import com.doomsdayclient.bridge.CallMarker;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.CaseInsensitiveMap;
import com.doomsdayclient.util.collections.FastArrayList;

public class JsonFormatter {
  public static void applyObject(Object text, ProtectedStringBuilder builder) {
    if (text == null) {
      builder.appendString("null");
    } else if (text instanceof ProtectedCharSequence) {
      builder.appendChar('"');
      builder.appendProtectedCharSeque(getProtectedString((ProtectedCharSequence) text));
      builder.appendChar('"');
    } else if (text instanceof CallMarker) {
      builder.appendChar('"');
      builder.appendProtectedCharSeque(
          getProtectedString(((CallMarker) text).getProtectedString()));
      builder.appendChar('"');
    } else if (text instanceof Double) {
      if (!((Double) text).isInfinite() && !((Double) text).isNaN()) {
        builder.appendDouble((Double) text);
      } else {
        builder.appendString("null");
      }
    } else if (text instanceof Float) {
      if (!((Float) text).isInfinite() && !((Float) text).isNaN()) {
        builder.appendFloat((Float) text);
      } else {
        builder.appendString("null");
      }
    } else if (text instanceof Byte) {
      builder.appendInt((Byte) text);
    } else if (text instanceof Short) {
      builder.appendInt((Short) text);
    } else if (text instanceof Integer) {
      builder.appendInt((Integer) text);
    } else if (text instanceof Long) {
      builder.withLong((Long) text);
    } else if (text instanceof Character) {
      builder.appendChar((Character) text);
    } else if (text instanceof Number) {
      builder.appendString(((Number) text).toString());
    } else if (text instanceof Boolean) {
      builder.appendBoolean((Boolean) text);
    } else if (text instanceof JsonWriter) {
      ((JsonWriter) text).setProtectedStringBui(builder);
    } else if (text instanceof JsonSerializable) {
      builder.appendProtectedCharSeque(((JsonSerializable) text).getProtectedString());
    } else if (text instanceof CaseInsensitiveMap) {
      JsonObject.applyCaseInsensitiveMap((CaseInsensitiveMap) text, builder);
    } else if (text instanceof FastArrayList) {
      JsonArray.applyFastArrayList((FastArrayList) text, builder);
    } else if (text instanceof byte[]) {
      JsonArray.applyByteArray((byte[]) text, builder);
    } else if (text instanceof short[]) {
      JsonArray.applyShortArray((short[]) text, builder);
    } else if (text instanceof int[]) {
      JsonArray.applyIntArray((int[]) text, builder);
    } else if (text instanceof long[]) {
      JsonArray.applyLongArray((long[]) text, builder);
    } else if (text instanceof float[]) {
      JsonArray.applyFloatArray((float[]) text, builder);
    } else if (text instanceof double[]) {
      JsonArray.applyDoubleArray((double[]) text, builder);
    } else if (text instanceof boolean[]) {
      boolean[] flags = (boolean[]) text;
      JsonArray.applyBooleanArray(flags, builder);
    } else if (text instanceof char[]) {
      JsonArray.applyCharArray((char[]) text, builder);
    } else if (text instanceof Object[]) {
      JsonArray.applyObjectArray((Object[]) text, builder);
    } else {
      builder.appendString(text.toString());
    }
  }

  public static ProtectedString getProtectedString(ProtectedCharSequence text) {
    if (text == null) {
      return null;
    } else {
      ProtectedStringBuilder builder = new ProtectedStringBuilder();
      applyProtectedCharSeque(text, builder);
      return builder.getProtectedString();
    }
  }

  private static void applyProtectedCharSeque(
      ProtectedCharSequence text, ProtectedStringBuilder builder) {
    int count = text.getInt();

    for (int index = 0; index < count; index++) {
      char character;
      if ((character = text.getChar(index)) == '"') {
        builder.appendString("\\\"");
      } else if (character == '\\') {
        builder.appendString("\\\\");
      } else if (character == '\b') {
        builder.appendString("\\b");
      } else if (character == '\f') {
        builder.appendString("\\f");
      } else if (character == '\n') {
        builder.appendString("\\n");
      } else if (character == '\r') {
        builder.appendString("\\r");
      } else if (character == '\t') {
        builder.appendString("\\t");
      } else if (character == '/') {
        builder.appendString("/");
      } else if (character >= 0 && character <= 31
          || character >= 127 && character <= 159
          || character >= 8192 && character <= 8447) {
        String hexString = Integer.toHexString(character);
        builder.appendString("\\u");

        for (int index2 = 0; index2 < 4 - hexString.length(); index2++) {
          builder.appendChar('0');
        }

        builder.appendString(hexString.toUpperCase());
      } else {
        builder.appendChar(character);
      }
    }
  }
}
