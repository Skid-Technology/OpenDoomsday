package com.doomsdayclient.gui.hud;

import com.doomsdayclient.mc.registry.BuiltinRegistries;
import com.doomsdayclient.util.collections.IndexPredicate;

public final class PotionEffectSortPredicate implements IndexPredicate {
  private final HudPotionEffectsElement hudPotionEffectsElement;

  public PotionEffectSortPredicate(HudPotionEffectsElement hudPotionEffectsElement2) {
    super();
    this.hudPotionEffectsElement = hudPotionEffectsElement2;
  }

  @Override
  public final int createInt(Object builtinRegistries, Object builtinRegistries2) {
    BuiltinRegistries builtinRegistries3 = (BuiltinRegistries) builtinRegistries;
    BuiltinRegistries builtinRegistries4 = (BuiltinRegistries) builtinRegistries2;
    return -Integer.compare(builtinRegistries3.count, builtinRegistries4.count);
  }
}
