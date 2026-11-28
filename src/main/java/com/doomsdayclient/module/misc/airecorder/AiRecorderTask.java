package com.doomsdayclient.module.misc.airecorder;

import com.doomsdayclient.util.concurrent.LockGuard;

public class AiRecorderTask extends LockGuard {
  private final Object object;
  private final Object object2;
  private final Object object3;
  private final float x;
  private final float y;
  private final float z;
  private final float width;
  private final float height;
  private final int index;
  private final int count;
  private final int size;
  private final boolean[][] flags;

  public AiRecorderTask(
      Object object4,
      Object object22,
      Object object32,
      float x2,
      float y2,
      float z2,
      float width2,
      float height2,
      int index2,
      int count2,
      int size2,
      boolean[][] flags2) {
    this.object = object4;
    this.object2 = object22;
    this.object3 = object32;
    this.x = x2;
    this.y = y2;
    this.z = z2;
    this.width = width2;
    this.height = height2;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.flags = flags2;
  }

  @Override
  public void execute() {
    for (int flagIndex = this.count; flagIndex < this.size; flagIndex++) {
      float sum = this.width + flagIndex * this.height;

      for (int index2 = 0; index2 < this.index; index2++) {
        float sum2 = this.z + index2 * this.height;
        this.flags[flagIndex][index2] =
            AIRecorderMode1_17.access$0(
                this.object, this.object2, this.object3, sum2 + this.x, sum + this.y);
      }
    }
  }
}
