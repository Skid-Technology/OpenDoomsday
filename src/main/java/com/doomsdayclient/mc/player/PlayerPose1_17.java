package com.doomsdayclient.mc.player;

import com.doomsdayclient.mapping.versions.FieldMappings_1_8_8;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;
import net.minecraft.obf.MC_CLASS.A;

public class PlayerPose1_17 extends PlayerPoseHandler {
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    FieldMappings_1_8_8 fieldMappings_1_8_ =
        moduleManager2
            .doomsDay
            .bootstrapContext
            .getMappingRegistry17()
            .fieldMappingTable
            .readFieldMappings_1_8_();
    this.memberAccessorBase =
        ModuleSessionAdapter.createMemberAccessorBase(
            moduleManager2.doomsDay, fieldMappings_1_8_.mappedField22, false);
    this.memberAccessorBase2 =
        ModuleSessionAdapter.createMemberAccessorBase(
            moduleManager2.doomsDay, fieldMappings_1_8_.mappedField23, false);
  }

  @Override
  public void setObject(Object object) {
    A a = (A) object;

    do {
      this.memberAccessorBase.writeObject(object, a.MC_METHODhI() + 1);
    } while ((a = (A) this.getObject(a)) != null);
  }

  @Override
  public void applyObject(Object a) {
    A a2 = (A) a;

    do {
      this.memberAccessorBase.writeObject(a, a2.MC_METHODhI() - 1);
    } while ((a2 = (A) this.getObject(a2)) != null);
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
