package com.doomsdayclient.mc.player;

import com.doomsdayclient.mapping.versions.FieldMappings_1_12_2;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;
import net.minecraft.obf.MC_CLASSvA;

public class PlayerPose1_8 extends PlayerPoseHandler {
  public MemberAccessorBase memberAccessorBase;

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    FieldMappings_1_12_2 fieldMappings_1_12 =
        moduleManager2
            .doomsDay
            .bootstrapContext
            .computeMappingRegistry()
            .fieldMappingTable
            .getFieldMappings_1_12();
    this.memberAccessorBase =
        ModuleSessionAdapter.createMemberAccessorBase(
            moduleManager2.doomsDay, fieldMappings_1_12.mappedField25, false);
  }

  @Override
  public void setObject(Object object) {
    MC_CLASSvA potionEffect = (MC_CLASSvA) object;
    this.memberAccessorBase.writeObject(object, potionEffect.MC_METHODhD() + 1);
  }

  @Override
  public void applyObject(Object potionEffect) {
    MC_CLASSvA potionEffect2 = (MC_CLASSvA) potionEffect;
    this.memberAccessorBase.writeObject(potionEffect, potionEffect2.MC_METHODhD() - 1);
  }

  @Override
  public void applyObject(Object value, int intValue) {
    this.memberAccessorBase.writeObject(value, intValue);
  }

  @Override
  public Object getObject(Object value) {
    return null;
  }
}
