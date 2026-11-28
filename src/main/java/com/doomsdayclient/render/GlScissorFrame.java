package com.doomsdayclient.render;

public final class GlScissorFrame {
  public final int index;
  public int count;
  public int size;
  private int length = 0;
  public boolean enabled;
  private int capacity = -2;
  private int offset = -1;
  public int delay;
  public int ticks;
  public int color;
  public boolean active;
  public boolean visible;
  public final GlScissorPushAction glScissorPushAction = new GlScissorPushAction();
  public final GlScissorPushAction glScissorPushAction2 = new GlScissorPushAction();
  public int[] ints = new int[8];
  public int[] ints2 = new int[8];
  public int width;

  public GlScissorFrame(int index2) {
    this.index = index2;
  }
}
