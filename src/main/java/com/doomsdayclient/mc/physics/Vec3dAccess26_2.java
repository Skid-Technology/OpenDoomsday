package com.doomsdayclient.mc.physics;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.RenderBackend;
import net.minecraft.obf.MC_CLASS.D;
import net.minecraft.obf.MC_CLASS1C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS7D;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAD;
import net.minecraft.obf.MC_CLASSBE;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEE;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASS_D;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSgC;

public class Vec3dAccess26_2 extends Vec3dAccess {
  private final MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private final MC_CLASS7D mc7D = new MC_CLASS7D();

  @Override
  public Object getObject() {
    return this.mcAA.MC_FIELDbC.MC_METHODOE();
  }

  @Override
  public void setObject(Object object) {
    this.mcAA.MC_FIELDbC.MC_METHODPE((MC_CLASScA) object);
  }

  @Override
  public void applyObject(Object value) {
    ClientSessionStateAdapter.memberAccessorBase71.writeObject(this.mcAA.MC_FIELDbC, value);
  }

  @Override
  public Object readObject() {
    return this.mcAA.MC_FIELDbC.MC_METHODQE();
  }

  @Override
  public Object buildObject() {
    return this.mcAA.MC_FIELDZC.MC_METHODRE();
  }

  @Override
  public Object createObject() {
    return this.mcAA.MC_FIELDZC.MC_METHODSE();
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDbC.MC_FIELDcC;
  }

  @Override
  public Object getObject2() {
    return this.mcAA.MC_FIELDbC.MC_FIELDcC.MC_METHODTE();
  }

  @Override
  public Object getObject3() {
    return this.mcAA.MC_FIELDbC.MC_FIELDcC.MC_METHODUE();
  }

  @Override
  public Object getObject4() {
    return this.mcAA.MC_FIELDbC.MC_FIELDcC.MC_METHODVE();
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDbC.MC_FIELDcC.MC_METHODWE();
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    if (this.mcAA.MC_FIELDbC.MC_FIELDcC.MC_METHODWE() != booleanValue) {
      this.mcAA.MC_FIELDbC.MC_FIELDcC.MC_METHODXE();
    }
  }

  @Override
  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object getObject5() {
    return null;
  }

  @Override
  public Object getObject(Object value) {
    return null;
  }

  @Override
  public void execute() {}

  @Override
  public void onObject(Object value) {}

  @Override
  public void tick() {
    this.mcAA.MC_FIELDdC.MC_METHODYE();
  }

  @Override
  public void applyObject(Object d, Object d2) {
    ((D) d2).MC_METHODaE(((D) d).MC_METHODZE());
  }

  @Override
  public void update() {
    if (!RenderBackend.isValid()) {
      MC_CLASSWD.MC_METHODbE(0);
    }
  }

  @Override
  public void onUpdate() {
    if (!RenderBackend.isValid()) {
      MC_CLASSWD.MC_METHODcE(0);
    }
  }

  @Override
  public int getInt(Object monitor) {
    return ((MC_CLASS_D) monitor).MC_METHODdE();
  }

  @Override
  public int findInt(Object monitor) {
    return ((MC_CLASS_D) monitor).MC_METHODeE();
  }

  @Override
  public Object findObject(Object monitor) {
    return ((MC_CLASS_D) monitor).MC_METHODfE();
  }

  @Override
  public void applyBoolean(boolean flag) {}

  @Override
  public Object getObject6() {
    return MC_CLASS2C.MC_METHODgE();
  }

  @Override
  public Object fromObject(Object d) {
    MC_CLASSBE teamColor;
    return (teamColor = (MC_CLASSBE) ((D) d).MC_METHODZE().orElse(null)) == null
        ? null
        : teamColor.MC_METHODhE();
  }

  @Override
  public void dispatch() {}

  @Override
  public void execute2() {}

  @Override
  public void execute3() {
    this.mcAA.MC_FIELDZC.MC_METHODiE().MC_METHODjE(MC_CLASSEE.MC_FIELDeC);
  }

  @Override
  public void execute4() {
    MC_CLASS1C gpuSurface =
        (MC_CLASS1C) ClientSessionStateAdapter.memberAccessorBase72.readObject(this.mcAA);
    MC_CLASSZC colorTextureView = this.mcAA.MC_FIELDZC.MC_METHODSE().MC_METHODsB();
    if (gpuSurface != null && gpuSurface.MC_METHODkE() && colorTextureView != null) {
      gpuSurface.MC_METHODlE(MC_CLASS2C.MC_METHODjB().MC_METHODkB(), colorTextureView);
    }
  }

  @Override
  public Object getObject7() {
    return this.mc7D;
  }

  @Override
  public void execute5() {
    this.mcAA.MC_FIELDZC.MC_METHODmE().MC_METHODnE(this.mc7D);
  }

  @Override
  public Object parseObject(Object holder) {
    return MC_CLASSdB.MC_METHODoE((MC_CLASS7B) holder);
  }

  @Override
  public Object getObject8() {
    return this.mcAA.MC_FIELDZC.MC_METHODpE();
  }

  @Override
  public void updateObject(Object guiRenderer, Object value) {
    ((MC_CLASSYC) guiRenderer).MC_METHODqE();
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASSAD entity = this.mcAA.MC_METHOD8B().MC_METHOD9B(this.mcAA.MC_FIELDWA, floatValue);
    MC_CLASSgC levelRenderState;
    MC_CLASSDA pos =
        (levelRenderState = this.mcAA.MC_FIELDZC.MC_METHODpE().MC_FIELDfC).MC_FIELDeB.MC_FIELDfB;
    this.mcAA
        .MC_METHOD8B()
        .MC_METHODAC(
            entity,
            levelRenderState.MC_FIELDeB,
            entity.MC_FIELDmB - pos.MC_METHOD0B(),
            entity.MC_FIELDnB - pos.MC_METHOD$B(),
            entity.MC_FIELDoB - pos.MC_METHOD_B(),
            (MC_CLASSGA) poseStack,
            this.mc7D);
    this.mcAA.MC_FIELDZC.MC_METHODmE().MC_METHODnE(this.mc7D);
  }
}
