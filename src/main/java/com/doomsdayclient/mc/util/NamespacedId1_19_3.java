package com.doomsdayclient.mc.util;

import com.mojang.authlib.GameProfile;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSqD;

public class NamespacedId1_19_3 extends NamespacedIdFactory {
  @Override
  public Object createObject(Object clientLevel, Object gameProfile) {
    return new MC_CLASSqD((MC_CLASSCA) clientLevel, (GameProfile) gameProfile);
  }
}
