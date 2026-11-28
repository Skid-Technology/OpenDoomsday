package com.doomsdayclient.mc.block;

import com.doomsdayclient.command.chat.ChatScreenProxy;
import net.minecraft.obf.MC_CLASS5F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSSD;
import net.minecraft.obf.MC_CLASSTA;

public class BlockProperty1_16 extends BlockPropertyAdapter {
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object getObject(Object playerEntity) {
    MC_CLASSGA playerEntity2 = (MC_CLASSGA) playerEntity;
    MC_CLASS5F playersTeam;
    return (playersTeam =
                this.mcAA.MC_FIELDjA.MC_METHODdO().MC_METHODaS(playerEntity2.MC_METHODER()))
            instanceof ChatScreenProxy
        ? MC_CLASS5F.MC_METHODbS(
            (MC_CLASS5F) ((ChatScreenProxy) playersTeam).getMcIE(), playerEntity2.MC_METHODUF())
        : playerEntity2.MC_METHODTF();
  }

  @Override
  public Object createObject(Object team, Object iTextComponent) {
    return MC_CLASS5F.MC_METHODbS((MC_CLASSSD) team, (MC_CLASSTA) iTextComponent);
  }
}
