package com.doomsdayclient.mc.physics;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASS0H;
import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASS5H;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASS8H;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAI;
import net.minecraft.obf.MC_CLASSBI;
import net.minecraft.obf.MC_CLASSCI;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSIE;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSWF;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSbG;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASShC;

public class Vec3dAccess26_3 extends Vec3dAccess {
  private final MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private final MC_CLASS5H mc5H = new MC_CLASS5H();
  public static MC_CLASSaC mcaC;
  public static MC_CLASSaC mcaC2;

  @Override
  public Object getObject() {
    return this.mcAA.MC_FIELDlH.MC_METHODsP();
  }

  @Override
  public void setObject(Object object) {
    this.mcAA.MC_FIELDlH.MC_METHODtP((MC_CLASScA) object);
  }

  @Override
  public void applyObject(Object value) {
    ClientSessionStateAdapter.memberAccessorBase71.writeObject(this.mcAA.MC_FIELDlH, value);
  }

  @Override
  public Object readObject() {
    return this.mcAA.MC_FIELDlH.MC_METHODuP();
  }

  @Override
  public Object buildObject() {
    return this.mcAA.MC_FIELDmH.MC_METHODvP();
  }

  @Override
  public Object createObject() {
    return this.mcAA.MC_FIELDmH.MC_METHODwP();
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDlH.MC_FIELDnH;
  }

  @Override
  public Object getObject2() {
    return this.mcAA.MC_FIELDlH.MC_FIELDnH.MC_METHODxP();
  }

  @Override
  public Object getObject3() {
    return this.mcAA.MC_FIELDlH.MC_FIELDnH.MC_METHODyP();
  }

  @Override
  public Object getObject4() {
    return this.mcAA.MC_FIELDlH.MC_FIELDnH.MC_METHODzP();
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDlH.MC_FIELDnH.MC_METHOD1P();
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    if (this.mcAA.MC_FIELDlH.MC_FIELDnH.MC_METHOD1P() != booleanValue) {
      this.mcAA.MC_FIELDlH.MC_FIELDnH.MC_METHOD2P();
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
    this.mcAA.MC_FIELDoH.MC_METHOD3P();
  }

  @Override
  public void applyObject(Object playerTeam, Object playerTeam2) {
    ((MC_CLASSIE) playerTeam2).MC_METHOD5P(((MC_CLASSIE) playerTeam).MC_METHOD4P());
  }

  @Override
  public void update() {
    if (!RenderBackend.isValid()) {
      MC_CLASSbG.MC_METHOD6P(0);
    }
  }

  @Override
  public void onUpdate() {
    if (!RenderBackend.isValid()) {
      MC_CLASSbG.MC_METHOD7P(0);
    }
  }

  @Override
  public int getInt(Object monitor) {
    return ((MC_CLASS8H) monitor).MC_METHOD8P();
  }

  @Override
  public int findInt(Object monitor) {
    return ((MC_CLASS8H) monitor).MC_METHOD9P();
  }

  @Override
  public Object findObject(Object monitor) {
    return ((MC_CLASS8H) monitor).MC_METHOD0P();
  }

  @Override
  public void applyBoolean(boolean flag) {}

  @Override
  public Object getObject6() {
    return MC_CLASSKF.MC_METHOD$P();
  }

  @Override
  public Object fromObject(Object playerTeam) {
    MC_CLASS0H teamColor;
    return (teamColor = (MC_CLASS0H) ((MC_CLASSIE) playerTeam).MC_METHOD4P().orElse(null)) == null
        ? null
        : teamColor.MC_METHOD_P();
  }

  @Override
  public void dispatch() {}

  @Override
  public void execute2() {}

  @Override
  public void execute3() {
    this.mcAA.MC_FIELDmH.MC_METHODAQ().MC_METHODBQ(MC_CLASSAI.MC_FIELDpH);
  }

  @Override
  public void execute4() {
    MC_CLASS3C gpuSurface =
        (MC_CLASS3C) ClientSessionStateAdapter.memberAccessorBase72.readObject(this.mcAA);
    MC_CLASSaC colorTextureView = this.mcAA.MC_FIELDmH.MC_METHODwP().MC_METHODtI();
    if (gpuSurface != null && gpuSurface.MC_METHODCQ() && colorTextureView != null) {
      gpuSurface.MC_METHODDQ(MC_CLASSKF.MC_METHODkI().MC_METHODlI(), colorTextureView);
    }
  }

  @Override
  public Object getObject7() {
    return this.mc5H;
  }

  @Override
  public void execute5() {
    this.setMc5H(this.mc5H);
  }

  private void setMc5H(MC_CLASS5H mc5H2) {
    MC_CLASSJB renderTarget = this.mcAA.MC_FIELDmH.MC_METHODwP();
    MC_CLASSaC gpuTextureView = mcaC != null ? mcaC : renderTarget.MC_METHODtI();
    MC_CLASSaC gpuTextureView2 = mcaC != null ? mcaC2 : renderTarget.MC_METHODvI();
    MC_CLASSCI preparedFrame = this.mcAA.MC_FIELDmH.MC_METHODEQ().MC_METHODFQ(mc5H2);

    try {
      MC_CLASSRF renderPass =
          MC_CLASSKF.MC_METHODkI()
              .MC_METHODlI()
              .MC_METHODwI(
                  UnsafeMemory.directBufferUtil,
                  gpuTextureView,
                  Optional.empty(),
                  gpuTextureView2,
                  OptionalDouble.empty());

      try {
        MC_CLASSKF.MC_METHODzI(renderPass);
        MC_CLASSBI.MC_METHODGQ(renderPass, preparedFrame);
      } finally {
        renderPass.MC_METHOD7I();
      }
    } finally {
      preparedFrame.MC_METHODHQ();
    }
  }

  @Override
  public Object parseObject(Object holder) {
    return MC_CLASSeB.MC_METHODIQ((MC_CLASS8B) holder);
  }

  @Override
  public Object getObject8() {
    return this.mcAA.MC_FIELDmH.MC_METHODJQ();
  }

  @Override
  public void updateObject(Object guiRenderer, Object value) {
    ((MC_CLASSZC) guiRenderer).MC_METHODKQ();
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASSWF entity = this.mcAA.MC_METHODDI().MC_METHOD$I(this.mcAA.MC_FIELDWA, floatValue);
    MC_CLASShC levelRenderState;
    MC_CLASSDA pos =
        (levelRenderState = this.mcAA.MC_FIELDmH.MC_METHODJQ().MC_FIELDqH).MC_FIELDCE.MC_FIELDDE;
    this.mcAA
        .MC_METHODDI()
        .MC_METHOD_I(
            entity,
            levelRenderState.MC_FIELDCE,
            entity.MC_FIELDKE - pos.MC_METHODqE(),
            entity.MC_FIELDLE - pos.MC_METHODrE(),
            entity.MC_FIELDME - pos.MC_METHODsE(),
            (MC_CLASSGA) poseStack,
            this.mc5H);
    this.setMc5H(this.mc5H);
  }
}
