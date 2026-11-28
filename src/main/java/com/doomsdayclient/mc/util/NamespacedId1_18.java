package com.doomsdayclient.mc.util;

import com.mojang.authlib.GameProfile;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSRA;

public class NamespacedId1_18 extends NamespacedIdFactory {
  @Override
  public Object createObject(Object clientLevel, Object gameProfile) {
    return new MC_CLASSOA((MC_CLASSRA) clientLevel, (GameProfile) gameProfile);
  }
}
