package com.doomsdayclient.module.render.blockesp;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class BlockEspGroupComparator implements Comparator<BlockEspScanCoordinator> {
  private final int index;
  private final int count;
  private final int size;

  private BlockEspGroupComparator(int index2, int count2, int size2) {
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
      List<BlockEspScanCoordinator> items, int intValue, int intValue2, int intValue3) {
    Collections.sort(items, new BlockEspGroupComparator(intValue, intValue2, intValue3));
  }

  public final int compare(BlockEspScanCoordinator left, BlockEspScanCoordinator right) {
    int leftDistance =
        this.createInt(this.index, this.count, this.size, (int) left.x, (int) left.y, (int) left.z);
    int rightDistance =
        this.createInt(
            this.index, this.count, this.size, (int) right.x, (int) right.y, (int) right.z);
    return Integer.compare(leftDistance, rightDistance);
  }
}
