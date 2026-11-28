package com.doomsdayclient.mc.block;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSnA;

public class MutableBlockPosAccess1_21_6 extends MutableBlockPosAccess {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODBA();
  public static final MC_CLASSIA[] MC_IAS =
      new MC_CLASSIA[] {
        MC_CLASSJA.MC_FIELDDA,
        MC_CLASSJA.MC_FIELDEA,
        MC_CLASSJA.MC_FIELDFA,
        MC_CLASSJA.MC_FIELDGA,
        MC_CLASSJA.MC_FIELDHA,
        MC_CLASSJA.MC_FIELDIA,
        MC_CLASSJA.MC_FIELDJA,
        MC_CLASSJA.MC_FIELDKA,
        MC_CLASSJA.MC_FIELDLA,
        MC_CLASSJA.MC_FIELDMA,
        MC_CLASSJA.MC_FIELDNA,
        MC_CLASSJA.MC_FIELDOA,
        MC_CLASSJA.MC_FIELDPA,
        MC_CLASSJA.MC_FIELDQA,
        MC_CLASSJA.MC_FIELDRA,
        MC_CLASSJA.MC_FIELDSA,
        MC_CLASSJA.MC_FIELDTA,
        MC_CLASSJA.MC_FIELDUA,
        MC_CLASSJA.MC_FIELDVA,
        MC_CLASSJA.MC_FIELDWA,
        MC_CLASSJA.MC_FIELDXA,
        MC_CLASSJA.MC_FIELDYA,
        MC_CLASSJA.MC_FIELDZA,
        MC_CLASSJA.MC_FIELDaA
      };
  private final MutableBlockPosAccessAdapter1_21_6 mutableBlockPosAccessAdapt =
      new MutableBlockPosAccessAdapter1_21_6();
  public final MC_CLASSQA mcQA = new MC_CLASSQA();

  @Override
  public void setFloat(float floatValue) {
    this.mcHA.MC_FIELDbB.MC_METHODDD(floatValue);
  }

  @Override
  public Object createObject(Object gpuBuffer, int intValue, int intValue2) {
    return ((MC_CLASSTB) gpuBuffer).MC_METHODQD(intValue, intValue2);
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return MC_CLASSSB.MC_METHOD_B().MC_METHODRD(UnsafeMemory.directBufferUtil, intValue, intValue2);
  }

  @Override
  public void applyObject(Object clientLevelData, boolean flag) {
    ((MC_CLASS6B) clientLevelData).MC_METHODSD(flag);
  }

  @Override
  public Object getObject3() {
    return ((MC_CLASShB) MC_CLASSSB.MC_METHOD_B()).MC_METHODIC();
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASScA position = this.mcHA.MC_METHODJA().MC_FIELDgB.MC_METHODfB();
    Object outlineBuffer2 = this.mcHA.MC_METHODgB().MC_METHODhB();
    if (this.mcHA.MC_FIELDeA.MC_METHODiB()) {
      MC_CLASSWB outlineBuffer = this.mcHA.MC_METHODgB().MC_METHODjB();
      outlineBuffer2 = outlineBuffer;
      int teamColor;
      int intValue = (teamColor = this.mcHA.MC_FIELDeA.MC_METHODkB()) >> 16 & 0xFF;
      int intValue2 = teamColor >> 8 & 0xFF;
      teamColor &= 255;
      outlineBuffer.MC_METHODlB(intValue, intValue2, teamColor, 255);
    }

    this.applyMcDA(
        this.mcHA.MC_FIELDeA,
        position.MC_FIELDhB,
        position.MC_FIELDiB,
        position.MC_FIELDjB,
        floatValue,
        (MC_CLASSEA) poseStack,
        (MC_CLASSCA) outlineBuffer2);
    this.mcHA.MC_METHODgB().MC_METHODhB().MC_METHODmB();
  }

  private void applyMcDA(
      MC_CLASSDA entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      MC_CLASSEA poseStack,
      MC_CLASSCA multiBufferSource) {
    double doubleValue4 =
        MC_CLASShA.MC_METHODoB(floatValue, entity.MC_FIELDkB, entity.MC_METHODnB());
    double doubleValue5 =
        MC_CLASShA.MC_METHODoB(floatValue, entity.MC_FIELDlB, entity.MC_METHODpB());
    double doubleValue6 =
        MC_CLASShA.MC_METHODoB(floatValue, entity.MC_FIELDmB, entity.MC_METHODqB());
    this.mcHA
        .MC_METHODJA()
        .MC_METHODRA(
            entity,
            doubleValue4 - doubleValue,
            doubleValue5 - doubleValue2,
            doubleValue6 - doubleValue3,
            floatValue,
            poseStack,
            multiBufferSource,
            this.mcHA.MC_METHODJA().MC_METHODrB(entity, floatValue));
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.mcHA.MC_METHODJA().MC_METHODUB(booleanValue);
  }

  @Override
  public Object parseObject(Object entity) {
    return MC_CLASSKA.MC_METHODCA((MC_CLASSDA) entity);
  }

  @Override
  public float getFloat(Object entity) {
    return (float) ((MC_CLASSDA) entity).MC_FIELDbA;
  }

  @Override
  public void updateObject(Object entity, float fallDistance) {
    ((MC_CLASSDA) entity).MC_FIELDbA = fallDistance;
  }

  @Override
  public int createInt(ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    this.mcHA
        .MC_METHODDA()
        .MC_METHODEA(
            this.mutableBlockPosAccessAdapt,
            (MC_CLASSMA) itemStack,
            MC_CLASSNA.MC_FIELDcA,
            this.mcHA.MC_FIELDdA,
            this.mcHA.MC_FIELDeA,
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
    return (value = ((MC_CLASSMA) itemStack).MC_METHODFA(MC_CLASSVA.MC_FIELDfA)) == null
            && (value = ((MC_CLASSMA) itemStack).MC_METHODFA(MC_CLASSVA.MC_FIELDgA)) == null
        ? ((MC_CLASSMA) itemStack).MC_METHODGA()
        : value;
  }

  @Override
  public boolean matchesClientSessionState(
      ClientSessionStateAdapter clientSessionStateAdapter, Object value, Object itemStack) {
    MC_CLASSMA itemStack2;
    if ((itemStack2 = (MC_CLASSMA) itemStack).MC_METHODME()) {
      return true;
    } else {
      this.mcHA
          .MC_METHODDA()
          .MC_METHODEA(this.mcQA, itemStack2, MC_CLASSNA.MC_FIELDcA, this.mcHA.MC_FIELDdA, null, 0);
      return this.mcQA.MC_METHODNE();
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSMA) {
      item = ((MC_CLASSMA) item).MC_METHODGA();
    }

    return (!(item != MC_CLASSJA.MC_FIELDhA
        && item != MC_CLASSJA.MC_FIELDiA
        && item != MC_CLASSJA.MC_FIELDjA
        && item != MC_CLASSJA.MC_FIELDkA
        && item != MC_CLASSJA.MC_FIELDlA
        && item != MC_CLASSJA.MC_FIELDmA));
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASSWA) object).MC_METHODHA();
  }

  @Override
  public boolean matchesObject(Object value) {
    return (!(value != MC_CLASSXA.MC_FIELDnA && value != MC_CLASSXA.MC_FIELDoA));
  }

  @Override
  public boolean supportsObject(Object item) {
    if (item instanceof MC_CLASSMA) {
      MC_CLASSYA equippable = (MC_CLASSYA) ((MC_CLASSMA) item).MC_METHODFA(MC_CLASSVA.MC_FIELDpA);
      item = ((MC_CLASSMA) item).MC_METHODGA();
      MC_CLASSZA equipmentSlot;
      if (equippable != null
          && item != MC_CLASSJA.MC_FIELDqA
          && item != MC_CLASSJA.MC_FIELDrA
          && item != MC_CLASSJA.MC_FIELDsA
          && item != MC_CLASSJA.MC_FIELDtA
          && item != MC_CLASSJA.MC_FIELDuA
          && item != MC_CLASSJA.MC_FIELDvA
          && item != MC_CLASSJA.MC_FIELDwA
          && ((equipmentSlot = equippable.MC_METHODIA()) == MC_CLASSZA.MC_FIELDxA
              || equipmentSlot == MC_CLASSZA.MC_FIELDyA
              || equipmentSlot == MC_CLASSZA.MC_FIELDzA
              || equipmentSlot == MC_CLASSZA.MC_FIELD1A)) {
        return true;
      }
    }

    return (UnsafeMemory.createInt(MC_IAS, item) >= 0);
  }

  @Override
  public boolean isValid() {
    return this.mcHA.MC_METHODJA().MC_METHODKA();
  }

  @Override
  public Object fromObject(Object clientboundAddEntityPacket) {
    MC_CLASSbA clientboundAddEntityPacket2 = (MC_CLASSbA) clientboundAddEntityPacket;
    return new MC_CLASScA(
        clientboundAddEntityPacket2.MC_METHODLA(),
        clientboundAddEntityPacket2.MC_METHODMA(),
        clientboundAddEntityPacket2.MC_METHODNA());
  }

  @Override
  public void applyObject(Object blockPos, Object direction) {
    this.mcHA.MC_FIELD2A.MC_METHODOA((MC_CLASSeA) blockPos, (MC_CLASSfA) direction);
  }

  @Override
  public float createFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASSgA abstractClientPlayer2 = (MC_CLASSgA) abstractClientPlayer;
    return MC_CLASShA.MC_METHODPA(
        floatValue, abstractClientPlayer2.MC_FIELD3A, abstractClientPlayer2.MC_FIELD4A);
  }

  @Override
  public float computeFloat(Object abstractClientPlayer, float floatValue) {
    MC_CLASSgA abstractClientPlayer2;
    float difference =
        (abstractClientPlayer2 = (MC_CLASSgA) abstractClientPlayer).MC_FIELD5A
            - abstractClientPlayer2.MC_FIELD6A;
    return -(abstractClientPlayer2.MC_FIELD5A + difference * floatValue);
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
    MC_CLASSkA.MC_METHODQA(
        (MC_CLASSEA) poseStack,
        (MC_CLASSiA) vertexConsumer,
        (MC_CLASSjA) aabb,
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
    this.mcHA
        .MC_METHODJA()
        .MC_METHODRA(
            (MC_CLASSDA) entity,
            x,
            y,
            z,
            floatValue2,
            (MC_CLASSEA) poseStack,
            (MC_CLASSCA) multiBufferSource,
            intValue);
  }

  @Override
  public Object getObject2() {
    return MC_CLASSnA.MC_METHODuB();
  }

  @Override
  public boolean isActive() {
    return this.mcHA.MC_FIELDdA.MC_METHODvB().MC_METHODwB();
  }

  @Override
  public Object buildObject() {
    return MC_CLASSnA.MC_METHODxB();
  }

  @Override
  public Object createObject() {
    return MC_CLASSnA.MC_METHODyB();
  }

  @Override
  public Object computeObject() {
    return MC_CLASSnA.MC_METHODzB();
  }

  @Override
  public int getInt(Object chunkPos) {
    return ((MC_CLASS7B) chunkPos).MC_FIELDGC;
  }

  @Override
  public int findInt(Object chunkPos) {
    return ((MC_CLASS7B) chunkPos).MC_FIELDHC;
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSnA.MC_METHOD1B((MC_CLASSDB) resourceLocation);
  }

  @Override
  public void execute() {
    this.mcHA.MC_FIELDeA.MC_METHODTD(MC_CLASS9B.MC_FIELDIC, 0.014);
    double doubleValue = isReady() ? 0.007 : 0.0023333333333333335;
    this.mcHA.MC_FIELDeA.MC_METHODTD(MC_CLASS9B.MC_FIELDJC, doubleValue);
  }

  @Override
  public Object readObject() {
    return MC_CLASS0B.MC_METHODUD();
  }

  @Override
  public Object getObject() {
    return MC_CLASS0B.MC_METHODVD();
  }

  @Override
  public void applyLong(long longValue, int intValue, boolean flag) {
    this.mcHA.MC_FIELDdA.MC_METHODWD(longValue, intValue, true);
  }

  @Override
  public Object findObject(Object itemStack) {
    MC_CLASSMA itemStack2;
    (itemStack2 = ((MC_CLASSMA) itemStack).MC_METHODFE()).MC_METHODGE(MC_CLASSVA.MC_FIELDZC);
    return itemStack2;
  }
}
