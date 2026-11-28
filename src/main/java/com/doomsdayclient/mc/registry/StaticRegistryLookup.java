package com.doomsdayclient.mc.registry;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSjC;
import net.minecraft.obf.MC_CLASSkB;

public abstract class StaticRegistryLookup extends RegistryEntriesAdapter {
  @Override
  public Object getObject(int intValue) {
    MC_CLASSkB identifier = (MC_CLASSkB) Vec3dAccess.getObject3(this.createObject(intValue));
    return MC_CLASSAA.MC_METHODuA()
        .MC_METHODmQ()
        .MC_METHODnQ(MC_CLASSjC.MC_FIELDMI)
        .MC_METHODoQ(identifier);
  }

  @Override
  public Object getObject(Object a) {
    MC_CLASSkB identifier = (MC_CLASSkB) Vec3dAccess.getObject3(((A) a).MC_METHODpQ());
    return MC_CLASSAA.MC_METHODuA()
        .MC_METHODmQ()
        .MC_METHODnQ(MC_CLASSjC.MC_FIELDMI)
        .MC_METHODoQ(identifier);
  }
}
