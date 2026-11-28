package com.doomsdayclient.mc.block;

import com.doomsdayclient.command.chat.ChatScreenProxy;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASStA;

public class BlockProperty1_15 extends BlockPropertyAdapter {
  private MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();

  @Override
  public Object getObject(Object playerEntity) {
    MC_CLASStA playerEntity2 = (MC_CLASStA) playerEntity;
    MC_CLASSiB playersTeam;
    return (playersTeam =
                this.mcHA.MC_FIELDEA.MC_METHODHE().MC_METHODpE(playerEntity2.MC_METHOD9D()))
            instanceof ChatScreenProxy
        ? MC_CLASSiB.MC_METHODqE(
            (MC_CLASSiB) ((ChatScreenProxy) playersTeam).getMcIE(), playerEntity2.MC_METHODBE())
        : playerEntity2.MC_METHOD_D();
  }

  @Override
  public Object createObject(Object team, Object iTextComponent) {
    return MC_CLASSiB.MC_METHODqE((MC_CLASSFB) team, (MC_CLASSJA) iTextComponent);
  }
}
