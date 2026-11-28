package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSyC;
import net.minecraft.obf.MC_CLASSzC;

public class MutableBoundingBoxAccess1_19 extends MutableBoundingBoxAccess {
  private MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();

  @Override
  public int getInt(Object serverboundUseItemPacket) {
    return ((MC_CLASSzC) serverboundUseItemPacket).MC_METHODjH();
  }

  @Override
  public int findInt(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSyC) serverboundUseItemOnPacket).MC_METHODiH();
  }

  @Override
  public Object createObject(Object vecDeltaCodec, Object clientboundMoveEntityPacket) {
    MC_CLASS7C clientboundMoveEntityPacket2 = (MC_CLASS7C) clientboundMoveEntityPacket;
    return ((MC_CLASS8C) vecDeltaCodec)
        .MC_METHODvH(
            clientboundMoveEntityPacket2.MC_METHODsH(),
            clientboundMoveEntityPacket2.MC_METHODtH(),
            clientboundMoveEntityPacket2.MC_METHODuH());
  }
}
