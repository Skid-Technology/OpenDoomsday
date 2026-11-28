package com.doomsdayclient.render.shader;

import java.util.function.IntSupplier;

public final class EntityOutlineShaderPassSupplier1_17 implements IntSupplier {
  private final EntityOutlineShaderPass1_17 entityOutlineShaderPass1_1;
  private final int index;

  public EntityOutlineShaderPassSupplier1_17(
      EntityOutlineShaderPass1_17 entityOutlineShaderPass1_12, int index2) {
    super();
    this.entityOutlineShaderPass1_1 = entityOutlineShaderPass1_12;
    this.index = index2;
  }

  @Override
  public final int getAsInt() {
    return this.index;
  }
}
