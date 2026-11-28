package com.doomsdayclient.mc.world;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSqB;

public class WorldHudRenderAccess1_21_9 extends WorldHudRenderAccess {
  public static MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODCA();
  public MC_CLASSRA mcRA;
  public MC_CLASSSA mcSA;
  public MC_CLASSTA mcTA;

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSUA) {
      item = ((MC_CLASSUA) item).MC_METHODKA();
    }

    return ((MC_CLASSZA) ((MC_CLASSVA) item).MC_METHODLA().MC_METHODMA(MC_CLASSYA.MC_FIELDBA))
        .MC_METHODNA(0.0, MC_CLASSaA.MC_FIELDCA);
  }

  @Override
  public Object getObject() {
    if (ClientSessionStateAdapter.memberAccessorBase78 == null) {
      return null;
    } else {
      if (this.mcRA == null) {
        this.mcRA =
            (MC_CLASSRA) ClientSessionStateAdapter.memberAccessorBase78.readObject(mcMA.MC_FIELDDA);
      }

      if (this.mcSA == null) {
        this.mcSA =
            (MC_CLASSSA) ClientSessionStateAdapter.memberAccessorBase79.readObject(mcMA.MC_FIELDDA);
      }

      if (this.mcTA == null) {
        this.mcTA =
            (MC_CLASSTA) ClientSessionStateAdapter.memberAccessorBase80.readObject(mcMA.MC_FIELDDA);
      }

      if (this.mcTA == null) {
        return null;
      } else {
        this.mcRA.MC_METHODPA(this.mcTA.MC_METHODOA(MC_CLASScA.MC_FIELDEA));
        this.mcRA.MC_METHODQA();
        return new MC_CLASSdA(mcMA, this.mcSA);
      }
    }
  }

  @Override
  public void execute() {
    mcMA.MC_METHODRA().MC_METHOD_C(mcMA.MC_METHODRA().MC_METHOD$C());
  }

  @Override
  public void setObject(Object object2) {
    if (this.mcRA == null) {
      this.mcRA =
          (MC_CLASSRA) ClientSessionStateAdapter.memberAccessorBase78.readObject(mcMA.MC_FIELDDA);
    }

    if (this.mcSA == null) {
      this.mcSA =
          (MC_CLASSSA) ClientSessionStateAdapter.memberAccessorBase79.readObject(mcMA.MC_FIELDDA);
    }

    if (this.mcTA == null) {
      this.mcTA =
          (MC_CLASSTA) ClientSessionStateAdapter.memberAccessorBase80.readObject(mcMA.MC_FIELDDA);
    }

    this.mcRA.MC_METHODPA(this.mcTA.MC_METHODOA(MC_CLASScA.MC_FIELDEA));
    this.mcRA.MC_METHODQA();
  }

  @Override
  public boolean isActive() {
    return mcMA.MC_FIELDZA.MC_METHODiB();
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSXB guiMessage2 = (MC_CLASSXB) guiMessage;
    MC_CLASSYB component2 = (MC_CLASSYB) component;
    return new MC_CLASSXB(
        guiMessage2.MC_METHODHC(),
        component2,
        guiMessage2.MC_METHODIC(),
        guiMessage2.MC_METHODJC());
  }

  @Override
  public boolean matchesObject(Object serverboundPlayerInputPacket) {
    return ((MC_CLASSqB) serverboundPlayerInputPacket).MC_METHODAD().MC_METHODBD();
  }
}
