package com.doomsdayclient.mc.client;

import com.doomsdayclient.mapping.versions.FieldMappings_1_8_9;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MemberAccessorBase;

public class TickDeltaTimerAccess1_8_9 extends TickDeltaTimerAccess {
  public MemberAccessorBase memberAccessorBase;

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    FieldMappings_1_8_9 fieldMappings_1_8_ =
        moduleManager2
            .doomsDay
            .bootstrapContext
            .getMappingRegistry()
            .fieldMappingTable
            .getFieldMappings_1_8_();
    this.memberAccessorBase =
        moduleManager2.combatStateAdapter.findMemberAccessorBase(fieldMappings_1_8_.mappedField);
  }

  @Override
  public void setFloat(float floatValue) {
    this.memberAccessorBase.writeObject(
        super.moduleManager.minecraftBridge.playerSkinAccess.getObject(), floatValue);
  }

  @Override
  public float getFloat() {
    return this.memberAccessorBase.readFloat(
        super.moduleManager.minecraftBridge.playerSkinAccess.getObject());
  }
}
