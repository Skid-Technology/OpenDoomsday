package com.doomsdayclient.util.collections;

public abstract class SimpleMapEntry {
  public abstract MapKeyIterator getMapKeyIterator();

  @Override
  public String toString() {
    StringBuilder builder;
    (builder = new StringBuilder()).append(this.getClass().getSimpleName());
    builder.append('[');
    byte byteValue = 1;
    MapKeyIterator mapKeyIterator = this.getMapKeyIterator();

    while (mapKeyIterator.isActive()) {
      builder.append(mapKeyIterator.getLong());
      builder.append(" => ");
      builder.append(mapKeyIterator.getObject());
      if (byteValue != 0) {
        byteValue = 0;
        builder.append(", ");
      }
    }

    builder.append(']');
    return builder.toString();
  }
}
