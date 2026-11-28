package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASSED;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSLD;
import net.minecraft.obf.MC_CLASSMD;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSrC;

public class Vec3dAccess1_17 extends Vec3dAccess {
  public final MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();

  @Override
  public Object getObject() {
    return this.mcLA.MC_FIELDcC;
  }

  @Override
  public void setObject(Object object) {
    this.mcLA.MC_METHODGH((MC_CLASSrC) object);
  }

  @Override
  public void applyObject(Object screen) {
    this.mcLA.MC_FIELDcC = (MC_CLASSrC) screen;
  }

  @Override
  public Object readObject() {
    return this.mcLA.MC_METHODZF();
  }

  @Override
  public Object buildObject() {
    return this.mcLA.MC_FIELD9A.MC_METHOD8B();
  }

  @Override
  public Object createObject() {
    return this.mcLA.MC_METHOD2A();
  }

  @Override
  public Object computeObject() {
    return this.mcLA.MC_FIELDoC;
  }

  @Override
  public Object getObject2() {
    return this.mcLA.MC_FIELDoC.MC_METHODKH();
  }

  @Override
  public Object getObject3() {
    return this.mcLA.MC_FIELDoC.MC_METHODLH();
  }

  @Override
  public Object getObject4() {
    return this.mcLA.MC_FIELDoC.MC_METHODMH();
  }

  @Override
  public boolean isActive() {
    return this.mcLA.MC_FIELD4A.MC_FIELDKB;
  }

  @Override
  public void setBoolean(boolean hideGui) {
    this.mcLA.MC_FIELD4A.MC_FIELDKB = hideGui;
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSLD;
  }

  @Override
  public Object getObject5() {
    return this.mcLA.MC_METHODAC().MC_METHODBC();
  }

  @Override
  public Object getObject(Object renderType) {
    return this.mcLA.MC_METHODAC().MC_METHODBC().MC_METHOD5G((MC_CLASSWB) renderType);
  }

  @Override
  public void execute() {
    this.mcLA.MC_METHODAC().MC_METHODBC().MC_METHODpC();
  }

  @Override
  public void onObject(Object renderType) {
    this.mcLA.MC_METHODAC().MC_METHODBC().MC_METHODDC((MC_CLASSWB) renderType);
  }

  @Override
  public void tick() {
    this.mcLA.MC_FIELDsA.MC_METHODNH();
  }

  @Override
  public void applyObject(Object playerTeam, Object playerTeam2) {
    ((MC_CLASSED) playerTeam2).MC_METHODOH(((MC_CLASSED) playerTeam).MC_METHODHH());
  }

  @Override
  public void update() {
    MC_CLASS7B.MC_METHOD_C();
  }

  @Override
  public void onUpdate() {
    MC_CLASS7B.MC_METHODAD();
  }

  @Override
  public int getInt(Object monitor) {
    return ((MC_CLASSMD) monitor).MC_METHODPH();
  }

  @Override
  public int findInt(Object monitor) {
    return ((MC_CLASSMD) monitor).MC_METHODQH();
  }

  @Override
  public Object findObject(Object monitor) {
    return ((MC_CLASSMD) monitor).MC_METHODRH();
  }

  @Override
  public void applyBoolean(boolean flag) {
    this.mcLA.MC_METHODgC().MC_METHODSH(flag);
  }
}
