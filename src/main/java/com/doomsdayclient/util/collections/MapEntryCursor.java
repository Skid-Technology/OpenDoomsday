package com.doomsdayclient.util.collections;

public final class MapEntryCursor {
  public final int index;
  public final long address;
  public Object object;
  public MapEntryCursor mapEntryCursor;

  public MapEntryCursor(long address2, int index2) {
    this.address = address2;
    this.index = index2;
  }
}
