package com.doomsdayclient.mc.render;

import java.util.function.BiConsumer;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCG;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASShG;
import net.minecraft.obf.MC_CLASSqC;
import net.minecraft.obf.MC_CLASSyF;

public class PostChainEffectAccess1_16_2 extends PostChainEffectAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean isActive() {
    return (this.mcAA.MC_FIELDAA.MC_METHOD$E() == MC_CLASSqC.MC_FIELDCD);
  }

  @Override
  public boolean isValid() {
    return (this.mcAA.MC_FIELDAA.MC_METHOD$E() == MC_CLASSqC.MC_FIELDDD);
  }

  @Override
  public boolean isReady() {
    return (this.mcAA.MC_FIELDAA.MC_METHOD$E() == MC_CLASSqC.MC_FIELDED);
  }

  @Override
  public void execute() {
    MC_CLASSRD bufferSource;
    (bufferSource = this.mcAA.MC_METHODiG().MC_METHODtG()).MC_METHODAP(MC_CLASSCG.MC_METHODiP());
    bufferSource.MC_METHODAP(MC_CLASSCG.MC_METHODjP());
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASSyF) object).MC_METHODOO("DiffuseSampler", null);
  }

  @Override
  public void applyObject(Object shaderInstance, int intValue) {
    ((MC_CLASSyF) shaderInstance)
        .MC_METHODOO("DiffuseSampler", new ShaderPassTextureSupplier(this, intValue));
  }

  @Override
  public void applyObject(Object sMultiBlockChangePacket, BiConsumer biConsumer) {
    ((MC_CLASShG) sMultiBlockChangePacket).MC_METHOD1Q(biConsumer);
  }
}
