package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.texture.DynamicTexture;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSdG;

public class FramebufferIdAccess1_21_5 extends FramebufferIdAccess {
  @Override
  public int getInt(Object colorTexture) {
    if ((colorTexture = ((MC_CLASSJB) colorTexture).MC_METHODuL()) == null) {
      return -1;
    } else if (colorTexture instanceof MC_CLASSdG) {
      return ((MC_CLASSdG) colorTexture).MC_METHODvL();
    } else {
      DynamicTexture dynamicTexture;
      return (dynamicTexture = DynamicTexture.getDynamicTexture()) != null
          ? dynamicTexture.getInt(colorTexture)
          : 0;
    }
  }
}
