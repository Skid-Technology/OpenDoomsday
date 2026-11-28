package com.doomsdayclient.util.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class AbstractObjectMap extends SimpleMapEntry {
  public transient int index;
  public transient MapEntryCursor[] mapEntryCursors;
  public transient int count = 0;
  private float x;
  private int size;

  public AbstractObjectMap() {
    this(16);
  }

  public AbstractObjectMap(int intValue) {
    this(intValue, (byte) 0);
  }

  private static final int getInt(int total) {
    if (total >= 1073741824) {
      return 1073741824;
    } else if (total == 0) {
      return 16;
    } else {
      total += -1;
      return (total
              | total >> 1
              | (total | total >> 1) >> 2
              | (total | total >> 1 | (total | total >> 1) >> 2) >> 4
              | (total
                      | total >> 1
                      | (total | total >> 1) >> 2
                      | (total | total >> 1 | (total | total >> 1) >> 2) >> 4)
                  >> 8
              | (total
                      | total >> 1
                      | (total | total >> 1) >> 2
                      | (total | total >> 1 | (total | total >> 1) >> 2) >> 4
                      | (total
                              | total >> 1
                              | (total | total >> 1) >> 2
                              | (total | total >> 1 | (total | total >> 1) >> 2) >> 4)
                          >> 8)
                  >> 16)
          + 1;
    }
  }

  private AbstractObjectMap(int length, byte byteValue) {
    if (length >= 0) {
      length = getInt(length);
      this.index = 0;
      this.mapEntryCursors = new MapEntryCursor[length];
      this.x = 0.75F;
      this.refresh();
    } else {
      throw new IllegalArgumentException();
    }
  }

  public final void update() {
    if (this.index > 0) {
      this.index = 0;
      Arrays.fill(this.mapEntryCursors, null);
      this.count++;
    }
  }

  private void refresh() {
    this.size = (int) (this.mapEntryCursors.length * this.x);
  }

  public final Object getObject(long key) {
    int intValue;
    int intValue2 = (intValue = getInt(key)) & this.mapEntryCursors.length - 1;
    MapEntryCursor mapEntryCursor;
    return (mapEntryCursor = this.createMapEntryCursor(key, intValue2, intValue)) != null
        ? mapEntryCursor.object
        : null;
  }

  private MapEntryCursor createMapEntryCursor(
      long longValue, int mapEntryCursorIndex, int intValue) {
    MapEntryCursor mapEntryCursor = this.mapEntryCursors[mapEntryCursorIndex];

    while (mapEntryCursor != null
        && (mapEntryCursor.index != intValue || longValue != mapEntryCursor.address)) {
      mapEntryCursor = mapEntryCursor.mapEntryCursor;
    }

    return mapEntryCursor;
  }

  public final Object createObject(long key, Object object) {
    int intValue;
    int mapEntryCursorIndex = (intValue = getInt(key)) & this.mapEntryCursors.length - 1;
    MapEntryCursor mapEntryCursor;
    if ((mapEntryCursor = this.createMapEntryCursor(key, mapEntryCursorIndex, intValue)) == null) {
      this.count++;
      MapEntryCursor mapEntryCursor2;
      (mapEntryCursor2 = new MapEntryCursor(key, intValue)).mapEntryCursor =
          this.mapEntryCursors[mapEntryCursorIndex];
      this.mapEntryCursors[mapEntryCursorIndex] = mapEntryCursor2;
      mapEntryCursor = mapEntryCursor2;
      if (++this.index > this.size) {
        int mapEntryCursorsLength = this.mapEntryCursors.length;
        AbstractObjectMap abstractObjectMap = this;
        int intValue2;
        MapEntryCursor[] mapEntryCursors2 =
            new MapEntryCursor
                [intValue2 = getInt(mapEntryCursorsLength == 0 ? 1 : mapEntryCursorsLength << 1)];

        for (int mapEntryCursorIndex2 = 0;
            mapEntryCursorIndex2 < abstractObjectMap.mapEntryCursors.length;
            mapEntryCursorIndex2++) {
          MapEntryCursor mapEntryCursor3 = abstractObjectMap.mapEntryCursors[mapEntryCursorIndex2];
          abstractObjectMap.mapEntryCursors[mapEntryCursorIndex2] = null;

          while (mapEntryCursor3 != null) {
            int mapEntryCursorIndex3 = mapEntryCursor3.index & intValue2 - 1;
            MapEntryCursor mapEntryCursor4 = mapEntryCursor3.mapEntryCursor;
            mapEntryCursor3.mapEntryCursor = mapEntryCursors2[mapEntryCursorIndex3];
            mapEntryCursors2[mapEntryCursorIndex3] = mapEntryCursor3;
            mapEntryCursor3 = mapEntryCursor4;
          }
        }

        abstractObjectMap.mapEntryCursors = mapEntryCursors2;
        abstractObjectMap.refresh();
      }
    }

    Object object2 = mapEntryCursor.object;
    mapEntryCursor.object = object;
    return object2;
  }

  public final Object findObject(long key) {
    long longValue = key;
    MapEntryCursor mapEntryCursor = null;
    int intValue;
    int mapEntryCursorIndex = (intValue = getInt(key)) & this.mapEntryCursors.length - 1;

    MapEntryCursor mapEntryCursor2;
    for (mapEntryCursor2 = this.mapEntryCursors[mapEntryCursorIndex];
        mapEntryCursor2 != null
            && (mapEntryCursor2.index != intValue || longValue != mapEntryCursor2.address);
        mapEntryCursor2 = mapEntryCursor2.mapEntryCursor) {
      mapEntryCursor = mapEntryCursor2;
    }

    if (mapEntryCursor2 == null) {
      return null;
    }
    if (mapEntryCursor == null) {
      this.mapEntryCursors[mapEntryCursorIndex] = mapEntryCursor2.mapEntryCursor;
    } else {
      mapEntryCursor.mapEntryCursor = mapEntryCursor2.mapEntryCursor;
    }
    this.count++;
    this.index--;
    return mapEntryCursor2.object;
  }

  public final int getIndex() {
    return this.index;
  }

  public final MapValueIterator getMapValueIterator() {
    return new MapValueIterator(this);
  }

  @Override
  public final MapKeyIterator getMapKeyIterator() {
    return new MapKeyIterator(this);
  }

  private static int getInt(long key) {
    int hash = (int) (key ^ key >>> 32);
    hash ^= hash >>> 20 ^ hash >>> 12;
    return hash ^ hash >>> 7 ^ hash >>> 4;
  }

  public final void setAbstractObjectMap(AbstractObjectMap abstractObjectMap) {
    MapKeyIterator mapKeyIterator = abstractObjectMap.getMapKeyIterator();

    while (mapKeyIterator.isActive()) {
      this.createObject(mapKeyIterator.getLong(), mapKeyIterator.getObject());
    }
  }

  public final void applyAbstractObjectMap(AbstractObjectMap abstractObjectMap) {
    MapKeyIterator mapKeyIterator = abstractObjectMap.getMapKeyIterator();

    while (mapKeyIterator.isActive()) {
      this.findObject(mapKeyIterator.getLong());
    }
  }

  public final Collection getCollection() {
    ArrayList collection = new ArrayList(this.index);
    MapValueIterator mapValueIterator = this.getMapValueIterator();

    while (mapValueIterator.hasNext()) {
      collection.add(mapValueIterator.next());
    }

    return collection;
  }
}
