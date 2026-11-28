package com.doomsdayclient.mc.player;

import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSSA;

public class EquippedHandsAccess1_17 extends EquippedHandsAccess {
  @Override
  public Object getObject() {
    return MC_CLASSOB.MC_FIELDKB;
  }

  @Override
  public Object readObject() {
    return MC_CLASSOB.MC_FIELDLB;
  }

  @Override
  public Object getObject(Object explosion) {
    return MC_CLASSOB.MC_METHODKC((MC_CLASSPB) explosion);
  }

  @Override
  public Object computeObject(Object entity, Object entity2) {
    return MC_CLASSOB.MC_METHODLC((MC_CLASSSA) entity, (MC_CLASSSA) entity2);
  }

  @Override
  public Object createObject(Object livingEntity, Object value) {
    return MC_CLASSOB.MC_METHODhG((MC_CLASSHA) livingEntity);
  }
}
