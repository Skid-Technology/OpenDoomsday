package com.doomsdayclient.mc.world;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSuB;

public class WorldHudRenderAccess1_21_11 extends WorldHudRenderAccess {
  public static MC_CLASSNA mcNA = MC_CLASSNA.MC_METHODEA();
  public MC_CLASSAB mcAB;
  public MC_CLASSLA mcLA;
  public MC_CLASSBB mcBB;

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSCB) {
      item = ((MC_CLASSCB) item).MC_METHODSB();
    }

    return ((MC_CLASSHB) ((MC_CLASSDB) item).MC_METHODTB().MC_METHODUB(MC_CLASSGB.MC_FIELDcA))
        .MC_METHODVB(MC_CLASSJB.MC_FIELDdA, 0.0, MC_CLASSKB.MC_FIELDeA);
  }

  @Override
  public Object getObject() {
    if (ClientSessionStateAdapter.memberAccessorBase78 == null) {
      return null;
    } else {
      if (this.mcAB == null) {
        this.mcAB =
            (MC_CLASSAB) ClientSessionStateAdapter.memberAccessorBase78.readObject(mcNA.MC_FIELDRA);
      }

      if (this.mcLA == null) {
        this.mcLA =
            (MC_CLASSLA) ClientSessionStateAdapter.memberAccessorBase79.readObject(mcNA.MC_FIELDRA);
      }

      if (this.mcBB == null) {
        this.mcBB =
            (MC_CLASSBB) ClientSessionStateAdapter.memberAccessorBase80.readObject(mcNA.MC_FIELDRA);
      }

      return this.mcBB == null ? null : new MC_CLASSLB(mcNA, this.mcLA, 0, 0);
    }
  }

  @Override
  public void setObject(Object object2) {
    if (this.mcAB == null) {
      this.mcAB =
          (MC_CLASSAB) ClientSessionStateAdapter.memberAccessorBase78.readObject(mcNA.MC_FIELDRA);
    }

    if (this.mcLA == null) {
      this.mcLA =
          (MC_CLASSLA) ClientSessionStateAdapter.memberAccessorBase79.readObject(mcNA.MC_FIELDRA);
    }

    if (this.mcBB == null) {
      this.mcBB =
          (MC_CLASSBB) ClientSessionStateAdapter.memberAccessorBase80.readObject(mcNA.MC_FIELDRA);
    }

    this.mcAB.MC_METHODXB(this.mcBB.MC_METHODWB(MC_CLASSMB.MC_FIELDfA));
    this.mcAB.MC_METHODYB();
  }

  @Override
  public boolean isActive() {
    return mcNA.MC_FIELDgA.MC_METHODZB();
  }

  @Override
  public float findFloat(Object item) {
    if (item instanceof MC_CLASSCB) {
      item = ((MC_CLASSCB) item).MC_METHODSB();
    }

    if (item == MC_CLASSOB.MC_FIELDhA) {
      return 1.54F;
    } else if (item == MC_CLASSOB.MC_FIELDiA) {
      return 1.05F;
    } else if (item == MC_CLASSOB.MC_FIELDjA) {
      return 1.33F;
    } else if (item == MC_CLASSOB.MC_FIELDkA) {
      return 1.18F;
    } else if (item == MC_CLASSOB.MC_FIELDlA) {
      return 1.05F;
    } else if (item == MC_CLASSOB.MC_FIELDmA) {
      return 0.95F;
    } else {
      return item == MC_CLASSOB.MC_FIELDnA ? 0.87F : 1.0F;
    }
  }

  @Override
  public void execute() {
    mcNA.MC_METHODiC().MC_METHODyC(mcNA.MC_METHODiC().MC_METHODtC());
  }

  @Override
  public boolean matchesObject23(Object item) {
    if (item instanceof MC_CLASSCB) {
      item = ((MC_CLASSCB) item).MC_METHODSB();
    }

    return (!(item != MC_CLASSOB.MC_FIELDhA
        && item != MC_CLASSOB.MC_FIELDjA
        && item != MC_CLASSOB.MC_FIELDkA
        && item != MC_CLASSOB.MC_FIELDiA
        && item != MC_CLASSOB.MC_FIELDlA
        && item != MC_CLASSOB.MC_FIELDmA
        && item != MC_CLASSOB.MC_FIELDnA));
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSPB guiMessage2 = (MC_CLASSPB) guiMessage;
    MC_CLASSQB component2 = (MC_CLASSQB) component;
    return new MC_CLASSPB(
        guiMessage2.MC_METHODaB(),
        component2,
        guiMessage2.MC_METHODbB(),
        guiMessage2.MC_METHODcB());
  }

  @Override
  public boolean matchesObject(Object serverboundPlayerInputPacket) {
    return ((MC_CLASSuB) serverboundPlayerInputPacket).MC_METHODzC().MC_METHOD1C();
  }
}
