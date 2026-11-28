package com.doomsdayclient.mc.player;

import com.doomsdayclient.mapping.versions.FieldMappings_1_15_2;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;
import net.minecraft.obf.MC_CLASSfA;

public class PlayerPose1_15 extends PlayerPoseHandler {
  public MemberAccessorBase memberAccessorBase;

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    FieldMappings_1_15_2 fieldMappings_1_15 =
        moduleManager2
            .doomsDay
            .bootstrapContext
            .getMappingRegistry4()
            .fieldMappingTable
            .getFieldMappings_1_15();
    this.memberAccessorBase =
        ModuleSessionAdapter.createMemberAccessorBase(
            moduleManager2.doomsDay, fieldMappings_1_15.mappedField, false);
  }

  @Override
  public void setObject(Object object) {
    MC_CLASSfA effectInstance = (MC_CLASSfA) object;
    this.memberAccessorBase.writeObject(object, effectInstance.MC_METHODqA() + 1);
  }

  @Override
  public void applyObject(Object effectInstance) {
    MC_CLASSfA effectInstance2 = (MC_CLASSfA) effectInstance;
    this.memberAccessorBase.writeObject(effectInstance, effectInstance2.MC_METHODqA() - 1);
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
