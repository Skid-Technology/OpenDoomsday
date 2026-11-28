package com.doomsdayclient.json;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.FastArrayList;

public class JsonArray extends FastArrayList implements JsonSerializable, JsonWriter {
  public static void applyFastArrayList(
      FastArrayList fastArrayList, ProtectedStringBuilder builder) {
    if (fastArrayList == null) {
      builder.appendString("null");
    } else {
      builder.appendChar('[');

      for (int index2 = 0; index2 < fastArrayList.getIndex(); index2++) {
        if (index2 != 0) {
          builder.appendChar(',');
        }

        Object value;
        if ((value = fastArrayList.getObject(index2)) == null) {
          builder.appendString("null");
        } else {
          JsonFormatter.applyObject(value, builder);
        }
      }

      builder.appendChar(']');
    }
  }

  @Override
  public final void setProtectedStringBui(ProtectedStringBuilder protectedStringBui) {
    applyFastArrayList(this, protectedStringBui);
  }

  public static void applyByteArray(byte[] bytes, ProtectedStringBuilder builder) {
    if (bytes == null) {
      builder.appendString("null");
    } else if (bytes.length == 0) {
      builder.appendString("[]");
    } else {
      builder.appendString("[");
      builder.appendString(String.valueOf(bytes[0]));

      for (int byteIndex = 1; byteIndex < bytes.length; byteIndex++) {
        builder.appendString(",");
        builder.appendString(String.valueOf(bytes[byteIndex]));
      }

      builder.appendString("]");
    }
  }

  public static void applyShortArray(short[] shortValues, ProtectedStringBuilder builder) {
    if (shortValues == null) {
      builder.appendString("null");
    } else if (shortValues.length == 0) {
      builder.appendString("[]");
    } else {
      builder.appendString("[");
      builder.appendString(String.valueOf(shortValues[0]));

      for (int shortValueIndex = 1; shortValueIndex < shortValues.length; shortValueIndex++) {
        builder.appendString(",");
        builder.appendString(String.valueOf(shortValues[shortValueIndex]));
      }

      builder.appendString("]");
    }
  }

  public static void applyIntArray(int[] integers, ProtectedStringBuilder builder) {
    if (integers == null) {
      builder.appendString("null");
    } else if (integers.length == 0) {
      builder.appendString("[]");
    } else {
      builder.appendString("[");
      builder.appendString(String.valueOf(integers[0]));

      for (int integerIndex = 1; integerIndex < integers.length; integerIndex++) {
        builder.appendString(",");
        builder.appendString(String.valueOf(integers[integerIndex]));
      }

      builder.appendString("]");
    }
  }

  public static void applyLongArray(long[] longs, ProtectedStringBuilder builder) {
    if (longs == null) {
      builder.appendString("null");
    } else if (longs.length == 0) {
      builder.appendString("[]");
    } else {
      builder.appendString("[");
      builder.appendProtectedCharSeque(ProtectedString.getProtectedString(longs[0]));

      for (int longIndex = 1; longIndex < longs.length; longIndex++) {
        builder.appendString(",");
        builder.appendProtectedCharSeque(ProtectedString.getProtectedString(longs[longIndex]));
      }

      builder.appendString("]");
    }
  }

  public final JsonArray appendInt(int intValue) {
    Object jsonArray;
    return (jsonArray = this.getObject(intValue)) instanceof JsonArray
        ? (JsonArray) jsonArray
        : null;
  }

  public final int findInt(int intValue) {
    Object number;
    return (number = this.getObject(intValue)) instanceof Number
        ? ((Number) number).intValue()
        : -1;
  }

  public final ProtectedString getProtectedString(int intValue) {
    Object text;
    return (text = this.getObject(intValue)) instanceof ProtectedString
        ? (ProtectedString) text
        : null;
  }

  public static void applyFloatArray(float[] floats, ProtectedStringBuilder builder) {
    if (floats == null) {
      builder.appendString("null");
    } else if (floats.length == 0) {
      builder.appendString("[]");
    } else {
      builder.appendString("[");
      builder.appendProtectedCharSeque(ProtectedString.getProtectedString(floats[0]));

      for (int floatIndex = 1; floatIndex < floats.length; floatIndex++) {
        builder.appendString(",");
        builder.appendProtectedCharSeque(ProtectedString.getProtectedString(floats[floatIndex]));
      }

      builder.appendString("]");
    }
  }

  public static void applyDoubleArray(double[] doubles, ProtectedStringBuilder builder) {
    if (doubles == null) {
      builder.appendString("null");
    } else if (doubles.length == 0) {
      builder.appendString("[]");
    } else {
      builder.appendString("[");
      builder.appendProtectedCharSeque(ProtectedString.getProtectedString(doubles[0]));

      for (int doubleIndex = 1; doubleIndex < doubles.length; doubleIndex++) {
        builder.appendString(",");
        builder.appendProtectedCharSeque(ProtectedString.getProtectedString(doubles[doubleIndex]));
      }

      builder.appendString("]");
    }
  }

  public static void applyBooleanArray(boolean[] flags, ProtectedStringBuilder builder) {
    if (flags == null) {
      builder.appendString("null");
    } else if (flags.length == 0) {
      builder.appendString("[]");
    } else {
      builder.appendString("[");
      builder.appendString(String.valueOf(flags[0]));

      for (int flagIndex = 1; flagIndex < flags.length; flagIndex++) {
        builder.appendString(",");
        builder.appendString(String.valueOf(flags[flagIndex]));
      }

      builder.appendString("]");
    }
  }

  public static void applyCharArray(char[] characters, ProtectedStringBuilder builder) {
    if (characters == null) {
      builder.appendString("null");
    } else if (characters.length == 0) {
      builder.appendString("[]");
    } else {
      builder.appendString("[\"");
      builder.appendProtectedCharSeque(ProtectedString.getProtectedString(characters[0]));

      for (int characterIndex = 1; characterIndex < characters.length; characterIndex++) {
        builder.appendString("\",\"");
        builder.appendProtectedCharSeque(
            ProtectedString.getProtectedString(characters[characterIndex]));
      }

      builder.appendString("\"]");
    }
  }

  public static void applyObjectArray(Object[] arguments, ProtectedStringBuilder builder) {
    if (arguments == null) {
      builder.appendString("null");
    } else if (arguments.length == 0) {
      builder.appendString("[]");
    } else {
      builder.appendString("[");
      JsonFormatter.applyObject(arguments[0], builder);

      for (int argumentIndex = 1; argumentIndex < arguments.length; argumentIndex++) {
        builder.appendString(",");
        JsonFormatter.applyObject(arguments[argumentIndex], builder);
      }

      builder.appendString("]");
    }
  }

  @Override
  public final ProtectedString getProtectedString() {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();
    applyFastArrayList(this, builder);
    return builder.getProtectedString();
  }

  public final JsonArray configure() {
    JsonArray jsonArray = new JsonArray();

    for (int index2 = 0; index2 < this.getIndex(); index2++) {
      Object jsonObject;
      if ((jsonObject = this.getObject(index2)) instanceof JsonObject) {
        jsonArray.matchesObject(((JsonObject) jsonObject).configure());
      } else if (jsonObject instanceof JsonArray) {
        jsonArray.matchesObject(((JsonArray) jsonObject).configure());
      } else {
        jsonArray.matchesObject(jsonObject);
      }
    }

    return jsonArray;
  }
}
