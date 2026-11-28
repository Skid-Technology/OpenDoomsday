package com.doomsdayclient.gui.render;

import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;

public class ItemMeshBufferHelper implements MC_CLASSOB {
  public final MC_CLASSVB mcVB;

  public ItemMeshBufferHelper(MC_CLASSVB mcVB2) {
    this.mcVB = mcVB2;
  }

  public MC_CLASSCB MC_METHOD4G(MC_CLASSWB renderType) {
    if (renderType == MC_CLASSXB.MC_METHODCC() || renderType == MC_CLASSXB.MC_METHODlC()) {
      renderType = MC_CLASSXB.MC_METHODyG();
    }

    return this.mcVB.MC_METHOD5G(renderType);
  }
}
