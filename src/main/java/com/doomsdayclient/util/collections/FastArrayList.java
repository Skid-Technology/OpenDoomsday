package com.doomsdayclient.util.collections;

import com.doomsdayclient.exception.ClientConcurrentModificationException;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientIndexOutOfBoundsException;
import com.doomsdayclient.gui.atlas.AtlasDrawQuad;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.logging.LogFormatter;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public class FastArrayList implements LogFormatter {
  private static final Object[] OBJECTS = new Object[0];
  private static final Object[] OBJECTS2 = new Object[0];
  public Object[] objects;
  public int index;
  public int count = 0;
  private static CollectionAlgorithms collectionAlgorithms;

  public FastArrayList(int length) {
    if (length > 0) {
      this.objects = new Object[length];
    } else if (length == 0) {
      this.objects = OBJECTS;
    } else {
      throw new ClientIllegalArgumentException(
          new ProtectedStringBuilder(StringTable.STR_ILLEGAL_CAPACITY).appendInt(length));
    }
  }

  public FastArrayList() {
    this.objects = OBJECTS2;
  }

  public FastArrayList(FastArrayList fastArrayList) {
    this.objects = new Object[fastArrayList.index];
    int objectsLength = this.objects.length;
    Object[] objects2 = this.objects;
    Object[] objects3 = fastArrayList.objects;
    WindowsEnvironmentKeys.applyObjectArray(objects3, 0, objects2, 0, objectsLength);
    this.index = this.objects.length;
  }

  public final void setInt(int intValue) {
    int intValue2 = this.objects != OBJECTS2 ? 0 : 10;
    if (intValue > intValue2) {
      this.onInt(intValue);
    }
  }

  private void applyInt(int intValue) {
    if (this.objects == OBJECTS2) {
      intValue = 10 >= intValue ? 10 : intValue;
    }

    this.onInt(intValue);
  }

  private void onInt(int intValue) {
    this.count++;
    if (intValue - this.objects.length > 0) {
      this.writeInt(intValue);
    }
  }

  private void writeInt(int intValue) {
    int intValue2;
    if ((intValue2 = this.objects.length + (this.objects.length >> 1)) - intValue < 0) {
      intValue2 = intValue;
    }

    if (intValue2 - 2147483639 > 0) {
      intValue2 = getInt(intValue);
    }

    this.objects = WindowsEnvironmentKeys.createObjectArray(this.objects, intValue2);
  }

  private static int getInt(int intValue) {
    if (intValue < 0) {
      throw new OutOfMemoryError();
    } else {
      return intValue > 2147483639 ? Integer.MAX_VALUE : 2147483639;
    }
  }

  @Override
  public final int getIndex() {
    return this.index;
  }

  public final boolean isActive() {
    return (this.index == 0);
  }

  public final boolean supportsObject(Object value) {
    return (this.getInt(value) >= 0);
  }

  public final boolean matchesAtlasDrawQuad(AtlasDrawQuad atlasDrawQuad) {
    AtlasDrawQuad atlasDrawQuad2 = atlasDrawQuad;
    FastArrayList fastArrayList = this;
    if (atlasDrawQuad == null) {
      for (int objectIndex = 0; objectIndex < fastArrayList.index; objectIndex++) {
        if (fastArrayList.objects[objectIndex] == null) {
          return (objectIndex >= 0);
        }
      }
    } else {
      for (int objectIndex2 = 0; objectIndex2 < fastArrayList.index; objectIndex2++) {
        if (atlasDrawQuad2 == fastArrayList.objects[objectIndex2]) {
          return (objectIndex2 >= 0);
        }
      }
    }

    return (-1 >= 0);
  }

  public final int getInt(Object value) {
    if (value == null) {
      for (int objectIndex = 0; objectIndex < this.index; objectIndex++) {
        if (this.objects[objectIndex] == null) {
          return objectIndex;
        }
      }
    } else {
      for (int objectIndex2 = 0; objectIndex2 < this.index; objectIndex2++) {
        if (value.equals(this.objects[objectIndex2])) {
          return objectIndex2;
        }
      }
    }

    return -1;
  }

  public FastArrayList configure() {
    FastArrayList fastArrayList;
    (fastArrayList = new FastArrayList(this.objects.length)).objects =
        WindowsEnvironmentKeys.createObjectArray(this.objects, this.index);
    fastArrayList.count = 0;
    fastArrayList.index = this.index;
    return fastArrayList;
  }

  public final Object[] getObjectArray(Object[] objectArray) {
    int length = objectArray.length;
    int index2 = this.index;
    int intValue = index2 <= length ? index2 : length;
    Object[] objects2 = this.objects;
    WindowsEnvironmentKeys.applyObjectArray(objects2, 0, objectArray, 0, intValue);
    if (objectArray.length > this.index) {
      objectArray[this.index] = null;
    }

    return objectArray;
  }

  public final Object getObject() {
    return this.objects[this.index - 1];
  }

  @Override
  public final Object getObject(int objectIndex) {
    this.setInt2(objectIndex);
    return this.objects[objectIndex];
  }

  public final Object createObject(int objectIndex, Object value) {
    this.setInt2(objectIndex);
    Object value2 = this.objects[objectIndex];
    this.objects[objectIndex] = value;
    return value2;
  }

  @Override
  public final boolean matchesObject(Object value) {
    this.applyInt(this.index + 1);
    this.objects[this.index++] = value;
    return true;
  }

  public final boolean matchesInt(int objectIndex, int objectIndex2) {
    Object value = this.objects[objectIndex];
    this.objects[objectIndex] = this.objects[objectIndex2];
    this.objects[objectIndex2] = value;
    return true;
  }

  public final void applyInt(int objectIndex, GuiComponent guiComponent) {
    if (objectIndex <= this.index && objectIndex >= 0) {
      this.applyInt(this.index + 1);
      int sum = objectIndex + 1;
      int difference = this.index - objectIndex;
      Object[] objects2 = this.objects;
      Object[] objects3 = this.objects;
      WindowsEnvironmentKeys.applyObjectArray(objects3, objectIndex, objects2, sum, difference);
      this.objects[objectIndex] = guiComponent;
      this.index++;
    } else {
      throw new ClientIndexOutOfBoundsException(this.getProtectedStringBui(objectIndex));
    }
  }

  public final boolean matchesObjectArray(Object[] arguments) {
    int length = arguments.length;
    this.applyInt(this.index + length);
    int index2 = this.index;
    Object[] objects2 = this.objects;
    WindowsEnvironmentKeys.applyObjectArray(arguments, 0, objects2, index2, length);
    this.index += length;
    return (length != 0);
  }

  public final boolean matchesFastArrayList(FastArrayList fastArrayList) {
    if (fastArrayList == null) {
      return false;
    } else {
      int index2 = fastArrayList.index;
      this.applyInt(this.index + index2);
      int index3 = this.index;
      Object[] objects2 = this.objects;
      Object[] objects3 = fastArrayList.objects;
      WindowsEnvironmentKeys.applyObjectArray(objects3, 0, objects2, index3, index2);
      this.index += index2;
      return (index2 != 0);
    }
  }

  public final Object findObject(int objectIndex) {
    this.setInt2(objectIndex);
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

  public final boolean containsObject(Object value) {
    Object[] objects2 = this.objects;
    if (value == null) {
      for (int objectIndex = 0; objectIndex < this.index; objectIndex++) {
        if (objects2[objectIndex] == null) {
          this.updateInt(objectIndex);
          return true;
        }
      }
    } else {
      for (int objectIndex2 = 0; objectIndex2 < this.index; objectIndex2++) {
        if (value.equals(objects2[objectIndex2])) {
          this.updateInt(objectIndex2);
          return true;
        }
      }
    }

    return false;
  }

  public final boolean supportsAtlasDrawQuad(AtlasDrawQuad atlasDrawQuad) {
    Object[] objects2 = this.objects;
    if (atlasDrawQuad == null) {
      for (int objectIndex = 0; objectIndex < this.index; objectIndex++) {
        if (objects2[objectIndex] == null) {
          this.updateInt(objectIndex);
          return true;
        }
      }
    } else {
      for (int objectIndex2 = 0; objectIndex2 < this.index; objectIndex2++) {
        if (atlasDrawQuad == objects2[objectIndex2]) {
          this.updateInt(objectIndex2);
          return true;
        }
      }
    }

    return false;
  }

  private void updateInt(int intValue) {
    this.count++;
    int intValue2;
    if ((intValue2 = this.index - intValue - 1) > 0) {
      int sum = intValue + 1;
      Object[] objects2 = this.objects;
      Object[] objects3 = this.objects;
      WindowsEnvironmentKeys.applyObjectArray(objects3, sum, objects2, intValue, intValue2);
    }

    this.objects[--this.index] = null;
  }

  public final void update() {
    this.count++;

    for (int objectIndex = 0; objectIndex < this.index; objectIndex++) {
      this.objects[objectIndex] = null;
    }

    this.index = 0;
  }

  private void setInt2(int int2) {
    if (int2 >= this.index) {
      throw new ClientIndexOutOfBoundsException(this.getProtectedStringBui(int2));
    }
  }

  private ProtectedStringBuilder getProtectedStringBui(int intValue) {
    return new ProtectedStringBuilder(StringTable.STR_INDEX)
        .appendInt(intValue)
        .appendProtectedCharSeque(StringTable.STR_SIZE)
        .appendInt(this.index);
  }

  public final void setObject(Object object) {
    if (collectionAlgorithms == null) {
      collectionAlgorithms = CollectionAlgorithms.getCollectionAlgorith();
    }

    int count2 = this.count;
    collectionAlgorithms.applyObjectArray(this.objects, 0, this.index, object);
    if (this.count != count2) {
      throw new ClientConcurrentModificationException();
    } else {
      this.count++;
    }
  }

  public final void setIndexPredicate(IndexPredicate indexPredicate) {
    if (collectionAlgorithms == null) {
      collectionAlgorithms = CollectionAlgorithms.getCollectionAlgorith();
    }

    int count2 = this.count;
    collectionAlgorithms.applyObjectArray(this.objects, 0, this.index, indexPredicate);
    if (this.count != count2) {
      throw new ClientConcurrentModificationException();
    } else {
      this.count++;
    }
  }

  @Override
  public String toString() {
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

  @Override
  public final FastArrayList append() {
    return this.configure();
  }

  public final void setFastArrayList(FastArrayList fastArrayList) {
    for (int index2 = this.index - 1; index2 >= 0; index2 += -1) {
      if (fastArrayList.supportsObject(this.getObject(index2))) {
        int intValue;
        if ((intValue = this.index - index2 - 1) > 0) {
          int sum = index2 + 1;
          Object[] objects2 = this.objects;
          Object[] objects3 = this.objects;
          WindowsEnvironmentKeys.applyObjectArray(objects3, sum, objects2, index2, intValue);
        }

        this.objects[--this.index] = null;
      }
    }
  }
}
