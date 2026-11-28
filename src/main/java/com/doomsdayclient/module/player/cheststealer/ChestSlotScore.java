package com.doomsdayclient.module.player.cheststealer;

public final class ChestSlotScore implements Comparable {
  public final int index;
  public final double x;

  public ChestSlotScore(int index2, double x2) {
    this.index = index2;
    this.x = x2;
  }

  @Override
  public final String toString() {
    return this.index + ":" + this.x;
  }

  @Override
  public final int compareTo(Object other) {
    ChestSlotScore chestSlotScore = (ChestSlotScore) other;
    return Double.compare(this.x, chestSlotScore.x);
  }
}
