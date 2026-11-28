package com.doomsdayclient.mc.entity;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MemberAccessorBase;
import net.minecraft.obf.MC_CLASSAA;

public class PlayerSkinAccess1_17 extends PlayerSkinAccess {
  public MemberAccessorBase memberAccessorBase;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    this.memberAccessorBase = moduleManager2.clientSessionStateAdapter.memberAccessorBase20;
  }

  @Override
  public Object getObject() {
    return this.memberAccessorBase.readObject(this.mcAA);
  }
}
