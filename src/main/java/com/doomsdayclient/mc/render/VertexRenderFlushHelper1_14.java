package com.doomsdayclient.mc.render;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MemberAccessorBase;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSpA;

public class VertexRenderFlushHelper1_14 extends VertexRenderFlushHelper {
  public MemberAccessorBase memberAccessorBase;
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    this.memberAccessorBase = moduleManager2.worldStateAdapter.memberAccessorBase73;
  }

  @Override
  public void execute() {
    Framebuffer1_14.resetState();
    MC_CLASSpA info;
    MC_CLASSOA renderViewEntity = (info = this.mcCA.MC_METHOD7A().MC_FIELDZA).MC_METHODCG();
    this.memberAccessorBase.writeObject(info, this.mcCA.MC_FIELDDA);
    this.mcCA.MC_METHOD7A().MC_METHODzD(this.mcCA.MC_FIELDDA, this.mcCA.MC_METHODRB(), false);
    this.memberAccessorBase.writeObject(info, renderViewEntity);
  }
}
