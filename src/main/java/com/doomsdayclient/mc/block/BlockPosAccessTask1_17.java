package com.doomsdayclient.mc.block;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASS1C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSnC;
import net.minecraft.obf.MC_CLASSpC;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSyA;

public class BlockPosAccessTask1_17 extends BlockPosAccess implements Runnable {
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  public MC_CLASSgB mcgB;
  public MC_CLASShB mchB;

  @Override
  public void applyObject(Object clientLevelData, boolean flag) {
    ((MC_CLASS1C) clientLevelData).MC_METHODjG(flag);
  }

  @Override
  public void setFloat(float floatValue) {
    this.mcLA.MC_FIELD9A.MC_METHODXG(floatValue);
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASSwA position = this.mcLA.MC_METHODxB().MC_FIELDYC.MC_METHODtC();
    Object outlineBuffer2 = this.mcLA.MC_METHODAC().MC_METHODBC();
    if (this.mcLA.MC_FIELDLA.MC_METHODJG()) {
      MC_CLASSpC outlineBuffer = this.mcLA.MC_METHODAC().MC_METHODKG();
      outlineBuffer2 = outlineBuffer;
      int teamColor;
      int intValue = (teamColor = this.mcLA.MC_FIELDLA.MC_METHODLG()) >> 16 & 0xFF;
      int intValue2 = teamColor >> 8 & 0xFF;
      teamColor &= 255;
      outlineBuffer.MC_METHODMG(intValue, intValue2, teamColor, 255);
    }

    this.applyMcrA(
        this.mcLA.MC_FIELDLA,
        position.MC_FIELDgA,
        position.MC_FIELDhA,
        position.MC_FIELDiA,
        floatValue,
        (MC_CLASSBB) poseStack,
        (MC_CLASSOB) outlineBuffer2);
    this.mcLA.MC_METHODAC().MC_METHODBC().MC_METHODpC();
  }

  private void applyMcrA(
      MC_CLASSrA entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      MC_CLASSBB poseStack,
      MC_CLASSOB multiBufferSource) {
    double doubleValue4 =
        MC_CLASSvB.MC_METHODNG(floatValue, entity.MC_FIELDZC, entity.MC_METHODuC());
    double doubleValue5 =
        MC_CLASSvB.MC_METHODNG(floatValue, entity.MC_FIELDaC, entity.MC_METHODvC());
    double doubleValue6 =
        MC_CLASSvB.MC_METHODNG(floatValue, entity.MC_FIELDbC, entity.MC_METHODwC());
    float floatValue2 = MC_CLASSvB.MC_METHODxC(floatValue, entity.MC_FIELDJB, entity.MC_METHOD4B());
    this.mcLA
        .MC_METHODxB()
        .MC_METHODyB(
            entity,
            doubleValue4 - doubleValue,
            doubleValue5 - doubleValue2,
            doubleValue6 - doubleValue3,
            floatValue2,
            floatValue,
            poseStack,
            multiBufferSource,
            this.mcLA.MC_METHODxB().MC_METHOD9C(entity, floatValue));
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.mcLA.MC_METHODxB().MC_METHODyC(booleanValue);
  }

  @Override
  public boolean containsObject(Object value) {
    return value instanceof MC_CLASS3A;
  }

  @Override
  public void updateObject(Object entity, float fallDistance) {
    ((MC_CLASSrA) entity).MC_FIELD9B = fallDistance;
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSrA) entity).MC_FIELD9B;
  }

  @Override
  public void applyObject(Object renderSection, int intValue, int intValue2, int intValue3) {
    ((MC_CLASSMB) renderSection).MC_METHODwB(intValue, intValue2, intValue3);
  }

  @Override
  public Object parseObject(Object entity) {
    return new MC_CLASSuA((MC_CLASSrA) entity);
  }

  @Override
  public boolean isValidObject(Object interactionResult) {
    MC_CLASSeA interactionResult2;
    return ((interactionResult2 = (MC_CLASSeA) interactionResult).MC_METHODRC()
        && interactionResult2.MC_METHODDB());
  }

  @Override
  public void applyObject(
      Object poseStack,
      Object vertexConsumer,
      Object aabb,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    MC_CLASSDA.MC_METHODEB(
        (MC_CLASSBB) poseStack,
        (MC_CLASSCB) vertexConsumer,
        (MC_CLASSDB) aabb,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4);
  }

  @Override
  public Object createObject(boolean flag, boolean flag2) {
    return new MC_CLASSxA(flag);
  }

  @Override
  public Object createObject(float floatValue, float floatValue2, boolean flag, boolean flag2) {
    return new MC_CLASSEB(floatValue, floatValue2, flag);
  }

  @Override
  public Object createObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      boolean flag,
      boolean flag2) {
    return new MC_CLASSFB(doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, flag);
  }

  @Override
  public Object createObject(
      double doubleValue, double doubleValue2, double doubleValue3, boolean flag, boolean flag2) {
    return new MC_CLASSyA(doubleValue, doubleValue2, doubleValue3, flag);
  }

  @Override
  public boolean checkObject(Object value) {
    return (value == MC_CLASSeA.MC_FIELDNA);
  }

  @Override
  public double getDouble(Object clientboundExplodePacket) {
    return ((MC_CLASSBA) clientboundExplodePacket).MC_METHODPB();
  }

  @Override
  public double findDouble(Object clientboundExplodePacket) {
    return ((MC_CLASSBA) clientboundExplodePacket).MC_METHODQB();
  }

  @Override
  public void applyObject(
      Object entity,
      double x,
      double y,
      double z,
      float floatValue,
      float floatValue2,
      Object poseStack,
      Object multiBufferSource,
      int intValue) {
    this.mcLA
        .MC_METHODxB()
        .MC_METHODyB(
            (MC_CLASSrA) entity,
            x,
            y,
            z,
            floatValue,
            floatValue2,
            (MC_CLASSBB) poseStack,
            (MC_CLASSOB) multiBufferSource,
            intValue);
  }

  @Override
  public Object getObject5() {
    return MC_CLASSQB.MC_FIELD7A;
  }

  @Override
  public float parseFloat(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODUA();
    }

    return ((MC_CLASSVA) item).MC_METHOD6B();
  }

  @Override
  public float findFloat(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODUA();
    }

    return ((MC_CLASSVA) item).MC_METHOD7B();
  }

  @Override
  public Object createObject(
      Object abstractMinecart, double doubleValue, double doubleValue2, double doubleValue3) {
    return ((MC_CLASSYB) abstractMinecart).MC_METHODEC(doubleValue, doubleValue2, doubleValue3);
  }

  @Override
  public Object createObject(
      Object abstractMinecart,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue) {
    return ((MC_CLASSYB) abstractMinecart)
        .MC_METHODFC(doubleValue, doubleValue2, doubleValue3, floatValue);
  }

  @Override
  public Object lookupObject(Object clientboundTeleportEntityPacket) {
    MC_CLASSJB clientboundTeleportEntityPacket2 = (MC_CLASSJB) clientboundTeleportEntityPacket;
    return new MC_CLASSwA(
        clientboundTeleportEntityPacket2.MC_METHODUB(),
        clientboundTeleportEntityPacket2.MC_METHODVB(),
        clientboundTeleportEntityPacket2.MC_METHODWB());
  }

  @Override
  public Object createObject(Object clientboundTeleportEntityPacket) {
    MC_CLASSJB clientboundTeleportEntityPacket2;
    float quotient =
        (clientboundTeleportEntityPacket2 = (MC_CLASSJB) clientboundTeleportEntityPacket)
                .MC_METHODZB()
            * 360
            / 256.0F;
    float quotient2 = clientboundTeleportEntityPacket2.MC_METHODaB() * 360 / 256.0F;
    return new MC_CLASScB(quotient2, quotient);
  }

  @Override
  public int createInt(ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    if (this.mcgB != this.mcLA.MC_METHODNC()
        && clientSessionStateAdapter.memberAccessorBase42 != null) {
      this.mchB =
          (MC_CLASShB)
              clientSessionStateAdapter.memberAccessorBase42.readObject(this.mcLA.MC_METHODNC());
      this.mcgB = this.mcLA.MC_METHODNC();
    }

    return this.mchB == null ? -1 : this.mchB.MC_METHODOC((MC_CLASSaA) itemStack, 0);
  }

  @Override
  public Object createObject(
      ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    return this.mcLA
        .MC_METHODNC()
        .MC_METHODPC((MC_CLASSaA) itemStack, this.mcLA.MC_FIELDIA, this.mcLA.MC_FIELDLA, 0);
  }

  @Override
  public boolean matchesClientSessionState(
      ClientSessionStateAdapter clientSessionStateAdapter, Object bakedModel, Object value) {
    return ((MC_CLASSiB) bakedModel).MC_METHODQC();
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASSLC) object).MC_METHOD4E(this.mcLA.MC_FIELDLA, this);
  }

  @Override
  public void run() {}

  @Override
  public boolean matchesObject(Object value) {
    return (value == MC_CLASSMC.MC_FIELD0B);
  }

  @Override
  public boolean supportsObject(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODUA();
    }

    return item instanceof MC_CLASSVA;
  }

  @Override
  public boolean isValid() {
    return this.mcLA.MC_METHODxB().MC_METHODEG();
  }

  @Override
  public Object fromObject(Object clientboundAddEntityPacket) {
    MC_CLASSnC clientboundAddEntityPacket2 = (MC_CLASSnC) clientboundAddEntityPacket;
    return new MC_CLASSwA(
        clientboundAddEntityPacket2.MC_METHODFG(),
        clientboundAddEntityPacket2.MC_METHODGG(),
        clientboundAddEntityPacket2.MC_METHODHG());
  }

  @Override
  public void applyObject(Object blockPos, Object direction) {
    this.mcLA.MC_FIELDTC.MC_METHODIG((MC_CLASSIA) blockPos, (MC_CLASSJA) direction);
  }

  @Override
  public float createFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASS0B abstractClientPlayer2 = (MC_CLASS0B) abstractClientPlayer;
    return MC_CLASSvB.MC_METHODxC(
        floatValue, abstractClientPlayer2.MC_FIELDUC, abstractClientPlayer2.MC_FIELDVC);
  }

  @Override
  public float computeFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASS0B abstractClientPlayer2;
    float difference =
        (abstractClientPlayer2 = (MC_CLASS0B) abstractClientPlayer).MC_FIELDWC
            - abstractClientPlayer2.MC_FIELDXC;
    return -(abstractClientPlayer2.MC_FIELDWC + difference * floatValue);
  }

  @Override
  public Object getObject2() {
    return MC_CLASSWB.MC_METHODOG();
  }

  @Override
  public boolean isActive() {
    return this.mcLA.MC_FIELDIA.MC_METHODPG().MC_METHODQG();
  }

  @Override
  public Object buildObject() {
    return MC_CLASSWB.MC_METHODoC();
  }

  @Override
  public Object createObject() {
    return MC_CLASSWB.MC_METHODnC();
  }

  @Override
  public Object computeObject() {
    return MC_CLASSWB.MC_METHODmC();
  }

  @Override
  public int getInt(Object chunkPos) {
    return ((MC_CLASS2C) chunkPos).MC_FIELDjC;
  }

  @Override
  public Object readObject() {
    return MC_CLASSXB.MC_METHODHD();
  }

  @Override
  public Object getObject() {
    return MC_CLASSXB.MC_METHODGD();
  }

  @Override
  public int findInt(Object chunkPos) {
    return ((MC_CLASS2C) chunkPos).MC_FIELDkC;
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSWB.MC_METHODkC((MC_CLASSOA) resourceLocation);
  }

  @Override
  public void execute() {}

  @Override
  public void applyLong(long longValue, int intValue, boolean flag) {
    this.mcLA.MC_FIELDIA.MC_METHOD4A(intValue);
  }

  @Override
  public Object findObject(Object value) {
    return value;
  }
}
