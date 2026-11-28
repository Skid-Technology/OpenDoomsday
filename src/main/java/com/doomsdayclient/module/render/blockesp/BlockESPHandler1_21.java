package com.doomsdayclient.module.render.blockesp;

import java.util.Arrays;

public class BlockESPHandler1_21 {
  public final BlockESPAdapter1_21[] blockESPAdapter1_21s = new BlockESPAdapter1_21[33];
  public final BlockESPAdapter1_21[] blockESPAdapter1_21s2 = new BlockESPAdapter1_21[33];
  public double x;
  public float y;

  public BlockESPHandler1_21() {
    for (int blockESPAdapter1_21Index = 0;
        blockESPAdapter1_21Index < this.blockESPAdapter1_21s.length;
        blockESPAdapter1_21Index++) {
      this.blockESPAdapter1_21s[blockESPAdapter1_21Index] = new BlockESPAdapter1_21();
    }
  }

  public final void update() {
    this.x = Double.POSITIVE_INFINITY;
    this.y = 0.0F;
    Arrays.fill(this.blockESPAdapter1_21s2, null);
  }
}
