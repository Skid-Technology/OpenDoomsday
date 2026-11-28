package com.doomsdayclient.mc.block;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSzA;

public class ModernBlockPosAccess1_21_11 extends ModernBlockPosAccess {
  public MC_CLASSNA mcNA = MC_CLASSNA.MC_METHODEA();
  private final ModernBlockPosAccessAdapter1_21_11 modernBlockPosAccessAdapte =
      new ModernBlockPosAccessAdapter1_21_11();

  @Override
  public int createInt(ClientSessionStateAdapter clientSessionStateAdapter, Object value) {
    return this.modernBlockPosAccessAdapte.getInt(value);
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASS4A entity = this.mcNA.MC_METHODGB().MC_METHODHB(this.mcNA.MC_FIELDSA, floatValue);
    MC_CLASSzA levelRenderState;
    MC_CLASS6A pos;
    double x =
        (pos = (levelRenderState = this.mcNA.MC_FIELDRA.MC_METHODCB()).MC_FIELDXA.MC_FIELDYA)
            .MC_METHODIB();
    double y = pos.MC_METHODJB();
    double z = pos.MC_METHODKB();
    this.mcNA
        .MC_METHODGB()
        .MC_METHODNB(
            entity,
            levelRenderState.MC_FIELDXA,
            entity.MC_FIELDZA - x,
            entity.MC_FIELDaA - y,
            entity.MC_FIELDbA - z,
            (MC_CLASSEA) poseStack,
            this.mcNA.MC_FIELDRA.MC_METHODLB().MC_METHODMB());
    this.mcNA.MC_FIELDRA.MC_METHODLB().MC_METHODOB();
    this.mcNA.MC_METHODPB().MC_METHODQB().MC_METHODRB();
  }

  @Override
  public boolean isActive() {
    return (Boolean) this.mcNA.MC_FIELDPA.MC_METHOD3A().MC_METHOD4A(MC_CLASSqA.MC_FIELDQA);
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
    MC_CLASS3A entityRenderDispatcher = this.mcNA.MC_METHODGB();
    entity = this.mcNA.MC_METHODGB().MC_METHODHB((MC_CLASSDA) entity, floatValue2);
    MC_CLASSzA levelRenderState = this.mcNA.MC_FIELDRA.MC_METHODCB();
    entityRenderDispatcher.MC_METHODNB(
        (MC_CLASS4A) entity,
        levelRenderState.MC_FIELDXA,
        x,
        y,
        z,
        (MC_CLASSEA) poseStack,
        this.mcNA.MC_FIELDRA.MC_METHODLB().MC_METHODMB());
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return MC_CLASScA.MC_METHODiA().MC_METHOD5A(UnsafeMemory.directBufferUtil, intValue, intValue2);
  }

  @Override
  public Object createObject(Object gpuBuffer, int intValue, int intValue2) {
    return ((MC_CLASSeA) gpuBuffer).MC_METHOD6A(intValue, intValue2);
  }

  @Override
  public void setFloat(float floatValue) {
    this.mcNA.MC_FIELDRA.MC_METHODCA(floatValue);
  }

  @Override
  public void applyObject(Object clientLevelData, boolean flag) {
    ((MC_CLASSrA) clientLevelData).MC_METHOD7A(flag);
  }

  @Override
  public Object getObject2() {
    return MC_CLASStA.MC_METHOD8A();
  }

  @Override
  public Object getObject3() {
    return MC_CLASScA.MC_METHODiA() instanceof MC_CLASSuA
        ? ((MC_CLASSuA) MC_CLASScA.MC_METHODiA()).MC_METHOD9A()
        : null;
  }

  @Override
  public Object buildObject() {
    return MC_CLASStA.MC_METHOD0A();
  }

  @Override
  public Object createObject() {
    return MC_CLASStA.MC_METHOD$A();
  }

  @Override
  public Object computeObject() {
    return MC_CLASStA.MC_METHOD_A();
  }

  @Override
  public Object getObject(Object identifier) {
    return MC_CLASStA.MC_METHODAB((MC_CLASSwA) identifier);
  }

  @Override
  public void execute() {
    this.mcNA.MC_FIELDSA.MC_METHODBB(MC_CLASSyA.MC_FIELDTA, 0.014);
    double doubleValue = isReady() ? 0.007 : 0.0023333333333333335;
    this.mcNA.MC_FIELDSA.MC_METHODBB(MC_CLASSyA.MC_FIELDUA, doubleValue);
  }

  @Override
  public Object getObject4() {
    return this.mcNA.MC_FIELDRA.MC_METHODCB();
  }

  @Override
  public int getInt(Object chunkPos) {
    return ((MC_CLASS1A) chunkPos).MC_FIELDVA;
  }

  @Override
  public int findInt(Object chunkPos) {
    return ((MC_CLASS1A) chunkPos).MC_FIELDWA;
  }

  @Override
  public Object readObject() {
    return MC_CLASS2A.MC_METHODDB();
  }

  @Override
  public Object getObject() {
    return MC_CLASS2A.MC_METHODEB();
  }

  @Override
  public void applyLong(long longValue, int intValue, boolean flag) {
    this.mcNA.MC_FIELDPA.MC_METHODFB(longValue, intValue, true);
  }

  @Override
  public Object findObject(Object itemStack) {
    MC_CLASSCB itemStack2;
    (itemStack2 = ((MC_CLASSCB) itemStack).MC_METHODwC()).MC_METHODxC(MC_CLASSGB.MC_FIELDJB);
    return itemStack2;
  }
}
