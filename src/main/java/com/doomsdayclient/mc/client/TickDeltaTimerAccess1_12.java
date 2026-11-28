package com.doomsdayclient.mc.client;

import com.doomsdayclient.mapping.versions.FieldMappings_1_12_2;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MemberAccessorBase;

public class TickDeltaTimerAccess1_12 extends TickDeltaTimerAccess {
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
        moduleManager2.combatStateAdapter.findMemberAccessorBase(fieldMappings_1_12.mappedField17);
  }

  @Override
  public void setFloat(float floatValue) {
    this.memberAccessorBase.writeObject(
        super.moduleManager.minecraftBridge.playerSkinAccess.getObject(), 50.0F / floatValue);
  }

  @Override
  public float getFloat() {
    return 50.0F
        / this.memberAccessorBase.readFloat(
            super.moduleManager.minecraftBridge.playerSkinAccess.getObject());
  }
}
