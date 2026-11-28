package com.doomsdayclient.mc.util;

import com.mojang.authlib.GameProfile;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSSA;

public class NamespacedId1_17 extends NamespacedIdFactory {
  @Override
  public Object createObject(Object clientLevel, Object gameProfile) {
    return new MC_CLASSSA((MC_CLASSEA) clientLevel, (GameProfile) gameProfile);
  }
}
