package com.doomsdayclient.mc.client;

import com.doomsdayclient.mapping.versions.FieldMappings_1_10_2;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MemberAccessorBase;

public class TickDeltaTimerAccess1_10 extends TickDeltaTimerAccess {
  public MemberAccessorBase memberAccessorBase;

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    FieldMappings_1_10_2 fieldMappings_1_10 =
        moduleManager2
            .doomsDay
            .bootstrapContext
            .buildMappingRegistry()
            .fieldMappingTable
            .getFieldMappings_1_10();
    this.memberAccessorBase =
        moduleManager2.combatStateAdapter.findMemberAccessorBase(fieldMappings_1_10.mappedField);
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
