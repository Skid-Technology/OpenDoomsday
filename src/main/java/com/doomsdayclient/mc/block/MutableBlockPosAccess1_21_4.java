package com.doomsdayclient.mc.block;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSSC;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSbC;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdC;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSqB;

public class MutableBlockPosAccess1_21_4 extends MutableBlockPosAccess {
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();
  private final MutableBlockPosAccessAdapter1_21_4 mutableBlockPosAccessAdapt =
      new MutableBlockPosAccessAdapter1_21_4();

  @Override
  public void setFloat(float floatValue) {
    this.mcIA.MC_FIELDTA.MC_METHODSG(floatValue);
  }

  @Override
  public void applyObject(Object clientLevelData, boolean flag) {
    ((MC_CLASSaC) clientLevelData).MC_METHODTG(flag);
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASSNA position = this.mcIA.MC_METHODSB().MC_FIELDbC.MC_METHODNB();
    Object outlineBuffer2 = this.mcIA.MC_METHOD_A().MC_METHODAB();
    if (this.mcIA.MC_FIELDCA.MC_METHODDG()) {
      MC_CLASSTC outlineBuffer = this.mcIA.MC_METHOD_A().MC_METHODEG();
      outlineBuffer2 = outlineBuffer;
      int teamColor;
      int intValue = (teamColor = this.mcIA.MC_FIELDCA.MC_METHODFG()) >> 16 & 0xFF;
      int intValue2 = teamColor >> 8 & 0xFF;
      teamColor &= 255;
      outlineBuffer.MC_METHODGG(intValue, intValue2, teamColor, 255);
    }

    this.applyMcLA(
        this.mcIA.MC_FIELDCA,
        position.MC_FIELDEA,
        position.MC_FIELDFA,
        position.MC_FIELDGA,
        floatValue,
        (MC_CLASScA) poseStack,
        (MC_CLASSeB) outlineBuffer2);
    this.mcIA.MC_METHOD_A().MC_METHODAB().MC_METHODIB();
  }

  private void applyMcLA(
      MC_CLASSLA entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      MC_CLASScA poseStack,
      MC_CLASSeB multiBufferSource) {
    double doubleValue4 =
        MC_CLASSnA.MC_METHODHG(floatValue, entity.MC_FIELDcC, entity.MC_METHODOB());
    double doubleValue5 =
        MC_CLASSnA.MC_METHODHG(floatValue, entity.MC_FIELDdC, entity.MC_METHODPB());
    double doubleValue6 =
        MC_CLASSnA.MC_METHODHG(floatValue, entity.MC_FIELDeC, entity.MC_METHODQB());
    this.mcIA
        .MC_METHODSB()
        .MC_METHODCG(
            entity,
            doubleValue4 - doubleValue,
            doubleValue5 - doubleValue2,
            doubleValue6 - doubleValue3,
            floatValue,
            poseStack,
            multiBufferSource,
            this.mcIA.MC_METHODSB().MC_METHODdB(entity, floatValue));
  }

  @Override
  public Object parseObject(Object entity) {
    return MC_CLASSPB.MC_METHODlC((MC_CLASSLA) entity);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.mcIA.MC_METHODSB().MC_METHODTB(booleanValue);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSLA) entity).MC_FIELDzA;
  }

  @Override
  public void updateObject(Object entity, float fallDistance) {
    ((MC_CLASSLA) entity).MC_FIELDzA = fallDistance;
  }

  @Override
  public boolean containsObject(Object value) {
    return (!(!(value instanceof MC_CLASSQB) && !(value instanceof MC_CLASSRB)));
  }

  @Override
  public int createInt(ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    this.mcIA
        .MC_METHODmC()
        .MC_METHODnC(
            this.mutableBlockPosAccessAdapt,
            (MC_CLASS6A) itemStack,
            MC_CLASSTB.MC_FIELD1A,
            false,
            this.mcIA.MC_FIELDBA,
            this.mcIA.MC_FIELDCA,
            0);
    int[] ints;
    return (ints = this.mutableBlockPosAccessAdapt.getMutableBlockPosAcc().ints).length == 0
        ? -1
        : ints[0];
  }

  @Override
  public Object createObject(
      ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    this.mcIA
        .MC_METHODmC()
        .MC_METHODnC(
            this.mutableBlockPosAccessAdapt,
            (MC_CLASS6A) itemStack,
            MC_CLASSTB.MC_FIELD1A,
            false,
            this.mcIA.MC_FIELDBA,
            this.mcIA.MC_FIELDCA,
            0);
    return this.mutableBlockPosAccessAdapt.getMutableBlockPosAcc().mcAA;
  }

  @Override
  public boolean matchesClientSessionState(
      ClientSessionStateAdapter clientSessionStateAdapter, Object bakedModel, Object value) {
    return ((bakedModel instanceof MC_CLASSAA) && (((MC_CLASSAA) bakedModel).MC_METHODoC()));
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASSWB) object).MC_METHODpC(this.mcIA.MC_FIELDCA, this);
  }

  @Override
  public void run() {}

  @Override
  public boolean matchesObject(Object value) {
    return (value == MC_CLASSXB.MC_FIELD2A);
  }

  @Override
  public boolean supportsObject(Object item) {
    if (item instanceof MC_CLASS6A) {
      item = ((MC_CLASS6A) item).MC_METHODoB();
    }

    return item instanceof MC_CLASSQB;
  }

  @Override
  public boolean isValid() {
    return this.mcIA.MC_METHODSB().MC_METHOD9F();
  }

  @Override
  public Object fromObject(Object clientboundAddEntityPacket) {
    MC_CLASSQC clientboundAddEntityPacket2 = (MC_CLASSQC) clientboundAddEntityPacket;
    return new MC_CLASSNA(
        clientboundAddEntityPacket2.MC_METHOD0F(),
        clientboundAddEntityPacket2.MC_METHOD$F(),
        clientboundAddEntityPacket2.MC_METHOD_F());
  }

  @Override
  public void applyObject(Object blockPos, Object direction) {
    this.mcIA.MC_FIELDWC.MC_METHODAG((MC_CLASSAC) blockPos, (MC_CLASSIC) direction);
  }

  @Override
  public float createFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASS0A abstractClientPlayer2 = (MC_CLASS0A) abstractClientPlayer;
    return MC_CLASSnA.MC_METHODRB(
        floatValue, abstractClientPlayer2.MC_FIELDXC, abstractClientPlayer2.MC_FIELDYC);
  }

  @Override
  public float computeFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASS0A abstractClientPlayer2;
    float difference =
        (abstractClientPlayer2 = (MC_CLASS0A) abstractClientPlayer).MC_FIELDZC
            - abstractClientPlayer2.MC_FIELDaC;
    return -(abstractClientPlayer2.MC_FIELDZC + difference * floatValue);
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
    MC_CLASSSC.MC_METHODBG(
        (MC_CLASScA) poseStack,
        (MC_CLASSMB) vertexConsumer,
        (MC_CLASSaA) aabb,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4);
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
    this.mcIA
        .MC_METHODSB()
        .MC_METHODCG(
            (MC_CLASSLA) entity,
            x,
            y,
            z,
            floatValue2,
            (MC_CLASScA) poseStack,
            (MC_CLASSeB) multiBufferSource,
            intValue);
  }

  @Override
  public Object getObject2() {
    return MC_CLASSiA.MC_METHODIG();
  }

  @Override
  public boolean isActive() {
    return this.mcIA.MC_FIELDBA.MC_METHODJG().MC_METHODKG();
  }

  @Override
  public Object buildObject() {
    return MC_CLASSiA.MC_METHODHB();
  }

  @Override
  public Object createObject() {
    return MC_CLASSiA.MC_METHODGB();
  }

  @Override
  public Object computeObject() {
    return MC_CLASSiA.MC_METHODFB();
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSiA.MC_METHODCB((MC_CLASSgA) resourceLocation);
  }

  @Override
  public int getInt(Object chunkPos) {
    return ((MC_CLASSbC) chunkPos).MC_FIELDkC;
  }

  @Override
  public int findInt(Object chunkPos) {
    return ((MC_CLASSbC) chunkPos).MC_FIELDlC;
  }

  @Override
  public void execute() {
    this.mcIA.MC_FIELDCA.MC_METHODUG(MC_CLASSdC.MC_FIELDmC, 0.014);
    double doubleValue = isReady() ? 0.007 : 0.0023333333333333335;
    this.mcIA.MC_FIELDCA.MC_METHODUG(MC_CLASSdC.MC_FIELDnC, doubleValue);
  }

  @Override
  public Object readObject() {
    return MC_CLASSjA.MC_METHODqB();
  }

  @Override
  public Object getObject() {
    return MC_CLASSjA.MC_METHODpB();
  }

  @Override
  public void applyLong(long longValue, int intValue, boolean flag) {
    this.mcIA.MC_FIELDBA.MC_METHODVG(longValue, intValue, true);
  }

  @Override
  public Object findObject(Object itemStack) {
    MC_CLASS6A itemStack2;
    (itemStack2 = ((MC_CLASS6A) itemStack).MC_METHODbG()).MC_METHODcG(MC_CLASSqB.MC_FIELDoC);
    return itemStack2;
  }
}
