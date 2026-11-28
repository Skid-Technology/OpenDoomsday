package com.doomsdayclient.mc.entity;

import com.doomsdayclient.mc.world.ClientWorldAccess1_19;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSlC;

public class MinecraftGame1_19_1 extends ClientWorldAccess1_19 {
  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) == '/') {
        string = string.substring(1);
      }

      super.mcQA.MC_FIELDVB.MC_METHODcG(string);
    }
  }

  @Override
  public Object getObject4(Object guiMessage) {
    return ((MC_CLASSlC) guiMessage).MC_METHODLH();
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSlC guiMessage2 = (MC_CLASSlC) guiMessage;
    MC_CLASSFA component2 = (MC_CLASSFA) component;
    return new MC_CLASSlC(
        guiMessage2.MC_METHODMH(),
        component2,
        guiMessage2.MC_METHODNH(),
        guiMessage2.MC_METHODOH());
  }
}
