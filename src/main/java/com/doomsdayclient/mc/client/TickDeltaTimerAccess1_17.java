package com.doomsdayclient.mc.client;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.FieldMappings_1_8_8;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;
import net.minecraft.obf.MC_CLASSOC;

public class TickDeltaTimerAccess1_17 extends TickDeltaTimerAccess {
  public MemberAccessorBase memberAccessorBase;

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
  public void applyObject(Object timer, Object intValue) {
    if (super.x != 50.0F) {
      ((MC_CLASSOC) timer).MC_FIELDLD = ((Integer) intValue).intValue() / super.x;
    }
  }
}
