package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSFC;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASSUC;
import net.minecraft.obf.MC_CLASScA;

public abstract class ModernBoundingBoxAccess extends BoundingBoxAccess {
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODHA();

  @Override
  public boolean supportsObject(Object value) {
    return value instanceof MC_CLASSFC;
  }

  @Override
  public boolean containsObject(Object value) {
    return value instanceof MC_CLASSGC;
  }

  @Override
  public boolean checkObject(Object value) {
    return value instanceof MC_CLASSHC;
  }

  @Override
  public boolean isValidObject(Object value) {
    return value instanceof MC_CLASSMB;
  }

  @Override
  public void setObject(Object object) {
    this.mcMA.MC_FIELDCA.MC_METHODnD((MC_CLASSIC) object);
  }

  @Override
  public void applyObject(Object interactionHand) {
    this.mcMA.MC_FIELDCA.MC_METHODnD((MC_CLASSIC) interactionHand);
  }

  @Override
  public boolean matchesObject2(Object value) {
    return value instanceof MC_CLASSJC;
  }

  @Override
  public int createInt(Object clientboundAnimatePacket) {
    if (clientboundAnimatePacket instanceof MC_CLASSKC) {
      int action;
      if ((action = ((MC_CLASSKC) clientboundAnimatePacket).MC_METHODoD()) == 0) {
        return 1;
      }

      if (action == 3) {
        return 2;
      }
    }

    return 0;
  }

  @Override
  public int lookupInt(Object clientboundAnimatePacket) {
    return ((MC_CLASSKC) clientboundAnimatePacket).MC_METHODpD();
  }

  @Override
  public void onObject(Object livingEntity) {
    MC_CLASSOA livingEntity2;
    (livingEntity2 = (MC_CLASSOA) livingEntity).MC_FIELDeB = false;
    livingEntity2.MC_FIELDfB = 0;
    livingEntity2.MC_FIELDgB = 0.0F;
    livingEntity2.MC_FIELDhB = 0.0F;
  }

  @Override
  public void writeObject(Object livingEntity) {
    ((MC_CLASSOA) livingEntity).MC_FIELDhB = ((MC_CLASSOA) livingEntity).MC_FIELDgB;
  }

  @Override
  public boolean matchesObject(Object entity) {
    return ((MC_CLASSDA) entity).MC_FIELDmB;
  }

  @Override
  public boolean matchesObject4(Object value) {
    return (value == MC_CLASSLC.MC_FIELDiB);
  }

  @Override
  public Object findObject(Object serverboundUseItemPacket) {
    return ((MC_CLASSMC) serverboundUseItemPacket).MC_METHODqD();
  }

  @Override
  public int getInt(Object serverboundUseItemPacket) {
    return ((MC_CLASSMC) serverboundUseItemPacket).MC_METHODrD();
  }

  @Override
  public float getFloat(Object serverboundUseItemPacket) {
    return ((MC_CLASSMC) serverboundUseItemPacket).MC_METHODsD();
  }

  @Override
  public float findFloat(Object serverboundUseItemPacket) {
    return ((MC_CLASSMC) serverboundUseItemPacket).MC_METHODtD();
  }

  @Override
  public Object parseObject(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSNC) serverboundUseItemOnPacket).MC_METHODuD();
  }

  @Override
  public Object createObject(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSNC) serverboundUseItemOnPacket).MC_METHODvD();
  }

  @Override
  public int findInt(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSNC) serverboundUseItemOnPacket).MC_METHODwD();
  }

  @Override
  public Object createObject(Object vecDeltaCodec, Object clientboundMoveEntityPacket) {
    MC_CLASSPC clientboundMoveEntityPacket2 = (MC_CLASSPC) clientboundMoveEntityPacket;
    return ((MC_CLASSQC) vecDeltaCodec)
        .MC_METHOD1D(
            clientboundMoveEntityPacket2.MC_METHODxD(),
            clientboundMoveEntityPacket2.MC_METHODyD(),
            clientboundMoveEntityPacket2.MC_METHODzD());
  }

  @Override
  public Object lookupObject(Object clientboundEntityPositionSyncPacket) {
    return ((MC_CLASSRC) clientboundEntityPositionSyncPacket).MC_METHOD2D().MC_METHOD3D();
  }

  @Override
  public float parseFloat(Object clientboundEntityPositionSyncPacket) {
    return ((MC_CLASSRC) clientboundEntityPositionSyncPacket).MC_METHOD2D().MC_METHOD4D();
  }

  @Override
  public float createFloat(Object clientboundEntityPositionSyncPacket) {
    return ((MC_CLASSRC) clientboundEntityPositionSyncPacket).MC_METHOD2D().MC_METHOD5D();
  }

  @Override
  public Object getObject(Object clientboundRemoveEntitiesPacket) {
    return ((MC_CLASSTC) clientboundRemoveEntitiesPacket).MC_METHOD6D();
  }

  @Override
  public int fromObject(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASSUC) clientboundLevelChunkWithLightPacket).MC_METHOD7D();
  }

  @Override
  public int parseInt(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASSUC) clientboundLevelChunkWithLightPacket).MC_METHOD8D();
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    if (!this.mcMA.MC_FIELDCA.MC_METHOD9D() && this.mcMA.MC_FIELDCA.MC_METHOD0D(booleanValue)) {
      this.mcMA.MC_FIELDCA.MC_METHODnD(MC_CLASSIC.MC_FIELDjB);
    }
  }

  @Override
  public void updateObject(Object interactionHand) {
    this.mcMA.MC_FIELDaA.MC_FIELDkB.MC_METHOD$D((MC_CLASSIC) interactionHand);
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASScA) object2).MC_METHOD_D();
  }

  @Override
  public boolean matchesObject3(Object window) {
    return ((MC_CLASScA) window).MC_METHODAE();
  }
}
