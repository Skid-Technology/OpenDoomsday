package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.logging.ClientLog;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class ChunkBlockComparator implements Comparator<ChunkBlockScanner> {
  private final int index;
  private final int count;
  private final int size;

  private ChunkBlockComparator(int index2, int count2, int size2) {
    this.index = index2;
    this.count = count2;
    this.size = size2;
  }

  private final int createInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5, int intValue6) {
    intValue -= intValue4;
    intValue2 -= intValue5;
    intValue3 -= intValue6;
    return intValue * intValue + intValue2 * intValue2 + intValue3 * intValue3;
  }

  public static void applyList(
      List<ChunkBlockScanner> items, int intValue, int intValue2, int intValue3) {
    try {
      Collections.sort(items, new ChunkBlockComparator(intValue, intValue2, intValue3));
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public final int compare(ChunkBlockScanner left, ChunkBlockScanner right) {
    int leftDistance =
        this.createInt(this.index, this.count, this.size, left.index, left.count, left.size);
    int rightDistance =
        this.createInt(this.index, this.count, this.size, right.index, right.count, right.size);
    return Integer.compare(leftDistance, rightDistance);
  }
}
