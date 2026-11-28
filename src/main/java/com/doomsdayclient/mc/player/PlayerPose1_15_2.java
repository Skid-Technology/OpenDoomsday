package com.doomsdayclient.mc.player;

import com.doomsdayclient.mapping.versions.FieldMappings_1_16_5;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;
import net.minecraft.obf.MC_CLASSxA;

public class PlayerPose1_15_2 extends PlayerPoseHandler {
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    FieldMappings_1_16_5 fieldMappings_1_16 =
        moduleManager2
            .doomsDay
            .bootstrapContext
            .getMappingRegistry5()
            .fieldMappingTable
            .getFieldMappings_1_16();
    this.memberAccessorBase =
        ModuleSessionAdapter.createMemberAccessorBase(
            moduleManager2.doomsDay, fieldMappings_1_16.mappedField29, false);
    this.memberAccessorBase2 =
        ModuleSessionAdapter.createMemberAccessorBase(
            moduleManager2.doomsDay, fieldMappings_1_16.mappedField30, false);
  }

  @Override
  public void setObject(Object object) {
    MC_CLASSxA effectInstance = (MC_CLASSxA) object;

    do {
      this.memberAccessorBase.writeObject(object, effectInstance.MC_METHODKE() + 1);
    } while ((effectInstance = (MC_CLASSxA) this.getObject(effectInstance)) != null);
  }

  @Override
  public void applyObject(Object effectInstance) {
    MC_CLASSxA effectInstance2 = (MC_CLASSxA) effectInstance;

    do {
      this.memberAccessorBase.writeObject(effectInstance, effectInstance2.MC_METHODKE() - 1);
    } while ((effectInstance2 = (MC_CLASSxA) this.getObject(effectInstance2)) != null);
  }

  @Override
  public void applyObject(Object value, int intValue) {
    this.memberAccessorBase.writeObject(value, intValue);
  }

  @Override
  public Object getObject(Object value) {
    return this.memberAccessorBase2.readObject(value);
  }
}
