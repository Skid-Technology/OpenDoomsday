package com.doomsdayclient.util.collections;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

public class MapCursorIterator {
  private int index = 0;
  private int count;
  private MapEntryCursor mapEntryCursor;
  public MapEntryCursor mapEntryCursor2;
  private MapEntryCursor mapEntryCursor3;
  private AbstractObjectMap abstractObjectMap;

  public MapCursorIterator(AbstractObjectMap abstractObjectMap2) {
    this.abstractObjectMap = abstractObjectMap2;
    this.count = abstractObjectMap2.count;
    this.mapEntryCursor = null;
  }

  public boolean hasNext() {
    if (this.mapEntryCursor != null) {
      return true;
    } else {
      while (this.index < this.abstractObjectMap.mapEntryCursors.length) {
        if (this.abstractObjectMap.mapEntryCursors[this.index] != null) {
          return true;
        }

        this.index++;
      }

      return false;
    }
  }

  private void execute() {
    if (this.count != this.abstractObjectMap.count) {
      throw new ConcurrentModificationException();
    }
  }

  public final void update() {
    this.execute();
    if (!this.hasNext()) {
      throw new NoSuchElementException();
    } else if (this.mapEntryCursor == null) {
      this.mapEntryCursor2 = this.abstractObjectMap.mapEntryCursors[this.index++];
      this.mapEntryCursor = this.mapEntryCursor2.mapEntryCursor;
      this.mapEntryCursor3 = null;
    } else {
      if (this.mapEntryCursor2 != null) {
        this.mapEntryCursor3 = this.mapEntryCursor2;
      }

      this.mapEntryCursor2 = this.mapEntryCursor;
      this.mapEntryCursor = this.mapEntryCursor.mapEntryCursor;
    }
  }

  public final void remove() {
    this.execute();
    if (this.mapEntryCursor2 == null) {
      throw new IllegalStateException();
    } else {
      if (this.mapEntryCursor3 == null) {
        int mapEntryCursorIndex =
            this.mapEntryCursor2.index & this.abstractObjectMap.mapEntryCursors.length - 1;
        this.abstractObjectMap.mapEntryCursors[mapEntryCursorIndex] =
            this.abstractObjectMap.mapEntryCursors[mapEntryCursorIndex].mapEntryCursor;
      } else {
        this.mapEntryCursor3.mapEntryCursor = this.mapEntryCursor2.mapEntryCursor;
      }

      this.mapEntryCursor2 = null;
      this.count++;
      this.abstractObjectMap.count++;
      this.abstractObjectMap.index--;
    }
  }
}
