package com.doomsdayclient.mc.player;

import com.doomsdayclient.mapping.versions.FieldMappings_1_14_4;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;
import net.minecraft.obf.MC_CLASSuA;

public class PlayerPose1_14 extends PlayerPoseHandler {
  public MemberAccessorBase memberAccessorBase;

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    FieldMappings_1_14_4 fieldMappings_1_14 =
        moduleManager2
            .doomsDay
            .bootstrapContext
            .getMappingRegistry3()
            .fieldMappingTable
            .getFieldMappings_1_14();
    this.memberAccessorBase =
        ModuleSessionAdapter.createMemberAccessorBase(
            moduleManager2.doomsDay, fieldMappings_1_14.mappedField2, false);
  }

  @Override
  public void setObject(Object object) {
    MC_CLASSuA effectInstance = (MC_CLASSuA) object;
    this.memberAccessorBase.writeObject(object, effectInstance.MC_METHOD4A() + 1);
  }

  @Override
  public void applyObject(Object effectInstance) {
    MC_CLASSuA effectInstance2 = (MC_CLASSuA) effectInstance;
    this.memberAccessorBase.writeObject(effectInstance, effectInstance2.MC_METHOD4A() - 1);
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
