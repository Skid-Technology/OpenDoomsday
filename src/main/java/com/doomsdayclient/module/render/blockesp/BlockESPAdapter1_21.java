package com.doomsdayclient.module.render.blockesp;

public class BlockESPAdapter1_21 {
  public double x;
  public float y;
  public int index;

  public final void setBlockESPAdapter1_2(BlockESPAdapter1_21 blockESPAdapter1_2) {
    float y2 = blockESPAdapter1_2.y;
    blockESPAdapter1_2.y = this.y;
    this.y = y2;
    double x2 = blockESPAdapter1_2.x;
    blockESPAdapter1_2.x = this.x;
    this.x = x2;
    int index2 = blockESPAdapter1_2.index;
    blockESPAdapter1_2.index = this.index;
    this.index = index2;
  }

  public final void update() {
    this.x = Double.POSITIVE_INFINITY;
    this.y = 0.0F;
    this.index = 0;
  }

  public final void applyBlockESPAdapter1_2(BlockESPAdapter1_21 blockESPAdapter1_21) {
    this.x = blockESPAdapter1_21.x;
    this.y = blockESPAdapter1_21.y;
    this.index = blockESPAdapter1_21.index;
  }
}
