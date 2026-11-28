package com.doomsdayclient.mc.client;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.FieldMappings_1_8_8;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;

public class TickDeltaTimerAccessAdapter1_17 extends TickDeltaTimerAccess {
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
            moduleManager2.doomsDay, fieldMappings_1_8_.mappedField4, false);
    this.memberAccessorBase2 =
        ModuleSessionAdapter.createMemberAccessorBase(
            moduleManager2.doomsDay, fieldMappings_1_8_.mappedField5, false);
  }

  @Override
  public void setFloat(float floatValue) {
    try {
      super.x = 50.0F / floatValue;
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public float getFloat() {
    try {
      return 50.0F / super.x;
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
      return 1.0F;
    }
  }

  @Override
  public void applyObject(Object value, Object intValue) {
    if (super.x != 50.0F) {
      this.memberAccessorBase2.writeObject(value, ((Integer) intValue).intValue() / super.x);
    }
  }
}
