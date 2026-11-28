package com.doomsdayclient.mc.entity;

import java.util.function.BiPredicate;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSNA;

public class EntityAttributeBiPredicate implements BiPredicate {
  public static EntityAttributeBiPredicate entityAttributeBiPredicate =
      new EntityAttributeBiPredicate();
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();

  public boolean matchesMc1A(MC_CLASS1A blockState, MC_CLASSNA blockPos) {
    return blockState.MC_METHODDB(this.mcBA.MC_FIELDAA, blockPos);
  }

  @Override
  public boolean test(Object blockState, Object blockPos) {
    return this.matchesMc1A((MC_CLASS1A) blockState, (MC_CLASSNA) blockPos);
  }
}
