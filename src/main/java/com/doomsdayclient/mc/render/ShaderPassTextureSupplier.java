package com.doomsdayclient.mc.render;

import java.util.function.IntSupplier;

public final class ShaderPassTextureSupplier implements IntSupplier {
  private final PostChainEffectAccess1_16_2 postChainEffectAccess1_16_;
  private final int index;

  public ShaderPassTextureSupplier(
      PostChainEffectAccess1_16_2 postChainEffectAccess1_16_2, int index2) {
    super();
    this.postChainEffectAccess1_16_ = postChainEffectAccess1_16_2;
    this.index = index2;
  }

  @Override
  public final int getAsInt() {
    return this.index;
  }
}
