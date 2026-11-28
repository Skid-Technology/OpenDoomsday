package com.doomsdayclient.mc.target;

import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSoA;

public final class PlayerEntityFilter extends MC_CLASSoA implements EntityTargetMatcher {
  private int index;
  private int count;
  private int size;

  public PlayerEntityFilter() {
    this(0, 0, 0);
  }

  public PlayerEntityFilter(int index2, int count2, int size2) {
    super(0, 0, 0);
    this.index = index2;
    this.count = count2;
    this.size = size2;
  }

  @Override
  public final int MC_METHOD6A() {
    return this.index;
  }

  @Override
  public final int MC_METHOD7A() {
    return this.count;
  }

  @Override
  public final int MC_METHOD8A() {
    return this.size;
  }

  public final PlayerEntityFilter appendInt(int index2) {
    this.index = index2;
    return this;
  }

  public final PlayerEntityFilter withInt(int count2) {
    this.count = count2;
    return this;
  }

  public final PlayerEntityFilter appendInt2(int size2) {
    this.size = size2;
    return this;
  }

  public final PlayerEntityFilter append(int index2, int count2, int size2) {
    this.index = index2;
    this.count = count2;
    this.size = size2;
    return this;
  }

  @Override
  public final void applyDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    this.applyInt(
        (int) MathHelper.getLong(doubleValue),
        (int) MathHelper.getLong(doubleValue2),
        (int) MathHelper.getLong(doubleValue3));
  }

  @Override
  public final void applyInt(int intValue, int intValue2, int intValue3) {
    this.append(intValue, intValue2, intValue3);
  }

  @Override
  public final int getIndex() {
    return this.index;
  }

  @Override
  public final int getCount() {
    return this.count;
  }

  @Override
  public final int getSize() {
    return this.size;
  }
}
