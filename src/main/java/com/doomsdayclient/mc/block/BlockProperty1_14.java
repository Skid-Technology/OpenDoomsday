package com.doomsdayclient.mc.block;

import com.doomsdayclient.command.chat.ChatScreenProxy;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSnC;
import net.minecraft.obf.MC_CLASSoC;

public class BlockProperty1_14 extends BlockPropertyAdapter {
  private MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  @Override
  public Object getObject(Object playerEntity) {
    MC_CLASSBB playerEntity2 = (MC_CLASSBB) playerEntity;
    MC_CLASSoC playersTeam;
    return (playersTeam =
                this.mcCA.MC_FIELDRA.MC_METHODFG().MC_METHOD$H(playerEntity2.MC_METHODdH()))
            instanceof ChatScreenProxy
        ? MC_CLASSoC.MC_METHOD_H(
            (MC_CLASSoC) ((ChatScreenProxy) playersTeam).getMcIE(), playerEntity2.MC_METHODZB())
        : playerEntity2.MC_METHODXB();
  }

  @Override
  public Object createObject(Object team, Object iTextComponent) {
    return MC_CLASSoC.MC_METHOD_H((MC_CLASSnC) team, (MC_CLASSJA) iTextComponent);
  }
}
