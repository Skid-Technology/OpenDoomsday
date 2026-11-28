package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSRD;

public class EntityBoundsHelper1_21 extends EntityBoundsHelper {
  @Override
  public float getFloat(Object serverboundUseItemPacket) {
    return ((MC_CLASSRD) serverboundUseItemPacket).MC_METHODeH();
  }

  @Override
  public float findFloat(Object serverboundUseItemPacket) {
    return ((MC_CLASSRD) serverboundUseItemPacket).MC_METHODfH();
  }
}
