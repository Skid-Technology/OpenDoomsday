package com.doomsdayclient.mc.target;

import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSFA;

public final class MobEntityFilter extends MC_CLASSFA implements EntityTargetMatcher {
  private int index;
  private int count;
  private int size;

  public MobEntityFilter() {
    this(0, 0, 0);
  }

  public MobEntityFilter(int index2, int count2, int size2) {
    super(0, 0, 0);
    this.index = index2;
    this.count = count2;
    this.size = size2;
  }

  @Override
  public final int MC_METHODDA() {
    return this.index;
  }

  @Override
  public final int MC_METHODEA() {
    return this.count;
  }

  @Override
  public final int MC_METHODFA() {
    return this.size;
  }

  public final MobEntityFilter append(int index2, int count2, int size2) {
    this.index = index2;
    this.count = count2;
    this.size = size2;
    return this;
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

  @Override
  public final void applyDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    this.applyInt(
        (int) MathHelper.getLong(doubleValue),
        (int) MathHelper.getLong(doubleValue2),
        (int) MathHelper.getLong(doubleValue3));
  }
}
