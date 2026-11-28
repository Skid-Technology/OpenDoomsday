package com.doomsdayclient.mc.block;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSsA;

public class ModernBlockPosAccess1_21_9 extends ModernBlockPosAccess {
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODCA();
  private final ModernBlockPosAccessAdapter1_21_9 modernBlockPosAccessAdapte =
      new ModernBlockPosAccessAdapter1_21_9();

  @Override
  public int createInt(ClientSessionStateAdapter clientSessionStateAdapter, Object value) {
    return this.modernBlockPosAccessAdapte.getInt(value);
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASSOB entity = this.mcMA.MC_METHOD8B().MC_METHOD9B(this.mcMA.MC_FIELDoA, floatValue);
    MC_CLASSLB levelRenderState;
    MC_CLASSQB pos;
    double x =
        (pos = (levelRenderState = this.mcMA.MC_FIELDDA.MC_METHOD4B()).MC_FIELDrA.MC_FIELDsA)
            .MC_METHOD0B();
    double y = pos.MC_METHOD$B();
    double z = pos.MC_METHOD_B();
    this.mcMA
        .MC_METHOD8B()
        .MC_METHODCC(
            entity,
            levelRenderState.MC_FIELDrA,
            entity.MC_FIELDtA - x,
            entity.MC_FIELDuA - y,
            entity.MC_FIELDvA - z,
            (MC_CLASSEA) poseStack,
            this.mcMA.MC_FIELDDA.MC_METHODAC().MC_METHODBC());
    this.mcMA.MC_FIELDDA.MC_METHODAC().MC_METHODDC();
    this.mcMA.MC_METHODEC().MC_METHODFC().MC_METHODGC();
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
      Object value,
      int intValue) {
    MC_CLASSNB entityRenderDispatcher = this.mcMA.MC_METHOD8B();
    entity = this.mcMA.MC_METHOD8B().MC_METHOD9B((MC_CLASSDA) entity, floatValue2);
    MC_CLASSLB levelRenderState = this.mcMA.MC_FIELDDA.MC_METHOD4B();
    entityRenderDispatcher.MC_METHODCC(
        (MC_CLASSOB) entity,
        levelRenderState.MC_FIELDrA,
        x,
        y,
        z,
        (MC_CLASSEA) poseStack,
        this.mcMA.MC_FIELDDA.MC_METHODAC().MC_METHODBC());
  }

  @Override
  public void applyObject(Object clientLevelData, boolean flag) {
    ((MC_CLASSGB) clientLevelData).MC_METHODzB(flag);
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return MC_CLASSJA.MC_METHODeA().MC_METHOD1B(UnsafeMemory.directBufferUtil, intValue, intValue2);
  }

  @Override
  public Object createObject(Object gpuBuffer, int intValue, int intValue2) {
    return ((MC_CLASS4A) gpuBuffer).MC_METHOD2B(intValue, intValue2);
  }

  @Override
  public void setFloat(float floatValue) {
    this.mcMA.MC_FIELDDA.MC_METHODlB(floatValue);
  }

  @Override
  public boolean isActive() {
    return this.mcMA.MC_FIELDAA.MC_METHODDA().MC_METHODEA();
  }

  @Override
  public Object getObject3() {
    return ((MC_CLASSsA) MC_CLASSJA.MC_METHODeA()).MC_METHODnA();
  }

  @Override
  public Object getObject2() {
    return MC_CLASSPA.MC_METHODFA();
  }

  @Override
  public Object buildObject() {
    return MC_CLASSPA.MC_METHODGA();
  }

  @Override
  public Object createObject() {
    return MC_CLASSPA.MC_METHODHA();
  }

  @Override
  public Object computeObject() {
    return MC_CLASSPA.MC_METHODIA();
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSPA.MC_METHODJA((MC_CLASSQA) resourceLocation);
  }

  @Override
  public int getInt(Object chunkPos) {
    return ((MC_CLASSHB) chunkPos).MC_FIELDmA;
  }

  @Override
  public int findInt(Object chunkPos) {
    return ((MC_CLASSHB) chunkPos).MC_FIELDnA;
  }

  @Override
  public void execute() {
    this.mcMA.MC_FIELDoA.MC_METHOD3B(MC_CLASSKB.MC_FIELDpA, 0.014);
    double doubleValue = isReady() ? 0.007 : 0.0023333333333333335;
    this.mcMA.MC_FIELDoA.MC_METHOD3B(MC_CLASSKB.MC_FIELDqA, doubleValue);
  }

  @Override
  public Object getObject4() {
    return this.mcMA.MC_FIELDDA.MC_METHOD4B();
  }

  @Override
  public Object readObject() {
    return MC_CLASSMB.MC_METHOD5B();
  }

  @Override
  public Object getObject() {
    return MC_CLASSMB.MC_METHOD6B();
  }

  @Override
  public void applyLong(long longValue, int intValue, boolean flag) {
    this.mcMA.MC_FIELDAA.MC_METHOD7B(longValue, intValue, true);
  }

  @Override
  public Object findObject(Object itemStack) {
    MC_CLASSUA itemStack2;
    (itemStack2 = ((MC_CLASSUA) itemStack).MC_METHOD9C()).MC_METHOD0C(MC_CLASSYA.MC_FIELDIB);
    return itemStack2;
  }
}
