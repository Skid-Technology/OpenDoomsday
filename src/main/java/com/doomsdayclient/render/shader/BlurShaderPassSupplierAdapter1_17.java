package com.doomsdayclient.render.shader;

import java.util.function.IntSupplier;

public final class BlurShaderPassSupplierAdapter1_17 implements IntSupplier {
  private final BlurShaderPass1_17 blurShaderPass1_17;
  private final int index;

  public BlurShaderPassSupplierAdapter1_17(BlurShaderPass1_17 blurShaderPass1_172, int index2) {
    super();
    this.blurShaderPass1_17 = blurShaderPass1_172;
    this.index = index2;
  }

  @Override
  public final int getAsInt() {
    return this.index;
  }
}
