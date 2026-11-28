package com.doomsdayclient.util.collections;

import com.doomsdayclient.exception.ClientIndexOutOfBoundsException;
import com.doomsdayclient.logging.LogFormatter;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public class CompactArrayList implements LogFormatter {
  private static final Object[] OBJECTS = new Object[0];
  private Object[] objects;
  private int index;
  private int count = 0;

  public CompactArrayList() {
    this.objects = OBJECTS;
  }

  @Override
  public final synchronized int getIndex() {
    return this.index;
  }

  public final synchronized int getInt(CollectionPredicate collectionPredicate) {
    int count2 = 0;

    for (int objectIndex = 0; objectIndex < this.index; objectIndex++) {
      if (collectionPredicate.equals(this.objects[objectIndex])) {
        count2++;
      }
    }

    return count2;
  }

  @Override
  public final synchronized FastArrayList append() {
    FastArrayList fastArrayList;
    (fastArrayList = new FastArrayList(this.objects.length)).objects =
        WindowsEnvironmentKeys.createObjectArray(this.objects, this.index);
    fastArrayList.count = 0;
    fastArrayList.index = this.index;
    return fastArrayList;
  }

  @Override
  public final synchronized Object getObject(int objectIndex) {
    this.setInt(objectIndex);
    return this.objects[objectIndex];
  }

  @Override
  public final synchronized boolean matchesObject(Object value) {
    int sum = this.index + 1;
    if (this.objects == OBJECTS) {
      sum = 10 >= sum ? 10 : sum;
    }

    this.count++;
    if (sum - this.objects.length > 0) {
      int intValue;
      if ((intValue = this.objects.length + (this.objects.length >> 1)) - sum < 0) {
        intValue = sum;
      }

      if (intValue - 2147483639 > 0) {
        if (sum < 0) {
          throw new OutOfMemoryError();
        }

        intValue = sum > 2147483639 ? Integer.MAX_VALUE : 2147483639;
      }

      this.objects = WindowsEnvironmentKeys.createObjectArray(this.objects, intValue);
    }

    this.objects[this.index++] = value;
    return true;
  }

  public final synchronized Object findObject(int objectIndex) {
    this.setInt(objectIndex);
    this.count++;
    Object value = this.objects[objectIndex];
    int intValue;
    if ((intValue = this.index - objectIndex - 1) > 0) {
      int sum = objectIndex + 1;
      Object[] objects2 = this.objects;
      Object[] objects3 = this.objects;
      WindowsEnvironmentKeys.applyObjectArray(objects3, sum, objects2, objectIndex, intValue);
    }

    this.objects[--this.index] = null;
    return value;
  }

  public final synchronized void update() {
    this.count++;

    for (int objectIndex = 0; objectIndex < this.index; objectIndex++) {
      this.objects[objectIndex] = null;
    }

    this.index = 0;
  }

  private void setInt(int intValue) {
    if (intValue >= this.index) {
      throw new ClientIndexOutOfBoundsException(this.getProtectedStringBui(intValue));
    }
  }

  private ProtectedStringBuilder getProtectedStringBui(int intValue) {
    return new ProtectedStringBuilder(StringTable.STR_INDEX)
        .appendInt(intValue)
        .appendProtectedCharSeque(StringTable.STR_SIZE)
        .appendInt(this.index);
  }

  @Override
  public synchronized String toString() {
    if (this.index == 0) {
      return "[]";
    } else {
      StringBuilder builder;
      (builder = new StringBuilder()).append('[');

      for (int objectIndex = 0; objectIndex < this.index; objectIndex++) {
        builder.append(this.objects[objectIndex]);
        if (objectIndex == this.index - 1) {
          builder.append(']');
        } else {
          builder.append(", ");
        }
      }

      return builder.toString();
    }
  }
}
