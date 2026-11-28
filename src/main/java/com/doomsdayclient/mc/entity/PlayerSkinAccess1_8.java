package com.doomsdayclient.mc.entity;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MemberAccessorBase;
import net.minecraft.obf.MC_CLASSAA;

public class PlayerSkinAccess1_8 extends PlayerSkinAccess {
  public MemberAccessorBase memberAccessorBase;

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    this.memberAccessorBase = moduleManager2.combatStateAdapter.memberAccessorBase18;
  }

  @Override
  public Object getObject() {
    return this.memberAccessorBase.readObject(MC_CLASSAA.MC_METHODAA());
  }
}
