package com.doomsdayclient.mc.block;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSOC;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSwA;

public class MutableBlockPosAccess1_21_2 extends MutableBlockPosAccess {
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODMA();
  public MC_CLASSAA mcAA2;
  public MC_CLASSBA mcBA;

  @Override
  public void setFloat(float floatValue) {
    this.mcIA.MC_FIELDYA.MC_METHODBG(floatValue);
  }

  @Override
  public void applyObject(Object clientLevelData, boolean flag) {
    ((MC_CLASSVC) clientLevelData).MC_METHODCG(flag);
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASSYA position = this.mcIA.MC_METHODiB().MC_FIELDYC.MC_METHODdB();
    Object outlineBuffer2 = this.mcIA.MC_METHODPB().MC_METHODQB();
    if (this.mcIA.MC_FIELDEA.MC_METHODyF()) {
      MC_CLASSOC outlineBuffer = this.mcIA.MC_METHODPB().MC_METHODzF();
      outlineBuffer2 = outlineBuffer;
      int teamColor;
      int intValue = (teamColor = this.mcIA.MC_FIELDEA.MC_METHOD1F()) >> 16 & 0xFF;
      int intValue2 = teamColor >> 8 & 0xFF;
      teamColor &= 255;
      outlineBuffer.MC_METHOD2F(intValue, intValue2, teamColor, 255);
    }

    this.applyMcKA(
        this.mcIA.MC_FIELDEA,
        position.MC_FIELDJA,
        position.MC_FIELDKA,
        position.MC_FIELDLA,
        floatValue,
        (MC_CLASSmA) poseStack,
        (MC_CLASSKC) outlineBuffer2);
    this.mcIA.MC_METHODPB().MC_METHODQB().MC_METHODYB();
  }

  private void applyMcKA(
      MC_CLASSKA entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      MC_CLASSmA poseStack,
      MC_CLASSKC multiBufferSource) {
    double doubleValue4 =
        MC_CLASSwA.MC_METHOD3F(floatValue, entity.MC_FIELDZC, entity.MC_METHODeB());
    double doubleValue5 =
        MC_CLASSwA.MC_METHOD3F(floatValue, entity.MC_FIELDaC, entity.MC_METHODfB());
    double doubleValue6 =
        MC_CLASSwA.MC_METHOD3F(floatValue, entity.MC_FIELDbC, entity.MC_METHODgB());
    this.mcIA
        .MC_METHODiB()
        .MC_METHODxF(
            entity,
            doubleValue4 - doubleValue,
            doubleValue5 - doubleValue2,
            doubleValue6 - doubleValue3,
            floatValue,
            poseStack,
            multiBufferSource,
            this.mcIA.MC_METHODiB().MC_METHODtB(entity, floatValue));
  }

  @Override
  public Object parseObject(Object entity) {
    return new MC_CLASSJA((MC_CLASSKA) entity);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.mcIA.MC_METHODiB().MC_METHODjB(booleanValue);
  }

  @Override
  public void updateObject(Object entity, float fallDistance) {
    ((MC_CLASSKA) entity).MC_FIELDaB = fallDistance;
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSKA) entity).MC_FIELDaB;
  }

  @Override
  public boolean containsObject(Object value) {
    return (!(!(value instanceof MC_CLASShB) && !(value instanceof MC_CLASSiB)));
  }

  @Override
  public int createInt(ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    if (this.mcAA2 != this.mcIA.MC_METHODNA()) {
      this.mcBA =
          (MC_CLASSBA)
              clientSessionStateAdapter.memberAccessorBase42.readObject(this.mcIA.MC_METHODNA());
      this.mcAA2 = this.mcIA.MC_METHODNA();
    }

    return this.mcBA.MC_METHODOA((MC_CLASSLA) itemStack, 0);
  }

  @Override
  public Object createObject(
      ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    return this.mcIA
        .MC_METHODNA()
        .MC_METHODPA((MC_CLASSLA) itemStack, this.mcIA.MC_FIELDDA, this.mcIA.MC_FIELDEA, 0);
  }

  @Override
  public boolean matchesClientSessionState(
      ClientSessionStateAdapter clientSessionStateAdapter, Object bakedModel, Object value) {
    return ((MC_CLASSQA) bakedModel).MC_METHODQA();
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASSjB) object).MC_METHODHE(this.mcIA.MC_FIELDEA, this);
  }

  @Override
  public boolean matchesObject(Object value) {
    return (value == MC_CLASSkB.MC_FIELDbB);
  }

  @Override
  public boolean supportsObject(Object item) {
    if (item instanceof MC_CLASSLA) {
      item = ((MC_CLASSLA) item).MC_METHOD5B();
    }

    return item instanceof MC_CLASShB;
  }

  @Override
  public boolean isValid() {
    return this.mcIA.MC_METHODiB().MC_METHODrF();
  }

  @Override
  public Object fromObject(Object clientboundAddEntityPacket) {
    MC_CLASSLC clientboundAddEntityPacket2 = (MC_CLASSLC) clientboundAddEntityPacket;
    return new MC_CLASSYA(
        clientboundAddEntityPacket2.MC_METHODsF(),
        clientboundAddEntityPacket2.MC_METHODtF(),
        clientboundAddEntityPacket2.MC_METHODuF());
  }

  @Override
  public void applyObject(Object blockPos, Object direction) {
    this.mcIA.MC_FIELDTC.MC_METHODvF((MC_CLASSKB) blockPos, (MC_CLASSTB) direction);
  }

  @Override
  public float createFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASSFB abstractClientPlayer2 = (MC_CLASSFB) abstractClientPlayer;
    return MC_CLASSwA.MC_METHODhB(
        floatValue, abstractClientPlayer2.MC_FIELDUC, abstractClientPlayer2.MC_FIELDVC);
  }

  @Override
  public float computeFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASSFB abstractClientPlayer2;
    float difference =
        (abstractClientPlayer2 = (MC_CLASSFB) abstractClientPlayer).MC_FIELDWC
            - abstractClientPlayer2.MC_FIELDXC;
    return -(abstractClientPlayer2.MC_FIELDWC + difference * floatValue);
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
    MC_CLASSNC.MC_METHODwF(
        (MC_CLASSmA) poseStack,
        (MC_CLASSeB) vertexConsumer,
        (MC_CLASSkA) aabb,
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
        .MC_METHODiB()
        .MC_METHODxF(
            (MC_CLASSKA) entity,
            x,
            y,
            z,
            floatValue2,
            (MC_CLASSmA) poseStack,
            (MC_CLASSKC) multiBufferSource,
            intValue);
  }

  @Override
  public Object getObject2() {
    return MC_CLASSrA.MC_METHOD4F();
  }

  @Override
  public boolean isActive() {
    return this.mcIA.MC_FIELDDA.MC_METHOD5F().MC_METHOD6F();
  }

  @Override
  public Object buildObject() {
    return MC_CLASSrA.MC_METHODXB();
  }

  @Override
  public Object createObject() {
    return MC_CLASSrA.MC_METHODWB();
  }

  @Override
  public Object computeObject() {
    return MC_CLASSrA.MC_METHODVB();
  }

  @Override
  public int getInt(Object chunkPos) {
    return ((MC_CLASSWC) chunkPos).MC_FIELDhC;
  }

  @Override
  public int findInt(Object chunkPos) {
    return ((MC_CLASSWC) chunkPos).MC_FIELDiC;
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSrA.MC_METHODSB((MC_CLASSHA) resourceLocation);
  }

  @Override
  public void execute() {
    this.mcIA.MC_FIELDEA.MC_METHODDG(MC_CLASSYC.MC_FIELDjC, 0.014);
    double doubleValue = isReady() ? 0.007 : 0.0023333333333333335;
    this.mcIA.MC_FIELDEA.MC_METHODDG(MC_CLASSYC.MC_FIELDkC, doubleValue);
  }

  @Override
  public Object readObject() {
    return MC_CLASSsA.MC_METHOD7B();
  }

  @Override
  public Object getObject() {
    return MC_CLASSsA.MC_METHOD6B();
  }

  @Override
  public void applyLong(long longValue, int intValue, boolean flag) {
    this.mcIA.MC_FIELDDA.MC_METHODEG(longValue, intValue, true);
  }

  @Override
  public Object findObject(Object itemStack) {
    MC_CLASSLA itemStack2;
    (itemStack2 = ((MC_CLASSLA) itemStack).MC_METHODKG()).MC_METHODLG(MC_CLASSuB.MC_FIELDlC);
    return itemStack2;
  }
}
