package com.doomsdayclient.mc.render;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MethodInvoker;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDD;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSSD;
import net.minecraft.obf.MC_CLASSbA;

public class VertexRenderFlushHelper1_15 extends VertexRenderFlushHelper {
  public MethodInvoker methodInvoker;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    this.methodInvoker = moduleManager2.worldStateAdapter.methodInvoker6;
  }

  public int getInt(MC_CLASSPA entity) {
    MC_CLASSSD team;
    return (team = entity.MC_METHODxG()) != null && team.MC_METHODyG().MC_METHODDF() != null
        ? team.MC_METHODyG().MC_METHODDF()
        : 16777215;
  }

  @Override
  public void execute() {
    FramebufferAdapter.initialize();
    MC_CLASSbA matrixStack = new MC_CLASSbA();
    MC_CLASS1B activeRenderInfo = this.mcAA.MC_FIELDgE.MC_METHODDH();
    matrixStack.MC_METHODfF(MC_CLASSDD.MC_FIELDyF.MC_METHODoH(activeRenderInfo.MC_METHODaD()));
    matrixStack.MC_METHODfF(
        MC_CLASSDD.MC_FIELDxF.MC_METHODoH(activeRenderInfo.MC_METHODcD() + 180.0F));
    MC_CLASSMA projectedView = this.mcAA.MC_METHODxE().MC_FIELDBD.MC_METHODMD();
    Object outlineBuffers2 = this.mcAA.MC_METHODiG().MC_METHODtG();
    if (this.mcAA.MC_FIELDFA.MC_METHODzG()) {
      var outlineBuffers = this.mcAA.MC_METHODiG().MC_METHODjG();
      outlineBuffers2 = outlineBuffers;
      int intValue;
      int intValue2 = (intValue = this.getInt(this.mcAA.MC_FIELDFA)) >> 16 & 0xFF;
      int intValue3 = intValue >> 8 & 0xFF;
      intValue &= 255;
      outlineBuffers.MC_METHOD1G(intValue2, intValue3, intValue, 255);
    }

    this.methodInvoker.createObject(
        this.mcAA.MC_FIELDKB,
        this.mcAA.MC_FIELDFA,
        projectedView.MC_FIELDSA,
        projectedView.MC_FIELDTA,
        projectedView.MC_FIELDUA,
        this.mcAA.MC_METHODKF(),
        matrixStack,
        outlineBuffers2);
  }
}
