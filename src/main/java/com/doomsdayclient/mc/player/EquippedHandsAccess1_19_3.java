package com.doomsdayclient.mc.player;

import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;

public class EquippedHandsAccess1_19_3 extends EquippedHandsAccess {
  @Override
  public Object getObject() {
    return MC_CLASSCA.MC_FIELDAA;
  }

  @Override
  public Object readObject() {
    return MC_CLASSCA.MC_FIELDBA;
  }

  @Override
  public Object getObject(Object explosion) {
    return MC_CLASSCA.MC_METHODBA((MC_CLASSDA) explosion);
  }

  @Override
  public Object computeObject(Object entity, Object entity2) {
    return MC_CLASSCA.MC_METHODCA((MC_CLASSEA) entity, (MC_CLASSEA) entity2);
  }

  @Override
  public Object createObject(Object entity, Object entity2) {
    return MC_CLASSCA.MC_METHOD7C((MC_CLASSEA) entity, (MC_CLASSEA) entity2);
  }
}
