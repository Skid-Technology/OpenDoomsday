package com.doomsdayclient.mc.render;

import java.util.function.BiConsumer;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASScB;

public class PostChainEffectAccess1_15 extends PostChainEffectAccess {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();

  @Override
  public boolean isActive() {
    return (this.mcHA.MC_FIELDIA.MC_FIELDJA == 0);
  }

  @Override
  public boolean isValid() {
    return (this.mcHA.MC_FIELDIA.MC_FIELDJA == 1);
  }

  @Override
  public boolean isReady() {
    return (this.mcHA.MC_FIELDIA.MC_FIELDJA == 2);
  }

  @Override
  public void applyObject(Object shaderInstance, int intValue) {
    ((MC_CLASSCB) shaderInstance).MC_METHOD1C("DiffuseSampler", intValue);
  }

  @Override
  public void applyObject(Object sMultiBlockChangePacket, BiConsumer biConsumer) {
    var passes = ((MC_CLASScB) sMultiBlockChangePacket).MC_METHODrD();

    for (int passIndex = 0; passIndex < passes.length; passIndex++) {
      biConsumer.accept(passes[passIndex].MC_METHODsD(), passes[passIndex].MC_METHODtD());
    }
  }
}
