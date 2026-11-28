package com.doomsdayclient.mc.physics;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import net.minecraft.obf.MC_CLASS1H;
import net.minecraft.obf.MC_CLASS2H;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFD;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSSC;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSZD;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSfE;
import net.minecraft.obf.MC_CLASSoD;
import net.minecraft.obf.MC_CLASSpD;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSwH;
import net.minecraft.obf.MC_CLASSxD;
import net.minecraft.obf.MC_CLASSxH;
import net.minecraft.obf.MC_CLASSzD;
import net.minecraft.obf.MC_CLASSzH;
import org.joml.Quaternionfc;

public class BoundingBoxAccess26_3 extends BoundingBoxAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public boolean supportsObject(Object item) {
    MC_CLASS6C item2;
    return (!((item2 = (MC_CLASS6C) item) != MC_CLASSRD.MC_FIELD4F
        && item2 != MC_CLASSRD.MC_FIELD5F
        && item2 != MC_CLASSRD.MC_FIELDSH
        && item2 != MC_CLASSRD.MC_FIELD6F
        && item2 != MC_CLASSRD.MC_FIELDTH
        && item2 != MC_CLASSRD.MC_FIELDUH
        && item2 != MC_CLASSRD.MC_FIELDVH
        && !item2.MC_METHODXP().MC_METHODYP(MC_CLASSwH.MC_FIELDWH)));
  }

  @Override
  public boolean containsObject(Object item) {
    MC_CLASS6C item2;
    return (!((item2 = (MC_CLASS6C) item) != MC_CLASSRD.MC_FIELD7F
        && item2 != MC_CLASSRD.MC_FIELD9F
        && item2 != MC_CLASSRD.MC_FIELDXH
        && item2 != MC_CLASSRD.MC_FIELD0F
        && item2 != MC_CLASSRD.MC_FIELD8F
        && item2 != MC_CLASSRD.MC_FIELDYH
        && item2 != MC_CLASSRD.MC_FIELDZH
        && !item2.MC_METHODXP().MC_METHODYP(MC_CLASSwH.MC_FIELDaH)));
  }

  @Override
  public boolean checkObject(Object item) {
    MC_CLASS6C item2;
    return (!((item2 = (MC_CLASS6C) item) != MC_CLASSRD.MC_FIELDbH
        && item2 != MC_CLASSRD.MC_FIELDcH
        && item2 != MC_CLASSRD.MC_FIELDdH
        && item2 != MC_CLASSRD.MC_FIELDeH
        && item2 != MC_CLASSRD.MC_FIELDfH
        && item2 != MC_CLASSRD.MC_FIELDgH
        && item2 != MC_CLASSRD.MC_FIELDhH
        && !item2.MC_METHODXP().MC_METHODYP(MC_CLASSwH.MC_FIELDiH)));
  }

  @Override
  public boolean isValidObject(Object blockItem) {
    return (blockItem instanceof MC_CLASSfE
        && ((MC_CLASSfE) blockItem).MC_METHODTL() instanceof MC_CLASSxH);
  }

  @Override
  public void setObject(Object object) {
    MC_CLASSFD interactionHand = (MC_CLASSFD) object;
    this.mcAA.MC_FIELDWA.MC_METHODaP(
        interactionHand, this.mcAA.MC_FIELDWA.MC_METHODsC(interactionHand).MC_METHODZP(), false);
    if (interactionHand == MC_CLASSFD.MC_FIELDwB) {
      this.mcAA.MC_FIELDWA.MC_FIELD4A.MC_METHOD1B(MC_CLASSzH.MC_FIELDjH);
    }
  }

  @Override
  public void applyObject(Object interactionHand) {
    MC_CLASSFD interactionHand2 = (MC_CLASSFD) interactionHand;
    this.mcAA.MC_FIELDWA.MC_METHODaP(
        interactionHand2, this.mcAA.MC_FIELDWA.MC_METHODsC(interactionHand2).MC_METHODbP(), false);
  }

  @Override
  public boolean matchesObject2(Object value) {
    return value instanceof MC_CLASSzH;
  }

  @Override
  public int createInt(Object clientboundSwingAnimationPacket) {
    if (clientboundSwingAnimationPacket instanceof MC_CLASS1H) {
      return ((MC_CLASS1H) clientboundSwingAnimationPacket).MC_METHODcP() == MC_CLASSFD.MC_FIELDwB
          ? 1
          : 2;
    } else {
      return 0;
    }
  }

  @Override
  public int lookupInt(Object clientboundSwingAnimationPacket) {
    return ((MC_CLASS1H) clientboundSwingAnimationPacket).MC_METHODdP();
  }

  @Override
  public boolean matchesObject5(Object value) {
    return value instanceof MC_CLASS1H;
  }

  @Override
  public void onObject(Object value) {
    value = ClientSessionStateAdapter.memberAccessorBase73.readObject(value);
    ClientSessionStateAdapter.memberAccessorBase74.writeObject(value, null);
    ClientSessionStateAdapter.memberAccessorBase75.writeObject(value, 0);
    ClientSessionStateAdapter.memberAccessorBase76.writeObject(value, 0.0F);
    ClientSessionStateAdapter.memberAccessorBase77.writeObject(value, 0.0F);
  }

  @Override
  public void writeObject(Object value) {
    value = ClientSessionStateAdapter.memberAccessorBase73.readObject(value);
    ClientSessionStateAdapter.memberAccessorBase76.writeObject(
        value, ClientSessionStateAdapter.memberAccessorBase77.readFloat(value));
  }

  @Override
  public boolean matchesObject(Object entity) {
    return ((MC_CLASSVA) entity).MC_FIELD5I;
  }

  @Override
  public boolean matchesObject4(Object value) {
    return (value == MC_CLASS2H.MC_FIELDkH);
  }

  @Override
  public Object findObject(Object serverboundUseItemPacket) {
    return ((MC_CLASSSC) serverboundUseItemPacket).MC_METHODeP();
  }

  @Override
  public int getInt(Object serverboundUseItemPacket) {
    return ((MC_CLASSSC) serverboundUseItemPacket).MC_METHODfP();
  }

  @Override
  public float getFloat(Object serverboundUseItemPacket) {
    return ((MC_CLASSSC) serverboundUseItemPacket).MC_METHODgP();
  }

  @Override
  public float findFloat(Object serverboundUseItemPacket) {
    return ((MC_CLASSSC) serverboundUseItemPacket).MC_METHODhP();
  }

  @Override
  public Object parseObject(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSZD) serverboundUseItemOnPacket).MC_METHODiP();
  }

  @Override
  public Object createObject(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSZD) serverboundUseItemOnPacket).MC_METHODjP();
  }

  @Override
  public int findInt(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSZD) serverboundUseItemOnPacket).MC_METHODkP();
  }

  @Override
  public Object createObject(Object vecDeltaCodec, Object clientboundMoveEntityPacket) {
    return ((MC_CLASSoD) clientboundMoveEntityPacket)
        .MC_METHODlP().MC_METHODmP((MC_CLASSpD) vecDeltaCodec).MC_METHODnP();
  }

  @Override
  public Object lookupObject(Object clientboundEntityPositionSyncPacket) {
    return ((MC_CLASSxD) clientboundEntityPositionSyncPacket).MC_METHODoP().MC_METHODnP();
  }

  @Override
  public float parseFloat(Object clientboundEntityPositionSyncPacket) {
    return ((MC_CLASSxD) clientboundEntityPositionSyncPacket).MC_METHODpP();
  }

  @Override
  public float createFloat(Object clientboundEntityPositionSyncPacket) {
    return ((MC_CLASSxD) clientboundEntityPositionSyncPacket).MC_METHODqP();
  }

  @Override
  public Object getObject(Object clientboundRemoveEntitiesPacket) {
    return ((MC_CLASSzD) clientboundRemoveEntitiesPacket).MC_METHODrP();
  }

  @Override
  public int fromObject(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASSuB) clientboundLevelChunkWithLightPacket).MC_METHODUP();
  }

  @Override
  public int parseInt(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASSuB) clientboundLevelChunkWithLightPacket).MC_METHODVP();
  }

  @Override
  public void applyObject(Object poseStack, Object quaternionfc) {
    ((MC_CLASSGA) poseStack).MC_METHODWP((Quaternionfc) quaternionfc);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    if (!this.mcAA.MC_FIELDWA.MC_METHODdF()) {
      this.mcAA.MC_FIELDvB.MC_METHODSP(this.mcAA.MC_FIELDWA, booleanValue);
    }
  }

  @Override
  public void updateObject(Object interactionHand) {
    this.mcAA.MC_FIELDWA.MC_METHODTP((MC_CLASSFD) interactionHand);
  }

  @Override
  public void setObject2(Object object2) {
    this.mcAA
        .MC_FIELDxB
        .MC_METHODQP()
        .MC_METHODRP(!(Boolean) this.mcAA.MC_FIELDxB.MC_METHODQP().MC_METHODpG());
  }

  @Override
  public boolean matchesObject3(Object value) {
    return (Boolean) this.mcAA.MC_FIELDxB.MC_METHODQP().MC_METHODpG();
  }

  @Override
  public void updateObject(Object blockPos, Object direction) {
    this.mcAA.MC_FIELDiB.MC_METHODPP((MC_CLASSMA) blockPos, (MC_CLASSaA) direction, false);
  }
}
