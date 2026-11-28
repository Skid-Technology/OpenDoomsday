package com.doomsdayclient.mc.client;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.FieldMappings_1_13_2;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;

public class TickDeltaTimerAccess1_13 extends TickDeltaTimerAccess {
  public MemberAccessorBase memberAccessorBase;

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    FieldMappings_1_13_2 fieldMappings_1_13 =
        moduleManager2
            .doomsDay
            .bootstrapContext
            .getMappingRegistry2()
            .fieldMappingTable
            .getFieldMappings_1_13();
    this.memberAccessorBase =
        ModuleSessionAdapter.createMemberAccessorBase(
            moduleManager2.doomsDay, fieldMappings_1_13.mappedField16, false);
  }

  @Override
  public void setFloat(float floatValue) {
    try {
      this.memberAccessorBase.writeObject(
          super.moduleManager.minecraftBridge.playerSkinAccess.getObject(), 50.0F / floatValue);
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public float getFloat() {
    try {
      return 50.0F
          / this.memberAccessorBase.readFloat(
              super.moduleManager.minecraftBridge.playerSkinAccess.getObject());
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
      return 1.0F;
    }
  }
}
