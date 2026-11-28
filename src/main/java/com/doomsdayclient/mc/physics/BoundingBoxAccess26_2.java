package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASS1D;
import net.minecraft.obf.MC_CLASS2D;
import net.minecraft.obf.MC_CLASS4D;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS6D;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSUD;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSqD;
import net.minecraft.obf.MC_CLASSrD;
import net.minecraft.obf.MC_CLASSsD;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASStD;
import net.minecraft.obf.MC_CLASSuD;
import net.minecraft.obf.MC_CLASSvD;
import net.minecraft.obf.MC_CLASSwD;
import net.minecraft.obf.MC_CLASSxD;
import net.minecraft.obf.MC_CLASSzD;
import org.joml.Quaternionfc;

public class BoundingBoxAccess26_2 extends BoundingBoxAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public boolean supportsObject(Object value) {
    return value instanceof MC_CLASSqD;
  }

  @Override
  public boolean containsObject(Object value) {
    return value instanceof MC_CLASSrD;
  }

  @Override
  public boolean checkObject(Object value) {
    return value instanceof MC_CLASSsD;
  }

  @Override
  public boolean isValidObject(Object value) {
    return value instanceof MC_CLASSUD;
  }

  @Override
  public void setObject(Object object) {
    this.mcAA.MC_FIELDWA.MC_METHODvD((MC_CLASStD) object);
  }

  @Override
  public void applyObject(Object interactionHand) {
    this.mcAA.MC_FIELDWA.MC_METHODvD((MC_CLASStD) interactionHand);
  }

  @Override
  public boolean matchesObject2(Object value) {
    return value instanceof MC_CLASSuD;
  }

  @Override
  public int createInt(Object clientboundAnimatePacket) {
    if (clientboundAnimatePacket instanceof MC_CLASSvD) {
      int action;
      if ((action = ((MC_CLASSvD) clientboundAnimatePacket).MC_METHODwD()) == 0) {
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
    return ((MC_CLASSvD) clientboundAnimatePacket).MC_METHODxD();
  }

  @Override
  public void onObject(Object livingEntity) {
    MC_CLASSeA livingEntity2;
    (livingEntity2 = (MC_CLASSeA) livingEntity).MC_FIELDTC = false;
    livingEntity2.MC_FIELDUC = 0;
    livingEntity2.MC_FIELDVC = 0.0F;
    livingEntity2.MC_FIELDWC = 0.0F;
  }

  @Override
  public void writeObject(Object livingEntity) {
    ((MC_CLASSeA) livingEntity).MC_FIELDWC = ((MC_CLASSeA) livingEntity).MC_FIELDVC;
  }

  @Override
  public boolean matchesObject(Object entity) {
    return ((MC_CLASSVA) entity).MC_FIELDBD;
  }

  @Override
  public boolean matchesObject4(Object value) {
    return (value == MC_CLASSwD.MC_FIELDXC);
  }

  @Override
  public Object findObject(Object serverboundUseItemPacket) {
    return ((MC_CLASSRC) serverboundUseItemPacket).MC_METHODyD();
  }

  @Override
  public int getInt(Object serverboundUseItemPacket) {
    return ((MC_CLASSRC) serverboundUseItemPacket).MC_METHODzD();
  }

  @Override
  public float getFloat(Object serverboundUseItemPacket) {
    return ((MC_CLASSRC) serverboundUseItemPacket).MC_METHOD1D();
  }

  @Override
  public float findFloat(Object serverboundUseItemPacket) {
    return ((MC_CLASSRC) serverboundUseItemPacket).MC_METHOD2D();
  }

  @Override
  public Object parseObject(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSxD) serverboundUseItemOnPacket).MC_METHOD3D();
  }

  @Override
  public Object createObject(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSxD) serverboundUseItemOnPacket).MC_METHOD4D();
  }

  @Override
  public int findInt(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSxD) serverboundUseItemOnPacket).MC_METHOD5D();
  }

  @Override
  public Object createObject(Object vecDeltaCodec, Object clientboundMoveEntityPacket) {
    MC_CLASSzD clientboundMoveEntityPacket2 = (MC_CLASSzD) clientboundMoveEntityPacket;
    return ((MC_CLASS1D) vecDeltaCodec)
        .MC_METHOD9D(
            clientboundMoveEntityPacket2.MC_METHOD6D(),
            clientboundMoveEntityPacket2.MC_METHOD7D(),
            clientboundMoveEntityPacket2.MC_METHOD8D());
  }

  @Override
  public Object lookupObject(Object clientboundEntityPositionSyncPacket) {
    return ((MC_CLASS2D) clientboundEntityPositionSyncPacket).MC_METHOD0D().MC_METHOD$D();
  }

  @Override
  public float parseFloat(Object clientboundEntityPositionSyncPacket) {
    return ((MC_CLASS2D) clientboundEntityPositionSyncPacket).MC_METHOD0D().MC_METHOD_D();
  }

  @Override
  public float createFloat(Object clientboundEntityPositionSyncPacket) {
    return ((MC_CLASS2D) clientboundEntityPositionSyncPacket).MC_METHOD0D().MC_METHODAE();
  }

  @Override
  public Object getObject(Object clientboundRemoveEntitiesPacket) {
    return ((MC_CLASS4D) clientboundRemoveEntitiesPacket).MC_METHODBE();
  }

  @Override
  public int fromObject(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASStB) clientboundLevelChunkWithLightPacket).MC_METHODCE();
  }

  @Override
  public int parseInt(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASStB) clientboundLevelChunkWithLightPacket).MC_METHODDE();
  }

  @Override
  public void applyObject(Object poseStack, Object quaternionfc) {
    ((MC_CLASSGA) poseStack).MC_METHODEE((Quaternionfc) quaternionfc);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    if (!this.mcAA.MC_FIELDWA.MC_METHODFE() && this.mcAA.MC_FIELDWA.MC_METHODGE(booleanValue)) {
      this.mcAA.MC_FIELDWA.MC_METHODvD(MC_CLASStD.MC_FIELDYC);
    }
  }

  @Override
  public void updateObject(Object interactionHand) {
    this.mcAA.MC_FIELDZC.MC_FIELDaC.MC_METHODHE((MC_CLASStD) interactionHand);
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASS5B) object2).MC_METHODIE();
  }

  @Override
  public boolean matchesObject3(Object window) {
    return ((MC_CLASS5B) window).MC_METHODJE();
  }

  @Override
  public void updateObject(Object blockPos, Object direction) {
    this.mcAA.MC_FIELDpB.MC_METHODKE((MC_CLASSMA) blockPos, (MC_CLASSaA) direction);
  }

  @Override
  public Object getObject() {
    return MC_CLASS6D.MC_METHODLE();
  }

  @Override
  public Object readObject() {
    return MC_CLASS6D.MC_METHODME();
  }

  @Override
  public Object buildObject() {
    return MC_CLASS6D.MC_METHODNE();
  }
}
