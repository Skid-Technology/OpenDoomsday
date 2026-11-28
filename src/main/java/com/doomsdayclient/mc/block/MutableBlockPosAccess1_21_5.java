package com.doomsdayclient.mc.block;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSbC;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSxA;

public class MutableBlockPosAccess1_21_5 extends MutableBlockPosAccess {
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODPA();
  public static final MC_CLASSJB[] MC_JBS =
      new MC_CLASSJB[] {
        MC_CLASSLB.MC_FIELDWB,
        MC_CLASSLB.MC_FIELDXB,
        MC_CLASSLB.MC_FIELDYB,
        MC_CLASSLB.MC_FIELDZB,
        MC_CLASSLB.MC_FIELDaB,
        MC_CLASSLB.MC_FIELDbB,
        MC_CLASSLB.MC_FIELDcB,
        MC_CLASSLB.MC_FIELDdB,
        MC_CLASSLB.MC_FIELDeB,
        MC_CLASSLB.MC_FIELDfB,
        MC_CLASSLB.MC_FIELDgB,
        MC_CLASSLB.MC_FIELDhB,
        MC_CLASSLB.MC_FIELDiB,
        MC_CLASSLB.MC_FIELDjB,
        MC_CLASSLB.MC_FIELDkB,
        MC_CLASSLB.MC_FIELDlB,
        MC_CLASSLB.MC_FIELDmB,
        MC_CLASSLB.MC_FIELDnB,
        MC_CLASSLB.MC_FIELDoB,
        MC_CLASSLB.MC_FIELDpB,
        MC_CLASSLB.MC_FIELDqB,
        MC_CLASSLB.MC_FIELDrB,
        MC_CLASSLB.MC_FIELDsB,
        MC_CLASSLB.MC_FIELDtB
      };
  private final MutableBlockPosAccessAdapter1_21_5 mutableBlockPosAccessAdapt =
      new MutableBlockPosAccessAdapter1_21_5();

  @Override
  public void applyObject(Object clientLevelData, boolean flag) {
    ((MC_CLASSYC) clientLevelData).MC_METHOD3F(flag);
  }

  @Override
  public void setFloat(float floatValue) {
    this.mcMA.MC_FIELDcC.MC_METHOD2F(floatValue);
  }

  @Override
  public Object getObject3() {
    return ((MC_CLASSlA) MC_CLASSKA.MC_METHODRA()).MC_METHODkB();
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASSvA position = this.mcMA.MC_METHODfE().MC_FIELDBD.MC_METHODZE();
    Object outlineBuffer2 = this.mcMA.MC_METHOD5D().MC_METHOD6D();
    if (this.mcMA.MC_FIELDaA.MC_METHODlF()) {
      MC_CLASSRC outlineBuffer = this.mcMA.MC_METHOD5D().MC_METHODmF();
      outlineBuffer2 = outlineBuffer;
      int teamColor;
      int intValue = (teamColor = this.mcMA.MC_FIELDaA.MC_METHODnF()) >> 16 & 0xFF;
      int intValue2 = teamColor >> 8 & 0xFF;
      teamColor &= 255;
      outlineBuffer.MC_METHODoF(intValue, intValue2, teamColor, 255);
    }

    this.applyMceA(
        this.mcMA.MC_FIELDaA,
        position.MC_FIELDgA,
        position.MC_FIELDhA,
        position.MC_FIELDiA,
        floatValue,
        (MC_CLASSAB) poseStack,
        (MC_CLASSDC) outlineBuffer2);
    this.mcMA.MC_METHOD5D().MC_METHOD6D().MC_METHODVE();
  }

  private void applyMceA(
      MC_CLASSeA entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      MC_CLASSAB poseStack,
      MC_CLASSDC multiBufferSource) {
    double doubleValue4 =
        MC_CLASSTA.MC_METHODpF(floatValue, entity.MC_FIELDCD, entity.MC_METHODaE());
    double doubleValue5 =
        MC_CLASSTA.MC_METHODpF(floatValue, entity.MC_FIELDDD, entity.MC_METHODbE());
    double doubleValue6 =
        MC_CLASSTA.MC_METHODpF(floatValue, entity.MC_FIELDED, entity.MC_METHODcE());
    this.mcMA
        .MC_METHODfE()
        .MC_METHODPF(
            entity,
            doubleValue4 - doubleValue,
            doubleValue5 - doubleValue2,
            doubleValue6 - doubleValue3,
            floatValue,
            poseStack,
            multiBufferSource,
            this.mcMA.MC_METHODfE().MC_METHODqE(entity, floatValue));
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.mcMA.MC_METHODfE().MC_METHODgE(booleanValue);
  }

  @Override
  public Object parseObject(Object entity) {
    return MC_CLASSEC.MC_METHODFF((MC_CLASSeA) entity);
  }

  @Override
  public float getFloat(Object entity) {
    return (float) ((MC_CLASSeA) entity).MC_FIELDzC;
  }

  @Override
  public void updateObject(Object entity, float fallDistance) {
    ((MC_CLASSeA) entity).MC_FIELDzC = fallDistance;
  }

  @Override
  public int createInt(ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    this.mcMA
        .MC_METHODGF()
        .MC_METHODHF(
            this.mutableBlockPosAccessAdapt,
            (MC_CLASSIB) itemStack,
            MC_CLASSGC.MC_FIELD1C,
            this.mcMA.MC_FIELDYA,
            this.mcMA.MC_FIELDaA,
            0);
    int[] ints;
    return (ints = this.mutableBlockPosAccessAdapt.getMutableBlockPosAcc().ints).length == 0
        ? -1
        : ints[0];
  }

  @Override
  public Object createObject(
      ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    Object value;
    return (value = ((MC_CLASSIB) itemStack).MC_METHODkD(MC_CLASSVB.MC_FIELD2C)) == null
            && (value = ((MC_CLASSIB) itemStack).MC_METHODkD(MC_CLASSVB.MC_FIELD3C)) == null
        ? ((MC_CLASSIB) itemStack).MC_METHODfD()
        : value;
  }

  @Override
  public boolean matchesClientSessionState(
      ClientSessionStateAdapter clientSessionStateAdapter, Object value, Object value2) {
    return false;
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSIB) {
      item = ((MC_CLASSIB) item).MC_METHODfD();
    }

    return (!(item != MC_CLASSLB.MC_FIELDKB
        && item != MC_CLASSLB.MC_FIELDLB
        && item != MC_CLASSLB.MC_FIELDMB
        && item != MC_CLASSLB.MC_FIELDPB
        && item != MC_CLASSLB.MC_FIELDNB
        && item != MC_CLASSLB.MC_FIELDOB));
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASShB) object).MC_METHODIF();
  }

  @Override
  public boolean matchesObject(Object value) {
    return (!(value != MC_CLASSJC.MC_FIELD4C && value != MC_CLASSJC.MC_FIELD5C));
  }

  @Override
  public boolean supportsObject(Object item) {
    if (item instanceof MC_CLASSIB) {
      MC_CLASSWB equippable = (MC_CLASSWB) ((MC_CLASSIB) item).MC_METHODkD(MC_CLASSVB.MC_FIELDGC);
      item = ((MC_CLASSIB) item).MC_METHODfD();
      MC_CLASSNB equipmentSlot;
      if (equippable != null
          && item != MC_CLASSLB.MC_FIELDHC
          && item != MC_CLASSLB.MC_FIELDIC
          && item != MC_CLASSLB.MC_FIELDJC
          && item != MC_CLASSLB.MC_FIELDKC
          && item != MC_CLASSLB.MC_FIELDLC
          && item != MC_CLASSLB.MC_FIELDMC
          && item != MC_CLASSLB.MC_FIELDNC
          && ((equipmentSlot = equippable.MC_METHODlD()) == MC_CLASSNB.MC_FIELDBC
              || equipmentSlot == MC_CLASSNB.MC_FIELDCC
              || equipmentSlot == MC_CLASSNB.MC_FIELDAC
              || equipmentSlot == MC_CLASSNB.MC_FIELDDC)) {
        return true;
      }
    }

    return (UnsafeMemory.createInt(MC_JBS, item) >= 0);
  }

  @Override
  public boolean isValid() {
    return this.mcMA.MC_METHODfE().MC_METHODJF();
  }

  @Override
  public Object fromObject(Object clientboundAddEntityPacket) {
    MC_CLASSKC clientboundAddEntityPacket2 = (MC_CLASSKC) clientboundAddEntityPacket;
    return new MC_CLASSvA(
        clientboundAddEntityPacket2.MC_METHODKF(),
        clientboundAddEntityPacket2.MC_METHODLF(),
        clientboundAddEntityPacket2.MC_METHODMF());
  }

  @Override
  public void applyObject(Object blockPos, Object direction) {
    this.mcMA.MC_FIELD6C.MC_METHODNF((MC_CLASSrA) blockPos, (MC_CLASS8A) direction);
  }

  @Override
  public float createFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASSiA abstractClientPlayer2 = (MC_CLASSiA) abstractClientPlayer;
    return MC_CLASSTA.MC_METHODeE(
        floatValue, abstractClientPlayer2.MC_FIELD7C, abstractClientPlayer2.MC_FIELD8C);
  }

  @Override
  public float computeFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASSiA abstractClientPlayer2;
    float difference =
        (abstractClientPlayer2 = (MC_CLASSiA) abstractClientPlayer).MC_FIELD9C
            - abstractClientPlayer2.MC_FIELD0C;
    return -(abstractClientPlayer2.MC_FIELD9C + difference * floatValue);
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
    MC_CLASSMC.MC_METHODOF(
        (MC_CLASSAB) poseStack,
        (MC_CLASSUA) vertexConsumer,
        (MC_CLASSxA) aabb,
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
    this.mcMA
        .MC_METHODfE()
        .MC_METHODPF(
            (MC_CLASSeA) entity,
            x,
            y,
            z,
            floatValue2,
            (MC_CLASSAB) poseStack,
            (MC_CLASSDC) multiBufferSource,
            intValue);
  }

  @Override
  public Object getObject2() {
    return MC_CLASSuB.MC_METHODqF();
  }

  @Override
  public boolean isActive() {
    return this.mcMA.MC_FIELDYA.MC_METHODrF().MC_METHODsF();
  }

  @Override
  public Object buildObject() {
    return MC_CLASSuB.MC_METHODzE();
  }

  @Override
  public Object createObject() {
    return MC_CLASSuB.MC_METHODyE();
  }

  @Override
  public Object computeObject() {
    return MC_CLASSuB.MC_METHODxE();
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSuB.MC_METHODSE((MC_CLASSsB) resourceLocation);
  }

  @Override
  public int getInt(Object chunkPos) {
    return ((MC_CLASSZC) chunkPos).MC_FIELDKD;
  }

  @Override
  public int findInt(Object chunkPos) {
    return ((MC_CLASSZC) chunkPos).MC_FIELDLD;
  }

  @Override
  public void execute() {
    this.mcMA.MC_FIELDaA.MC_METHOD4F(MC_CLASSbC.MC_FIELDMD, 0.014);
    double doubleValue = isReady() ? 0.007 : 0.0023333333333333335;
    this.mcMA.MC_FIELDaA.MC_METHOD4F(MC_CLASSbC.MC_FIELDND, doubleValue);
  }

  @Override
  public Object readObject() {
    return MC_CLASSvB.MC_METHODvE();
  }

  @Override
  public Object getObject() {
    return MC_CLASSvB.MC_METHODuE();
  }

  @Override
  public void applyLong(long longValue, int intValue, boolean flag) {
    this.mcMA.MC_FIELDYA.MC_METHOD5F(longValue, intValue, true);
  }

  @Override
  public Object findObject(Object itemStack) {
    MC_CLASSIB itemStack2;
    (itemStack2 = ((MC_CLASSIB) itemStack).MC_METHODAE()).MC_METHOD0F(MC_CLASSVB.MC_FIELDOD);
    return itemStack2;
  }
}
