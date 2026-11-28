package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSwB;

public class Vec3dAccess1_21_2 extends Vec3dAccess {
  public final MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODHA();

  @Override
  public Object getObject() {
    return this.mcMA.MC_FIELDAA;
  }

  @Override
  public void setObject(Object object) {
    this.mcMA.MC_METHODGA((MC_CLASSQA) object);
  }

  @Override
  public void applyObject(Object screen) {
    this.mcMA.MC_FIELDAA = (MC_CLASSQA) screen;
  }

  @Override
  public Object readObject() {
    return this.mcMA.MC_METHODdC();
  }

  @Override
  public Object buildObject() {
    return this.mcMA.MC_FIELDaA.MC_METHODeC();
  }

  @Override
  public Object createObject() {
    return this.mcMA.MC_METHODJA();
  }

  @Override
  public Object computeObject() {
    return this.mcMA.MC_FIELD7A;
  }

  @Override
  public Object getObject2() {
    return this.mcMA.MC_FIELD7A.MC_METHODfC();
  }

  @Override
  public Object getObject3() {
    return this.mcMA.MC_FIELD7A.MC_METHODgC();
  }

  @Override
  public Object getObject4() {
    return this.mcMA.MC_FIELD7A.MC_METHODhC();
  }

  @Override
  public boolean isActive() {
    return this.mcMA.MC_FIELDGA.MC_FIELD8A;
  }

  @Override
  public void setBoolean(boolean hideGui) {
    this.mcMA.MC_FIELDGA.MC_FIELD8A = hideGui;
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSrB;
  }

  @Override
  public Object getObject5() {
    return this.mcMA.MC_METHODPA().MC_METHODQA();
  }

  @Override
  public Object getObject(Object renderType) {
    return this.mcMA.MC_METHODPA().MC_METHODQA().MC_METHODiC((MC_CLASSkA) renderType);
  }

  @Override
  public void execute() {
    this.mcMA.MC_METHODPA().MC_METHODQA().MC_METHODUA();
  }

  @Override
  public void onObject(Object renderType) {
    this.mcMA.MC_METHODPA().MC_METHODQA().MC_METHODSA((MC_CLASSkA) renderType);
  }

  @Override
  public void tick() {
    this.mcMA.MC_FIELD9A.MC_METHODjC();
  }

  @Override
  public void applyObject(Object playerTeam, Object playerTeam2) {
    ((MC_CLASSsB) playerTeam2).MC_METHODlC(((MC_CLASSsB) playerTeam).MC_METHODkC());
  }

  @Override
  public void update() {
    MC_CLASSOB.MC_METHODmC();
  }

  @Override
  public void onUpdate() {
    MC_CLASSOB.MC_METHODnC();
  }

  @Override
  public int getInt(Object monitor) {
    return ((MC_CLASSuB) monitor).MC_METHODoC();
  }

  @Override
  public int findInt(Object monitor) {
    return ((MC_CLASSuB) monitor).MC_METHODpC();
  }

  @Override
  public Object findObject(Object monitor) {
    return ((MC_CLASSuB) monitor).MC_METHODqC();
  }

  @Override
  public void applyBoolean(boolean flag) {
    this.mcMA.MC_METHODKA().MC_METHODrC(flag);
  }

  @Override
  public Object getObject6() {
    return MC_CLASSoA.MC_METHODdA();
  }

  @Override
  public Object fromObject(Object playerTeam) {
    return MC_CLASSwB.MC_METHODsC(((MC_CLASSsB) playerTeam).MC_METHODkC());
  }

  @Override
  public void dispatch() {
    MC_CLASSoA.MC_METHODtC().set(MC_CLASSoA.MC_METHODdA());
  }
}
