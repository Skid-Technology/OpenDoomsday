package com.doomsdayclient.mc.render;

import java.util.function.BiConsumer;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASS_C;

public class PostChainEffectAccess1_14 extends PostChainEffectAccess {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  @Override
  public boolean isActive() {
    return (this.mcCA.MC_FIELDgA.MC_FIELDhA == 0);
  }

  @Override
  public boolean isValid() {
    return (this.mcCA.MC_FIELDgA.MC_FIELDhA == 1);
  }

  @Override
  public boolean isReady() {
    return (this.mcCA.MC_FIELDgA.MC_FIELDhA == 2);
  }

  @Override
  public void applyObject(Object shaderInstance, int intValue) {
    ((MC_CLASSTC) shaderInstance).MC_METHODyF("DiffuseSampler", intValue);
  }

  @Override
  public void applyObject(Object sMultiBlockChangePacket, BiConsumer biConsumer) {
    var passes = ((MC_CLASS_C) sMultiBlockChangePacket).MC_METHODVH();

    for (int passIndex = 0; passIndex < passes.length; passIndex++) {
      biConsumer.accept(passes[passIndex].MC_METHODWH(), passes[passIndex].MC_METHODXH());
    }
  }
}
