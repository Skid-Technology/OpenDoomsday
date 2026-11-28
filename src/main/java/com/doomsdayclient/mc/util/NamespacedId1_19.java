package com.doomsdayclient.mc.util;

import com.mojang.authlib.GameProfile;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;

public class NamespacedId1_19 extends NamespacedIdFactory {
  @Override
  public Object createObject(Object clientLevel, Object gameProfile) {
    return new MC_CLASSLA((MC_CLASSNA) clientLevel, (GameProfile) gameProfile, null);
  }
}
